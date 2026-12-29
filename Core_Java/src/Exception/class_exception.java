package Exception;

public class class_exception {
    public void erro_class_exception(){
        try {
            Object o = new Object();
            //type casting the object o to String which give the classcasted exception
            //becasuse we type cast an parent type to its child type.

            String s =(String) o;
            System.out.println(s);
        } catch (Exception e) {
           System.out.println(e);
        }

    }

    public void fix_erro_class_exception() {
    try {
        String s = "GFG";
        Object o = (Object)s ;
        //Object class is parent class of every class Hence exception doesnt occur
        System.out.println(o);

    } catch (Exception e) {
        System.out.println(e);
    }
    }
}
