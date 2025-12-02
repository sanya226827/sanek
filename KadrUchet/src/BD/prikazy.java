package BD;

import java.math.BigDecimal;
import java.sql.Date;

public class prikazy {
	private int idPrikaza;
    private int idSotrudnika;
    private int idDolzhnosti;
    private String vidPrikaza;
    private Date datePrikaza;
    private BigDecimal oklad;

    public prikazy(int idPrikaza, int idSotrudnika, int idDolzhnosti, 
                  String vidPrikaza, Date datePrikaza, BigDecimal oklad) {
        this.idPrikaza = idPrikaza;
        this.idSotrudnika = idSotrudnika;
        this.idDolzhnosti = idDolzhnosti;
        this.vidPrikaza = vidPrikaza;
        this.datePrikaza = datePrikaza;
        this.oklad = oklad;
    }

    public int getIdPrikaza() { return idPrikaza; }
    public int getIdSotrudnika() { return idSotrudnika; }
    public int getIdDolzhnosti() { return idDolzhnosti; }
    public String getVidPrikaza() { return vidPrikaza; }
    public Date getDatePrikaza() { return datePrikaza; }
    public BigDecimal getOklad() { return oklad; }

}
