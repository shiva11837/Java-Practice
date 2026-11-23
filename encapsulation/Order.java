package encapsulation;

public class Order {
private int orderid;
private String customername;
private double totalamount;
private String orderstatus;
public Order(String customername,int orderid,double totalamount,String orderstatus) {
	setCustomerName(customername);
	setOrderId(orderid);
	setTotalAmount(totalamount);
	setOrderStatus(orderstatus);
}
public void setCustomerName(String customername){
	this.customername = customername;
}
public void setOrderId(int orderid) {
	this.orderid=orderid;
}
public void setTotalAmount(double totalamount) {
	if(totalamount<0) {
		throw new IllegalArgumentException("total amount cannot be negative");
	}
	this.totalamount=totalamount;
}
public void setOrderStatus(String orderstatus) {
	if(orderstatus!=null&&(orderstatus.equals("pending")||orderstatus.equals("preparing")||orderstatus.equals("cancelled"))) {
	this.orderstatus=orderstatus;
	}else
		throw new IllegalArgumentException("not accepted");
}
public  String getCustomerName() {
	return customername;
}
public int getOrderId() {
	return orderid;
}
public double getTotalAmount() {
	return totalamount;
}
public String getOrderStatus() {
	return orderstatus;
}
}


