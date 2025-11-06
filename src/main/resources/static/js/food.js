//
//     // API 基础配置
//     const API_BASE_URL = 'http://localhost:8080';
//     const FOOD_API = `${API_BASE_URL}/user/food-library`;
//     const RECIPES_API = `${API_BASE_URL}/user/recipes`;
//
//     // 用户状态管理
//     let currentUser = null;
//     let isLoggedIn = false;
//
//     // 页面加载时执行
//     document.addEventListener('DOMContentLoaded', function() {
//         console.log('食物与食谱页面已加载');
//
//         // 检查用户登录状态
//         checkLoginStatus();
//
//         // 初始化用户下拉菜单
//         initUserDropdown();
//
//         // 绑定所有按钮的点击事件
//         bindButtons();
//
//         // 绑定导航链接点击事件
//         bindNavLinks();
//
//         // 绑定标签页切换
//         bindTabs();
//
//         // 根据登录状态初始化页面
//         initializePageBasedOnLoginStatus();
//     });
//
//     // 检查用户登录状态
//     function checkLoginStatus() {
//         const savedUser = localStorage.getItem('currentUser');
//         const loginStatus = localStorage.getItem('isLoggedIn');
//
//         if (loginStatus === 'true' && savedUser) {
//             currentUser = JSON.parse(savedUser);
//             isLoggedIn = true;
//             updateUIForLoggedInUser();
//         } else {
//             updateUIForGuest();
//         }
//     }
//
//     // 根据登录状态初始化页面
//     function initializePageBasedOnLoginStatus() {
//         // if (isLoggedIn) {
//             // 已登录用户可以看到所有内容
//             loadFoodData();
//             loadRecipeData();
//         // } else {
//         //     // 游客只能看到食物库，不能看到减脂菜单
//         //     loadFoodData();
//
//         //     // 禁用减脂菜单标签页
//         //     const dietMenuTab = document.querySelector('.tab[data-tab="diet-menu"]');
//         //     if (dietMenuTab) {
//         //         dietMenuTab.style.opacity = '0.5';
//         //         dietMenuTab.style.cursor = 'not-allowed';
//         //         dietMenuTab.title = '请登录后查看减脂菜单';
//         //     }
//         // }
//     }
//
//     // 更新界面为已登录用户
//     function updateUIForLoggedInUser() {
//         const username = localStorage.getItem('username') || (currentUser ? currentUser.username : '用户');
//
//         // 更新用户显示名称
//         const userDisplayName = document.getElementById('userDisplayName');
//         if (userDisplayName) {
//             userDisplayName.textContent = username;
//         }
//
//         // 更新下拉菜单
//         const loginBtn = document.getElementById('loginBtn');
//         if (loginBtn) {
//             loginBtn.textContent = '退出登录';
//             loginBtn.id = 'logoutBtn';
//         }
//
//         // 移除需要登录的标记
//         document.querySelectorAll('.require-login').forEach(element => {
//             element.classList.remove('require-login');
//         });
//
//         console.log('用户已登录:', username);
//     }
//
//     // 更新界面为访客
//     function updateUIForGuest() {
//         // 设置用户显示为访客
//         const userDisplayName = document.getElementById('userDisplayName');
//         if (userDisplayName) {
//             userDisplayName.textContent = '访客模式';
//         }
//
//         // 更新下拉菜单
//         const logoutBtn = document.getElementById('logoutBtn');
//         if (logoutBtn) {
//             logoutBtn.textContent = '登录/注册';
//             logoutBtn.id = 'loginBtn';
//         }
//
//         console.log('用户处于访客模式');
//     }
//
//     // 初始化用户下拉菜单
//     function initUserDropdown() {
//         const userDisplayName = document.getElementById('userDisplayName');
//         const dropdownMenu = document.getElementById('userDropdownMenu');
//
//         if (userDisplayName && dropdownMenu) {
//             userDisplayName.addEventListener('click', (e) => {
//                 e.stopPropagation();
//                 dropdownMenu.classList.toggle('show');
//             });
//
//             // 点击其他地方关闭菜单
//             document.addEventListener('click', () => {
//                 dropdownMenu.classList.remove('show');
//             });
//         }
//     }
//
//     // 绑定导航链接点击事件
//     function bindNavLinks() {
//         // 绑定所有导航链接的点击事件
//         document.querySelectorAll('.nav-link').forEach(link => {
//             link.addEventListener('click', function(e) {
//                 const href = this.getAttribute('href');
//
//                 // 检查是否需要登录
//                 if (this.classList.contains('require-login') && !isLoggedIn) {
//                     e.preventDefault();
//                     showAlert('请先登录以访问此页面！', 'error');
//                     return;
//                 }
//
//                 // 游客只能访问特定页面
//                 if (!isLoggedIn) {
//                     const allowedPages = [
//                         '../index1.html',
//                         'index1.html',
//                         'food.html',
//                         'community.html'
//                     ];
//
//                     const isAllowed = allowedPages.some(allowedPage =>
//                         href.includes(allowedPage)
//                     );
//
//                     if (!isAllowed) {
//                         e.preventDefault();
//                         showAlert('游客只能访问首页、食物库和社区！', 'error');
//                         return;
//                     }
//                 }
//             });
//         });
//     }
//
//     // 绑定所有按钮的点击事件
//     function bindButtons() {
//         // 绑定登录/退出按钮
//         const loginBtn = document.getElementById('loginBtn');
//         if (loginBtn) {
//             loginBtn.addEventListener('click', function(e) {
//                 e.preventDefault();
//                 if (isLoggedIn) {
//                     logout();
//                 } else {
//                     window.location.href = '../../../../../../../项目/食律随行/diet_exercise/src/main/resources/static/login.html';
//                 }
//             });
//         }
//
//         // 绑定退出按钮（如果存在）
//         const logoutBtn = document.getElementById('logoutBtn');
//         if (logoutBtn) {
//             logoutBtn.addEventListener('click', function(e) {
//                 e.preventDefault();
//                 logout();
//             });
//         }
//
//         // 绑定分页按钮
//         bindPaginationButtons();
//
//         // 绑定搜索功能
//         bindSearchFunctionality();
//     }
//
//     // 绑定分页按钮
//     // 绑定分页按钮
// function bindPaginationButtons() {
//     // 食物分页
//     const foodPrevBtn = document.getElementById('foodPrevBtn');
//     const foodNextBtn = document.getElementById('foodNextBtn');
//
//     if (foodPrevBtn) {
//         foodPrevBtn.addEventListener('click', () => {
//             if (foodPagination.currentPage > 1) {
//                 foodPagination.currentPage--;
//                 loadFoodData();
//             }
//         });
//     }
//
//     if (foodNextBtn) {
//         foodNextBtn.addEventListener('click', () => {
//             if (foodPagination.currentPage < foodPagination.totalPages) {
//                 foodPagination.currentPage++;
//                 loadFoodData();
//             }
//         });
//     }
//
//     // 食谱分页 - 移除登录检查，所有用户都可以使用
//     const recipePrevBtn = document.getElementById('recipePrevBtn');
//     const recipeNextBtn = document.getElementById('recipeNextBtn');
//
//     if (recipePrevBtn) {
//         recipePrevBtn.addEventListener('click', () => {
//             if (recipePagination.currentPage > 1) {
//                 recipePagination.currentPage--;
//                 loadRecipeData();
//             }
//         });
//     }
//
//     if (recipeNextBtn) {
//         recipeNextBtn.addEventListener('click', () => {
//             if (recipePagination.currentPage < recipePagination.totalPages) {
//                 recipePagination.currentPage++;
//                 loadRecipeData();
//             }
//         });
//     }
// }
//
//     // 绑定搜索功能
//    // 绑定搜索功能
// function bindSearchFunctionality() {
//     const searchInput = document.getElementById('searchInput');
//     if (searchInput) {
//         let searchTimeout;
//         searchInput.addEventListener('input', function(e) {
//             const keyword = e.target.value.trim();
//
//             clearTimeout(searchTimeout);
//             searchTimeout = setTimeout(() => {
//                 const activeTab = document.querySelector('.tab.active');
//                 if (activeTab) {
//                     const tabType = activeTab.getAttribute('data-tab');
//                     if (tabType === 'food-library') {
//                         searchState.food.keyword = keyword;
//                         foodPagination.currentPage = 1;
//                         loadFoodData();
//                     } else if (tabType === 'diet-menu') {
//                         // 移除登录检查 - 所有用户都可以搜索食谱
//                         searchState.recipe.keyword = keyword;
//                         recipePagination.currentPage = 1;
//                         loadRecipeData();
//                     }
//                 }
//             }, 500);
//         });
//
//         // 支持按回车键搜索
//         searchInput.addEventListener('keypress', function(e) {
//             if (e.key === 'Enter') {
//                 const keyword = e.target.value.trim();
//                 const activeTab = document.querySelector('.tab.active');
//                 if (activeTab) {
//                     const tabType = activeTab.getAttribute('data-tab');
//                     if (tabType === 'food-library') {
//                         searchState.food.keyword = keyword;
//                         foodPagination.currentPage = 1;
//                         loadFoodData();
//                     } else if (tabType === 'diet-menu') {
//                         // 移除登录检查
//                         searchState.recipe.keyword = keyword;
//                         recipePagination.currentPage = 1;
//                         loadRecipeData();
//                     }
//                 }
//             }
//         });
//     }
// }
//     // 绑定标签页切换
//     function bindTabs() {
//         const tabs = document.querySelectorAll('.tab');
//         const tabContents = document.querySelectorAll('.tab-content');
//
//         tabs.forEach(tab => {
//             tab.addEventListener('click', () => {
//                 const tabType = tab.getAttribute('data-tab');
//
//                 // // 检查权限：游客不能访问减脂菜单
//                 // if (tabType === 'diet-menu' && !isLoggedIn) {
//                 //     showAlert('请登录后查看减脂菜单', 'error');
//                 //     return;
//                 // }
//
//                 // 移除所有active类
//                 tabs.forEach(t => t.classList.remove('active'));
//                 tabContents.forEach(c => c.classList.remove('active'));
//
//                 // 添加active类到当前标签
//                 tab.classList.add('active');
//                 const tabId = tabType + '-content';
//                 document.getElementById(tabId).classList.add('active');
//
//                 // 切换标签时清空搜索框
//                 const searchInput = document.getElementById('searchInput');
//                 if (searchInput) {
//                     searchInput.value = '';
//
//                     // 根据当前标签重置搜索状态
//                     if (tabType === 'food-library') {
//                         searchState.food.keyword = '';
//                     } else if (tabType === 'diet-menu') {
//                         searchState.recipe.keyword = '';
//                     }
//                 }
//
//                 // 加载对应标签的数据
//                 if (tabType === 'food-library') {
//                     loadFoodData();
//                 } else if (tabType === 'diet-menu' && isLoggedIn) {
//                     loadRecipeData();
//                 }
//             });
//         });
//     }
//
//     // 分页状态
//     let foodPagination = {
//         currentPage: 1,
//         pageSize: 12,
//         totalPages: 1,
//         total: 0
//     };
//
//     let recipePagination = {
//         currentPage: 1,
//         pageSize: 12,
//         totalPages: 1,
//         total: 0
//     };
//
//     // 搜索和筛选状态
//     let searchState = {
//         food: {
//             keyword: '',
//             category: '',
//             minCalories: null,
//             maxCalories: null
//         },
//         recipe: {
//             keyword: '',
//             category: '',
//             difficulty: '',
//             minCalories: null,
//             maxCalories: null
//         }
//     };
//
//     // 加载食物数据
//     async function loadFoodData() {
//         const foodGrid = document.getElementById('foodLibraryGrid');
//         if (!foodGrid) return;
//
//         // 显示加载状态
//         foodGrid.innerHTML = `
//             <div class="loading">
//                 <div class="loading-spinner"></div>
//                 <p>正在加载食物数据...</p>
//             </div>
//         `;
//
//         try {
//             const url = buildFoodQueryURL();
//             const response = await fetch(url);
//
//             if (!response.ok) {
//                 throw new Error(`HTTP error! status: ${response.status}`);
//             }
//
//             const result = await response.json();
//
//             if (result.code === 200) {
//                 const pageData = result.data;
//                 foodPagination.total = pageData.total;
//                 foodPagination.totalPages = pageData.pages;
//
//                 renderFoodData(pageData.records);
//                 updateFoodPaginationUI();
//
//                 // 显示搜索结果信息
//                 if (searchState.food.keyword) {
//                     const searchInfo = document.createElement('div');
//                     searchInfo.style.cssText = 'margin-bottom: 1rem; color: #666; font-size: 0.9rem;';
//                     searchInfo.innerHTML = `搜索 "<strong>${searchState.food.keyword}</strong>" 找到 ${pageData.total} 条结果`;
//
//                     const foodContent = document.getElementById('food-library-content');
//                     const existingInfo = foodContent.querySelector('.search-info');
//                     if (existingInfo) {
//                         existingInfo.remove();
//                     }
//                     searchInfo.className = 'search-info';
//                     foodContent.insertBefore(searchInfo, foodGrid);
//                 } else {
//                     // 清除搜索结果信息
//                     const existingInfo = document.querySelector('.search-info');
//                     if (existingInfo) {
//                         existingInfo.remove();
//                     }
//                 }
//             } else {
//                 throw new Error(result.message || '获取食物数据失败');
//             }
//         } catch (error) {
//             console.error('加载食物数据失败:', error);
//             foodGrid.innerHTML = `
//                 <div class="no-data">
//                     <i class="fas fa-exclamation-triangle"></i>
//                     <p>加载失败: ${error.message}</p>
//                     <button onclick="loadFoodData()" style="margin-top: 1rem; padding: 0.5rem 1rem; background: var(--primary-color); color: white; border: none; border-radius: var(--border-radius); cursor: pointer;">重试</button>
//                 </div>
//             `;
//         }
//     }
//
//     // 加载食谱数据
//     async function loadRecipeData() {
//         // // 检查登录状态
//         // if (!isLoggedIn) {
//         //     const recipeGrid = document.getElementById('dietMenuGrid');
//         //     if (recipeGrid) {
//         //         recipeGrid.innerHTML = `
//         //             <div class="no-data">
//         //                 <i class="fas fa-lock"></i>
//         //                 <p>请登录后查看减脂菜单</p>
//         //                 <button onclick="window.location.href='../login.html'" style="margin-top: 1rem; padding: 0.5rem 1rem; background: var(--primary-color); color: white; border: none; border-radius: var(--border-radius); cursor: pointer;">立即登录</button>
//         //             </div>
//         //         `;
//         //     }
//         //     return;
//         // }
//
//         const recipeGrid = document.getElementById('dietMenuGrid');
//         if (!recipeGrid) return;
//
//         // 显示加载状态
//         recipeGrid.innerHTML = `
//             <div class="loading">
//                 <div class="loading-spinner"></div>
//                 <p>正在加载食谱数据...</p>
//             </div>
//         `;
//
//         try {
//             const url = buildRecipeQueryURL();
//             const response = await fetch(url);
//
//             if (!response.ok) {
//                 throw new Error(`HTTP error! status: ${response.status}`);
//             }
//
//             const result = await response.json();
//
//             if (result.code === 200) {
//                 const pageData = result.data;
//                 recipePagination.total = pageData.total;
//                 recipePagination.totalPages = pageData.pages;
//
//                 renderRecipeData(pageData.records);
//                 updateRecipePaginationUI();
//
//                 // 显示搜索结果信息
//                 if (searchState.recipe.keyword) {
//                     const searchInfo = document.createElement('div');
//                     searchInfo.style.cssText = 'margin-bottom: 1rem; color: #666; font-size: 0.9rem;';
//                     searchInfo.innerHTML = `搜索 "<strong>${searchState.recipe.keyword}</strong>" 找到 ${pageData.total} 条结果`;
//
//                     const recipeContent = document.getElementById('diet-menu-content');
//                     const existingInfo = recipeContent.querySelector('.search-info');
//                     if (existingInfo) {
//                         existingInfo.remove();
//                     }
//                     searchInfo.className = 'search-info';
//                     recipeContent.insertBefore(searchInfo, recipeGrid);
//                 } else {
//                     // 清除搜索结果信息
//                     const existingInfo = document.querySelector('.search-info');
//                     if (existingInfo) {
//                         existingInfo.remove();
//                     }
//                 }
//             } else {
//                 throw new Error(result.message || '获取食谱数据失败');
//             }
//         } catch (error) {
//             console.error('加载食谱数据失败:', error);
//             recipeGrid.innerHTML = `
//                 <div class="no-data">
//                     <i class="fas fa-exclamation-triangle"></i>
//                     <p>加载失败: ${error.message}</p>
//                     <button onclick="loadRecipeData()" style="margin-top: 1rem; padding: 0.5rem 1rem; background: var(--primary-color); color: white; border: none; border-radius: var(--border-radius); cursor: pointer;">重试</button>
//                 </div>
//             `;
//         }
//     }
//
//     // 构建食物查询URL
//     function buildFoodQueryURL() {
//         const params = new URLSearchParams();
//         params.append('pageNum', foodPagination.currentPage);
//         params.append('pageSize', foodPagination.pageSize);
//
//         if (searchState.food.keyword) {
//             return `${FOOD_API}/search?keyword=${encodeURIComponent(searchState.food.keyword)}&pageNum=${foodPagination.currentPage}&pageSize=${foodPagination.pageSize}`;
//         } else {
//             if (searchState.food.category) {
//                 params.append('category', searchState.food.category);
//             }
//             if (searchState.food.minCalories) {
//                 params.append('minCalories', searchState.food.minCalories);
//             }
//             if (searchState.food.maxCalories) {
//                 params.append('maxCalories', searchState.food.maxCalories);
//             }
//             return `${FOOD_API}/list?${params.toString()}`;
//         }
//     }
//
//     // 构建食谱查询URL
//     function buildRecipeQueryURL() {
//         const params = new URLSearchParams();
//         params.append('pageNum', recipePagination.currentPage);
//         params.append('pageSize', recipePagination.pageSize);
//
//         if (searchState.recipe.keyword) {
//             return `${RECIPES_API}/search?keyword=${encodeURIComponent(searchState.recipe.keyword)}&pageNum=${recipePagination.currentPage}&pageSize=${recipePagination.pageSize}`;
//         } else {
//             if (searchState.recipe.category) {
//                 params.append('category', searchState.recipe.category);
//             }
//             if (searchState.recipe.difficulty) {
//                 params.append('difficulty', searchState.recipe.difficulty);
//             }
//             if (searchState.recipe.minCalories) {
//                 params.append('minCalories', searchState.recipe.minCalories);
//             }
//             if (searchState.recipe.maxCalories) {
//                 params.append('maxCalories', searchState.recipe.maxCalories);
//             }
//             return `${RECIPES_API}/list?${params.toString()}`;
//         }
//     }
//
//     // 渲染食物数据
//     function renderFoodData(foodData) {
//         const foodGrid = document.getElementById('foodLibraryGrid');
//         if (!foodGrid) return;
//
//         if (!foodData || foodData.length === 0) {
//             const noDataMessage = searchState.food.keyword ?
//                 `没有找到包含 "${searchState.food.keyword}" 的食物` :
//                 '暂无食物数据';
//
//             foodGrid.innerHTML = `
//                 <div class="no-data">
//                     <i class="fas fa-utensils"></i>
//                     <p>${noDataMessage}</p>
//                 </div>
//             `;
//             return;
//         }
//
//         foodGrid.innerHTML = foodData.map(food => `
//             <div class="food-card" onclick="showFoodDetail(${food.id})">
//                 <div class="card-image">
//                     <i class="fas fa-utensils fa-2x"></i>
//                 </div>
//                 <div class="card-content">
//                     <h3 class="card-title">${food.name || '未知食物'}</h3>
//                     <span class="card-category">${food.category || '未分类'}</span>
//                     <div class="nutrition-info">
//                         <div class="nutrition-item">
//                             <div class="nutrition-value">${food.calories || 0}</div>
//                             <div class="nutrition-label">热量</div>
//                         </div>
//                         <div class="nutrition-item">
//                             <div class="nutrition-value">${food.protein || 0}g</div>
//                             <div class="nutrition-label">蛋白质</div>
//                         </div>
//                         <div class="nutrition-item">
//                             <div class="nutrition-value">${food.carbs || 0}g</div>
//                             <div class="nutrition-label">碳水</div>
//                         </div>
//                     </div>
//                     <p class="card-description">${food.description || '暂无描述'}</p>
//                     <div class="nutrition-info">
//                         <div class="nutrition-item">
//                             <div class="nutrition-value">${food.fat || 0}g</div>
//                             <div class="nutrition-label">脂肪</div>
//                         </div>
//                     </div>
//                 </div>
//             </div>
//         `).join('');
//     }
//
//     // 渲染食谱数据
//     function renderRecipeData(recipeData) {
//         const recipeGrid = document.getElementById('dietMenuGrid');
//         if (!recipeGrid) return;
//
//         if (!recipeData || recipeData.length === 0) {
//             const noDataMessage = searchState.recipe.keyword ?
//                 `没有找到包含 "${searchState.recipe.keyword}" 的食谱` :
//                 '暂无食谱数据';
//
//             recipeGrid.innerHTML = `
//                 <div class="no-data">
//                     <i class="fas fa-book-open"></i>
//                     <p>${noDataMessage}</p>
//                 </div>
//             `;
//             return;
//         }
//
//         recipeGrid.innerHTML = recipeData.map(recipe => `
//             <div class="recipe-card" onclick="showRecipeDetail(${recipe.id})">
//                 <div class="card-image">
//                     <i class="fas fa-utensil-spoon fa-2x"></i>
//                 </div>
//                 <div class="card-content">
//                     <h3 class="card-title">${recipe.name || '未知食谱'}</h3>
//                     <span class="card-category">${recipe.category || '未分类'}</span>
//                     <div class="nutrition-info">
//                         <div class="nutrition-item">
//                             <div class="nutrition-value">${recipe.calories || 0}</div>
//                             <div class="nutrition-label">热量</div>
//                         </div>
//                         <div class="nutrition-item">
//                             <div class="nutrition-value">${recipe.difficulty || '未知'}</div>
//                             <div class="nutrition-label">难度</div>
//                         </div>
//                     </div>
//                     <div class="additional-info">
//                         <span><i class="fas fa-clock"></i> ${recipe.cookingTime || 0}分钟</span>
//                     </div>
//                     <p class="card-description">${recipe.description || '暂无描述'}</p>
//                     <div class="tags-container">
//                         <span class="tag">${recipe.category || '通用'}</span>
//                         <span class="tag">${recipe.difficulty || '普通'}</span>
//                     </div>
//                 </div>
//             </div>
//         `).join('');
//     }
//
//     // 更新食物分页UI
//     function updateFoodPaginationUI() {
//         const pagination = document.getElementById('foodPagination');
//         const prevBtn = document.getElementById('foodPrevBtn');
//         const nextBtn = document.getElementById('foodNextBtn');
//         const pageInfo = document.getElementById('foodPageInfo');
//
//         if (pagination && foodPagination.totalPages > 1) {
//             pagination.style.display = 'flex';
//
//             if (prevBtn) {
//                 prevBtn.disabled = foodPagination.currentPage <= 1;
//             }
//
//             if (nextBtn) {
//                 nextBtn.disabled = foodPagination.currentPage >= foodPagination.totalPages;
//             }
//
//             if (pageInfo) {
//                 pageInfo.textContent = `第 ${foodPagination.currentPage} 页，共 ${foodPagination.totalPages} 页 (${foodPagination.total} 条记录)`;
//             }
//         } else {
//             if (pagination) {
//                 pagination.style.display = 'none';
//             }
//         }
//     }
//
//     // 更新食谱分页UI
//     function updateRecipePaginationUI() {
//         const pagination = document.getElementById('recipePagination');
//         const prevBtn = document.getElementById('recipePrevBtn');
//         const nextBtn = document.getElementById('recipeNextBtn');
//         const pageInfo = document.getElementById('recipePageInfo');
//
//         if (pagination && recipePagination.totalPages > 1) {
//             pagination.style.display = 'flex';
//
//             if (prevBtn) {
//                 prevBtn.disabled = recipePagination.currentPage <= 1;
//             }
//
//             if (nextBtn) {
//                 nextBtn.disabled = recipePagination.currentPage >= recipePagination.totalPages;
//             }
//
//             if (pageInfo) {
//                 pageInfo.textContent = `第 ${recipePagination.currentPage} 页，共 ${recipePagination.totalPages} 页 (${recipePagination.total} 条记录)`;
//             }
//         } else {
//             if (pagination) {
//                 pagination.style.display = 'none';
//             }
//         }
//     }
//
//     // 显示食物详情
//     async function showFoodDetail(foodId) {
//         // 食物详情对游客开放
//         try {
//             const response = await fetch(`${FOOD_API}/${foodId}`);
//             if (!response.ok) {
//                 throw new Error(`HTTP error! status: ${response.status}`);
//             }
//
//             const result = await response.json();
//             if (result.code === 200) {
//                 const food = result.data;
//                 showAlert(`查看食物详情: ${food.name}`, 'success');
//                 // 这里可以打开详情弹窗或跳转到详情页面
//                 // openFoodDetailModal(food);
//             } else {
//                 throw new Error(result.message || '获取食物详情失败');
//             }
//         } catch (error) {
//             console.error('获取食物详情失败:', error);
//             showAlert('获取食物详情失败: ' + error.message, 'error');
//         }
//     }
//
//     // 显示食谱详情
//     async function showRecipeDetail(recipeId) {
//         // 食谱详情需要登录
//         // if (!isLoggedIn) {
//         //     showAlert('请登录后查看食谱详情！', 'error');
//         //     return;
//         // }
//
//         try {
//             const response = await fetch(`${RECIPES_API}/${recipeId}`);
//             if (!response.ok) {
//                 throw new Error(`HTTP error! status: ${response.status}`);
//             }
//
//             const result = await response.json();
//             if (result.code === 200) {
//                 const recipe = result.data;
//                 showAlert(`查看食谱详情: ${recipe.name}`, 'success');
//                 // 这里可以打开详情弹窗或跳转到详情页面
//                 // openRecipeDetailModal(recipe);
//             } else {
//                 throw new Error(result.message || '获取食谱详情失败');
//             }
//         } catch (error) {
//             console.error('获取食谱详情失败:', error);
//             showAlert('获取食谱详情失败: ' + error.message, 'error');
//         }
//     }
//
//     // 退出登录
//     function logout() {
//         // 清除用户信息
//         localStorage.removeItem('currentUser');
//         localStorage.removeItem('isLoggedIn');
//         localStorage.removeItem('loginTime');
//         localStorage.removeItem('username');
//         localStorage.removeItem('token');
//
//         currentUser = null;
//         isLoggedIn = false;
//
//         // 更新界面
//         updateUIForGuest();
//
//         // 重新初始化页面
//         initializePageBasedOnLoginStatus();
//
//         showAlert('已成功退出登录！', 'success');
//     }
//
//     // 工具函数：显示提示消息
//     function showAlert(message, type = 'success') {
//         // 创建提示元素
//         const alertDiv = document.createElement('div');
//         alertDiv.className = `alert alert-${type}`;
//         alertDiv.textContent = message;
//
//         // 设置样式
//         const backgroundColor = type === 'success' ? '#d4edda' :
//                                type === 'error' ? '#f8d7da' :
//                                type === 'info' ? '#d1ecf1' : '#fff3cd';
//
//         const textColor = type === 'success' ? '#155724' :
//                          type === 'error' ? '#721c24' :
//                          type === 'info' ? '#0c5460' : '#856404';
//
//         const borderColor = type === 'success' ? '#c3e6cb' :
//                            type === 'error' ? '#f5c6cb' :
//                            type === 'info' ? '#bee5eb' : '#ffeaa7';
//
//         alertDiv.style.cssText = `
//             position: fixed;
//             top: 20px;
//             right: 20px;
//             padding: 1rem 1.5rem;
//             border-radius: 12px;
//             z-index: 9999;
//             animation: slideIn 0.3s ease;
//             max-width: 300px;
//             background: ${backgroundColor};
//             color: ${textColor};
//             border: 1px solid ${borderColor};
//         `;
//
//         // 添加到页面
//         document.body.appendChild(alertDiv);
//
//         // 3秒后自动移除
//         setTimeout(() => {
//             if (alertDiv.parentNode) {
//                 alertDiv.remove();
//             }
//         }, 3000);
//     }
//
//     // 添加动画样式
//     const style = document.createElement('style');
//     style.textContent = `
//         @keyframes slideIn {
//             from {
//                 transform: translateX(100%);
//                 opacity: 0;
//             }
//             to {
//                 transform: translateX(0);
//                 opacity: 1;
//             }
//         }
//
//         .search-info {
//             background: #e3f2fd;
//             padding: 1rem;
//             border-radius: 8px;
//             margin-bottom: 1rem;
//             border-left: 4px solid #2196F3;
//         }
//
//         .tab.disabled {
//             opacity: 0.5;
//             cursor: not-allowed;
//         }
//     `;
//     document.head.appendChild(style);
