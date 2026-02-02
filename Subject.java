public class Subject{
        public String code;
        public String title;
        public boolean registered;

        private Grade grade;

        Subject(String code, String title){
            this.code = code;
            this.title = title;
            this.registered = false;
            this.grade = new Grade(0);
        }

        public void register(){
            registered = true;
        }

        public String getIdentity(){
            return "I am the Subject class. I am the specific area of study that students learn about as part of their education.\n" + " Code: " + code + ", Title: " + title  + ", Registered: " + registered;
        }
        public String getGradeIdentity(){
            return grade.getIdentity();
        }
    }