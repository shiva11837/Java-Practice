package encapsulation;

public class Recharge {
	private String mobilenum;
	private String opname;
	private double amo;
public Recharge(String mobilenum,String opname,double amo){
	setMobileNum(mobilenum);
	setOpName(opname);
	setAmo(amo);
}
public void setMobileNum(String mobilenum) {
	if(mobilenum == null ||!mobilenum.matches("\\d{10}") ) {
		throw new IllegalArgumentException("Mobile number must contain exactly 10 digits");
	}
	this.mobilenum = mobilenum;
}
public void setOpName(String opname) {
    if (opname == null || opname.isBlank()) {
        throw new IllegalArgumentException("Operator name is required");
    }
    this.opname = opname;
}

public void setAmo(double amo) {
    if (amo < 10) {
        throw new IllegalArgumentException("Recharge amount must be at least Rs. 10");
    }
    this.amo = amo;
}
public String getMobileNum() {
	return mobilenum;
}
public String getOpName(){
	return opname;
}
public double getAmo() {
	return amo;
}
}