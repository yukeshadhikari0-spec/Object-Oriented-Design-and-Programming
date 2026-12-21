
package workshopweek3;

public class AdvancedCompetitor extends BICCompetitor {

    public AdvancedCompetitor(int id, Name name,
                              String level, String country) {
        super(id, name, level, country);
    }

    @Override
    public double getOverallScore() {
        return 90;
    }

    public void extraTraining() {
        System.out.println("Advanced extra training session");
    }
}

