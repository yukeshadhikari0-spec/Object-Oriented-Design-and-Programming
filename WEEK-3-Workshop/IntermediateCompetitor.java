
package workshopweek3;

public class IntermediateCompetitor extends BICCompetitor {

    public IntermediateCompetitor(int id, Name name,
                                  String level, String country) {
        super(id, name, level, country);
    }

    @Override
    public double getOverallScore() {
        return 75;
    }

    public void intermediateTraining() {
        System.out.println("Intermediate training session");
    }
}


