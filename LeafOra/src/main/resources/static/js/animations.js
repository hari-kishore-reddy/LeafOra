/* ============================================
   LeafOra - Animations & UI Helpers
   ============================================ */

// ── Floating Leaf Particles ────────────────
document.addEventListener('DOMContentLoaded', function() {
    const leaves = ['🌿', '🍃', '🌱', '☘️', '🍀'];
    for (let i = 0; i < 8; i++) {
        const leaf = document.createElement('span');
        leaf.className = 'leaf-particle';
        leaf.textContent = leaves[i % leaves.length];
        leaf.style.left = Math.random() * 100 + '%';
        leaf.style.fontSize = (1 + Math.random() * 1.5) + 'rem';
        leaf.style.animationDuration = (15 + Math.random() * 20) + 's';
        leaf.style.animationDelay = (Math.random() * 20) + 's';
        document.body.appendChild(leaf);
    }
});

// ── Hamburger Menu Toggle ──────────────────
document.addEventListener('DOMContentLoaded', function() {
    var hamburger = document.querySelector('.hamburger');
    var navLinks  = document.querySelector('.nav-links');
    if (hamburger && navLinks) {
        hamburger.addEventListener('click', function() {
            navLinks.classList.toggle('active');
        });
    }

    document.querySelectorAll('.nav-link, .nav-btn').forEach(function(link) {
        link.addEventListener('click', function() {
            if (navLinks) navLinks.classList.remove('active');
        });
    });
});

// ── Scroll-triggered fade-in ───────────────
document.addEventListener('DOMContentLoaded', function() {
    var observerOptions = { threshold: 0.1, rootMargin: '0px 0px -60px 0px' };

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
        el.style.transform = 'translateY(30px)';
        el.style.transition = 'opacity 0.6s cubic-bezier(0.4, 0, 0.2, 1), transform 0.6s cubic-bezier(0.4, 0, 0.2, 1)';
        observer.observe(el);
    });
});

// ── Navbar background on scroll ────────────
document.addEventListener('DOMContentLoaded', function() {
    var navbar = document.querySelector('.navbar');
    if (!navbar) return;

    window.addEventListener('scroll', function() {
        if (window.scrollY > 50) {
            navbar.style.boxShadow = '0 2px 30px rgba(15,61,40,0.08)';
            navbar.style.borderBottomColor = 'rgba(26,92,62,0.1)';
        } else {
            navbar.style.boxShadow = 'none';
            navbar.style.borderBottomColor = 'rgba(26,92,62,0.06)';
        }
    });
});
