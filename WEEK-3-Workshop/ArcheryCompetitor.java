
package workshopweek3;

public class ArcheryCompetitor extends Competitor {

    public ArcheryCompetitor(int id, Name name, String country) {
        super(id, name, country);
    }

    @Override
    public double getOverallScore() {
        return 85;
    }

    public void practiseArchery() {
        System.out.println("Practising archery");
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() +
               ", Sport: Archery";
    }
}
