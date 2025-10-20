package transactionSample;
 

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;

public class OrderDAO {

	/**
	 * 주문 저장 후 생성된 주문번호 반환 (Oracle 시퀀스)
	 */
	public int insertOrder(Connection conn, Order order) throws Exception {
		 // 시퀀스로 주문번호 먼저 조회
        String seqSql = "SELECT SEQ_ORDER_ID.NEXTVAL FROM DUAL";
        PreparedStatement seqStmt = conn.prepareStatement(seqSql);
        ResultSet rs = seqStmt.executeQuery();
        int orderId = 0;
        if (rs.next()) {
            orderId = rs.getInt(1);
        }
        rs.close();
        seqStmt.close();

        // 주문 등록
        String sql = "INSERT INTO ORDERS (ORDER_ID, CUSTOMER_ID, ORDER_DATE, TOTAL_AMOUNT, STATUS) " +
                     "VALUES (?, ?, SYSDATE, ?, 'READY')";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, orderId);
        pstmt.setString(2, order.getCustomerId());
        pstmt.setDouble(3, order.getTotalAmount());
        pstmt.executeUpdate();
        pstmt.close();

        return orderId;
	}
}