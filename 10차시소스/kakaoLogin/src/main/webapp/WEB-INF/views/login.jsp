<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>로그인</title>
 
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.0/jquery.min.js"></script> 
<script src="https://developers.kakao.com/sdk/js/kakao.js"></script>
<script>
// 카카오 SDK 초기화 - 발급받은  자바스크립 키로 변경 필요
Kakao.init('0bcfed5a7253952f96e994ae541474a4');
 
 

// 카카오 로그인 처리 함수
function kakaoLogin() {
	
    Kakao.Auth.login({
        success: function(authObj) {
        	
            $.ajax({
                type: "post",
                url: "/kakaoLogin/login",
                data: {
                    access_token: authObj.access_token
                },
                success: function(data) {
                    
                	    console.log(data);
                        alert("카카오 로그인에 성공하셨습니다.");
                       
                    
                },
                error: function(err) {
                    alert("서버 오류가 발생했습니다.");
                    console.log(err);
                }
            });
        },
        fail: function(err) {
            alert("카카오 로그인에 실패했습니다: " + JSON.stringify(err));
        }
    });
}
</script>
</head>
<body>
 
    <div class="userFormContainer">
       
            <div class="iconBtn">             
                <div class="social">
                    <button onclick="kakaoLogin()">카카오 로그인</button>   
                    <p>카카오</p>
                </div>
            </div>
     
    </div>
 
</body>
</html>