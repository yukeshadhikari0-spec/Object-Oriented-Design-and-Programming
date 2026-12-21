
package workshopweek3;

public class BICCompetitor {

    private final int competitorID;
    private Name name;
    private String level;
    private String country;

    public BICCompetitor(int competitorID, Name name,
                         String level, String country) {

        if (competitorID < 0) {
            throw new IllegalArgumentException("Invalid ID");
        }

        this.competitorID = competitorID;
        this.name = name;
        setLevel(level);
        this.country = country;
    }

    public int getCompetitorID() {
        return competitorID;
    }

    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        if (level.equals("Beginner") ||
            level.equals("Intermediate") ||
            level.equals("Advanced")) {
            this.level = level;
        } else {
            throw new IllegalArgumentException("Invalid level");
        }
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getOverallScore() {
        return 0;
    }

    public double getOverallScore(double s1, double s2, double s3) {
        return (s1 + s2 + s3) / 3;
    }

    public double getOverallScore(double s1, double s2,
                                  double s3, String level) {

        double average = getOverallScore(s1, s2, s3);

        if (level.equals("Beginner")) {
            return average * 0.6;
        } else if (level.equals("Intermediate")) {
            return average * 0.8;
        } else {
            return average;
        }
    }
}


        