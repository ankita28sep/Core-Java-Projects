package basicProject;

public class Addition {
	double addTwo(double a,double b) {
		double sum=a+b;
		
		return sum;
	}
	double avgTwo(double a,double b) {
		double p=this.addTwo(a, b);
		System.out.println("sum is:"+p);
		double v=p/2;
		return v;
	}
	void discountTwo(double a,double b) {
		double p=this.avgTwo(a, b);
		System.out.println("average is:"+p);
		double v=p*10/100;
		System.out.println("discount is : "+v);
	}
}
