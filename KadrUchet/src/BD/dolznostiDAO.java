package BD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class dolznostiDAO {
	 public List<dolznosti> getAllDolzhnosti() {
	        List<dolznosti> dolzhnostList = new ArrayList<>();
	        String sql = "SELECT * FROM dolzhnosti";

	        try (Connection conn = DataBase.getConnection();
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {

	            while (rs.next()) {
	            	dolznosti dolzhnost = new dolznosti(
	                    rs.getInt("ID_Dolzhnosti"),
	                    rs.getString("Nazvanie"),
	                    rs.getString("Obyzannosti")
	                );
	                dolzhnostList.add(dolzhnost);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return dolzhnostList;
	    }
}
