
class Examination {

    double calculateResult() {
        return 0;
    }

    static void display() {
        System.out.println("Base class static method");
    }
}

class TheoryExamination extends Examination {

    double calculateResult() {
        double written = 80;
        double internal = 90;

        double result = (written * 0.8) + (internal * 0.2);

        System.out.println("Theory Examination Result: " + result);
        return result;
    }

    static void display() {
        System.out.println("Theory static method");
    }
}

class PracticalExamination extends Examination {

    double calculateResult() {
        double practical = 90;
        double viva = 80;

        double result = (practical * 0.6) + (viva * 0.4);

        System.out.println("Practical Examination Result: " + result);
        return result;
    }
}

class ProjectExamination extends Examination {

    double calculateResult() {
        double project = 85;
        double presentation = 90;

        double result = (project * 0.7) + (presentation * 0.3);

        System.out.println("Project Examination Result: " + result);
        return result;
    }
}

public class Exam {

    public static void main(String[] args) {

        Examination e[] = new Examination[3];

        e[0] = new TheoryExamination();
        e[1] = new PracticalExamination();
        e[2] = new ProjectExamination();

        for (int i = 0; i < e.length; i++) {
            e[i].calculateResult();
        }

        System.out.println();

        Examination obj = new TheoryExamination();

        obj.display();
        TheoryExamination.display();
    }
}
