import java.awt.*;
import java.awt.event.*;

public class AWTCalculator extends Frame implements ActionListener {

    Label l1, l2, l3, title;
    TextField t1, t2, tResult;
    Button bAdd, bSub, bMul, bDiv, bClear;

    public AWTCalculator()
 {

        setLayout(null);
        setSize(400, 500);
        setTitle("AWT Calculator");
        setBackground(new Color(230, 230, 250));

        Font boldFont = new Font("Arial", Font.BOLD, 14);
        Font titleFont = new Font("Arial", Font.BOLD, 18);

        title = new Label("AWT Calculator", Label.CENTER);
        title.setBounds(50, 40, 300, 30);
        title.setFont(titleFont);
        add(title);

        l1 = new Label("Enter 1st Number:");
        l1.setBounds(50, 90, 150, 20);
        l1.setFont(boldFont);
        add(l1);

        t1 = new TextField();
        t1.setBounds(50, 115, 300, 30);
        t1.setFont(boldFont);
        add(t1);

        l2 = new Label("Enter 2nd Number:");
        l2.setBounds(50, 160, 150, 20);
        l2.setFont(boldFont);
        add(l2);

        t2 = new TextField();
        t2.setBounds(50, 185, 300, 30);
        t2.setFont(boldFont);
        add(t2);

        bAdd = new Button("Add (+)");
        bAdd.setBounds(50, 240, 70, 40);
        bAdd.addActionListener(this);
        add(bAdd);

        bSub = new Button("Sub (-)");
        bSub.setBounds(125, 240, 70, 40);
        bSub.addActionListener(this);
        add(bSub);

        bMul = new Button("Mul (x)");
        bMul.setBounds(200, 240, 70, 40);
        bMul.addActionListener(this);
        add(bMul);

        bDiv = new Button("Div (/)");
        bDiv.setBounds(275, 240, 70, 40);
        bDiv.setBackground(new Color(255, 200, 200));
        bDiv.addActionListener(this);
        add(bDiv);



        bClear = new Button("CLEAR");
        bClear.setBounds(50, 290, 295, 30);
        bClear.addActionListener(this);
        add(bClear);

        l3 = new Label("Result:");
        l3.setBounds(50, 340, 150, 20);
        l3.setFont(boldFont);
        add(l3);

        tResult = new TextField();
        tResult.setBounds(50, 365, 300, 40);
        tResult.setFont(new Font("Arial", Font.BOLD, 16));
        tResult.setEditable(false);
        tResult.setBackground(Color.WHITE);
        add(tResult);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == bClear) {
            t1.setText("");
            t2.setText("");
            tResult.setText("");
            tResult.setBackground(Color.WHITE);
            return;
        }

        String s1 = t1.getText();
        String s2 = t2.getText();

        if (s1.isEmpty() || s2.isEmpty()) {
            tResult.setText("Please enter both numbers");
            return;
        }

        try {
            double n1 = Double.parseDouble(s1);
            double n2 = Double.parseDouble(s2);
            double res = 0;
            String symbol = "";

            if (e.getSource() == bAdd) {
                res = n1 + n2;
                symbol = "+";
            } else if (e.getSource() == bSub) {
                res = n1 - n2;
                symbol = "-";
            } else if (e.getSource() == bMul) {
                res = n1 * n2;
                symbol = "*";
            } else if (e.getSource() == bDiv)

 {
                symbol = "/";
                if (n2 == 0) {
                    throw new ArithmeticException();
                }
                res = n1 / n2;
            }

            tResult.setBackground(Color.GREEN);


            tResult.setText(n1 + " " + symbol + " " + n2 + " = " + res);

        } catch (ArithmeticException ex)

 {
            tResult.setBackground(Color.RED);
            tResult.setText("Error: Cannot Divide By Zero!");
        } catch (NumberFormatException ex) {

            tResult.setBackground(Color.YELLOW);
            tResult.setText("Error: Enter numbers only");
        }
    }


    public static void main(String[] args) {
        new AWTCalculator();
    }
}
