// ===========================
// QuanLySP - Main JavaScript
// ===========================

/**
 * Hiện hộp thoại xác nhận xóa
 */
function confirmDelete(message) {
    return confirm(message || 'Bạn có chắc chắn muốn xóa không?');
}

/**
 * Tự động ẩn thông báo sau 5 giây
 */
document.addEventListener('DOMContentLoaded', function () {

    // Auto-dismiss alerts
    const alerts = document.querySelectorAll('.alert');
    alerts.forEach(function (alert) {
        setTimeout(function () {
            alert.style.transition = 'opacity 0.5s ease, transform 0.5s ease';
            alert.style.opacity = '0';
            alert.style.transform = 'translateY(-10px)';
            setTimeout(function () {
                alert.remove();
            }, 500);
        }, 4000);
    });

    // Add loading state to submit buttons
    const forms = document.querySelectorAll('form');
    forms.forEach(function (form) {
        form.addEventListener('submit', function () {
            const submitBtn = form.querySelector('button[type="submit"]');
            if (submitBtn) {
                submitBtn.textContent = '⏳ Đang lưu...';
                submitBtn.disabled = true;
                submitBtn.style.opacity = '0.7';
            }
        });
    });

    // Animate table rows on load
    const tableRows = document.querySelectorAll('.table-row');
    tableRows.forEach(function (row, index) {
        row.style.opacity = '0';
        row.style.transform = 'translateY(10px)';
        setTimeout(function () {
            row.style.transition = 'opacity 0.3s ease, transform 0.3s ease';
            row.style.opacity = '1';
            row.style.transform = 'translateY(0)';
        }, index * 50);
    });

    // Format price input
    const priceInput = document.getElementById('productPrice');
    if (priceInput) {
        priceInput.addEventListener('input', function () {
            if (this.value < 0) this.value = 0;
        });
    }

    // Format quantity input
    const qtyInput = document.getElementById('productQuantity');
    if (qtyInput) {
        qtyInput.addEventListener('input', function () {
            if (this.value < 0) this.value = 0;
        });
    }
});

/**
 * Hiển thị ảnh xem trước khi upload
 */
function previewImage(input) {
    const preview = document.getElementById('imagePreview');
    if (input.files && input.files[0]) {
        const reader = new FileReader();
        reader.onload = function (e) {
            preview.innerHTML = `<img src="${e.target.result}" alt="Preview">`;
        };
        reader.readAsDataURL(input.files[0]);
    }
}
