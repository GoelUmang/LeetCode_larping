class Cashier {
    int people = 1;
    int n;
    int discount;
    int[] products;
    int[] prices;
    int[] price_lookup;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.prices = prices;
        this.products = products;
        //product [i] is the ith product with price[i] price.
        //product ID -> price.
        price_lookup = new int[201];
        for(int i = 0 ; i < products.length ; i++ ){
            price_lookup[products[i]] = prices[i];
        }

    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        //product [i] is key here 
        for(int i = 0; i < product.length; i++){
            bill += price_lookup[product[i]] * amount[i];
        }
        if(people % n == 0){
            bill = bill * ((100.0 - discount) / 100.0);
        }
        people++;
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */