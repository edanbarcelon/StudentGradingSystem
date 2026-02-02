public class Student {
    public String id;	//member variable//
    public String name;
    public boolean enrolled;

    Student(String id, String name){
        this.id = id;
        this.name = name;
        this.enrolled = false;
        }

        public void enroll(){
            enrolled = true;
        }

        public String getIdentity(){
            return "I am a Student class. ID: " + id + ", Name: " + name + " Enrolled: " + enrolled;
        }
    }