import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class FenCoches extends JFrame implements ActionListener{
    private JCheckBox coches1,coches2;
    private JButton etat;
    public FenCoches() {
        setTitle("Fen Coches");
        setSize(500,500);
        Container contenu = getContentPane();
        contenu.setLayout(new FlowLayout());

        coches1 = new JCheckBox("case1");
        contenu.add(coches1);
        coches1.addActionListener(this);

        coches2 = new JCheckBox("case2");
        contenu.add(coches2);
        coches2.addActionListener(this);

        etat = new JButton("Etat");
        contenu.add(etat);
        etat.addActionListener(this);
    }
        public void actionPerformed(ActionEvent ev){
            Object source=ev.getSource();
            if(source==coches1)
                System.out.println("action sur case1");
            if(source==coches2)
                System.out.println("action sur case2");
            if(source==etat)
                System.out.println("letat des cases: "+coches1.isSelected()+" "+coches2.isSelected());

        }






}