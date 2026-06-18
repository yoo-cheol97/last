<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8" />
<title>영화 목록</title>
<link rel="stylesheet" type="text/css" href="/css/hello-spring.css">
</head>
<body>
	<div class="grid list">
		<h1>영화 목록</h1>

		<table class="grid">

			<colgroup>
				<col width="100" />
				<col width="120" />
				<col width="150" />
				<col width="80" />
				<col width="120" />
				<col width="80" />
				<col width="100" />
				<col width="80" />
				<col width="80" />
			</colgroup>

			<thead>
				<tr>
					<th>ID</th>
					<th>포스터</th>
					<th>제목</th>
					<th>등급</th>
					<th>개봉일</th>
					<th>국가</th>
					<th>상영시간</th>
					<th>상태</th>
					<th>언어</th>
				</tr>
			</thead>

			<tbody>
				<c:choose>
					<c:when test="${not empty movieList}">
						<c:forEach items="${movieList}" var="movie">
							<tr>
								<td>
								<a href="/movie/view?movieId=${movie.movieId}">
										${movie.title} </a>
							    </td>
								<td>${movie.posterUrl}</td>
								<td>${movie.title}</td>
								<td>${movie.movieRating}</td>
								<td>${movie.openDate}</td>
								<td>${movie.openCountry}</td>
								<td>${movie.runningTime}</td>
								<td>${movie.state}</td>
								<td>${movie.language}</td>

							</tr>
						</c:forEach>
					</c:when>

					<c:otherwise>
						<tr>
							<td colspan=9">데이터가 없습니다</td>
						</tr>
					</c:otherwise>
				</c:choose>
			</tbody>

		</table>

		<div class="btn-group">
			<div class="right-align">
				<a href="/write">영화 등록</a>
				<a href="/regist">회원 가입</a>
				
			</div>
		</div>
	</div>
</body>
</html>