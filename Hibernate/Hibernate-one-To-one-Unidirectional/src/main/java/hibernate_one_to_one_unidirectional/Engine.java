package hibernate_one_to_one_unidirectional;

import javax.persistence.Entity;
import javax.persistence.Id;
// alt+shift+s = for getter and setter 
@Entity
public class Engine {

	@Id
	private int eid;
	private String type;
	private double cc;
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public double getCc() {
		return cc;
	}
	public void setCc(double cc) {
		this.cc = cc;
	}
	
	
}
