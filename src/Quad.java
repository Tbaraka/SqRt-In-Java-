import javax.swing.*;

public class Quad {


    public static void main(String[] args) {
        double a = Double.parseDouble(JOptionPane.showInputDialog("Enter value of a:"));
        double b = Double.parseDouble(JOptionPane.showInputDialog("Enter value of b:"));
        double c = Double.parseDouble(JOptionPane.showInputDialog("Enter value of c:"));

        double d = b * b - 4 * a * c;
        if (d < 0) JOptionPane.showMessageDialog(null, "No real roots");
        else if (d == 0) JOptionPane.showMessageDialog(null, +-b / (2 * a));
        else JOptionPane.showMessageDialog(null, +
                    (-b + Math.sqrt(d)) / (2 * a) +
                    (-b - Math.sqrt(d)) / (2 * a));

    }
}
