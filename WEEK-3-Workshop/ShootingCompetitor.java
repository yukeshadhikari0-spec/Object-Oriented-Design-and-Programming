
package workshopweek3;

public class ShootingCompetitor extends Competitor {

    public ShootingCompetitor(int id, Name name, String country) {
        super(id, name, country);
    }

    @Override
    public double getOverallScore() {
        return 92;
    }

    public void practiseShooting() {
        System.out.println("Practising shooting");
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() +
               ", Sport: Shooting";
    }
}


