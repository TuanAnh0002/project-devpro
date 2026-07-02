/*
  property-interactions.js — tương tác riêng của trang chủ:
  - Hover đổi ảnh/tiêu đề khối "Tin nổi bật"
  - Tab lọc "Tin nhà đất bán mới nhất" / "Tin nhà đất cho thuê mới nhất"
  Chỉ include ở templates/index.html.
*/

// ---------- NEWS FEATURE HOVER SWAP ----------
var newsFeature = document.getElementById('newsFeature');
var newsFeatureImg = document.getElementById('newsFeatureImg');
var newsFeatureTitle = document.getElementById('newsFeatureTitle');
var newsFeatureTime = document.getElementById('newsFeatureTime');
var newsRows = document.querySelectorAll('#newsList .news-row');

newsRows.forEach(function (row) {
  row.addEventListener('mouseenter', function () {
    var img = row.dataset.img;
    var time = row.dataset.time;
    var title = row.querySelector('h4').textContent;

    newsRows.forEach(function (r) { r.classList.remove('active'); });
    row.classList.add('active');

    newsFeature.classList.add('fading');
    setTimeout(function () {
      newsFeatureImg.src = img;
      newsFeatureTitle.textContent = title;
      newsFeatureTime.textContent = time;
      newsFeature.href = row.href;
      newsFeature.classList.remove('fading');
    }, 150);
  });
});

// ---------- PROPERTY FILTER TABS (Bán / Cho thuê) ----------
// TODO: khi bấm tab "Cho thuê", nên gọi lại API/redirect sang
// /nha-dat-ban?transactionType=CHO_THUE để load đúng dữ liệu thay vì chỉ đổi UI.
document.querySelectorAll('#propFilterTabs .prop-filter-btn').forEach(function (btn) {
  btn.addEventListener('click', function () {
    document.querySelectorAll('#propFilterTabs .prop-filter-btn').forEach(function (b) { b.classList.remove('active'); });
    btn.classList.add('active');
  });
});
