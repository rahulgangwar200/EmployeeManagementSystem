/**
 * 
 */


(function () {

    const savedTheme = localStorage.getItem("ems-theme") || "light";

    document.documentElement.setAttribute("data-theme", savedTheme);

    document.addEventListener("DOMContentLoaded", function () {

        const toggle = document.getElementById("themeToggle");

        function updateButton() {
            if (!toggle) return;

            const currentTheme =
                document.documentElement.getAttribute("data-theme");

            toggle.textContent =
                currentTheme === "dark" ? "☀️ Light" : "🌙 Dark";
        }

        updateButton();

        if (toggle) {
            toggle.addEventListener("click", function () {

                const currentTheme =
                    document.documentElement.getAttribute("data-theme");

                const newTheme =
                    currentTheme === "dark" ? "light" : "dark";

                document.documentElement.setAttribute("data-theme", newTheme);

                localStorage.setItem("ems-theme", newTheme);

                updateButton();
            });
        }

    });

})();


/* alert message removal */

// Auto hide success messages after 3 seconds
const successMessages = document.querySelectorAll('.alert-success');

successMessages.forEach(function (message) {

    setTimeout(function () {
        message.style.transition = 'opacity 0.5s';
        message.style.opacity = '0';

        setTimeout(function () {
            message.remove();
        }, 500);

    }, 3000);

});



/* =========================================
   MOBILE SIDEBAR
========================================= */

document.addEventListener("DOMContentLoaded", function () {

    const sidebar = document.getElementById("dashboardSidebar");
    const toggle = document.getElementById("sidebarToggle");
    const overlay = document.getElementById("sidebarOverlay");

    if (!sidebar || !toggle || !overlay) return;

    function openSidebar() {
        sidebar.classList.add("sidebar-open");
        overlay.classList.add("show");
        document.body.classList.add("sidebar-active");
        toggle.setAttribute("aria-expanded", "true");
    }

    function closeSidebar() {
        sidebar.classList.remove("sidebar-open");
        overlay.classList.remove("show");
        document.body.classList.remove("sidebar-active");
        toggle.setAttribute("aria-expanded", "false");
    }

    toggle.addEventListener("click", function () {
        if (sidebar.classList.contains("sidebar-open")) {
            closeSidebar();
        } else {
            openSidebar();
        }
    });

    overlay.addEventListener("click", closeSidebar);

    sidebar.querySelectorAll(".sidebar-link").forEach(function (link) {
        link.addEventListener("click", closeSidebar);
    });

    window.addEventListener("resize", function () {
        if (window.innerWidth > 767) {
            closeSidebar();
        }
    });

});
