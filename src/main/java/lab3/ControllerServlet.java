package lab3;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = {"", "/controller"})
public class ControllerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        boolean hasPoint = hasNonBlankParam(req, "x")
                && hasNonBlankParam(req, "y")
                && hasNonBlankParam(req, "r");

        String target = hasPoint ? "/check" : "/WEB-INF/jsp/index.jsp";
        req.getRequestDispatcher(target).forward(req, resp);
    }

    private boolean hasNonBlankParam(HttpServletRequest req, String name) {
        String value = req.getParameter(name);
        return value != null && !value.trim().isEmpty();
    }
}