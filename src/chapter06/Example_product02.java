package chapter06;

public class Example_product02 {
	
	String name;
	int price;
	float discountRate=0.1f;
	/*
	public Example_product02() {
		
	}
	
	public Example_product02(String name, int price) {
		this.name = name;
		this.price = price;
		
	}
	
	
	public Example_product02(String name, int price, float discountRate) {
		this.name = name;
		this.price = price;
		this.discountRate = discountRate;
	}
	
	public void showInfo() {
		System.out.println("상품명: " + name + " | 원가: " + price + " | 할인율: " + discountRate);
		
	}*/

	//귤쌤 풀이
	public Example_product02(String name, int price, float discountRate) {
		this.name = name;
		this.price = price;
		this.discountRate = discountRate;
	}
	
	public Example_product02() {
		
	}
	
	public Example_product02(String name, int price) {
		this.name = name;
		this.price = price;
	}
	
	// 할인된 가격 계산
	public int getDiscountPrice() {
		return (int)(price - (price * discountRate));
	}
	
	// 정보 출력
	public void showInfo() {
		System.out.println("상품명: " + name + " | 원가: " + price + " | 할인율: " + discountRate + "| 할인된 가격: " + getDiscountPrice());
	}
	
}
