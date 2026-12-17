<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Lab 3</title>
    <link rel="stylesheet" href="static/style.css">
</head>
<body>
<table id="layout">
    <tr>
        <td colspan="2" id="header">
            Full name: Ислам Минхаджул | Group: P3232 | Variant: 44184227
        </td>
    </tr>
    <tr>
        <td class="cell graph-cell">
            <canvas id="graph" width="500" height="500"></canvas>
        </td>
        <td class="cell form-cell">
            <form id="point-form" action="controller" method="GET">
                <table class="form-table">
                    <tr>
                        <td class="label">X:</td>
                        <td>
                            <input type="text" name="x" id="x-input" autocomplete="off" placeholder="e.g. 1.5">
                            <span class="hint">-5 &lt;= X &lt;= 5</span>
                        </td>
                    </tr>
                    <tr>
                        <td class="label">Y:</td>
                        <td>
                            <input type="text" name="y" id="y-input" autocomplete="off" placeholder="e.g. -2">
                            <span class="hint">-5 &lt;= Y &lt;= 5</span>
                        </td>
                    </tr>
                    <tr>
                        <td class="label">R:</td>
                        <td class="options">
                            <label><input type="radio" name="r" value="1">1</label>
                            <label><input type="radio" name="r" value="2">2</label>
                            <label><input type="radio" name="r" value="3">3</label>
                            <label><input type="radio" name="r" value="4">4</label>
                            <label><input type="radio" name="r" value="5">5</label>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2"><input type="submit" value="Check"></td>
                    </tr>
                    <tr>
                        <td colspan="2" id="error" class="error"></td>
                    </tr>
                </table>
            </form>
        </td>
    </tr>
    <tr>
        <td colspan="2" class="cell">
            <table class="results">
                <thead>
                <tr>
                    <th>X</th>
                    <th>Y</th>
                    <th>R</th>
                    <th>Result</th>
                    <th>Date and time</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="res" items="${applicationScope.results}">
                    <tr class="point" data-x="${res.x}" data-y="${res.y}" data-r="${res.r}" data-hit="${res.hit}">
                        <td>${res.x}</td>
                        <td>${res.y}</td>
                        <td>${res.r}</td>
                        <td class="${res.hit ? 'hit' : 'miss'}">${res.hit ? 'Hit' : 'Miss'}</td>
                        <td>${res.time}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </td>
    </tr>
</table>
<script src="static/graph.js"></script>
<script src="static/form.js"></script>
</body>
</html>