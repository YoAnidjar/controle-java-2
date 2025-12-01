import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int choix = 0;
        do
        {
            do
            {
                System.out.println("1 : Exercice 1");
                System.out.println("2 : Exercice 2");
                System.out.println("0 : Quitter le programme");
                System.out.print("Votre choix : ");
                choix = input.nextInt();

            }while(choix < 0 || choix > 2);

            switch(choix)
            {
                case 1 :
                    // Ne pas effacer cette ligne
                    int[] tabExo1 = new int[5];

                    // A vous de jouer
                    int somme = 0;
                    boolean contientUn = false;

                    System.out.print("Contenu du tableau : ");


                    for (int i = 0; i < tabExo1.length; i++)
                    {
                        tabExo1[i] = (int)(Math.random() * 6) + 1;

                        somme += tabExo1[i];

                        if (tabExo1[i] == 1)
                        {
                            contientUn = true;
                        }

                        System.out.print(tabExo1[i] + " - ");
                    }
                    System.out.println();

                    System.out.println("Somme du tableau : " + somme);


                    if (somme >= 18 && !contientUn)
                    {
                        System.out.println("Partie gagnée");
                    }
                    else
                    {
                        System.out.println("Partie perdue");
                    }




            break;
                case 2 :
                    // Ne pas effacer cette ligne
                    int[] scoresPossibles = new int[]{0,15,30,40};

                    // Voici des exemples de parties que vous pourrez tester
                    //String[] partie = new String[]{"A","B","B","A","A","A"};
                    String[] partie = new String[]{"A","B","B","A","A","B","A","B","B","A","B","B"};
                    //String[] partie = new String[]{"B","B","B","B"};
                    //String[] partie = new String[]{"B","B","A","A","A","B","A","B","A","A"};

                    // A vous de jouer


                    int scoreA = 0;
                    int scoreB = 0;


                    for (int i = 0; i < partie.length; i++)
                    {
                        System.out.print(partie[i] + " - ");
                    }

                    System.out.println("");

                    boolean jeuTermine = false;


                    for (String gagnant : partie)
                    {

                        if (jeuTermine) break;

                        if (gagnant.equals("A"))
                        {
                            scoreA++;
                        } else {
                            scoreB++;
                        }


                        if (scoreA >= 3 && scoreB >= 3)
                        {

                            if (scoreA == scoreB)
                            {
                                if (scoreA == 3) {
                                    System.out.println("40 / 40");
                                }
                                else
                                {
                                    System.out.println("Egalité");
                                }
                            }

                            else if (scoreA == scoreB + 1)
                            {
                                System.out.println("Avantage A");
                            }

                            else if (scoreB == scoreA + 1)
                            {
                                System.out.println("Avantage B");
                            }

                            else if (scoreA >= scoreB + 2)
                            {
                                System.out.println("Le joueur A a gagné");
                                jeuTermine = true;
                            }

                            else if (scoreB >= scoreA + 2)
                            {
                                System.out.println("Le joueur B a gagné");
                                jeuTermine = true;
                            }
                        }


                        else if (scoreA > 3) {
                            System.out.println("Le joueur A a gagné");
                            jeuTermine = true;
                        }
                        else if (scoreB > 3)
                        {
                            System.out.println("Le joueur B a gagné");
                            jeuTermine = true;
                        }


                        else
                        {
                            System.out.println(scoresPossibles[scoreA] + " / " + scoresPossibles[scoreB]);
                        }
                    }


                    System.out.println();
                    break;
                case 0 :
                    System.out.println("FIN DU PROGRAMME");
                    break;
            }
        }while(choix!=0);
    }
}
