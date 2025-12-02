package BD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class prikazyDAO {
	public List<prikazy> getAllPrikazy() {
        List<prikazy> prikazList = new ArrayList<>();
        String sql = "SELECT * FROM prikazy";

        try (Connection conn = DataBase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
            	prikazy prikaz = new prikazy(
                    rs.getInt("ID_Prikaza"),
                    rs.getInt("ID_Sotrudnika"),
                    rs.getInt("ID_Dolzhnosti"),
                    rs.getString("VidPrikaza"),
                    rs.getDate("DatePrikaza"),
                    rs.getBigDecimal("Oklad")
                );
                prikazList.add(prikaz);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return prikazList;
    }
}
