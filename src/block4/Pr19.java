package block4;

import common.Student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Pr19 {
    //private static LabClass lab = new LabClass();
    public static void main(String[] args) {
        //innChecker checker = new innChecker();
        //checker.checkInn("11111");

        Scanner scanner = new Scanner(System.in);

        LabClass lab = new LabClass();
        lab.initDict();
        try {
            System.out.println(lab.getStudentByFIO("Ф_Антон_О").getPoints());
        }
        catch (LabClass.StudentNotFoundException e) {
            System.out.println("Not found");
        }
    }


    private static class innChecker {
        HashMap<String, Boolean> innMap = new HashMap<>();
        public innChecker() {
            for (int a=0; a<10; a++) {
                for (int b=0; b<10; b++) {
                    for (int c=0; c<10; c++) {
                        for (int d=0; d<10; d++) {
                            innMap.put(Integer.toString(a)+Integer.toString(b)+Integer.toString(c)+Integer.toString(d), true);
                        }
                    }
                }
            }
        }

        public void checkInn(String key) {
            try {
                if (innMap.get(key)) {
                    System.out.println("yes");
                    return;
                }
                System.out.println("no");
            }
            catch (NullPointerException e) {
                System.out.println("Can't find inn");
            }
        }
    }
}
