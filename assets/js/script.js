'use strict';



// element toggle function
const elementToggleFunc = function (elem) { elem.classList.toggle("active"); }



// sidebar variables
const sidebar = document.querySelector("[data-sidebar]");
const sidebarBtn = document.querySelector("[data-sidebar-btn]");

// sidebar toggle functionality for mobile
sidebarBtn.addEventListener("click", function () { elementToggleFunc(sidebar); });



// testimonials variables
const testimonialsItem = document.querySelectorAll("[data-testimonials-item]");
const modalContainer = document.querySelector("[data-modal-container]");
const modalCloseBtn = document.querySelector("[data-modal-close-btn]");
const overlay = document.querySelector("[data-overlay]");

// modal variable
const modalImg = document.querySelector("[data-modal-img]");
const modalTitle = document.querySelector("[data-modal-title]");
const modalText = document.querySelector("[data-modal-text]");

// modal toggle function
const testimonialsModalFunc = function () {
  modalContainer.classList.toggle("active");
  overlay.classList.toggle("active");
}

// add click event to all modal items
for (let i = 0; i < testimonialsItem.length; i++) {

  testimonialsItem[i].addEventListener("click", function () {

    modalImg.src = this.querySelector("[data-testimonials-avatar]").src;
    modalImg.alt = this.querySelector("[data-testimonials-avatar]").alt;
    modalTitle.innerHTML = this.querySelector("[data-testimonials-title]").innerHTML;
    modalText.innerHTML = this.querySelector("[data-testimonials-text]").innerHTML;

    testimonialsModalFunc();

  });

}

// add click event to modal close button
modalCloseBtn.addEventListener("click", testimonialsModalFunc);
overlay.addEventListener("click", testimonialsModalFunc);



// custom select variables
const select = document.querySelector("[data-select]");
const selectItems = document.querySelectorAll("[data-select-item]");
const selectValue = document.querySelector("[data-selecct-value]");
const filterBtn = document.querySelectorAll("[data-filter-btn]");

select.addEventListener("click", function (event) { 
  // 阻止事件冒泡，避免与其他事件处理程序冲突
  event.stopPropagation();
  console.log('点击下拉选择器');
  elementToggleFunc(this); 
});

// add event in all select items
for (let i = 0; i < selectItems.length; i++) {
  selectItems[i].addEventListener("click", function (event) {
    
    // 阻止事件冒泡，避免与其他事件处理程序冲突
    event.stopPropagation();
    
    console.log('点击下拉菜单项:', this.innerText);

    let selectedValue = this.innerText.toLowerCase();
    selectValue.innerText = this.innerText;
    elementToggleFunc(select);
    filterFunc(selectedValue);

  });
}

// filter variables
const filterItems = document.querySelectorAll("[data-filter-item]");

const filterFunc = function (selectedValue) {

  for (let i = 0; i < filterItems.length; i++) {

    if (selectedValue === "all") {
      filterItems[i].classList.add("active");
    } else if (selectedValue === filterItems[i].dataset.category) {
      filterItems[i].classList.add("active");
    } else {
      filterItems[i].classList.remove("active");
    }

  }

}

// add event in all filter button items for large screen
let lastClickedBtn = filterBtn[0];

// 中文按钮文本到英文分类的映射
const categoryMap = {
  "全部": "all",
  "网页设计": "web design", 
  "应用程序": "applications",
  "网页开发": "web development"
};

for (let i = 0; i < filterBtn.length; i++) {

  filterBtn[i].addEventListener("click", function (event) {
    
    // 阻止事件冒泡，避免与其他事件处理程序冲突
    event.stopPropagation();
    
    console.log('点击筛选按钮:', this.innerText);

    // 使用映射关系将中文按钮文本转换为对应的英文分类
    let selectedValue = categoryMap[this.innerText] || "all";
    selectValue.innerText = this.innerText;
    filterFunc(selectedValue);

    lastClickedBtn.classList.remove("active");
    this.classList.add("active");
    lastClickedBtn = this;

  });

}



// contact form variables
const form = document.querySelector("[data-form]");
const formInputs = document.querySelectorAll("[data-form-input]");
const formBtn = document.querySelector("[data-form-btn]");

// add event to all form input field
for (let i = 0; i < formInputs.length; i++) {
  formInputs[i].addEventListener("input", function () {

    // check form validation
    if (form.checkValidity()) {
      formBtn.removeAttribute("disabled");
    } else {
      formBtn.setAttribute("disabled", "");
    }

  });
}



// page navigation variables
const navigationLinks = document.querySelectorAll("[data-nav-link]");
const pages = document.querySelectorAll("[data-page]");

// add event to all nav link
for (let i = 0; i < navigationLinks.length; i++) {
  navigationLinks[i].addEventListener("click", function (event) {
    
    // 阻止事件冒泡，避免与其他事件处理程序冲突
    event.stopPropagation();
    
    console.log('点击导航链接:', this.dataset.navLink);
    
    // 首先移除所有页面的active类
    for (let j = 0; j < pages.length; j++) {
      pages[j].classList.remove("active");
    }
    
    // 移除所有导航链接的active类
    for (let k = 0; k < navigationLinks.length; k++) {
      navigationLinks[k].classList.remove("active");
    }
    
    // 为当前点击的导航链接添加active类
    this.classList.add("active");
    
    // 显示对应的页面
    let pageFound = false;
    for (let m = 0; m < pages.length; m++) {
      console.log('检查页面:', pages[m].dataset.page);
      if (this.dataset.navLink === pages[m].dataset.page) {
        pages[m].classList.add("active");
        console.log('找到匹配页面，添加active类');
        window.scrollTo(0, 0);
        pageFound = true;
        break;
      }
    }
    
    if (!pageFound) {
      console.log('未找到匹配的页面');
    }

  });
}