import java.util.ArrayList;

class Student{
    String id;
    String name;
    Student(String id, String name){
        this.id=id;
        this.name=name;
    }

    public String toString(){
        String result = this.id + " : " + this.name;
        return result;
    }
}
public class Main {
    public static void main(String[] args){
        Database db = Database.getDB();
        Student ayush = new Student("101", "ayush");
        Student kumar = new Student("102", "kumar");
        Student akhil = new Student("103", "akhil");
        db.addData(ayush.name, ayush);
        db.addData(kumar.name, kumar);
        db.addData(akhil.name, akhil);

        db.printAllData();

        ArrayList<Object>matches = db.getAllMatchesByKey("^[aA].*$");
        
        matches.forEach(obj ->{
            System.out.println(((Student)obj).toString());
        });
    }
}
