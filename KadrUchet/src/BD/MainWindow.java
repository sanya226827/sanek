package BD;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MainWindow extends JFrame {
	private JTabbedPane tabbedPane;
    private JTable sotrudnikiTable, dolzhnostiTable, prikazyTable;

    public MainWindow() {
        setTitle("Система управления кадрами - MyKadry");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);

        initializeComponents();
        loadData();
    }

    private void initializeComponents() {
        tabbedPane = new JTabbedPane();
        
        sotrudnikiTable = new JTable();
        JPanel sotrudnikiPanel = createTablePanel(sotrudnikiTable, "Сотрудники");
        tabbedPane.addTab("Сотрудники", sotrudnikiPanel);

        dolzhnostiTable = new JTable();
        JPanel dolzhnostiPanel = createTablePanel(dolzhnostiTable, "Должности");
        tabbedPane.addTab("Должности", dolzhnostiPanel);

        prikazyTable = new JTable();
        JPanel prikazyPanel = createTablePanel(prikazyTable, "Приказы");
        tabbedPane.addTab("Приказы", prikazyPanel);

        add(tabbedPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton refreshBtn = new JButton("Обновить данные");
        JButton exitBtn = new JButton("Выход");

        refreshBtn.addActionListener(e -> loadData());
        exitBtn.addActionListener(e -> System.exit(0));

        buttonPanel.add(refreshBtn);
        buttonPanel.add(exitBtn);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JPanel createTablePanel(JTable table, String title) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private void loadData() {
        loadSotrudniki();
        loadDolzhnosti();
        loadPrikazy();
    }

    private void loadSotrudniki() {
        sotrudnikiDAO dao = new sotrudnikiDAO();
        List<sotrudniki> sotrudnikiList = dao.getAllSotrudniki();

        String[] columns = {"ID", "Имя", "Фамилия", "Отчество", "Телефон"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (sotrudniki sotr : sotrudnikiList) {
            model.addRow(new Object[]{
                sotr.getIdSotrudnika(),
                sotr.getName(),
                sotr.getSurname(),
                sotr.getOtchestvo(),
                sotr.getPhone()
            });
        }
        sotrudnikiTable.setModel(model);
    }

    private void loadDolzhnosti() {
        dolznostiDAO dao = new dolznostiDAO();
        List<dolznosti> dolzhnostiList = dao.getAllDolzhnosti();

        String[] columns = {"ID", "Название", "Обязанности"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (dolznosti dolzhnost : dolzhnostiList) {
            model.addRow(new Object[]{
                dolzhnost.getIdDolzhnosti(),
                dolzhnost.getNazvanie(),
                dolzhnost.getObyazannosti()
            });
        }
        dolzhnostiTable.setModel(model);
    }

    private void loadPrikazy() {
        prikazyDAO dao = new prikazyDAO();
        List<prikazy> prikazyList = dao.getAllPrikazy();

        String[] columns = {"ID приказа", "ID сотрудника", "ID должности", "Вид приказа", "Дата приказа", "Оклад"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (prikazy prikaz : prikazyList) {
            model.addRow(new Object[] {
                prikaz.getIdPrikaza(),
                prikaz.getIdSotrudnika(),
                prikaz.getIdDolzhnosti(),
                prikaz.getVidPrikaza(),
                prikaz.getDatePrikaza(),
                prikaz.getOklad()
            });
        }
        prikazyTable.setModel(model);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getLookAndFeel());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new MainWindow().setVisible(true);
        });
    }
}
