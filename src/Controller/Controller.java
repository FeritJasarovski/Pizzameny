
package Controller;

import java.util.ArrayList;
import Modell.Order;
import Modell.PizzaMeny;
import View.GUI;
import Modell.ToppingChoice;




public class Controller
{
    private PizzaMeny Pizza;
    private Order Ord;
    private GUI VarGUI;


    public Controller()
    {
        Pizza = new PizzaMeny();
        VarGUI = new GUI(this);
        Ord = new Order();

        updateLists();
    }



    public void addProduct(int i, int ammount)
    {
        ToppingChoice pizza = Pizza.getPizzaInList(i);
        Ord.addProduct(pizza, ammount);

        updateLists();
    }





    public void removeProduct(int index, int quantity)
    {
        Ord.deleteAmount(index, quantity);
        updateLists();
    }





    public boolean Check()
    {
        boolean orderValid = false;
        if(Ord.getProductList().length > 0)
        {
            Pizza.addOrder(Ord);
            Ord = new Order(); // Reset order
            orderValid = true;
        }

        updateLists();

        return orderValid;
    }





    public String[] getPizzaAlt()
    {
        ArrayList<ToppingChoice> pizzaList = Pizza.getPizzaAlt();
        String[] pizzaStringArray = new String[pizzaList.size()];

        for (int i = 0; i < pizzaStringArray.length; i++)
        {
            pizzaStringArray[i] = pizzaList.get(i).toString();
        }

        return pizzaStringArray;
    }


    public String[] getCartItems()
    {
        return Ord.getProductList();
    }



    public String[] getOrderList()
    {
        ArrayList<Order> orderList = Pizza.getOrderList();
        String[] orderStringArray = new String[orderList.size()];

        for (int b = 0; b < orderStringArray.length; b++)
        {
            orderStringArray[b] = orderList.get(b).toString();
        }

        return orderStringArray;
    }


    private void updateLists()
    {
        VarGUI.updateProductList(getPizzaAlt());
        VarGUI.updateCartList(getCartItems());
        VarGUI.updateTotal(Ord.calculateAmount());

        if(Pizza.getOrderList().size() > 0)
            VarGUI.updateOrderList(getOrderList());
    }



    public String viewOrder(int i)
    {
        if(Pizza.getOrderList().size() > 0)
        {
            Order receipt = Pizza.getOrder(i);
            return receipt.getKvitto();
        }
        else
        {
            return null;
        }
    }
}

