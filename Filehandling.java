public class Filehandling {
    public static void main(String []args){
        int age=21;
        try {
            if(age<18){
                throw new ArithmeticException("Not valid");
            }
            System.out.println("Eligible");
            
        } catch (ArithmeticException e) {
            System.out.println("Exception caught"+e);
        }
        finally{
            System.out.println("Process completed");
        }

    }
}
