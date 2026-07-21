/* ============================================
   LeafOra - Password Strength Indicator
   ============================================ */

document.addEventListener('DOMContentLoaded', function() {

    function getStrength(password) {
        var score = 0;
        if (password.length >= 8)  score++;
        if (/[A-Z]/.test(password)) score++;
        if (/[a-z]/.test(password)) score++;
        if (/\d/.test(password))    score++;
        if (/[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>/?]/.test(password)) score++;
        return score;
    }

    function updateStrength(inputId, fillId, textId) {
        var input = document.getElementById(inputId);
        var fill  = document.getElementById(fillId);
        var text  = document.getElementById(textId);
        if (!input || !fill || !text) return;

        input.addEventListener('input', function() {
            var val = this.value;
            var score = getStrength(val);

            fill.className = 'strength-fill';
            text.className = 'strength-text';

            if (val.length === 0) {
                fill.style.width = '0%';
                text.textContent = '';
                return;
            }

            if (score <= 1) {
                fill.classList.add('weak');
                text.classList.add('weak');
                text.textContent = 'Weak';
            } else if (score <= 2) {
                fill.classList.add('fair');
                text.classList.add('fair');
                text.textContent = 'Fair';
            } else if (score <= 3) {
                fill.classList.add('good');
                text.classList.add('good');
                text.textContent = 'Good';
            } else {
                fill.classList.add('strong');
                text.classList.add('strong');
                text.textContent = 'Strong';
            }
        });
    }

    updateStrength('regPassword',  'regStrengthFill',  'regStrengthText');
    updateStrength('newPassword',  'fpStrengthFill',   'fpStrengthText');
    updateStrength('cpNewPassword','cpStrengthFill',    'cpStrengthText');
});
