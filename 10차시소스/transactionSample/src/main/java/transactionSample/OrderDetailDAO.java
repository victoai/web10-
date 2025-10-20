package transactionSample;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
 
   
	public class OrderDetailDAO {

	    // 주문 상세 등록
	    public void insertOrderDetail(Connection conn, OrderDetail detail) throws Exception {
	        // DETAIL_ID 시퀀스 생성
	        String seqSql = "SELECT SEQ_DETAIL_ID.NEXTVAL FROM DUAL";
	        PreparedStatement seqStmt = conn.prepareStatement(seqSql);
	        ResultSet rs = seqStmt.executeQuery();
	        int detailId = 0;
	        if (rs.next()) {
	            detailId = rs.getInt(1);
	        }
	        rs.close();
	        seqStmt.close();

	        String sql = "INSERT INTO ORDER_DETAIL (DETAIL_ID, ORDER_ID, PRODUCT_ID, QUANTITY, PRICE, SUBTOTAL) " +
	                     "VALUES (?, ?, ?, ?, ?, ?)";
	        PreparedStatement pstmt = conn.prepareStatement(sql);
	        pstmt.setInt(1, detailId);
	        pstmt.setInt(2, detail.getOrderId());
	        pstmt.setString(3, detail.getProductId());
	        pstmt.setInt(4, detail.getQuantity());
	        pstmt.setDouble(5, detail.getPrice());
	        pstmt.setDouble(6, detail.getSubtotal());
	        pstmt.executeUpdate();
	        pstmt.close();
	    }

	    // 주문 상세 조회
	    public OrderDetail getOrderDetailById(Connection conn, int detailId) throws Exception {
	        String sql = "SELECT * FROM ORDER_DETAIL WHERE DETAIL_ID = ?";
	        PreparedStatement pstmt = conn.prepareStatement(sql);
	        pstmt.setInt(1, detailId);
	        ResultSet rs = pstmt.executeQuery();
	        OrderDetail detail = null;
	        if (rs.next()) {
	            detail = new OrderDetail();
	            detail.setDetailId(rs.getInt("DETAIL_ID"));
	            detail.setOrderId(rs.getInt("ORDER_ID"));
	            detail.setProductId(rs.getString("PRODUCT_ID"));
	            detail.setQuantity(rs.getInt("QUANTITY"));
	            detail.setPrice(rs.getDouble("PRICE"));
	            detail.setSubtotal(rs.getDouble("SUBTOTAL"));
	        }
	        rs.close();
	        pstmt.close();
	        return detail;
	    }
	}
 
