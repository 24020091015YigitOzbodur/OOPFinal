public class TestCourse {
    public static  void main(String[] args){


        Course course=new Course("Java Programming");

            course.addStudent("ishak");
            course.addStudent("Ahmet");
            course.addStudent("yigit");

            System.out.println("Ogrenci Sayisi: "+course.getNumberOfStudents());

            course.removeStudent("ishak");
            System.out.println("Ogrenci sayisi (silmeden sonra): "+course.getNumberOfStudents());

            System.out.println("Öğrenciler: ");
            for (String s:course.getStudents()){
                System.out.println(s);
            }

        }
    }
