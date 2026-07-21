/* ============================================
   LeafOra - Password Toggle (Show / Hide)
   ============================================ */

document.addEventListener('DOMContentLoaded', function() {
    document.querySelectorAll('.toggle-password').forEach(function(btn) {
        btn.addEventListener('click', function() {
            var targetId = this.getAttribute('target');
            var input = document.getElementById(targetId);
            if (!input) return;

            if (input.type === 'password') {
                input.type = 'text';
                this.innerHTML = '&#128064;';
            } else {
                input.type = 'password';
                this.innerHTML = '&#128065;';
            }
        });
    });
});
