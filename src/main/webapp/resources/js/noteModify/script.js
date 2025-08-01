document.getElementById('buttonUpdate').addEventListener('click',function(){
    const idx = document.getElementById("idx").value;

    const formData = {
        keyword:document.getElementById("keyword").value,
        def:document.getElementById("definition").value,
        content:document.getElementById("content").value
    };

    const csrfToken = document.querySelector("meta[name='_csrf']").getAttribute("content");
    const csrfHeader = document.querySelector("meta[name='_csrf_header']").getAttribute("content");

    fetch(`/menu/update/${idx}`,{
        method:'PUT',
        headers:{
            'Content-Type':'application/json',
            [csrfHeader]:csrfToken
        },
        body:JSON.stringify(formData)
    }).then(response=>{
        if(!response.ok){
            throw new Error("응답이 진행되지 않았습니다.");
        }
        return response.text();
    }).then(_=>{
        alert("수정이 성공적으로 진행됐습니다.");
        window.location.href='/';
    }).catch(error=>{
        console.log(`Error 발생:${error}`);
    })
})