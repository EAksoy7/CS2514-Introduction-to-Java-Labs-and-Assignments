import java.util.Scanner;

public class Main {

    static void part3(){
        class Circle{
            double radius;
            String colour;

            public Circle(){
                this.radius = 1.0;
                this.colour = "Red";
            }

            public Circle(double radius){
                this.radius = radius;
                colour = "Red";
            }

            public Circle(double radius, String colour){
                this.radius = radius;
                this.colour = colour;
            }

            public double getRadius() {
                return radius;
            }

            public void setRadius(double radius) {
                this.radius = radius;
            }

            public String getColour() {
                return colour;
            }

            public void setColour(String colour) {
                this.colour = colour;
            }

            public double getArea(){
                int pi = 3;

                return Math.PI * (this.radius * this.radius);
            }

            public String toString() {
                return "Circle[" +
                        "radius=" + radius +
                        ",colour="+ colour +
                        ']';
            }
        }

        class Cylinder extends Circle{
            double height;

            public Cylinder(){
                super();
                this.height = 1.0;
            }

            public Cylinder(double radius){
                super(radius);
            }

            public Cylinder(double radius, double height){
                super(radius);
                this.height = height;
            }

            public Cylinder(double radius, double height, String colour){
                super(radius, colour);
                this.height = height;
            }

            public double getHeight() {
                return height;
            }

            public void setHeight(double height) {
                this.height = height;
            }

            public double getArea(){
                return (2 * Math.PI) * radius * height + (2 * super.getArea());
            }

            public double getVolume(){
                return super.getArea() * height;
            }
        }

        Circle circ1 = new Circle();
        Circle circ2 = new Circle(5.0);
        Circle circ3 = new Circle(10.0, "Green");
        //System.out.println(circ1);
        //System.out.println(circ2);
        System.out.println(circ3.getArea());

        Cylinder cyl = new Cylinder();
        System.out.println(cyl.colour);

        Cylinder cyl1 = new Cylinder(2.0, 10.0, "Brown");
        System.out.println(cyl1.getVolume());
        System.out.println(cyl1.getArea());

    }
    static void exam(){
        Scanner scan = new Scanner(System.in);
        float[][] td = new float[3][12], tc = new float[3][12], tavg = new float[3][12];
        int i, j, year = 2021;

        for(i = 0; i < td.length; i++){
            System.out.println("Getting temperature data for Dublin in " + (year + i));
            for(j = 0; j < td[0].length; j++){
                System.out.println("Please enter temperature data: ");
                td[i][j] = scan.nextInt();
            }
        }

        for(i = 0; i < tc.length; i++){
            System.out.println("Getting temperature data for Cork in " + (year + i));
            for(j = 0; j < tc[0].length; j++){
                System.out.println("Please enter temperature data: ");
                tc[i][j] = scan.nextInt();
            }
        }

        System.out.println("Calculating averages");
        for(i = 0; i < tavg.length; i++){
            for(j = 0; j < tavg[0].length; j++){
                tavg[i][j] = (tc[i][j] + td[i][j]) / 2;
            }
        }

        for(i = 0; i < tavg.length; i++){
            System.out.println((year + i) + " ");
            for(j = 0; j < tavg[0].length; j++){
                System.out.print(tavg[i][j] + " | ");
            }
            System.out.println(); // Newline between years
        }

    }


    public static void main(String[] args) {
        part3();
        exam();
    }
}