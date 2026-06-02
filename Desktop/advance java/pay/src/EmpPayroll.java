import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class EmpPayroll extends JFrame implements ActionListener {
    TextField t1, t2, t3;
    JLabel l4;
    Button b1;
    public EmpPayroll() {

        setTitle("Employee Payroll");
        setSize(350,300);
        setLayout(new FlowLayout());

        add(new Label("Basic Salary:"));
        t1 = new TextField(15);
        add(t1);

        add(new Label("Bonus:"));
        t2 = new TextField(15);
        add(t2);

        add(new Label("Deduction:"));
        t3 = new TextField(15);
        add(t3);

        b1 = new Button("Calculate & Store");
        add(b1);

        l4 = new JLabel("Total Salary: ");
        add(l4);

        b1.addActionListener(this);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void actionPerformed(ActionEvent e) {
        try {
            double basic = Double.parseDouble(t1.getText());
            double bonus = Double.parseDouble(t2.getText());
            double deduction = Double.parseDouble(t3.getText());
            double total = bonus + basic - deduction;
            l4.setText("Total Salary: " + total);
            System.out.println("Salary = " + total);

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/empdb",
                    "root",
                    "Root");
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO sal(basic,bonus,deduction,total) VALUES(?,?,?,?)");
            ps.setDouble(1, basic);
            ps.setDouble(2, bonus);
            ps.setDouble(3, deduction);
            ps.setDouble(4, total);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Salary Stored in DATABASE!");
            con.close();
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }
    public static void main(String[] args) {
        new EmpPayroll();
    }
}