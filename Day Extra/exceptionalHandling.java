public class exceptionalHandling {
    public class Test { 
try{
            int c = a/b;
            return c;
        }
        catch(Exception e) {
            System.out.println("Exception caught");
        }
        finally{
             System.out.println("Finally block executed");
        }

    }

    public static void main(String[] args) {
        Test t = new Test();
        t.divide(10, 0);
        System.out.println(t);
}
}