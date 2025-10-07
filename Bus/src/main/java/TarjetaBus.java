import javax.swing.*;

public class TarjetaBus {
    private JPanel PanelPrincipal;

    public static void main(String[] args) {
        JFrame frame = new JFrame("TarjetaBus");
        frame.setContentPane(new TarjetaBus().PanelPrincipal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
