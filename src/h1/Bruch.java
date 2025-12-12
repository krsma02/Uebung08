package h1;

public class Bruch {
	public int zaehler, nenner;
	
	public Bruch(int zaehler, int nenner) {
		this.zaehler = zaehler;
		this.nenner = nenner;
	}
	
	private int ggT(int x, int y) {
		if (y == 0) return x;
		return ggT(y, x%y);
	}
	
	public void shorten() {
		if (ggT(this.zaehler, this.nenner)!= 1) {
			int ggt = ggT(this.zaehler, this.nenner);
			this.zaehler /= ggt;
			this.nenner /= ggt;
		} 
	}
	
	public boolean hasSameValueAs(Bruch b) {
		if(this.zaehler * b.nenner == this.nenner * b.zaehler) {
			return true;
		}
		return false;
	}
}
