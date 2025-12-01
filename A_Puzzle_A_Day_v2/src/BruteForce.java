import java.util.*;

public class BruteForce {
    Board modified = new Board();
    Tetrominoes Tetro = new Tetrominoes();
    ArrayList <String> usedSpot = new ArrayList<>();
    int isTheSpotOccupied;

    String finalFigureA;
    String finalFigureB;
    String finalFigureC;
    String finalFigureD;
    String finalFigureE;
    String finalFigureF;
    String finalFigureG;
    String finalFigureH;

    //21217331903201280 different combinations.
    public void bruteforce() {

        modified.board();
        usedSpot.add(modified.date.get("OCT"));
        usedSpot.add(modified.date.get("13"));

        //FigureA_____________________________________
        for (int A = 0; A <= Tetro.figureA.length - 1; A++) {isTheSpotOccupied = 0;
            for (char a : Tetro.figureA[A].toCharArray()) {
                if (!usedSpot.contains("" + a) && ++isTheSpotOccupied == 6) {
                    Tetro.figureA[A].chars().forEach(n -> usedSpot.add("" + (char) n));

                    //FigureB_____________________________________
                    for (int B = 0; B <= Tetro.figureB.length - 1; B++) {isTheSpotOccupied = 0;
                        for (char b : Tetro.figureB[B].toCharArray()) {
                            if (!usedSpot.contains("" + b) && ++isTheSpotOccupied == 5) {
                                Tetro.figureB[B].chars().forEach(n -> usedSpot.add("" + (char) n));

                                //FigureC_____________________________________
                                for (int C = 0; C <= Tetro.figureC.length - 1; C++) {isTheSpotOccupied = 0;
                                    for (char c : Tetro.figureC[C].toCharArray()) {
                                        if (!usedSpot.contains("" + c) && ++isTheSpotOccupied == 5) {
                                            Tetro.figureC[C].chars().forEach(n -> usedSpot.add("" + (char) n));

                                            //FigureD_____________________________________
                                            for (int D = 0; D <= Tetro.figureD.length - 1; D++) {isTheSpotOccupied = 0;
                                                for (char d : Tetro.figureD[D].toCharArray()) {
                                                    if (!usedSpot.contains("" + d) && ++isTheSpotOccupied == 5) {
                                                        Tetro.figureD[D].chars().forEach(n -> usedSpot.add("" + (char) n));

                                                        //FigureE_____________________________________
                                                        for (int E = 0; E <= Tetro.figureE.length - 1; E++) {isTheSpotOccupied = 0;
                                                            for (char e : Tetro.figureE[E].toCharArray()) {
                                                                if (!usedSpot.contains("" + e) && ++isTheSpotOccupied == 5) {
                                                                    Tetro.figureE[E].chars().forEach(n -> usedSpot.add("" + (char) n));

                                                                    //FigureF_____________________________________
                                                                    for (int F = 0; F <= Tetro.figureF.length - 1; F++) {isTheSpotOccupied = 0;
                                                                        for (char f : Tetro.figureF[F].toCharArray()) {
                                                                            if (!usedSpot.contains("" + f) && ++isTheSpotOccupied == 5) {
                                                                                Tetro.figureF[F].chars().forEach(n -> usedSpot.add("" + (char) n));

                                                                                //FigureG_____________________________________
                                                                                for (int G = 0; G <= Tetro.figureG.length - 1; G++) {isTheSpotOccupied = 0;
                                                                                    for (char g : Tetro.figureG[G].toCharArray()) {
                                                                                        if (!usedSpot.contains("" + g) && ++isTheSpotOccupied == 5) {
                                                                                            Tetro.figureG[G].chars().forEach(n -> usedSpot.add("" + (char) n));

                                                                                            //FigureH_____________________________________
                                                                                            for (int H = 0; H <= Tetro.figureH.length - 1; H++) {isTheSpotOccupied = 0;
                                                                                                for (char h : Tetro.figureH[H].toCharArray()) {
                                                                                                    if (!usedSpot.contains("" + h) && ++isTheSpotOccupied == 5) {
                                                                                                        Tetro.figureH[H].chars().forEach(n -> usedSpot.add("" + (char) n));

                                                                                                        if(usedSpot.size()==43){
                                                                                                            finalFigureA = Tetro.figureA[A];
                                                                                                            finalFigureB = Tetro.figureB[B];
                                                                                                            finalFigureC = Tetro.figureC[C];
                                                                                                            finalFigureD = Tetro.figureD[D];
                                                                                                            finalFigureE = Tetro.figureE[E];
                                                                                                            finalFigureF = Tetro.figureF[F];
                                                                                                            finalFigureG = Tetro.figureG[G];
                                                                                                            finalFigureH = Tetro.figureH[H];
                                                                                                            break;
                                                                                                        }

                                                                                                        Tetro.figureH[H].chars().forEach(n -> usedSpot.remove("" + (char) n)); //FigureH
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            Tetro.figureG[G].chars().forEach(n -> usedSpot.remove("" + (char) n)); //FigureG
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Tetro.figureF[F].chars().forEach(n -> usedSpot.remove("" + (char) n)); //FigureF
                                                                            }
                                                                        }
                                                                    }
                                                                    Tetro.figureE[E].chars().forEach(n -> usedSpot.remove("" + (char) n)); //FigureE
                                                                }
                                                            }
                                                        }
                                                        Tetro.figureD[D].chars().forEach(n -> usedSpot.remove("" + (char) n)); //FigureD
                                                    }
                                                }
                                            }
                                            Tetro.figureC[C].chars().forEach(n -> usedSpot.remove("" + (char) n)); //FigureC
                                        }
                                    }
                                }
                                Tetro.figureB[B].chars().forEach(n -> usedSpot.remove("" + (char) n)); //FigureB
                            }
                        }
                    }
                    Tetro.figureA[A].chars().forEach(n -> usedSpot.remove("" + (char) n)); //FigureA
                }
            }
        }
    }
}










