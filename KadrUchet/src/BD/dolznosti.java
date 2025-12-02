package BD;

public class dolznosti {
    private int idDolzhnosti;
    private String nazvanie;
    private String obyazannosti;

    public dolznosti(int idDolzhnosti, String nazvanie, String obyazannosti) {
        this.idDolzhnosti = idDolzhnosti;
        this.nazvanie = nazvanie;
        this.obyazannosti = obyazannosti;
    }

    public int getIdDolzhnosti() { return idDolzhnosti; }
    public String getNazvanie() { return nazvanie; }
    public String getObyazannosti() { return obyazannosti; }
}

