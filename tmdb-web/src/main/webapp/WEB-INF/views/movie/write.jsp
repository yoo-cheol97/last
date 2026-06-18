<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%><%@ taglib prefix="form"
uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>영화 등록</title>
    <script src="/js/jquery-4.0.0.slim.min.js"></script>
    <script src="/js/board.js"></script>
    <link rel="stylesheet" type="text/css" href="/css/hello-spring.css" />
</head>
<body>

    <h1>영화 등록</h1>
    <form:form
      modelAttribute="writeVO"
      method="post"
      action="/write"
      enctype="multipart/form-data"
    >


        <div class="grid write">
        
            <label for="title">제목</label>
             <div class="input-div">
            <input id="title" type="text" name="title" placeholder="제목을 입력하세요" value="${inputData.title}"/>
             <form:errors path="title" cssClass="validation-error" element="div" />
        </div>
            <label for="movieRating">등급</label>
             <div class="input-div">
            <input id="movieRating" type="text" name="movieRating" placeholder="등급을 입력하세요" value="${inputData.movieRating}"/>
             <form:errors path="movieRating" cssClass="validation-error" element="div" />
        </div>
            <label for="openDate">개봉일</label>
            <div class="input-div">
            <input id="openDate" type="date" name="openDate" value="${inputData.openDate}"/>
             <form:errors path="openDate" cssClass="validation-error" element="div" />
        </div>
            <label for="openCountry">국가</label>
             <div class="input-div">
            <input id="openCountry" type="text" name="openCountry" value="${inputData.openCountry}"/>
             <form:errors path="openCountry" cssClass="validation-error" element="div" />
        </div>
            <label for="runningTime">상영시간</label>
             <div class="input-div">
            <input id="runningTime" type="number" name="runningTime" placeholder="상영시간(분)" value="${inputData.runningTime}"/>
             <form:errors path="runningTime" cssClass="validation-error" element="div" />
        </div>
            <label for="state">상태</label>
             <div class="input-div">
            <input id="state" type="text" name="state" placeholder="예: 개봉됨" value="${inputData.state}" />
             <form:errors path="state" cssClass="validation-error" element="div" />
        </div>
            <label for="language">언어</label>
             <div class="input-div">
            <input id="language" type="text" name="language" placeholder="예: 한국어" value="${inputData.language}"/>
             <form:errors path="language" cssClass="validation-error" element="div" />
        </div>
            <label for="attach-files">영화 포스터 첨부파일</label>
            <div id="attach-files" class="attach-files">
                <input type="file" name="attachFile" multiple />
            </div>
            
     

            <div class="btn-group">
                <div class="right-align">
                    <input type="submit" value="저장" />
                </div>
            </div>

        </div>
    </form>
</form:form>
</body>
</html>