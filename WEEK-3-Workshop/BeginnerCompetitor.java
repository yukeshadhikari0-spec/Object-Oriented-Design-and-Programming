
package workshopweek3;

public class BeginnerCompetitor extends BICCompetitor {

    public BeginnerCompetitor(int id, Name name,
                              String level, String country) {
        super(id, name, level, country);
    }

    @Override
    public double getOverallScore() {
        return 60;
    }

    public void beginnerTraining() {
        System.out.println("Beginner training session");
    }
}
