/* ============================================
   LeafOra - Form Validation
   ============================================ */

function showFieldError(elementId, message) {
    const el = document.getElementById(elementId);
    if (el) {
        el.textContent = message;
        const input = el.previousElementSibling;
        if (input) {
            const wrapper = input.closest('.input-wrapper') || input;
            if (wrapper.classList) wrapper.classList.add('error');
        }
    }
}

function clearFieldError(elementId) {
    const el = document.getElementById(elementId);
    if (el) {
        el.textContent = '';
        const wrapper = el.closest('.input-group');
        if (wrapper) {
            const input = wrapper.querySelector('input');
            if (input) input.classList.remove('error');
        }
    }
}

function clearAllErrors(form) {
    form.querySelectorAll('.field-error').forEach(e => e.textContent = '');
    form.querySelectorAll('input').forEach(i => i.classList.remove('error'));
}

function showAlert(container, type, message) {
    container.className = 'alert ' + type;
    container.textContent = message;
    container.style.display = 'block';
    setTimeout(() => { container.style.display = 'none'; }, 5000);
}

function shakeElement(el) {
    el.classList.add('shake');
    setTimeout(() => el.classList.remove('shake'), 500);
}

// ── Register Form Validation ───────────────
function validateRegisterForm() {
    clearAllErrors(document.getElementById('registerForm'));
    let valid = true;

    const fullName    = document.getElementById('fullName').value.trim();
    const email       = document.getElementById('regEmail').value.trim();
    const mobile      = document.getElementById('mobile').value.trim();
    const password    = document.getElementById('regPassword').value;
    const confirmPassword = document.getElementById('confirmPassword').value;

    if (!fullName) {
        showFieldError('fullNameError', 'Full Name is required.');
        valid = false;
    } else if (fullName.length < 3 || fullName.length > 100) {
        showFieldError('fullNameError', 'Full Name must be between 3 and 100 characters.');
        valid = false;
    }

    if (!email) {
        showFieldError('regEmailError', 'Email is required.');
        valid = false;
    } else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
        showFieldError('regEmailError', 'Please enter a valid email address.');
        valid = false;
    }

    if (!mobile) {
        showFieldError('mobileError', 'Mobile number is required.');
        valid = false;
    } else if (!/^\d{10}$/.test(mobile)) {
        showFieldError('mobileError', 'Mobile number must contain exactly 10 digits.');
        valid = false;
    }

    if (!password) {
        showFieldError('regPasswordError', 'Password is required.');
        valid = false;
    } else if (!/^(?=.*[A-Z])(?=.*[a-z])(?=.*\d)(?=.*[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>/?]).{8,}$/.test(password)) {
        showFieldError('regPasswordError', 'Min 8 chars, 1 uppercase, 1 lowercase, 1 number, 1 special character.');
        valid = false;
    }

    if (!confirmPassword) {
        showFieldError('confirmPasswordError', 'Please confirm your password.');
        valid = false;
    } else if (password !== confirmPassword) {
        showFieldError('confirmPasswordError', 'Passwords do not match.');
        valid = false;
    }

    if (!valid) {
        shakeElement(document.getElementById('registerForm'));
    }
    return valid;
}

// ── Login Form Validation ──────────────────
function validateLoginForm() {
    clearAllErrors(document.getElementById('loginForm'));
    let valid = true;

    const identifier = document.getElementById('identifier').value.trim();
    const password   = document.getElementById('loginPassword').value;

    if (!identifier) {
        showFieldError('identifierError', 'Please enter your email or mobile number.');
        valid = false;
    }

    if (!password) {
        showFieldError('loginPasswordError', 'Password is required.');
        valid = false;
    }

    if (!valid) {
        shakeElement(document.getElementById('loginForm'));
    }
    return valid;
}

// ── Change Password Form Validation ────────
function validateChangePasswordForm() {
    const form = document.getElementById('changePasswordForm');
    clearAllErrors(form);
    let valid = true;

    const currentPassword = document.getElementById('currentPassword').value;
    const newPassword     = document.getElementById('cpNewPassword').value;
    const confirmPassword = document.getElementById('cpConfirmPassword').value;

    if (!currentPassword) {
        showFieldError('currentPasswordError', 'Current password is required.');
        valid = false;
    }

    if (!newPassword) {
        showFieldError('cpNewPasswordError', 'New password is required.');
        valid = false;
    } else if (!/^(?=.*[A-Z])(?=.*[a-z])(?=.*\d)(?=.*[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>/?]).{8,}$/.test(newPassword)) {
        showFieldError('cpNewPasswordError', 'Min 8 chars, 1 uppercase, 1 lowercase, 1 number, 1 special character.');
        valid = false;
    } else if (newPassword === currentPassword) {
        showFieldError('cpNewPasswordError', 'New password must be different from current password.');
        valid = false;
    }

    if (!confirmPassword) {
        showFieldError('cpConfirmPasswordError', 'Please confirm your new password.');
        valid = false;
    } else if (newPassword !== confirmPassword) {
        showFieldError('cpConfirmPasswordError', 'Passwords do not match.');
        valid = false;
    }

    if (!valid) shakeElement(form);
    return valid;
}

// ── Reset Password Form Validation ─────────
function validateResetPasswordForm(newPassword, confirmPassword) {
    document.getElementById('newPasswordError').textContent = '';
    document.getElementById('confirmNewPasswordError').textContent = '';
    let valid = true;

    if (!newPassword) {
        showFieldError('newPasswordError', 'New password is required.');
        valid = false;
    } else if (!/^(?=.*[A-Z])(?=.*[a-z])(?=.*\d)(?=.*[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>/?]).{8,}$/.test(newPassword)) {
        showFieldError('newPasswordError', 'Min 8 chars, 1 uppercase, 1 lowercase, 1 number, 1 special character.');
        valid = false;
    }

    if (!confirmPassword) {
        showFieldError('confirmNewPasswordError', 'Please confirm your password.');
        valid = false;
    } else if (newPassword !== confirmPassword) {
        showFieldError('confirmNewPasswordError', 'Passwords do not match.');
        valid = false;
    }

    return valid;
}

// ── Real-time validation on blur ───────────
document.addEventListener('DOMContentLoaded', function() {
    const fields = [
        { id: 'fullName',       errorId: 'fullNameError',        test: v => v.length >= 3 && v.length <= 100, msg: 'Name must be 3-100 characters.' },
        { id: 'regEmail',       errorId: 'regEmailError',        test: v => /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(v), msg: 'Invalid email format.' },
        { id: 'mobile',         errorId: 'mobileError',          test: v => /^\d{10}$/.test(v), msg: 'Must be exactly 10 digits.' },
        { id: 'regPassword',    errorId: 'regPasswordError',     test: v => /^(?=.*[A-Z])(?=.*[a-z])(?=.*\d)(?=.*[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>/?]).{8,}$/.test(v), msg: 'Needs uppercase, lowercase, number & special char.' },
        { id: 'confirmPassword',errorId: 'confirmPasswordError', test: v => v === document.getElementById('regPassword').value, msg: 'Passwords do not match.' },
    ];

    fields.forEach(f => {
        const el = document.getElementById(f.id);
        if (!el) return;
        el.addEventListener('blur', function() {
            const val = this.value.trim();
            if (val && !f.test(val)) {
                showFieldError(f.errorId, f.msg);
            } else {
                clearFieldError(f.errorId);
            }
        });
        el.addEventListener('input', function() {
            if (this.value.trim()) clearFieldError(f.errorId);
        });
    });
});
