/*
  listing-page.js — tương tác riêng của trang danh sách (property/list.html).
  Lưu tin + hiện số điện thoại đã xử lý chung ở common.js (đừng gắn lại ở đây).
*/

// ---------- FILTER SIDEBAR TOGGLE (with scrim) ----------
var filterSidebar = document.getElementById('filterSidebar');
var filterToggleBtn = document.getElementById('filterToggleBtn');
var filterApplyBtn = document.getElementById('filterApplyBtn');
var filterScrim = document.getElementById('filterScrim');

function openFilterSidebar() {
  filterSidebar.classList.add('open');
  filterScrim.classList.add('open');
}
function closeFilterSidebar() {
  filterSidebar.classList.remove('open');
  filterScrim.classList.remove('open');
}
if (filterToggleBtn) filterToggleBtn.addEventListener('click', openFilterSidebar);
if (filterApplyBtn) filterApplyBtn.addEventListener('click', closeFilterSidebar);
if (filterScrim) filterScrim.addEventListener('click', closeFilterSidebar);

// ---------- CHIP SELECT (single-select per group, trong sidebar) ----------
document.querySelectorAll('.chip-row').forEach(function (row) {
  row.querySelectorAll('.chip').forEach(function (chip) {
    chip.addEventListener('click', function () {
      row.querySelectorAll('.chip').forEach(function (c) { c.classList.remove('active'); });
      chip.classList.add('active');
    });
  });
});

// ---------- VIEW TOGGLE (grid / list) ----------
document.querySelectorAll('.view-toggle button').forEach(function (btn) {
  btn.addEventListener('click', function () {
    document.querySelectorAll('.view-toggle button').forEach(function (b) { b.classList.remove('active'); });
    btn.classList.add('active');
  });
});

// ---------- FILTER RESET ----------
var filterReset = document.querySelector('.filter-reset');
if (filterReset) {
  filterReset.addEventListener('click', function () {
    document.querySelectorAll('.filter-sidebar input[type=checkbox]').forEach(function (cb) { cb.checked = false; });
    document.querySelectorAll('.chip').forEach(function (c) { c.classList.remove('active'); });
  });
}

// ---------- TOOLBAR DROPDOWNS (Loại hình / Khoảng giá / Diện tích / Sắp xếp) ----------
function closeAllDropdowns(except) {
  document.querySelectorAll('.toolbar-dropdown-panel.open').forEach(function (p) {
    if (p !== except) p.classList.remove('open');
  });
}
document.querySelectorAll('[data-dropdown]').forEach(function (btn) {
  btn.addEventListener('click', function (e) {
    e.stopPropagation();
    var panel = document.getElementById(btn.dataset.dropdown);
    var willOpen = !panel.classList.contains('open');
    closeAllDropdowns(willOpen ? panel : null);
    panel.classList.toggle('open', willOpen);
  });
});
document.addEventListener('click', function (e) {
  if (!e.target.closest('.toolbar-item')) closeAllDropdowns();
});

// Single-select option lists (Khoảng giá / Diện tích / Sắp xếp)
// TODO: khi chọn xong nên submit lại form tìm kiếm với query param tương ứng
// (ví dụ minPrice/maxPrice) thay vì chỉ đổi UI, để lọc dữ liệu thật.
document.querySelectorAll('[data-select-group]').forEach(function (group) {
  var targetBtn = document.getElementById(group.dataset.targetBtn);
  var labelEl = targetBtn.querySelector('span') || targetBtn;
  var defaultLabel = group.dataset.defaultLabel;
  group.querySelectorAll('.dropdown-option').forEach(function (opt) {
    opt.addEventListener('click', function () {
      group.querySelectorAll('.dropdown-option').forEach(function (o) { o.classList.remove('active'); });
      opt.classList.add('active');
      var text = opt.childNodes[0].textContent.trim();
      if (labelEl.tagName === 'SPAN') {
        labelEl.textContent = text;
      } else {
        targetBtn.childNodes[0].textContent = text + ' ';
      }
      targetBtn.classList.toggle('has-value', text !== defaultLabel);
      closeAllDropdowns();
    });
  });
});

// Property type checkbox dropdown (Áp dụng / Bỏ chọn)
var typeBtn = document.getElementById('typeDropdownBtn');
var typeDropdown = document.getElementById('typeDropdown');
if (typeDropdown) {
  function updateTypeLabel() {
    var checked = Array.from(typeDropdown.querySelectorAll('input[type=checkbox]:checked')).map(function (cb) { return cb.dataset.label; });
    if (checked.length === 0) { typeBtn.childNodes[0].textContent = 'Loại hình '; typeBtn.classList.remove('has-value'); }
    else if (checked.length <= 2) { typeBtn.childNodes[0].textContent = checked.join(', ') + ' '; typeBtn.classList.add('has-value'); }
    else { typeBtn.childNodes[0].textContent = checked[0] + ' +' + (checked.length - 1) + ' '; typeBtn.classList.add('has-value'); }
  }
  typeDropdown.querySelector('[data-apply="typeDropdown"]').addEventListener('click', function () {
    updateTypeLabel();
    closeAllDropdowns();
  });
  typeDropdown.querySelector('[data-clear="typeDropdown"]').addEventListener('click', function () {
    typeDropdown.querySelectorAll('input[type=checkbox]').forEach(function (cb) { cb.checked = false; });
    updateTypeLabel();
  });
}

// ---------- LOCATION CHIPS SCROLL ----------
var locationChips = document.getElementById('locationChips');
var chipScrollBtn = document.getElementById('chipScrollBtn');
if (chipScrollBtn && locationChips) {
  chipScrollBtn.addEventListener('click', function () {
    var atEnd = locationChips.scrollLeft + locationChips.clientWidth >= locationChips.scrollWidth - 8;
    locationChips.scrollBy({ left: atEnd ? -locationChips.clientWidth : 260, behavior: 'smooth' });
  });
}
