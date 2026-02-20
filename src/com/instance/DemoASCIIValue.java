package com.instance;

public class DemoASCIIValue {

	public static void main(String[] args) {
		char ch= 48;
		System.out.println(ch);
		ch=65;
		System.out.println(ch);
		ch=97;
		System.out.println(ch);
		
		//byte b=328;
		byte b =127;
		//short s= 32768;these are not accept
		short s = 32767;
		System.out.println(b);
		System.out.println(s);
        long i= 7892372336l;
//        int a=7892372336; not accpted
        
        
        int a=325;
        byte c=(byte)a;
        System.out.println(c);
        		
	}

}
