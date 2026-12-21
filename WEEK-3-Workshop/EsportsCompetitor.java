
package workshopweek3;

public class EsportsCompetitor extends Competitor {

    private String gamePlayed;

    public EsportsCompetitor(int id, Name name,
                             String country, String gamePlayed) {

        super(id, name, country);
        this.gamePlayed = gamePlayed;
    }

    @Override
    public double getOverallScore() {
        return 88;
    }

    public String getGamePlayed() {
        return gamePlayed;
    }

    public void playGame() {
        System.out.println("Playing " + gamePlayed);
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() +
               ", Game: " + gamePlayed;
    }
}
