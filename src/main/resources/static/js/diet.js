// 饮食记录页面专用逻辑
let currentDietRecords = [];

document.addEventListener('DOMContentLoaded', function() {
    // 设置默认日期为今天
    document.getElementById('dietDate').value = new Date().toISOString().split('T')[0];
    
    // 加载食物库
    loadFoodLibrary();
    
    // 加载饮食记录
    loadDietRecords();
});

function loadFoodLibrary() {
    const foodSelect = document.getElementById('foodSelect');
    
    // 从API加载食物库
    api.getFoodLibrary()
        .then(response => response.json())
        .then(foods => {
            foodSelect.innerHTML = '<option value="">请选择食物</option>' +
                foods.map(food => 
                    `<option value="${food.foodId}" data-calorie="${food.calorie}">
                        ${food.foodName} (${food.calorie} kcal/100g)
                    </option>`
                ).join('');
        })
        .catch(error => {
            console.error('加载食物库失败:', error);
        });
}

function loadDietRecords() {
    const date = document.getElementById('dietDate').value;
    
    // 从API加载饮食记录
    api.getDietRecords(date)
        .then(response => response.json())
        .then(data => {
            currentDietRecords = data;
            renderDietRecords();
        })
        .catch(error => {
            console.error('加载饮食记录失败:', error);
            showAlert('加载记录失败', 'error');
        });
}

function renderDietRecords() {
    // 清空所有餐次列表
    ['breakfast', 'lunch', 'dinner', 'snack'].forEach(meal => {
        document.getElementById(`${meal}List`).innerHTML = '';
    });

    let totalCalories = 0;
    let totalProtein = 0;
    let totalCarbs = 0;
    let totalFat = 0;

    currentDietRecords.forEach(record => {
        // 计算营养总和
        const weightRatio = record.foodWeight / 100;
        totalCalories += record.actualCalorie;
        
        // 根据餐次类型添加到对应列表
        const mealTypes = {1: 'breakfast', 2: 'lunch', 3: 'dinner', 4: 'snack'};
        const mealList = document.getElementById(`${mealTypes[record.mealType]}List`);
        
        mealList.innerHTML += `
            <div class="diet-item" data-id="${record.dietId}">
                <div class="diet-item-header">
                    <span class="food-name">${record.foodName}</span>
                    <span class="food-calorie">${record.actualCalorie} kcal</span>
                </div>
                <div class="diet-item-details">
                    <span>${record.foodWeight}g</span>
                    ${record.notes ? `<span class="notes">${record.notes}</span>` : ''}
                    <button class="btn-delete" onclick="deleteDietRecord(${record.dietId})">
                        删除
                    </button>
                </div>
            </div>
        `;
    });

    // 更新统计
    document.getElementById('totalCalories').textContent = totalCalories.toFixed(0);
}

function addDietRecord(event) {
    event.preventDefault();
    
    const foodId = parseInt(document.getElementById('foodSelect').value);
    const mealType = parseInt(document.getElementById('mealType').value);
    const foodWeight = parseInt(document.getElementById('foodWeight').value);
    const notes = document.getElementById('dietNotes').value;
    
    // 调用API添加记录
    api.addDietRecord({
        foodId,
        mealType,
        foodWeight,
        dietDate: document.getElementById('dietDate').value,
        notes
    }).then(response => {
        if (response.ok) {
            closeAddDietModal();
            loadDietRecords();
            showAlert('记录添加成功！', 'success');
        }
    });
}

function deleteDietRecord(dietId) {
    if (confirm('确定要删除这条记录吗？')) {
        // 调用API删除记录
        api.deleteDietRecord(dietId)
            .then(() => {
                loadDietRecords();
                showAlert('记录删除成功！', 'success');
            });
    }
}