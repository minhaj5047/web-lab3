const STEP = 40;

function readPoints() {
    let rows = document.querySelectorAll("tr.point");
    let points = [];
    for (let i = 0; i < rows.length; i++) {
        let d = rows[i].dataset;
        points.push({ x: Number(d.x), y: Number(d.y), r: Number(d.r), hit: d.hit === "true" });
    }
    return points;
}

function drawGraph(canvas, radius, points) {
    let ctx = canvas.getContext("2d");
    let cx = canvas.width / 2;
    let cy = canvas.height / 2;

    ctx.clearRect(0, 0, canvas.width, canvas.height);

    ctx.strokeStyle = "#e6e6e6";
    ctx.beginPath();
    for (let i = -6; i <= 6; i++) {
        ctx.moveTo(cx + i * STEP, 0);
        ctx.lineTo(cx + i * STEP, canvas.height);
        ctx.moveTo(0, cy - i * STEP);
        ctx.lineTo(canvas.width, cy - i * STEP);
    }
    ctx.stroke();

    if (radius) {
        let rp = radius * STEP;
        ctx.fillStyle = "rgba(51, 153, 255, 0.75)";

        ctx.fillRect(cx, cy - rp / 2, rp, rp / 2);

        ctx.beginPath();
        ctx.moveTo(cx, cy);
        ctx.arc(cx, cy, rp / 2, Math.PI, 1.5 * Math.PI);
        ctx.closePath();
        ctx.fill();

        ctx.beginPath();
        ctx.moveTo(cx, cy);
        ctx.lineTo(cx - rp, cy);
        ctx.lineTo(cx, cy + rp);
        ctx.closePath();
        ctx.fill();
    }

    ctx.strokeStyle = "#000";
    ctx.fillStyle = "#000";
    ctx.beginPath();
    ctx.moveTo(0, cy);
    ctx.lineTo(canvas.width, cy);
    ctx.moveTo(cx, 0);
    ctx.lineTo(cx, canvas.height);
    ctx.stroke();

    ctx.font = "13px Arial";
    ctx.fillText("x", canvas.width - 12, cy - 6);
    ctx.fillText("y", cx + 6, 12);

    for (let i = -5; i <= 5; i++) {
        if (i === 0) continue;
        let px = cx + i * STEP;
        let py = cy - i * STEP;
        ctx.beginPath();
        ctx.moveTo(px, cy - 3);
        ctx.lineTo(px, cy + 3);
        ctx.moveTo(cx - 3, py);
        ctx.lineTo(cx + 3, py);
        ctx.stroke();
        ctx.fillText(i, px - 4, cy + 15);
        ctx.fillText(i, cx + 6, py + 4);
    }

    for (let i = 0; i < points.length; i++) {
        let p = points[i];
        ctx.fillStyle = p.hit ? "#2e7d32" : "#c62828";
        ctx.beginPath();
        ctx.arc(cx + p.x * STEP, cy - p.y * STEP, 4, 0, 2 * Math.PI);
        ctx.fill();
    }
}