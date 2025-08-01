document.getElementById("buttonSubmit").addEventListener("click", function() {
    const formData = {
        memID: document.getElementById("memID").value,
        keyword: document.getElementById("keyword").value,
        def: document.getElementById("definition").value,
        content: document.getElementById("content").value
    };

    const csrfToken = document.querySelector("meta[name='_csrf']").getAttribute("content");
    const csrfHeader = document.querySelector("meta[name='_csrf_header']").getAttribute("content");

    fetch("/menu/create", {
        method: "POST",
        headers: {
            'Content-Type': 'application/json',
            [csrfHeader]: csrfToken
        },
        body: JSON.stringify(formData)
    }).then(response => {
        if (!response.ok) {
            throw new Error("공지사항 작성 실패");
        }
        return response.text();
    }).then(_ => {
        console.log("Success");
        window.location.href = "/";
    }).catch(error => {
        console.log("Error가 발생", error);
    });
});
