package kakaoLogin;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.json.JSONObject;

@WebServlet("/login")
public class KakaoLoginServlet  extends HttpServlet {

	
	
	//카카오 로그인 화면
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {	  
		
		req.getRequestDispatcher("WEB-INF/views/login.jsp").forward(req, resp);
	}
	
	
	
	
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	    String accessToken = req.getParameter("access_token");
	    System.out.println("accessToken=" + accessToken);

	    resp.setContentType("application/json");   // json응답
	    resp.setCharacterEncoding("UTF-8");
	    
	    PrintWriter out = resp.getWriter();

	    try {
	    	
	        URL url = new URL("https://kapi.kakao.com/v2/user/me");
	        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
	        conn.setRequestMethod("GET");
	        conn.setRequestProperty("Authorization", "Bearer " + accessToken);

	        int responseCode = conn.getResponseCode();
	        if (responseCode == 200) {
	            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
	            StringBuilder responseBody = new StringBuilder();
	            String line;
	            while ((line = br.readLine()) != null) {
	                responseBody.append(line);
	            }
	            br.close();

	            JSONObject userInfo = new JSONObject(responseBody.toString());
	            System.out.println("userInfo =" + userInfo);
	             
	            
	            // 이값을 이용할 수 있음 
	            // 카카오 로그인이 끝나면 이 정보로 회원가입이 되게 한다 든지. 활용할 수 있다
	            // JSON 응답 전송
	            // 성공했을 때  성공응답필수 !!   -> 서버가 응답해야 성공으로 인식함
//	           out.print("{\"success\": true, \"user\": " + userInfo.toString() + "}");
	           out.print("{\"success\": true}");

	         
	        } else {
	          out.print("{\"success\": false }");
	           // out.print("{\"success\": false, \"message\": \"Invalid token\"}");
	         
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        out.print("{\"success\": false }");
	       // out.print("{\"success\": false, \"message\": \"" + e.getMessage() + "\"}");
	    }
	}

	 
}
