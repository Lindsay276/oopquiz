import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MaghuyopLindsayQ2 extends JFrame {

    // Drinks and prices
    private final String[] drinks = {
        "Espresso", "Red Eye", "Black Eye", "Americano",
        "Macchiato", "Cappuccino", "Caf\u00e9 Latte"
    };
    private final double[] drinkPrices = {120, 115, 115, 117, 125, 126, 128};

    // Brewing styles and add-on prices
    private final String[] styles = {"Drip", "Pour over", "Cold", "Espresso", "Ristretto"};
    private final double[] stylePrices = {15, 17, 12, 10, 12};

    private JComboBox<String> cboDrink;
    private JRadioButton[] rdoStyles;
    private ButtonGroup grpStyles;
    private JCheckBox chkHot, chkBread, chkToasted;
    private JButton btnCalculate, btnClear;
    private JLabel lblAmount;

    public MaghuyopLindsayQ2() {
        super("OOP Coffee Shop");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        // ----- Top: Drink -----
        JPanel pnlDrink = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlDrink.add(new JLabel("Drink"));
        cboDrink = new JComboBox<>(drinks);
        pnlDrink.add(cboDrink);
        add(pnlDrink, BorderLayout.NORTH);

        // ----- Center: Brewing style + checkboxes -----
        JPanel pnlCenter = new JPanel();
        pnlCenter.setLayout(new BoxLayout(pnlCenter, BoxLayout.Y_AXIS));
        pnlCenter.setBorder(BorderFactory.createTitledBorder("Brewing Style"));

        rdoStyles = new JRadioButton[styles.length];
        grpStyles = new ButtonGroup();
        for (int i = 0; i < styles.length; i++) {
            rdoStyles[i] = new JRadioButton(styles[i]);
            grpStyles.add(rdoStyles[i]);
            pnlCenter.add(rdoStyles[i]);
        }

        chkHot = new JCheckBox("Hot");
        chkBread = new JCheckBox("Bread");
        chkToasted = new JCheckBox("Toasted Bread");
        pnlCenter.add(chkHot);
        pnlCenter.add(chkBread);
        pnlCenter.add(chkToasted);
        add(pnlCenter, BorderLayout.CENTER);

        // ----- Bottom: Buttons + Amount -----
        JPanel pnlBottom = new JPanel(new GridLayout(2, 1));

        JPanel pnlButtons = new JPanel(new FlowLayout());
        btnCalculate = new JButton("Calculate");
        btnClear = new JButton("Clear");
        pnlButtons.add(btnCalculate);
        pnlButtons.add(btnClear);

        JPanel pnlAmount = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlAmount.add(new JLabel("Amount (Php)"));
        lblAmount = new JLabel("0.00");
        pnlAmount.add(lblAmount);

        pnlBottom.add(pnlButtons);
        pnlBottom.add(pnlAmount);
        add(pnlBottom, BorderLayout.SOUTH);

        // ----- Events -----
        btnCalculate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculate();
            }
        });

        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clear();
            }
        });

        pack();
        setSize(320, 400);
        setLocationRelativeTo(null);
    }

    private void calculate() {
        double total = 0;

        // Drink price
        int drinkIndex = cboDrink.getSelectedIndex();
        if (drinkIndex >= 0) {
            total += drinkPrices[drinkIndex];
        }

        // Brewing style add-on
        for (int i = 0; i < rdoStyles.length; i++) {
            if (rdoStyles[i].isSelected()) {
                total += stylePrices[i];
            }
        }

        // Check boxes add-ons
        if (chkHot.isSelected())     total += 5;
        if (chkBread.isSelected())   total += 15;
        if (chkToasted.isSelected()) total += 23;

        lblAmount.setText(String.format("%.2f", total));
    }

    private void clear() {
        grpStyles.clearSelection();   // reset brewing style
        chkHot.setSelected(false);
        chkBread.setSelected(false);
        chkToasted.setSelected(false);
        lblAmount.setText("0.00");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MaghuyopLindsayQ2().setVisible(true);
            }
        });
    }
  }
