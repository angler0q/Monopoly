package patterns.mvp.model;

import logic.model.Player;
import logic.tiles.Property;
import logic.trade.TradeManager;
import patterns.mvp.presenter.TradePresenter;
import patterns.mvp.view.TradeView;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TradeDialog extends JDialog implements TradeView {

    private final TradePresenter presenter;

    private JComboBox<Property> myTiles;
    private JComboBox<Property> otherTiles;
    private JComboBox<String> typeBox;
    private JTextField moneyField;

    private JTextArea infoArea;
    private Runnable onClose;

    public TradeDialog(Player from, Player to, TradeManager manager) {

        setTitle("Trade");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        presenter = new TradePresenter(this, manager);

        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));

        typeBox = new JComboBox<>(new String[]{
                "Tile ↔ Tile",
                "Money → Tile"
        });

        myTiles = new JComboBox<>();
        otherTiles = new JComboBox<>();
        moneyField = new JTextField();

        JButton createBtn = new JButton("Create Trade");
        JButton acceptBtn = new JButton("Accept");
        JButton declineBtn = new JButton("Decline");

        panel.add(new JLabel("Trade type:"));
        panel.add(typeBox);

        panel.add(new JLabel("Your property:"));
        panel.add(myTiles);

        panel.add(new JLabel("Other property:"));
        panel.add(otherTiles);

        panel.add(new JLabel("Money:"));
        panel.add(moneyField);

        panel.add(createBtn);
        panel.add(acceptBtn);
        panel.add(declineBtn);

        add(panel, BorderLayout.NORTH);

        infoArea = new JTextArea();
        infoArea.setEditable(false);
        add(new JScrollPane(infoArea), BorderLayout.CENTER);

        presenter.init(from, to);


        createBtn.setEnabled(true);
        acceptBtn.setEnabled(false);
        declineBtn.setEnabled(false);


        createBtn.addActionListener(e -> {

            presenter.onCreateTrade(
                    typeBox.getSelectedIndex(),
                    (Property) myTiles.getSelectedItem(),
                    (Property) otherTiles.getSelectedItem(),
                    moneyField.getText()
            );

            createBtn.setEnabled(false);
            acceptBtn.setEnabled(true);
            declineBtn.setEnabled(true);
        });


        acceptBtn.addActionListener(e -> {
            presenter.onAccept();

            if (onClose != null) onClose.run();
            dispose();
        });


        declineBtn.addActionListener(e -> {
            presenter.onDecline();

            if (onClose != null) onClose.run();
            dispose();
        });

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (onClose != null) {
                    onClose.run();
                }
            }
        });
    }

    public void setOnClose(Runnable onClose) {
        this.onClose = onClose;
    }

    @Override
    public void setMyProperties(List<Property> properties) {
        myTiles.setModel(new DefaultComboBoxModel<>(
                properties.toArray(new Property[0])
        ));
    }

    @Override
    public void setOtherProperties(List<Property> properties) {
        otherTiles.setModel(new DefaultComboBoxModel<>(
                properties.toArray(new Property[0])
        ));
    }

    @Override
    public void showMessage(String message) {
        infoArea.append(message + "\n");
    }
}