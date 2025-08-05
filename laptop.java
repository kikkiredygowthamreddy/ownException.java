class ringoException extends Exception{
    public ringoException(String string)
    {
       super(string);
    }
}
public class laptop{
    public static void main(String args[]){
        int i = 20;
        int j = 0;
      //  int nums[] = new int[5];
     //   String Str = null;
        try {
            j = 18/i;
            if(j==0)
            throw new ringoException("i dont want default one");
//System.out.println(Str.length());
//System.out.println(nums[1]);
//System.out.println(nums[6]);
            
        } 
        catch(ringoException e) 
        {
            j = 18/1;
     System.out.println("canndot divide" + e);
        }
   //     catch(ArrayIndexOutOfBoundsException e)
    //    {
     //       System.out.println("stay down in area");
     //   }
        catch(Exception e){
           System.out.println("something went wrong");
      }
        System.out.println(j);
    System.out.println("show it");
    }
}