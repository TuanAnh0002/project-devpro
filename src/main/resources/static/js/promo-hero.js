/*
  promo-hero.js — carousel banner khuyến mãi ở đầu trang chủ.
  Chỉ include ở templates/index.html.
*/

document.querySelectorAll('.search-tabs-dark button').forEach(function (btn) {
  btn.addEventListener('click', function () {
    document.querySelectorAll('.search-tabs-dark button').forEach(function (b) { b.classList.remove('active'); });
    btn.classList.add('active');
  });
});

// ---------- PROMO HERO CAROUSEL ----------
// TODO: dữ liệu này nên chuyển thành model attribute "promoSlides" từ Controller
// (ví dụ 1 bảng banner_promotion trong DB) thay vì hard-code ở đây, để môi giới
// có thể tự đổi chương trình khuyến mãi mà không cần sửa code.
var promoSlides = [
  {
    image: 'https://images.unsplash.com/photo-1600585154340-be6161a56a0c?auto=format&fit=crop&w=1800&q=75',
    badgeLeft: { eyebrow: 'Dự án đang ưu đãi', name: 'SPLENDORA' },
    badgeRight: { eyebrow: 'Đối tác chiến lược', name: 'VINHOMES<br>SMART CITY' },
    searchPlaceholder: 'Biệt thự Splendora dưới 15 tỷ',
    stats: [
      { label: 'Chiết khấu tới', num: '3', unit: '%', sub: 'GIÁ TRỊ HỢP ĐỒNG' },
      { label: 'Hỗ trợ vay', num: '70', unit: '%', sub: 'GIÁ TRỊ CĂN NHÀ' },
      { label: 'Tặng gói nội thất', num: '200', unit: '', sub: 'TRIỆU ĐỒNG' },
      { label: 'Ưu đãi', big: 'MỞ BÁN<br>ĐỢT 1', sub: 'THÁNG 7/2026' }
    ]
  },
  {
    image: 'https://images.unsplash.com/photo-1600047509807-ba8f99d2cdde?auto=format&fit=crop&w=1800&q=75',
    badgeLeft: { eyebrow: 'Dự án đang ưu đãi', name: 'VINHOMES<br>SMART CITY' },
    badgeRight: { eyebrow: 'Đơn vị phân phối', name: 'TÂY LAND' },
    searchPlaceholder: 'Biệt thự Vinhomes Smart City',
    stats: [
      { label: 'Chiết khấu tới', num: '2', unit: '%', sub: 'GIÁ TRỊ HỢP ĐỒNG' },
      { label: 'Hỗ trợ vay', num: '65', unit: '%', sub: 'GIÁ TRỊ CĂN NHÀ' },
      { label: 'Tặng gói nội thất', num: '150', unit: '', sub: 'TRIỆU ĐỒNG' },
      { label: 'Ưu đãi', big: 'QUÀ TẶNG<br>KHAI TRƯƠNG', sub: 'ÁP DỤNG THÁNG 7' }
    ]
  },
  {
    image: 'https://images.unsplash.com/photo-1600607687939-ce8a6c25118c?auto=format&fit=crop&w=1800&q=75',
    badgeLeft: { eyebrow: 'Dự án đang ưu đãi', name: 'GELEXIMCO' },
    badgeRight: { eyebrow: 'Loại hình nổi bật', name: 'SHOPHOUSE' },
    searchPlaceholder: 'Shophouse Geleximco mặt đường lớn',
    stats: [
      { label: 'Chiết khấu tới', num: '4', unit: '%', sub: 'GIÁ TRỊ HỢP ĐỒNG' },
      { label: 'Cam kết thuê', num: '1.2', unit: 'TỶ', sub: 'TRONG 2 NĂM' },
      { label: 'Tặng gói nội thất', num: '180', unit: '', sub: 'TRIỆU ĐỒNG' },
      { label: 'Ưu đãi', big: 'DÒNG TIỀN<br>ỔN ĐỊNH', sub: 'CAM KẾT VĂN BẢN' }
    ]
  },
  {
    image: 'https://images.unsplash.com/photo-1600566753086-00f18fb6b3ea?auto=format&fit=crop&w=1800&q=75',
    badgeLeft: { eyebrow: 'Dự án đang ưu đãi', name: 'HADO CHARM<br>VILLAS' },
    badgeRight: { eyebrow: 'Vị trí', name: 'HÀ ĐÔNG' },
    searchPlaceholder: 'Biệt thự đơn lập Hado Charm Villas',
    stats: [
      { label: 'Chiết khấu tới', num: '3.5', unit: '%', sub: 'GIÁ TRỊ HỢP ĐỒNG' },
      { label: 'Hỗ trợ vay', num: '70', unit: '%', sub: 'LÃI SUẤT 0% 12 THÁNG' },
      { label: 'Tặng gói nội thất', num: '250', unit: '', sub: 'TRIỆU ĐỒNG' },
      { label: 'Ưu đãi', big: 'VIEW HỒ<br>ĐIỀU HOÀ', sub: 'SỐ LƯỢNG CÓ HẠN' }
    ]
  }
];

var promoIndex = 0;
var promoUsingA = true;
var promoTimer = null;

var bgA = document.getElementById('bgLayerA');
var bgB = document.getElementById('bgLayerB');
var badgeLeft = document.getElementById('badgeLeft');
var badgeRight = document.getElementById('badgeRight');
var promoStatsEl = document.getElementById('promoStats');
var promoSearchInput = document.getElementById('promoSearchInput');
var promoDots = document.querySelectorAll('#promoDots .dot');
var promoHero = document.getElementById('promoHero');

function renderStats(stats) {
  promoStatsEl.innerHTML = stats.map(function (s) {
    return '<div class="promo-stat">' +
      '<div class="ps-label">' + s.label + '</div>' +
      (s.big
        ? '<div class="ps-big">' + s.big + '</div>'
        : '<div class="ps-num">' + s.num + '<span>' + s.unit + '</span></div>') +
      '<div class="ps-sub">' + s.sub + '</div>' +
      '</div>';
  }).join('');
}

function goToSlide(i) {
  var total = promoSlides.length;
  promoIndex = (i + total) % total;
  var slide = promoSlides[promoIndex];

  var nextLayer = promoUsingA ? bgB : bgA;
  var currentLayer = promoUsingA ? bgA : bgB;
  nextLayer.style.backgroundImage = "url('" + slide.image + "')";
  nextLayer.classList.add('active');
  currentLayer.classList.remove('active');
  promoUsingA = !promoUsingA;

  badgeLeft.style.opacity = 0;
  badgeRight.style.opacity = 0;
  promoStatsEl.style.opacity = 0;
  setTimeout(function () {
    badgeLeft.innerHTML = '<div class="badge-eyebrow">' + slide.badgeLeft.eyebrow + '</div><div class="badge-name">' + slide.badgeLeft.name + '</div>';
    badgeRight.innerHTML = '<div class="badge-eyebrow">' + slide.badgeRight.eyebrow + '</div><div class="badge-name">' + slide.badgeRight.name + '</div>';
    renderStats(slide.stats);
    if (promoSearchInput) promoSearchInput.placeholder = slide.searchPlaceholder;
    badgeLeft.style.opacity = 1;
    badgeRight.style.opacity = 1;
    promoStatsEl.style.opacity = 1;
  }, 250);

  promoDots.forEach(function (d) { d.classList.toggle('active', Number(d.dataset.i) === promoIndex); });
}

function nextSlide() { goToSlide(promoIndex + 1); }
function prevSlide() { goToSlide(promoIndex - 1); }

function startAutoplay() {
  stopAutoplay();
  promoTimer = setInterval(nextSlide, 5000);
}
function stopAutoplay() {
  if (promoTimer) clearInterval(promoTimer);
}

document.getElementById('promoNext').addEventListener('click', function () { nextSlide(); startAutoplay(); });
document.getElementById('promoPrev').addEventListener('click', function () { prevSlide(); startAutoplay(); });
promoDots.forEach(function (dot) {
  dot.addEventListener('click', function () { goToSlide(Number(dot.dataset.i)); startAutoplay(); });
});
promoHero.addEventListener('mouseenter', stopAutoplay);
promoHero.addEventListener('mouseleave', startAutoplay);

startAutoplay();
