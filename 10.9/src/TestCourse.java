public class TestCourse {
    public static void main (String[] args){
        Course course=new Course("java programming");
        course.addStudent("ali");
        course.addStudent("ayse");
        course.addStudent("mehmet");

        course.dropStudent("ayse");

        String[] students=course.getStudents();

        for (int i=0;i<students.length;i++){
            System.out.println(students[i]);
        }





    }


}
