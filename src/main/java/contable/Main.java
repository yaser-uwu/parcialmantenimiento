package contable;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;

 public class Main extends JFrame implements ActionListener {
       private final JTextField[] first = new JTextField[5];
      private final JTextField[] second = new JTextField[5];
       private final JLabel[] results = new JLabel[5];
     public Main() {
           super("Sistema de Gestion Contable v1.0");
            setDefaultCloseOperation(3);
           JTabbedPane tabs = new JTabbedPane();
             tabs.addTab("Facturación", panel(0, "Subtotal ($)", "Descuento ($)", "500", "50", "Total = base imponible + IVA (15% de la base). Base = subtotal - descuento."));
          tabs.addTab("Descuentos", panel(1, "Precio ($)", "Descuento (%)", "100", "10", "Precio final = precio original menos el descuento porcentual."));
            tabs.addTab("Nómina", panel(2, "Sueldo ($)", "Aporte personal ($)", "600", "60", "Sueldo neto = sueldo menos aporte personal."));
             tabs.addTab("Inventario", panel(3, "Stock inicial", "Unidades vendidas", "100", "20", "Stock final = stock inicial menos unidades vendidas."));
           tabs.addTab("Utilidades", panel(4, "Ingresos ($)", "Gastos ($)", "1000", "400", "Utilidad = ingresos menos gastos."));
             add(tabs); setSize(690, 350); setLocationRelativeTo((Component)null);
          }
     private JPanel panel(int tipo, String etiqueta1, String etiqueta2, String valor1, String valor2, String regla) {
          JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
             JPanel campos = new JPanel(new GridLayout(2, 2, 8, 8));
         JTextField a = new JTextField(valor1), b = new JTextField(valor2);
          campos.add(new JLabel(etiqueta1)); campos.add(a); campos.add(new JLabel(etiqueta2)); campos.add(b);
         panel.add(campos, "North");
           JPanel centro = new JPanel(new GridLayout(2, 1, 8, 8));
             centro.add(new JLabel("<html>Regla: " + regla + "</html>"));
        JLabel resultado = new JLabel("Resultado: —"); resultado.setFont(new Font("SansSerif", 1, 22)); centro.add(resultado); panel.add(centro, "Center");
        JPanel botones = new JPanel(); JButton calcular = new JButton("Calcular"), limpiar = new JButton("Limpiar"); botones.add(calcular); botones.add(limpiar); panel.add(botones, "South");
        this.first[tipo] = a;
        this.second[tipo] = b;
        this.results[tipo] = resultado;
        calcular.setActionCommand("C" + tipo);
        limpiar.setActionCommand("L" + tipo);
        calcular.addActionListener(this);
        limpiar.addActionListener(this);
        return panel;
        }
    public void actionPerformed(ActionEvent event) {
        String command = event.getActionCommand();
        int tipo = Integer.parseInt(command.substring(1));
        if (command.startsWith("L")) {
            this.first[tipo].setText("");
            this.second[tipo].setText("");
            this.results[tipo].setText("Resultado: —");
            return;
            }
        try {
            double x = Double.parseDouble(this.first[tipo].getText().trim());
            double y = Double.parseDouble(this.second[tipo].getText().trim());
            validar(tipo, x, y);
            double r = calcular(tipo, x, y);
            String formato = "$%.2f";
            if (tipo == 3) formato = "%.0f unidades";
            this.results[tipo].setText("Resultado: " + String.format(Locale.US, formato, new Object[] { Double.valueOf(r) }));
            } catch (IllegalArgumentException ex) {
            this.results[tipo].setText("Resultado: —");
            JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos.");
            }
        }
    private void validar(int tipo, double x, double y) {
        if (!Double.isFinite(x)) throw new IllegalArgumentException();
        if (!Double.isFinite(y)) throw new IllegalArgumentException();
        if (x < 0.0D) throw new IllegalArgumentException();
        if (y < 0.0D) throw new IllegalArgumentException();
        if (tipo == 1 && y > 100.0D) throw new IllegalArgumentException();
        if (tipo == 0 && y > x) throw new IllegalArgumentException();
        if (tipo == 2 && y > x) throw new IllegalArgumentException();
        if (tipo == 3 && y > x) throw new IllegalArgumentException();
        if (tipo == 3 && x != Math.rint(x)) throw new IllegalArgumentException();
        if (tipo == 3 && y != Math.rint(y)) throw new IllegalArgumentException();
        }
    private double calcular(int tipo, double x, double y) {
        if (tipo == 0) return Facturacion.calcular(x, y);
        if (tipo == 1) return Descuentos.calcular(x, y);
        if (tipo == 2) return Nomina.calcular(x, y);
        if (tipo == 3) return Inventario.calcular(x, y);
        return Utilidades.calcular(x, y);
        }
    public static void main(String[] args) {
        Main ventana = new Main();
        ventana.setVisible(true);
        }
    }

