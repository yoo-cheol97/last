<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>영화 조회</title>
</head>
<body>

	<h1>영화 조회</h1>

	<div>
		<p>아이디: ${movie.movieId}</p>
		<p>제목: ${movie.title}</p>
		<p>상영시간: ${movie.runningTime}</p>
		<p>상태: ${movie.state}</p>
		<p>언어: ${movie.language}</p>
		<p>첨부파일:</p>

		<ul>
			<c:forEach items="${fileList}" var="file">
				<li><img src="/file?path=${file.filePath}" /></li>
			</c:forEach>
		</ul>
		<p>소개: ${movie.introduce}</p>
	</div>

</body>
</html>