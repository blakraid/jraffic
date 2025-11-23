import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;

import controller.TrafficController;
import controller.InputHandler;
import renderer.TrafficRenderer;

public class Jraffic extends JPanel implements ActionListener {

    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;

    private final TrafficController controller;
    private final TrafficRenderer renderer;
    private final InputHandler inputHandler;
    private final Timer timer;

    private final HashSet<Integer> activeKeys = new HashSet<>();

    public Jraffic() {
        setPreferredSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
        setBackground(Color.DARK_GRAY);
        setFocusable(true);

        this.controller = new TrafficController(WINDOW_WIDTH, WINDOW_HEIGHT);
        this.renderer = new TrafficRenderer(WINDOW_WIDTH, WINDOW_HEIGHT);
        this.inputHandler = new InputHandler(controller);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                activeKeys.add(e.getKeyCode());
            }

            @Override
            public void keyReleased(KeyEvent e) {
                activeKeys.remove(e.getKeyCode());
            }
        });

        timer = new Timer(16, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        inputHandler.handleInput(activeKeys);
        controller.update();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        renderer.render(g2d, controller);
    }
}