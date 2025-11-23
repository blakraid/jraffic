import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Jraffic - Traffic Simulation");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            
            Jraffic simulation = new Jraffic();
            frame.add(simulation);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            
            simulation.requestFocusInWindow();
        });
    }
}