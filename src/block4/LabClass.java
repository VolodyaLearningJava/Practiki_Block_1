package block4;


import common.Student;

import java.util.HashMap;

public class LabClass {
    private HashMap<String, Student> studs = new HashMap<>();
    public LabClass() {
        initDict();
    }
    public void initDict() {
        String[] names = {"Антон", "Борис", "Владимир", "Глеб", "Дмитрий"};
        for (int i=0; i<names.length; i++) {
            studs.put("Ф_"+names[i]+"_О", new Student(i, 1, names[i], "Ф", "ПВБО-01-25", "Информатика и вычислительная техника"));
        }
    }

    public Student getStudentByFIO(String fio) throws StudentNotFoundException {
        if (studs.get(fio) == null)
            throw new StudentNotFoundException();
        return studs.get(fio);
    }

    public class StudentNotFoundException extends Exception {
        public StudentNotFoundException(String errorMessage) {
            super(errorMessage);
        }
        public StudentNotFoundException() {
            super();
        }
    }

}