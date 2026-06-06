document.addEventListener('DOMContentLoaded', function () {

    var alerts = document.querySelectorAll('.alert');
    alerts.forEach(function (alert) {
        setTimeout(function () {
            var bsAlert = new bootstrap.Alert(alert);
            bsAlert.close();
        }, 5000);
    });

    var today = new Date().toISOString().split('T')[0];
    var checkInInput = document.getElementById('checkInDate');
    var checkOutInput = document.getElementById('checkOutDate');

    if (checkInInput) {
        checkInInput.setAttribute('min', today);
        checkInInput.addEventListener('change', function() {
            if (checkOutInput) {
                checkOutInput.setAttribute('min', this.value);
                if (checkOutInput.value && checkOutInput.value < this.value) {
                    checkOutInput.value = '';
                }
            }
        });
    }

    if (checkOutInput) {
        var tomorrow = new Date();
        tomorrow.setDate(tomorrow.getDate() + 1);
        checkOutInput.setAttribute('min', tomorrow.toISOString().split('T')[0]);
    }
});