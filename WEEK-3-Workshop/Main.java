
package workshopweek3;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Q1, Q2 and Q3: Encapsulation and Name

        System.out.println("===== Q1-Q3 =====");

        Name n1 = new Name("Yukesh", "Adhikari");

        BICCompetitor c1 = new BICCompetitor(
            101, n1, "Beginner", "Nepal"
        );

        System.out.println("ID: " + c1.getCompetitorID());
        System.out.println("Name: " + c1.getName());
        System.out.println("Level: " + c1.getLevel());
        System.out.println("Country: " + c1.getCountry());

        c1.setCountry("India");
        System.out.println("Updated Country: " + c1.getCountry());


        // Q4: Polymorphism

        System.out.println("\n===== Q4 =====");

        BeginnerCompetitor b1 = new BeginnerCompetitor(
            102, new Name("Ram", "Rai"),
            "Beginner", "Nepal"
        );

        IntermediateCompetitor i1 = new IntermediateCompetitor(
            103, new Name("Hari", "Thapa"),
            "Intermediate", "India"
        );

        AdvancedCompetitor a1 = new AdvancedCompetitor(
            104, new Name("Sita", "Sharma"),
            "Advanced", "Nepal"
        );

        System.out.println("Beginner: " + b1.getOverallScore());
        System.out.println("Intermediate: " + i1.getOverallScore());
        System.out.println("Advanced: " + a1.getOverallScore());


        // Q5: Runtime polymorphism and overloading

        System.out.println("\n===== Q5 =====");

        BICCompetitor c = new AdvancedCompetitor(
            105, new Name("Amit", "Kumar"),
            "Advanced", "Nepal"
        );

        System.out.println("Advanced Score: " + c.getOverallScore());

        double average = c.getOverallScore(70, 80, 90);

        double weighted = c.getOverallScore(
            70, 80, 90, "Advanced"
        );

        System.out.println("Average: " + average);
        System.out.println("Weighted: " + weighted);


        // Q6: Final variable

        System.out.println("\n===== Q6 =====");

        System.out.println("Final ID: " + c.getCompetitorID());

        // c.competitorID = 200;
        // This will cause a compilation error.


        // Q7: Final method

        System.out.println("\n===== Q7 =====");

        CompetitionRules rules = new CompetitionRules();
        rules.displayRules();


        // Q8 and Q9: Upcasting

        System.out.println("\n===== Q8-Q9 =====");

        Competitor archery = new ArcheryCompetitor(
            201, new Name("John", "Smith"), "Nepal"
        );

        System.out.println("Score: " + archery.getOverallScore());

        // Child-specific method cannot be called directly:
        // archery.practiseArchery();


        // Q10: ArrayList and polymorphism

        System.out.println("\n===== Q10 =====");

        ArrayList<Competitor> competitors = new ArrayList<>();

        competitors.add(new ArcheryCompetitor(
            202, new Name("Ram", "Rai"), "Nepal"
        ));

        competitors.add(new EsportsCompetitor(
            203, new Name("Hari", "Shah"), "India", "Valorant"
        ));

        competitors.add(new ShootingCompetitor(
            204, new Name("Amit", "Thapa"), "Nepal"
        ));

        for (Competitor comp : competitors) {
            System.out.println(comp.getFullDetails());
            System.out.println("Score: " + comp.getOverallScore());
        }


        // Q11: Downcasting

        System.out.println("\n===== Q11 =====");

        BICCompetitor advanced = new AdvancedCompetitor(
            301, new Name("Sita", "Rai"),
            "Advanced", "Nepal"
        );

        ((AdvancedCompetitor) advanced).extraTraining();


        // Q12: instanceof and safe downcasting

        System.out.println("\n===== Q12 =====");

        ArrayList<BICCompetitor> list = new ArrayList<>();

        list.add(b1);
        list.add(i1);
        list.add(a1);

        for (BICCompetitor comp : list) {

            if (comp instanceof BeginnerCompetitor) {

                ((BeginnerCompetitor) comp).beginnerTraining();

            }
            else if (comp instanceof IntermediateCompetitor) {

                ((IntermediateCompetitor) comp).intermediateTraining();

            }
            else if (comp instanceof AdvancedCompetitor) {

                ((AdvancedCompetitor) comp).extraTraining();
            }
        }
    }
}
