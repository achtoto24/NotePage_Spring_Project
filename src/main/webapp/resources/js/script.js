const container = document.getElementById("container");
const menuAdmin = document.getElementById("menuAdmin");
const menuList = document.getElementById("menuList");

const csrfToken = document.querySelector("meta[name='_csrf']").getAttribute('content');
const csrfHeader = document.querySelector("meta[name='_csrf_header']").getAttribute('content');

function fetchMenus() {
    fetch("/menu/view").then(response => response.json())
    .then(menus => {
        menuList.innerHTML = '';
        menus.forEach(menu=>{
            const menuItem = document.createElement('div');
            menuItem.className = 'menu-item';
            menuItem.innerHTML=`
            <a href="#" class="menu-link" style="text-decoration:none;color:black;">
                <h3>${menu.keyword}</h3>
                <p>정의 : ${menu.def}</p>
                <p>내용 : ${menu.content}</p>
                <small>작성일:${menu.indate}</small>
            </a>
            <br/>
            <br/>
            `

                menuItem.querySelector(".menu-link").addEventListener('click',(event)=>{
                    event.preventDefault();
                    console.log(`event:${event}`);

                    window.location.href=`/noteCheckPage?idx=${menu.idx}`
                });
                menuList.appendChild(menuItem);
        })
    })
}


window.addEventListener('load', fetchMenus);