package BD;

public class sotrudniki {
    private int idSotrudnika;
    private String name;
    private String surname;
    private String otchestvo;
    private String phone;

    public sotrudniki(int idSotrudnika, String name, String surname, String otchestvo, String phone) {
        this.idSotrudnika = idSotrudnika;
        this.name = name;
        this.surname = surname;
        this.otchestvo = otchestvo;
        this.phone = phone;
    }

    public int getIdSotrudnika() { return idSotrudnika; }
    public String getName() { return name; }
    public String getSurname() { return surname; }
    public String getOtchestvo() { return otchestvo; }
    public String getPhone() { return phone; }
}


