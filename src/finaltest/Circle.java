package finaltest;

public class Circle {
//    属性：半径和圆周率
    private double radii;
    private final double PI = 3.14;
//    构造方法：
    public Circle(){

    }
    public Circle(double radii){
        this.radii = radii;
    }
    public double getRdadii(){
        return radii;
    }
    public void setRadii(double radii){
        this.radii = radii;
    }
//    行为：计算圆的面积:
    public double getArea(){
        return PI * radii * radii;
    }
//    周长：
    public double getLength(){
        return 2 * PI * radii;
    }


}
