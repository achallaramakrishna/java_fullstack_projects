package com.training.day4proj;
public class Single {

	private static Single single = null;
	private Single() {
	}

	public static Single getInstance() {
		if(single == null) {
			single = new Single();
		}
		return single;
	}
	
	private int num;

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}
	
	

}
