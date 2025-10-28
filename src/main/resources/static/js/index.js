// 页面加载时执行
document.addEventListener('DOMContentLoaded', function() {
    console.log('页面加载完成');
    
    // 检查登录状态
    checkLoginStatus();
    
    // 初始化页面数据
    initializePage();
    
    // 绑定退出登录事件
    bindLogoutEvent();
});

// 检查登录状态
function checkLoginStatus() {
    const isLoggedIn = localStorage.getItem('isLoggedIn');
    const currentUser = localStorage.getItem('currentUser');
    
    console.log('检查登录状态:', { isLoggedIn, currentUser });
    
    if (isLoggedIn !== 'true' || !currentUser) {
        // 未登录，跳转到登录页
        console.log('未登录，跳转到登录页');
        window.location.href = 'login.html';
        return;
    }
    
    // 已登录，更新用户信息
    try {
        const userData = JSON.parse(currentUser);
        updateUserInfo(userData);
    } catch (e) {
        console.error('解析用户数据失败:', e);
        // 数据异常，清除并跳转登录页
        localStorage.removeItem('isLoggedIn');
        localStorage.removeItem('currentUser');
        window.location.href = 'login.html';
    }
}

// 更新用户信息显示
function updateUserInfo(userData) {
    const userNameElement = document.getElementById('userName');
    const userDisplayNameElement = document.getElementById('userDisplayName');
    
    // 显示用户名，如果没有username字段则显示手机号
    const displayName = userData.username || userData.phone || '用户';
    
    if (userNameElement) {
        userNameElement.textContent = displayName;
        console.log('用户名已更新:', displayName);
    }
    
    if (userDisplayNameElement) {
        userDisplayNameElement.textContent = displayName;
    }
}

// 绑定退出登录事件
function bindLogoutEvent() {
    const logoutBtn = document.getElementById('logoutBtn');
    
    if (logoutBtn) {
        logoutBtn.addEventListener('click', function(e) {
            e.preventDefault();
            
            // 确认退出
            if (confirm('确定要退出登录吗？')) {
                handleLogout();
            }
        });
        console.log('退出登录事件已绑定');
    }
}

// 处理退出登录
function handleLogout() {
    console.log('开始退出登录...');
    
    // 清除所有本地存储的用户数据
    localStorage.removeItem('isLoggedIn');
    localStorage.removeItem('currentUser');
    localStorage.removeItem('userExtend');
    
    console.log('用户数据已清除');
    
    // 显示提示信息（可选）
    showAlert('已成功退出登录', 'success');
    
    // 跳转到登录页
    setTimeout(() => {
        window.location.href = 'login.html';
    }, 1000);
}

// 初始化页面数据
function initializePage() {
    // 加载统计数据
    loadStatistics();
    
    // 加载最近记录
    loadRecentRecords();
}

// 加载统计数据
function loadStatistics() {
    // 这里可以从后端API获取数据
    // 暂时使用模拟数据
    const stats = {
        todayCalories: 1850,
        todayBurned: 420,
        currentWeight: 70.2,
        goalProgress: 65
    };
    
    // 更新页面显示
    const todayCaloriesEl = document.getElementById('todayCalories');
    const todayBurnedEl = document.getElementById('todayBurned');
    const currentWeightEl = document.getElementById('currentWeight');
    const goalProgressEl = document.getElementById('goalProgress');
    
    if (todayCaloriesEl) todayCaloriesEl.textContent = stats.todayCalories;
    if (todayBurnedEl) todayBurnedEl.textContent = stats.todayBurned;
    if (currentWeightEl) currentWeightEl.textContent = stats.currentWeight;
    if (goalProgressEl) goalProgressEl.textContent = `${stats.goalProgress}%`;
    
    console.log('统计数据已加载');
}

// 加载最近记录
function loadRecentRecords() {
    // 加载最近饮食记录
    loadRecentDiet();
    
    // 加载最近运动记录
    loadRecentExercise();
}

// 加载最近饮食记录
function loadRecentDiet() {
    const recentDietList = document.getElementById('recentDietList');
    if (!recentDietList) return;
    
    // 模拟数据
    const dietRecords = [
        { id: 1, foodName: '鸡胸肉', mealType: '午餐', calorie: 320, time: '12:30' },
        { id: 2, foodName: '苹果', mealType: '加餐', calorie: 95, time: '15:20' },
        { id: 3, foodName: '米饭', mealType: '晚餐', calorie: 280, time: '18:45' }
    ];
    
    recentDietList.innerHTML = dietRecords.map(item => `
        <div class="record-item">
            <div class="record-header">
                <strong>${item.foodName}</strong>
                <span class="calorie-badge">${item.calorie} kcal</span>
            </div>
            <div class="record-details">
                <span>${item.mealType}</span>
                <span>${item.time}</span>
            </div>
        </div>
    `).join('');
    
    console.log('饮食记录已加载');
}

// 加载最近运动记录
function loadRecentExercise() {
    const recentExerciseList = document.getElementById('recentExerciseList');
    if (!recentExerciseList) return;
    
    // 模拟数据
    const exerciseRecords = [
        { id: 1, exerciseName: '慢跑', duration: 30, calorie: 180, time: '07:30' },
        { id: 2, exerciseName: '瑜伽', duration: 45, calorie: 135, time: '19:00' }
    ];
    
    recentExerciseList.innerHTML = exerciseRecords.map(item => `
        <div class="record-item">
            <div class="record-header">
                <strong>${item.exerciseName}</strong>
                <span class="calorie-badge">${item.calorie} kcal</span>
            </div>
            <div class="record-details">
                <span>${item.duration} 分钟</span>
                <span>${item.time}</span>
            </div>
        </div>
    `).join('');
    
    console.log('运动记录已加载');
}

// 工具函数：显示提示消息
function showAlert(message, type = 'success') {
    // 创建提示元素
    const alertDiv = document.createElement('div');
    alertDiv.className = `alert alert-${type}`;
    alertDiv.textContent = message;
    
    // 设置样式
    alertDiv.style.cssText = `
        position: fixed;
        top: 20px;
        right: 20px;
        padding: 1rem;
        border-radius: 12px;
        z-index: 9999;
        animation: slideIn 0.3s ease;
        max-width: 300px;
    `;
    
    // 添加到页面
    document.body.appendChild(alertDiv);
    
    // 3秒后自动移除
    setTimeout(() => {
        alertDiv.remove();
    }, 3000);
}

// 添加动画样式
const style = document.createElement('style');
style.textContent = `
    @keyframes slideIn {
        from {
            transform: translateX(100%);
            opacity: 0;
        }
        to {
            transform: translateX(0);
            opacity: 1;
        }
    }
`;
document.head.appendChild(style);