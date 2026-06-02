import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class RegisterForm {

    static JTextField t1, t2;
    static JPasswordField t3;

    public static void main(String[] args) {

        JFrame f = new JFrame("Register");

        JLabel l1 = new JLabel("Name");
        JLabel l2 = new JLabel("Email");
        JLabel l3 = new JLabel("Password");

        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JPasswordField();

        JButton save = new JButton("Save");
        JButton view = new JButton("View");

        l1.setBounds(30,40,80,25);
        l2.setBounds(30,80,80,25);
        l3.setBounds(30,120,80,25);

        t1.setBounds(120,40,150,25);
        t2.setBounds(120,80,150,25);
        t3.setBounds(120,120,150,25);

        save.setBounds(50,170,80,30);
        view.setBounds(150,170,80,30);

        f.add(l1); f.add(l2); f.add(l3);
        f.add(t1); f.add(t2); f.add(t3);
        f.add(save); f.add(view);

        f.setSize(330,260);
        f.setLayout(null);
        f.setVisible(true);

        save.addActionListener(e -> saveData());
        view.addActionListener(e -> showData());
    }

    static void saveData() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college","root","root");

            PreparedStatement ps = con.prepareStatement(
                    "insert into register(name,email,password) values(?,?,?)");

            ps.setString(1, t1.getText());
            ps.setString(2, t2.getText());
            ps.setString(3, new String(t3.getPassword()));

            ps.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(null,"Data Saved");

            t1.setText("");
            t2.setText("");
            t3.setText("");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    static void showData() {

        JFrame f2 = new JFrame("View Data");

        DefaultTableModel model = new DefaultTableModel();
        JTable table = new JTable(model);

        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Email");
        model.addColumn("Password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college","root","root");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from register");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password")
                });
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        f2.add(new JScrollPane(table));
        f2.setSize(500,300);
        f2.setVisible(true);
    }
}
