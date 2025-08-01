<%@ page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>키워드 조회</title>
<meta name="_csrf" content="${_csrf.token}">
<meta name="_csrf_header" content="${_csrf.headerName}">
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/css/noteCheck/style.css">

</head>

<body>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

    <form id="menuForm">
        <div id="container">
            <div id="menuAdmin">
                <h2 id="menuAdminH2">키워드 조회</h2>

                    <label for="memID">회원아이디</label>
                    <input type="hidden" id="idx" name="idx" placeholder="idx" maxlength="20" value="${menu.idx}" readonly style="background:#e0e0e0">
                    <input type="text" id="memID" name="memID" placeholder="회원아이디" maxlength="20" value="${menu.memID}" readonly style="background:#e0e0e0">

                    <label for="keyword">키워드</label>
                    <input type="text" id="keyword" name="keyword" placeholder="키워드" maxlength="10" value="${menu.keyword}" readonly style="background:#e0e0e0">

                    <label for="definition">정의</label>
                    <input type="text" id="definition" name="definition" placeholder="정의" maxlength="255" value="${menu.def}" readonly style="background:#e0e0e0">

                    <label for="content">내용</label>
                    <input type="text" id="content" name="content" placeholder="내용" maxlength="255" value="${menu.content}" readonly style="background:#e0e0e0">

                    <div id="buttonContainer">
                        <c:if test="${MANAGER==true}">
                            <button type="button" id="buttonUpdate">수정</button>
                            <button type="button" id="buttonDelete">삭제</button>
                        </c:if>
                    </div>
            </div>
        </div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>

<script src="${pageContext.request.contextPath}/resources/js/noteCheck/script.js"></script>
</body>
</html>