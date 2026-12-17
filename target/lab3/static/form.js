let canvas = document.getElementById("graph");
let form = document.getElementById("point-form");
let xInput = document.getElementById("x-input");
let yInput = document.getElementById("y-input");
let errorBox = document.getElementById("error");
let points = readPoints();

function chosenR() {
    let radio = form.querySelector('input[name="r"]:checked');
    return radio ? Number(radio.value) : null;
}

function text(input) {
    return input.value.trim().replace(",", ".");
}

function inRange(t) {
    let num = Number(t);
    return Number.isFinite(num) && num >= -5 && num <= 5;
}

function checkNumber(t, name) {
    if (t === "") return "Enter " + name;
    if (t.length > 20 || !/^-?(\d+(\.\d+)?|\.\d+)$/.test(t)) return name + " must be a number";
    if (!inRange(t)) return name + " must be between -5 and 5";
    return "";
}

function validate() {
    let msg = checkNumber(text(xInput), "X");
    if (msg) return msg;
    msg = checkNumber(text(yInput), "Y");
    if (msg) return msg;
    if (chosenR() === null) return "Choose R";
    return "";
}

form.addEventListener("submit", function (e) {
    let msg = validate();
    errorBox.textContent = msg;
    if (msg) {
        e.preventDefault();
        return;
    }
    xInput.value = text(xInput);
    yInput.value = text(yInput);
});

xInput.addEventListener("input", function () { errorBox.textContent = ""; });
yInput.addEventListener("input", function () { errorBox.textContent = ""; });

let radios = form.querySelectorAll('input[name="r"]');
for (let i = 0; i < radios.length; i++) {
    radios[i].addEventListener("change", function () {
        errorBox.textContent = "";
        drawGraph(canvas, chosenR(), points);
    });
}

canvas.addEventListener("click", function (e) {
    let r = chosenR();
    if (r === null) {
        errorBox.textContent = "Cannot get the coordinates: choose R first";
        return;
    }

    let rect = canvas.getBoundingClientRect();
    let px = e.clientX - rect.left;
    let py = e.clientY - rect.top;
    let x = ((px - canvas.width / 2) / STEP).toFixed(2);
    let y = ((canvas.height / 2 - py) / STEP).toFixed(2);

    xInput.value = String(Number(x));
    yInput.value = String(Number(y));

    let msg = validate();
    errorBox.textContent = msg;
    if (!msg) form.submit();
});

drawGraph(canvas, chosenR(), points);