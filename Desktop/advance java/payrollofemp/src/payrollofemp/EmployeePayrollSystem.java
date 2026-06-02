package payrollofemp;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.mysql.cj.jdbc.PreparedStatementWrapper;

import java.awt.*;
import java.awt.event.*;
import java.awt.print.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class EmployeePayrollSystem extends JFrame implements ActionListener {
    
   
    private JTextField txtEmpId, txtEmpName, txtBasicSalary, txtBonus, txtDeduction, txtLeaves;
    private JTextField txtTotalSalary;
    private JButton btnCalculate, btnSave, btnView, btnClear, btnPrint, btnUpdate, btnDelete;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextArea paySlipArea;
    
   
    private Connection conn;
    private PreparedStatement pst;
    
    public EmployeePayrollSystem() {
        
        initDatabase();
        setTitle("Employee Payroll Management System");
setLayout(new BorderLayout());
        
        
        JPanel mainPanel = new JPanel();
        
        
        JPanel leftPanel = new JPanel(new BorderLayout());
        JPanel inputPanel = new JPanel(new GridBagLayout());
        Object setBorder;
		inputPanel.setBorder(BorderFactory.createTitledBorder("Employee Details"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        
        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(new JLabel("Employee ID:"), gbc);
        gbc.gridx = 1;
        txtEmpId = new JTextField(15);
        inputPanel.add(txtEmpId, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        inputPanel.add(new JLabel("Employee Name:"), gbc);
        gbc.gridx = 1;
        txtEmpName = new JTextField(15);
        inputPanel.add(txtEmpName, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        inputPanel.add(new JLabel("Basic Salary:"), gbc);
        gbc.gridx = 1;
        txtBasicSalary = new JTextField(15);
        inputPanel.add(txtBasicSalary, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        inputPanel.add(new JLabel("Bonus:"), gbc);
        gbc.gridx = 1;
        txtBonus = new JTextField(15);
        inputPanel.add(txtBonus, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        inputPanel.add(new JLabel("Deduction:"), gbc);
        gbc.gridx = 1;
        txtDeduction = new JTextField(15);
        inputPanel.add(txtDeduction, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        inputPanel.add(new JLabel("Leaves Taken:"), gbc);
        gbc.gridx = 1;
        txtLeaves = new JTextField(15);
        inputPanel.add(txtLeaves, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6;
        inputPanel.add(new JLabel("Total Salary:"), gbc);
        gbc.gridx = 1;
        txtTotalSalary = new JTextField(15);
        txtTotalSalary.setEditable(false);
        txtTotalSalary.setBackground(Color.LIGHT_GRAY);
        inputPanel.add(txtTotalSalary, gbc);
        
        
        JPanel buttonPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        btnCalculate = new JButton("Calculate");
        btnSave = new JButton("Save");
        btnView = new JButton("View All");
        btnClear = new JButton("Clear");
        btnPrint = new JButton("Print Slip");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        
        btnCalculate.addActionListener(this);
        btnSave.addActionListener(this);
        btnView.addActionListener(this);
        btnClear.addActionListener(this);
        btnPrint.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnDelete.addActionListener(this);
        
        buttonPanel.add(btnCalculate);
        buttonPanel.add(btnSave);
        buttonPanel.add(btnView);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnPrint);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        
        leftPanel.add(inputPanel, BorderLayout.CENTER);
        leftPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createTitledBorder("Pay Slip"));
        
        paySlipArea = new JTextArea();
        paySlipArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(paySlipArea);
        rightPanel.add(scrollPane, BorderLayout.CENTER);
        
        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);
        
        
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Employee Records"));
        
        String[] columns = {"ID", "Name", "Basic", "Bonus", "Deduction", "Leaves", "Total Salary"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtEmpId.setText(tableModel.getValueAt(row, 0).toString());
                    txtEmpName.setText(tableModel.getValueAt(row, 1).toString());
                    txtBasicSalary.setText(tableModel.getValueAt(row, 2).toString());
                    txtBonus.setText(tableModel.getValueAt(row, 3).toString());
                    txtDeduction.setText(tableModel.getValueAt(row, 4).toString());
                    txtLeaves.setText(tableModel.getValueAt(row, 5).toString());
                    txtTotalSalary.setText(tableModel.getValueAt(row, 6).toString());
                    generatePaySlip();
                }
            }
        });
        
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setPreferredSize(new Dimension(800, 200));
        tablePanel.add(tableScroll, BorderLayout.CENTER);
        
        
        add(mainPanel, BorderLayout.CENTER);
        add(tablePanel, BorderLayout.SOUTH);
        
        
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        
        loadTableData();
    }
    
    private void setLayout(BorderLayout borderLayout) {
		// TODO Auto-generated method stub
		
	}

	private void setTitle(String string) {
		// TODO Auto-generated method stub
		
	}

	private void initDatabase() {
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            
          
            String url = "jdbc:mysql://localhost:3306/payroll_db";
            String user = "root";
            String password = "";
            
            conn = DriverManager.getConnection(url, user, password);
            
            
            Statement stmt
