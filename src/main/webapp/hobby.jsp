<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<form action = "/servlet/home", method ="post">
		<!-- <input name = 'memberHobby' placeholder = "취미을 입력하세요"> -->
		<input type = "checkbox" name ="memberHobby1" value="영화"> 영화
		<input type = "checkbox" name ="memberHobby2" value="책 읽기 "> 책 읽기
		<input type = "checkbox" name ="memberHobby3" value="게임"> 게임
		<button>전송</button>
	</form>

</body>
</html>