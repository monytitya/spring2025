package spring;
public abstract class Atest {
    private int id;
    private String name;
    private String subject;


    public int getId(){
        return this.id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getSubject(){
        return this.subject;
    }

    public void setSubject(String subject){
        this.subject = subject;
    }

    public abstract void output();
    public static void main(String[] args) {
      BJavateacher  javateacher  = new BJavateacher("KIKI","Java");
      javateacher.output();
    }
}