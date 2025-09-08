
public class DiscountPrice {

	public void calculateDiscount(double actualprice, double discountPrice){
		double priceAfterDicountExpected = actualprice - (actualprice * (discountPrice/100));
		System.out.println("Actual Price :" +actualprice);
		System.out.println("duscount Price :" +discountPrice);
		System.out.println("priceAfterDicountExpected is :" +priceAfterDicountExpected);
	}
}
