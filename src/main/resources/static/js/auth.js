// // 登录页面逻辑
// document.addEventListener('DOMContentLoaded', function() {
//     const loginForm = document.getElementById('loginForm');
//
//     if (loginForm) {
//         loginForm.addEventListener('submit', function(e) {
//             e.preventDefault();
//
//             const username = document.getElementById('username').value;
//             const password = document.getElementById('password').value;
//
//             // 前后端分离版本
//             api.login({ username, password })
//                 .then(response => {
//                     if (response.ok) {
//                         return response.json();
//                     }
//                     throw new Error('登录失败');
//                 })
//                 .then(data => {
//                     localStorage.setItem('token', data.token);
//                     localStorage.setItem('currentUser', JSON.stringify(data.user));
//                     localStorage.setItem('isLoggedIn', 'true');
//                     window.location.href = 'index1.html';
//                 })
//                 .catch(error => {
//                     showAlert('登录失败：' + error.message, 'error');
//                 });
//         });
//     }
// });
//
// // 检查登录状态
// function checkAuth() {
//     const isLoggedIn = localStorage.getItem('isLoggedIn');
//     const currentPage = window.location.pathname;
//
//     // 如果在非登录页面且未登录，跳转到登录页
//     if (!isLoggedIn && !currentPage.includes('login.html')) {
//         window.location.href = 'login.html';
//         return false;
//     }
//
//     // 如果在登录页面且已登录，跳转到首页
//     if (isLoggedIn && currentPage.includes('login.html')) {
//         window.location.href = 'index1.html';
//         return false;
//     }
//
//     return true;
// }
//
// // 在需要认证的页面调用
// if (!window.location.pathname.includes('login.html')) {
//     document.addEventListener('DOMContentLoaded', checkAuth);
// }