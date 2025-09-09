public class Person {
   String []name = new String[5];

   public String addName(){
   for (int i = 0; i < name.length; i++) {
       name[i] = "Person" + (i + 1);
   }
    return name[0];
   
   }
}
