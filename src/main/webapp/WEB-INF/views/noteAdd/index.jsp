<%@ page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>CREATE PAGE</title>
    <meta name="_csrf" content="${_csrf.token}">
    <meta name="_csrf_header" content="${_csrf.headerName}">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/css/noteAdd/style.css">
</head>
<body>

<%@ include file="/WEB-INF/views/common/header.jsp" %>

    <!-- javascript 코드로 form태그의 action 기능을 대신하는 기능을 만듦 (RESTApi 방식임) -->
    <form id="menuForm">
        <div id="container">
            <div id="menuAdmin">
                <h2 id="menuAdminH2">키워드 작성</h2>

                <br>
                <label for="memID">회원아이디</label>
                <input type="text" id="memID" name="memID" placeholder="회원아이디" maxlength="20" value="${username}" readonly>
                <br>
                <label for="keyword">키워드</label>
                <input type="text" id="keyword" name="keyword" placeholder="키워드" maxlength="10">
                <br>
                <label for="definition">정의</label>
                <input type="text" id="definition" name="definition" placeholder="정의" maxlength="255">
                <br>
                <label for="content">내용</label>
                <input type="text" id="content" name="content" placeholder="내용" maxlength="255">
                <br>

                <input type="hidden" id="indate" name="indate">

                <button type="button" id="buttonSubmit">확인</button>

            </div>
        </div>
    </form>


<%@ include file="/WEB-INF/views/common/footer.jsp" %>

<script src="${pageContext.request.contextPath}/resources/js/noteAdd/script.js"></script>
</body>
</html>