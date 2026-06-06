const sections = document.querySelectorAll("section");

window.addEventListener("scroll", () => {
    sections.forEach(sec => {
        if (window.scrollY > sec.offsetTop - 300) {
            sec.style.opacity = "1";
        }
    });
});

sections.forEach(sec => {
    sec.style.opacity = "0";
    sec.style.transition = "0.5s";
});