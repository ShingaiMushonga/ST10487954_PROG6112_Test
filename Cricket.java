

public class Cricket {// Our variable/parameters for the class
    public String STName;
    public int Runs;
    public String batter;

    public void Cricket (String batter, int Runs, String STName) {
        this.batter = batter;
        this.Runs = Runs;
        this.STName = STName;
    }

    public String getStadium() {
        return STName;
    }

    public int getRunsScored() {
        return Runs;
    }
    public String getBatsman() {
        return batter;
    }

    public void changeST(n) {
        this.STName = n;
    }

    public void changeRuns(r) {
        this.Runs = r;
    }
    public void changeBatter(b) {
        public String b;
    }

}

public class CricketRunsScored extends Cricket {
    public String STName;
    public int Runs;
    public String batter;

    public CricketRunsScored (String batter, int Runs, String STName) {
        this.batter = batter;
        this.Runs = Runs;
        this.STName = STName;
    }
    public String printReport {
        System.out.println("ba : " + batter "Scored " Runs + "at" + STName)


    }
}
