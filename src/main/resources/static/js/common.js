/*
  common.js — dùng chung cho MỌI trang (index, list, detail).
  Dùng event delegation (gắn 1 listener trên document) thay vì gắn từng nút,
  để vẫn hoạt động đúng với các card được Thymeleaf render động qua th:each.
*/

document.addEventListener('click', function (e) {

  // ---------- LƯU TIN (nút trái tim) ----------
  var saveBtn = e.target.closest('[data-save-btn]');
  if (saveBtn) {
    e.preventDefault();
    var saved = saveBtn.classList.toggle('saved');
    if (saveBtn.classList.contains('prop-fav')) {
      saveBtn.textContent = saved ? '♥' : '♡';
    } else {
      var label = saved ? 'Đã lưu' : 'Lưu tin';
      var svg = saveBtn.querySelector('svg');
      saveBtn.textContent = '';
      if (svg) saveBtn.appendChild(svg);
      saveBtn.appendChild(document.createTextNode(label));
    }
    // TODO: gọi API lưu/bỏ lưu tin, ví dụ:
    // fetch('/api/tin-da-luu/' + saveBtn.dataset.propertyId, { method: saved ? 'POST' : 'DELETE' });
    return;
  }

  // ---------- HIỆN SỐ ĐIỆN THOẠI ----------
  var phoneBtn = e.target.closest('[data-phone-btn]');
  if (phoneBtn) {
    e.preventDefault();
    if (phoneBtn.classList.contains('revealed')) return;
    var phone = phoneBtn.dataset.phone || '0912 345 678';
    var svgEl = phoneBtn.querySelector('svg');
    phoneBtn.textContent = '';
    if (svgEl) phoneBtn.appendChild(svgEl);
    phoneBtn.appendChild(document.createTextNode(' ' + phone));
    phoneBtn.classList.add('revealed');
    // TODO: ghi nhận lượt "hiện số" cho báo cáo hiệu quả tin đăng, ví dụ:
    // fetch('/api/tin-dang/' + phoneBtn.dataset.propertyId + '/hien-so', { method: 'POST' });
  }
});
