public class StudentPercentage {
    static int marks1 = 78;
    static int marks2 = 85;
    static int marks3 = 90;
    public static int total(){
        int total = marks1+marks2+marks3;
        System.out.println("Total Marks"+ total);
        return total;
    }
    public static int percentage(){
        int b = total();
        System.out.println("Out of 300" +"/"+ b);
        return b;
    }
    public static void main(String [] args){
        System.out.println(percentage());
    }
}
