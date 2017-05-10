package editor;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Checkbox;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JSlider;

import editor.guiEditor.GUIFactoryEditor;
import editor.guiEditor.GUIFactoryEditorImpl;

public class GUIEditor {
    private JPanel option;
    private JPanel mappa = new JPanel();
    private JPanel main = new JPanel();
    private Canvas canvas = new Canvas();
    
    private GUIFactoryEditor factory = new GUIFactoryEditorImpl();
    
    public GUIEditor () {

        JFrame frame = new JFrame();
        frame.setSize(300 * 3, 300 * 3 * 9 /16);
        
        
        frame.setJMenuBar(createJMenuBar());
        frame.setResizable(false);
        main.setLayout(new BorderLayout());
        
        option = createOpzioni();
        main.add(option, BorderLayout.WEST);
        main.add(mappa, BorderLayout.EAST);
        int width = (int) frame.getSize().getWidth(), height = (int)frame.getSize().getHeight();
        mappa.setPreferredSize(new Dimension(width * 70 /100, height * 70 /100));
        mappa.setBackground(new Color(0xffffff));
        mappa.add(canvas);
        
        frame.setVisible(true);
        frame.setContentPane(main);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    
    private JMenuBar createJMenuBar() {
        JMenuBar menu = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenu modifica = new JMenu("Modifica");
        JMenu strumenti = new JMenu("Strumenti");
        JMenuItem nuovo = new JMenuItem("Nuovo");
        JMenuItem carica = new JMenuItem("Carica");
        JMenuItem salva = new JMenuItem("Salva");
        JMenuItem annulla = new JMenuItem("Annulla");
        JMenuItem ripeti = new JMenuItem("Ripeti");
        JMenuItem seleziona = new JMenuItem("Seleziona tutto");
        ButtonGroup group = new ButtonGroup();
        JRadioButtonMenuItem disegna = new JRadioButtonMenuItem("Strumento di posizionamento");
        JRadioButtonMenuItem cancella = new JRadioButtonMenuItem("Strumento di cancellazione");
        
        menu.add(file);
        menu.add(modifica);
        menu.add(strumenti);
        file.add(nuovo);
        file.add(carica);
        file.add(salva);
        salva.setEnabled(false);
        modifica.add(annulla);
        annulla.setEnabled(false);
        modifica.add(ripeti);
        ripeti.setEnabled(false);
        modifica.add(seleziona);
        seleziona.setEnabled(false);
        group.add(cancella);
        cancella.setEnabled(false);
        group.add(disegna);
        strumenti.add(disegna);
        disegna.setEnabled(false);
        strumenti.add(cancella);
        cancella.setEnabled(false);
        return menu;
    }
    
    private JPanel createOpzioni() {
        JPanel option = new JPanel(new GridLayout(6, 1));
        JSlider lum = factory.createJSlider(0, 100, 0);
        JSlider sco = factory.createJSlider(0, 100, 0);
        
        option.add(factory.createPanel(2, 1, new JLabel("Luminosità"), lum));
        
        option.add(factory.createPanel(2, 1, new JLabel("Velocità scorrimento"), sco));
        
        Checkbox griglia = new Checkbox("Griglia", false);
        
        option.add(griglia);
        
        option.add(factory.createPanel(0,0, new JLabel("Objects"), factory.createComboBox("value1", "value2", "value3")));
        
        option.add(factory.createPanel(0,0, new JLabel("Objects1"), factory.createComboBox("value1", "value2", "value3")));
        
        option.add(factory.createPanel(0,0, new JLabel("Objects2"), factory.createComboBox("value1", "value2", "value3")));

        return option;
    }
    
    public static void main(String[] agrv) {
        new GUIEditor();
    }
}
