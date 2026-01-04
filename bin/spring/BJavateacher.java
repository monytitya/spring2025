package spring;
public class BJavateacher extends Atest{

  

    public BJavateacher(String name, String subject){
        super.setName(name);
        super.setSubject(subject);
    }

    @Override
    public void output()
    {
         System.out.println
         ("I'm mony leanning java :" 
         + super.getId() + "name" 
         + super.getName() + "and subject" 
         + super.getSubject());
    }
}
