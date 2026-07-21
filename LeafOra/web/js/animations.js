/* ============================================
   LeafOra - Animations & UI Helpers
   ============================================ */

// ── Hamburger Menu Toggle ──────────────────
document.addEventListener('DOMContentLoaded', function() {
    var hamburger = document.querySelector('.hamburger');
    var navLinks  = document.querySelector('.nav-links');
    if (hamburger && navLinks) {
        hamburger.addEventListener('click', function() {
            navLinks.classList.toggle('active');
        });
    }

    // Close mobile nav on link click
    document.querySelectorAll('.nav-link, .nav-btn').forEach(function(link) {
        link.addEventListener('click', function() {
            if (navLinks) navLinks.classList.remove('active');
        });
    });
});

// ── Scroll-triggered fade-in ───────────────
document.addEventListener('DOMContentLoaded', function() {
    var observerOptions = { threshold: 0.1, rootMargin: '0px 0px -40px 0px' };

    var observer = new IntersectionObserver(function(entries) {
        entries.forEach(function(entry) {
            if (entry.isIntersecting) {
                entry.target.style.opacity = '1';
                entry.target.style.transform = 'translateY(0)';
                observer.unobserve(entry.target);
            }
        });
    }, observerOptions);

    document.querySelectorAll('.feature-card, .product-card').forEach(function(el) {
        el.style.opacity = '0';
        el.style.transform = 'translateY(20px)';
        el.style.transition = 'opacity 0.5s ease, transform 0.5s ease';
        observer.observe(el);
    });
});

// ── Navbar background on scroll ────────────
document.addEventListener('DOMContentLoaded', function() {
    var navbar = document.querySelector('.navbar');
    if (!navbar) return;

    window.addEventListener('scroll', function() {
        if (window.scrollY > 50) {
            navbar.style.boxShadow = '0 2px 20px rgba(45,106,79,0.1)';
        } else {
            navbar.style.boxShadow = 'none';
        }
    });
});
