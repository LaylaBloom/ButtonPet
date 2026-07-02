package buttonpet;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ButtonPet extends JFrame implements ActionListener {

    JRadioButton bird, cat, dog, rabbit, pig;
    JLabel picture;

    public ButtonPet() {

        setTitle("Pet Radio Buttons");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Create radio buttons
        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        // Group the radio buttons
        ButtonGroup group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        // Add radio buttons
        add(bird);
        add(cat);
        add(dog);
        add(rabbit);
        add(pig);

        // Label for images
        picture = new JLabel();
        add(picture);

        // Register listeners
        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String pet = e.getActionCommand();

        switch (pet) {

            case "Bird":
                picture.setIcon(new ImageIcon("bird.jpg"));
                JOptionPane.showMessageDialog(this, "You selected Bird");
                break;

            case "Cat":
                picture.setIcon(new ImageIcon("cat.jpg"));
                JOptionPane.showMessageDialog(this, "You selected Cat");
                break;

            case "Dog":
                picture.setIcon(new ImageIcon("dog.jpg"));
                JOptionPane.showMessageDialog(this, "You selected Dog");
                break;

            case "Rabbit":
                picture.setIcon(new ImageIcon("rabbit.jpg"));
                JOptionPane.showMessageDialog(this, "You selected Rabbit");
                break;

            case "Pig":
                picture.setIcon(new ImageIcon("pig.jpg"));
                JOptionPane.showMessageDialog(this, "You selected Pig");
                break;
        }
    }

    public static void main(String[] args) {
        new ButtonPet();
    }
}