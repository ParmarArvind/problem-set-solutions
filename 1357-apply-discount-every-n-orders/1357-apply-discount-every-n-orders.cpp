class Cashier {
public:
    unordered_map<int,int>details;

    int N;
    int count;
    int Discount;

    Cashier(int n, int discount, vector<int>& products, vector<int>& prices) {
        N=n;
        Discount=discount;
        count=0;

        for(int i=0;i<products.size();i++)
        {
            details[products[i]]=prices[i];
        }
    }
    
    double getBill(vector<int> product, vector<int> amount) {
        count++;
        bool disocuntOn=false;
        if(count%N==0)
        {
            disocuntOn=true;
        }
        double totalBill=0;

        for(int i=0;i<product.size();i++)
        {
            totalBill += (details[product[i]])*(amount[i]);
        }
        if(disocuntOn) totalBill= totalBill *((100.0-Discount)/100.0);
        return totalBill;
    }
};

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier* obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj->getBill(product,amount);
 */