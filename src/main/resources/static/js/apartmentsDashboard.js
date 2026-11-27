let cards = document.getElementsByClassName("card mb-4");
for (const card of cards) {
    let background;
    card.onmouseover = function () {
        card.className = "card mb-4 text-white";
        background = card.style.background;
        card.style.background = "rgb(107, 164, 255)";
    };
    card.onmouseout = function () {
        card.className = "card mb-4";
        card.style.background = background;
    };
}
