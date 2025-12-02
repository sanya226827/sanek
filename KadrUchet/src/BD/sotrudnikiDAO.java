package BD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class sotrudnikiDAO {
	 public List<sotrudniki> getAllSotrudniki() {
	        List<sotrudniki> sotrudnikList = new ArrayList<>();
	        String sql = "SELECT * FROM sotrudniki";

	        try (Connection conn = DataBase.getConnection();
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {

	            while (rs.next()) {
	            	sotrudniki sotrudnik = new sotrudniki (
	                    rs.getInt("ID_Sotrudnika"),
	                    rs.getString("Name"),
	                    rs.getString("Surname"),
	                    rs.getString("Otchestvo"),
	                    rs.getString("Phone")
	                );
	                sotrudnikList.add(sotrudnik);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return sotrudnikList;
	    }
}
