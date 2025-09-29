public class Application {
    String[] Stadiums = {'Kingsmead', 'St Georges', 'Wanderers'};
    String[] Batsmen = {'Jaques Kallis', 'Hashim Amla', 'AB De Villers'};
    int[] Scores_at_StGeorge = {3500, 3700, 3900};
    int[] Scores_at_KingsMead = {5000, 3800, 4200};
    int[] Scores_at_Wanderers = {6200, 5000, 5200};
    int[] Total_Runs_B = {0, 0, 0};
    int[] Total_Runs_S = {0, 0, 0};


    Object[][] Scores = new Object[3][3];
    Object[][] Index = new Object[6][2];

    for (int row = 0; row < Index.length; row++) {
        if row < 3{
            Index[row][1] = Stadiums[row];
            Index[row][2] = row;
        } else {
            Index[row][1] = Batsmen[row-3];
            Index[row][2] = row-3;
        }
    }

    for (int row = 0; row < Scores.length; row++) {
        for (int col = 0; col < Scores[row].length; col++) {
            if row == 0 {
                Scores[row][column] = Scores_at_KingsMead[col];
                Total_Runs[col] += Scores_at_KingsMead[col];
                Total_Runs_S[row] += Scores_at_KingsMead[col];
            } elif row == 1{
                Scores[row][column] = Scores_at_StGeorge[col];
                Total_Runs[col] += Scores_at_StGeorge[col];
                Total_Runs_S[row] += Scores_at_StGeorge[col];
            } else {
                Scores[row][column] = Scores_at_Wanderers[col];
                Total_Runs[col] += Scores_at_Wanderers[col];
                Total_Runs_S[row] += Scores_at_Wanderers[col];
            }
        }
    };
    public static void Produce_report () {
        System.out.println("Runs Scored Report \n");
        for (int row = 0; row < Scores.length; row++) {
            for (int col = 0; col < Scores[row].length; col++) {
                System.out.println("Batsman : " + Batsmen[col] "Scored " Scores[row][column] + "at" + Stadiums[row])
        };
        for (int row = 0; row < Total_Runs_B.length; row++) {
            System.out.println("Batsmen " + Batsmen[row] "Scored " + Total_Runs_B[row] + "Total Runs")

        } ;
        for (int row = 0; row < Total_Runs_B.length; row++) {
            System.out.println("Field " + Stadiums[row] "Had " + Total_Runs_S[row] + "Total Runs")

        };
        static int largest = 0;
        static int ref = 0;
        for (int i = 0; i < arr.length; i++) {
            if (Total_Runs_S[i] > largest) {
                largest = Total_Runs_S[i];
                ref = i ;}
        }
        System.out.println(Stadiums[ref] + " had the most runs with " + Total_Runs_S[ref]); 
    }
}