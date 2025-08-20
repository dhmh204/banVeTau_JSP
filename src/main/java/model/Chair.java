package model;

public class Chair {
	private int ChairNum; 
	private String TypeChair;
	public int getChairNum() {
		return ChairNum;
	}
	public void setChairNum(int chairNum) {
		ChairNum = chairNum;
	}
	public String getTypeChair() {
		return TypeChair;
	}
	public void setTypeChair(String typeChair) {
		TypeChair = typeChair;
	}
	public Chair(int chairNum, String typeChair) {
		super();
		ChairNum = chairNum;
		TypeChair = typeChair;
	}
	public Chair() {
		super();
	}
	public Chair(int chairNum) {
		super();
		ChairNum = chairNum;
	}

	
	
}
