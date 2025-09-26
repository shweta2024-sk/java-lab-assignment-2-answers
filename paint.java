package LabAssignment2;

public class paint {

	
protected  int x,y;
public paint() {
     this.x=0;
     this.y=0;
}
public paint(int x,int y) {
	this.x=x;
	this.y=y;
}
void display() {
	System.out.println("paint coordinate:"+x+" "+y);
}
public static class Colorpaint extends paint{
	private String color;
	public Colorpaint(int x,int y,String color) {
		super(x, y);
		this.color=color;
	}
	
	@Override
	public void display() {
		System.out.println("color paint coordinate:"+x+","+y+"Color:"+ color);
		
	}
	}
public static class paint3D extends paint{
	private int z;
	public paint3D(int x,int y,int z) {
		super(x,y);
		this.z=z;
	}
	@Override 
	public void display() {
		System.out.println("paint 3D coordinate:"+x+", "+y+" ,"+z);
	}
	public static void main(String[] args){
		paint p=new paint(7,14);
		 p.display();
		 Colorpaint cp=new Colorpaint(7,14,"blue");
		 cp.display();
		 paint3D p3D=new paint3D(2,4,6);
		 p3D.display();
	}
}
}
