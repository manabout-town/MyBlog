// myBlog 클라이언트 보조 스크립트
(function () {
  'use strict';

  // 1) data-confirm="질문" 이 붙은 form/링크의 제출/이동 시 confirm 처리
  document.addEventListener('submit', function (e) {
    var form = e.target;
    if (form && form.matches && form.matches('form[data-confirm]')) {
      var msg = form.getAttribute('data-confirm') || '진행하시겠습니까?';
      if (!window.confirm(msg)) {
        e.preventDefault();
      }
    }
  });

  document.addEventListener('click', function (e) {
    var a = e.target.closest && e.target.closest('a[data-confirm]');
    if (a) {
      var msg = a.getAttribute('data-confirm') || '진행하시겠습니까?';
      if (!window.confirm(msg)) {
        e.preventDefault();
      }
    }
  });

  // 2) 입력 폼의 브라우저 기본 유효성 메시지를 한국어로 통일
  document.addEventListener('invalid', function (e) {
    var el = e.target;
    if (!el.setCustomValidity) return;
    if (el.validity.valueMissing) {
      el.setCustomValidity('필수 입력 항목입니다');
    } else if (el.validity.typeMismatch && el.type === 'email') {
      el.setCustomValidity('올바른 이메일 형식이 아닙니다');
    } else if (el.validity.tooShort) {
      el.setCustomValidity('내용이 너무 짧습니다');
    } else {
      el.setCustomValidity('');
    }
  }, true);

  document.addEventListener('input', function (e) {
    if (e.target.setCustomValidity) e.target.setCustomValidity('');
  }, true);
})();
