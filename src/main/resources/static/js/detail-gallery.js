/*
  detail-gallery.js — điều khiển gallery ảnh lớn ở trang chi tiết BĐS.
  Lưu tin + hiện số điện thoại đã xử lý chung ở common.js.
*/

var heroImage = document.getElementById('heroImage');
var galleryCounter = document.getElementById('galleryCounter');
var galleryTotal = document.getElementById('galleryTotal');
var thumbs = Array.prototype.slice.call(document.querySelectorAll('#galleryThumbs .gallery-thumb'));
var galleryIndex = 0;

if (galleryTotal) galleryTotal.textContent = thumbs.length;

function goToImage(i) {
  galleryIndex = (i + thumbs.length) % thumbs.length;
  var thumb = thumbs[galleryIndex];
  heroImage.src = thumb.dataset.full;
  galleryCounter.textContent = galleryIndex + 1;
  thumbs.forEach(function (t) { t.classList.remove('active'); });
  thumb.classList.add('active');
  thumb.scrollIntoView({ behavior: 'smooth', inline: 'center', block: 'nearest' });
}

thumbs.forEach(function (thumb, i) {
  thumb.addEventListener('click', function () { goToImage(i); });
});

var galleryPrev = document.getElementById('galleryPrev');
var galleryNext = document.getElementById('galleryNext');
if (galleryPrev) galleryPrev.addEventListener('click', function () { goToImage(galleryIndex - 1); });
if (galleryNext) galleryNext.addEventListener('click', function () { goToImage(galleryIndex + 1); });
