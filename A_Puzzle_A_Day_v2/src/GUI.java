import javax.swing.*;
import java.awt.*; //Squares
import java.util.HashMap;

public class GUI {

    BruteForce b = new BruteForce();

    public void canvas() {
        JFrame window = new JFrame("A Puzzle A Day");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(405, 405);

        b.bruteforce();
        HashMap<Character, Color> Figures = new HashMap<>();

        for(char A : b.finalFigureA.toCharArray()){
            Figures.put(A,Color.BLACK); }

        for(char B : b.finalFigureB.toCharArray()){
            Figures.put(B,Color.GRAY); }

        for(char C : b.finalFigureC.toCharArray()){
            Figures.put(C,Color.BLUE); }

        for(char D : b.finalFigureD.toCharArray()){
            Figures.put(D,Color.YELLOW); }

        for(char E : b.finalFigureE.toCharArray()){
            Figures.put(E,Color.GREEN); }

        for(char F : b.finalFigureF.toCharArray()){
            Figures.put(F,Color.RED); }

        for(char G : b.finalFigureG.toCharArray()){
            Figures.put(G,Color.PINK); }

        for(char H : b.finalFigureH.toCharArray()){
            Figures.put(H,Color.ORANGE); }

        for(char H : b.finalFigureH.toCharArray()){
            Figures.put(H,Color.ORANGE); }

        Figures.put(b.usedSpot.get(0).charAt(0),Color.WHITE);
        Figures.put(b.usedSpot.get(1).charAt(0),Color.WHITE);


        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Figures.get('+')); g.fillRect(getWidth()/9, getHeight()/9, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('-')); g.fillRect(getWidth()*2/9, getHeight()/9, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('*')); g.fillRect(getWidth()*3/9, getHeight()/9, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('/')); g.fillRect(getWidth()*4/9, getHeight()/9, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('^')); g.fillRect(getWidth()*5/9, getHeight()/9, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('¨')); g.fillRect(getWidth()*6/9, getHeight()/9, getWidth()/9, getHeight()/9);

                g.setColor(Figures.get('=')); g.fillRect(getWidth()/9, getHeight()/9*2, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('!')); g.fillRect(getWidth()*2/9, getHeight()/9*2, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('?')); g.fillRect(getWidth()*3/9, getHeight()/9*2, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('@')); g.fillRect(getWidth()*4/9, getHeight()/9*2, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('€')); g.fillRect(getWidth()*5/9, getHeight()/9*2, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('%')); g.fillRect(getWidth()*6/9, getHeight()/9*2, getWidth()/9, getHeight()/9);

                g.setColor(Figures.get('A')); g.fillRect(getWidth()/9, getHeight()/9*3, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('a')); g.fillRect(getWidth()*2/9, getHeight()/9*3, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('B')); g.fillRect(getWidth()*3/9, getHeight()/9*3, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('b')); g.fillRect(getWidth()*4/9, getHeight()/9*3, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('C')); g.fillRect(getWidth()*5/9, getHeight()/9*3, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('c')); g.fillRect(getWidth()*6/9, getHeight()/9*3, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('D')); g.fillRect(getWidth()*7/9, getHeight()/9*3, getWidth()/9, getHeight()/9);

                g.setColor(Figures.get('d')); g.fillRect(getWidth()/9, getHeight()/9*4, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('E')); g.fillRect(getWidth()*2/9, getHeight()/9*4, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('e')); g.fillRect(getWidth()*3/9, getHeight()/9*4, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('F')); g.fillRect(getWidth()*4/9, getHeight()/9*4, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('f')); g.fillRect(getWidth()*5/9, getHeight()/9*4, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('G')); g.fillRect(getWidth()*6/9, getHeight()/9*4, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('g')); g.fillRect(getWidth()*7/9, getHeight()/9*4, getWidth()/9, getHeight()/9);

                g.setColor(Figures.get('H')); g.fillRect(getWidth()/9, getHeight()/9*5, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('h')); g.fillRect(getWidth()*2/9, getHeight()/9*5, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('I')); g.fillRect(getWidth()*3/9, getHeight()/9*5, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('i')); g.fillRect(getWidth()*4/9, getHeight()/9*5, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('J')); g.fillRect(getWidth()*5/9, getHeight()/9*5, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('j')); g.fillRect(getWidth()*6/9, getHeight()/9*5, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('K')); g.fillRect(getWidth()*7/9, getHeight()/9*5, getWidth()/9, getHeight()/9);

                g.setColor(Figures.get('k')); g.fillRect(getWidth()/9, getHeight()/9*6, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('L')); g.fillRect(getWidth()*2/9, getHeight()/9*6, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('l')); g.fillRect(getWidth()*3/9, getHeight()/9*6, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('M')); g.fillRect(getWidth()*4/9, getHeight()/9*6, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('m')); g.fillRect(getWidth()*5/9, getHeight()/9*6, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('N')); g.fillRect(getWidth()*6/9, getHeight()/9*6, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('n')); g.fillRect(getWidth()*7/9, getHeight()/9*6, getWidth()/9, getHeight()/9);

                g.setColor(Figures.get('O')); g.fillRect(getWidth()/9, getHeight()/9*7, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('o')); g.fillRect(getWidth()*2/9, getHeight()/9*7, getWidth()/9, getHeight()/9);
                g.setColor(Figures.get('P')); g.fillRect(getWidth()*3/9, getHeight()/9*7, getWidth()/9, getHeight()/9);
            }
        };
        window.add(panel);
        window.setVisible(true);
    }
}
