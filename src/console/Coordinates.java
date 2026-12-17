package console;

public class Coordinates {
	private int x;
	private int y;
	
	Coordinates(int x, int y){
		this.x = x;
		this.y = y;
	}
	
	public int getX(){
		return this.x;
	}
	
	public int getY() {
		return this.y;
	}
	
	public String toString() {
		return ("x: "+x+"  y: "+y);
	}
	
	public Coordinates getCoord() {
		return new Coordinates(x,y);
	}
	
	public void setCoord(int x, int y) {
		this.x = x;
		this.y = y;
	}
}
