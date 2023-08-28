package com.zzh.fullscreen;

public class Bee extends Flyer implements Award{
	
	public static final int DOUBLE_FIRE=0;//
	public static final int LIFE=1;//
	
	private int xspeed=1;
	private int yspeed=2;
	private int awardType;
	
	public int getType()
	{
		return awardType;
	}

}
