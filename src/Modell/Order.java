
package Modell;

import javax.swing.*;
import java.util.ArrayList;

public class Order
{
    private ArrayList<Product> ListProduct;
    private ArrayList<Integer> AmountUserList;
    private double PriceTotalt;
    private int CustomID;


    public Order()
    {
        ListProduct = new ArrayList<>();
        AmountUserList = new ArrayList<>();
    }

    public void addProduct(ToppingChoice product, int quantity)
    {
        int location = -1;
        boolean isNewProduct = true;

        for (int i = 0; i < ListProduct.size(); i++) {
            if(ListProduct.get(i).getName().equalsIgnoreCase(product.getName())) {
                location = i;
                isNewProduct = false;
                break;
            }
        }

        if(isNewProduct)
        {
            ListProduct.add(product);
            AmountUserList.add(quantity);
        }
        else
        {
            int currentQuantity = AmountUserList.get(location) + quantity;
            AmountUserList.set(location, currentQuantity); // Update the quantity
        }

    }

    public String[] getProductList()
    {
        String[] productListArray = new String[ListProduct.size()];
        for (int i = 0; i < ListProduct.size(); i++)
        {
            productListArray[i] = ListProduct.get(i).toString() + " Antal: " + AmountUserList.get(i);
        }
        return productListArray;
    }

    public double calculateAmount()
    {
        PriceTotalt = 0;
        for (int i = 0; i < ListProduct.size(); i++)
        {
            PriceTotalt = PriceTotalt + (ListProduct.get(i).PizzaPrice * AmountUserList.get(i));
        }
        return PriceTotalt;
    }

    public void deleteAmount(int index, int Amount)
    {
        if (index > -1 && index < ListProduct.size())
        {
            int actualAmount = AmountUserList.get(index);
            actualAmount -= Amount;
            AmountUserList.set(index, actualAmount);

            if(actualAmount < 1)
            {
                ListProduct.remove(index);
                AmountUserList.remove(index);
            }
        }
    }


    public void setID(int id)
    {
        this.CustomID = id;
    }

    public String getKvitto()
    {

        String Kvitto = "";
        Kvitto += "Ditt Order Nr: " + CustomID + "\n";

        for (int i = 0; i < ListProduct.size(); i++)
        {
            Kvitto += ListProduct.get(i).toString() + "Antal: " + AmountUserList.get(i) + "\n";
        }

        Kvitto += "Totala Kostnad: " + calculateAmount() + "\n";

        return Kvitto;
    }

    @Override
    public String toString() {
        return "Beställning Nr: #" + CustomID;
    }
}

