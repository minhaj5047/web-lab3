package lab3;

import jakarta.servlet.DispatcherType;
import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@WebServlet(urlPatterns = "/check", loadOnStartup = 1)
public class AreaCheckServlet extends HttpServlet {
    private static final BigDecimal MIN = new BigDecimal("-5");
    private static final BigDecimal MAX = new BigDecimal("5");
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
    public static final String RESULTS = "results";

    @Override
    public void init() {
        getServletContext().setAttribute(RESULTS, new CopyOnWriteArrayList<Result>());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (req.getDispatcherType() != DispatcherType.FORWARD) {
            resp.sendRedirect(req.getContextPath() + "/controller");
            return;
        }

        resp.setContentType("text/html;charset=UTF-8");

        String xs = clean(req.getParameter("x"));
        String ys = clean(req.getParameter("y"));
        String rs = clean(req.getParameter("r"));

        String error = validate(xs, ys, rs);
        if (error != null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            page(resp.getWriter(), null, error);
            return;
        }

        BigDecimal x = new BigDecimal(xs);
        BigDecimal y = new BigDecimal(ys);
        int r = Integer.parseInt(rs);
        boolean hit = isHit(x, y, BigDecimal.valueOf(r));

        Result res = new Result(x.toPlainString(), y.toPlainString(), r, hit, LocalDateTime.now().format(FMT));
        ServletContext ctx = getServletContext();
        List<Result> results = (List<Result>) ctx.getAttribute(RESULTS);
        results.add(0, res);

        page(resp.getWriter(), res, null);
    }

    static boolean isHit(BigDecimal x, BigDecimal y, BigDecimal r) {
        BigDecimal halfR = r.divide(BigDecimal.valueOf(2));
        int sx = x.signum();
        int sy = y.signum();

        boolean rectangle = sx >= 0 && sy >= 0
                && x.compareTo(r) <= 0 && y.compareTo(halfR) <= 0;
        boolean circle = sx <= 0 && sy >= 0
                && x.multiply(x).add(y.multiply(y)).compareTo(halfR.multiply(halfR)) <= 0;
        boolean triangle = sx <= 0 && sy <= 0
                && x.add(y).compareTo(r.negate()) >= 0;

        return rectangle || circle || triangle;
    }

    static String validate(String x, String y, String r) {
        if (x == null || y == null || r == null) return "X, Y and R are required";
        if (!isNumber(x)) return "X must be a number";
        if (!inRange(new BigDecimal(x))) return "X must be between -5 and 5";
        if (!isNumber(y)) return "Y must be a number";
        if (!inRange(new BigDecimal(y))) return "Y must be between -5 and 5";
        if (!r.matches("[1-5]")) return "R must be one of 1, 2, 3, 4, 5";
        return null;
    }

    private static boolean isNumber(String s) {
        return s.length() <= 20 && s.matches("-?(\\d+(\\.\\d+)?|\\.\\d+)");
    }

    private static boolean inRange(BigDecimal v) {
        return v.compareTo(MIN) >= 0 && v.compareTo(MAX) <= 0;
    }

    private static String clean(String s) {
        return s == null ? null : s.trim().replace(',', '.');
    }

    private static void page(PrintWriter out, Result res, String error) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"en\"><head><meta charset=\"UTF-8\"><title>Lab 3: result</title>");
        out.println("<link rel=\"stylesheet\" href=\"static/style.css\"></head><body>");
        out.println("<div id=\"header\">Result of the check</div>");
        out.println("<div class=\"box\">");

        if (error != null) {
            out.println("<p class=\"error\">Error: " + error + "</p>");
        } else {
            out.println("<table class=\"results\">");
            out.println("<tr><th>X</th><th>Y</th><th>R</th><th>Result</th><th>Date and time</th></tr>");
            out.println("<tr class=\"point\" data-x=\"" + res.getX() + "\" data-y=\"" + res.getY()
                    + "\" data-r=\"" + res.getR() + "\" data-hit=\"" + res.isHit() + "\">");
            out.println("<td>" + res.getX() + "</td><td>" + res.getY() + "</td><td>" + res.getR() + "</td>");
            out.println("<td class=\"" + (res.isHit() ? "hit\">Hit" : "miss\">Miss") + "</td>");
            out.println("<td>" + res.getTime() + "</td></tr>");
            out.println("</table>");
            out.println("<p class=\"" + (res.isHit() ? "hit\">The point is inside the area"
                    : "miss\">The point is outside the area") + "</p>");
            out.println("<canvas id=\"graph\" width=\"500\" height=\"500\"></canvas>");
            out.println("<script src=\"static/graph.js\"></script>");
            out.println("<script>drawGraph(document.getElementById('graph'), " + res.getR() + ", readPoints());</script>");
        }

        out.println("<p><a href=\"controller\">Back to the form</a></p>");
        out.println("</div></body></html>");
    }
}