
package Modell;

import java.util.ArrayList;

public class PizzaMeny
{
    private ArrayList<Order> bestListan;
    private ArrayList<ToppingChoice> menuListan;


    private int IDCounter = 0;

    public PizzaMeny()
    {
        pizzaUGN();
    }

    private void pizzaUGN()
    {
        menuListan = new ArrayList<>();
        bestListan = new ArrayList<>();

        ToppingChoice Vesuvio = new ToppingChoice("Godapizza", 60);
        Vesuvio.addToppings(Toppings.Mozzarella);
        Vesuvio.addToppings(Toppings.Tomatsås);
        Vesuvio.addToppings(Toppings.Champinjoner);
        Vesuvio.addToppings(Toppings.Mozzarella);


        ToppingChoice Kebabpizza = new ToppingChoice("Kebabpizza", 44);
        Kebabpizza.addToppings(Toppings.Kebab);
        Kebabpizza.addToppings(Toppings.Ost);
        Kebabpizza.addToppings(Toppings.Tomatsås);


        ToppingChoice Kycklingpizza = new ToppingChoice("Kycklingpizza", 99);
        Kycklingpizza.addToppings(Toppings.Kyckling);
        Kycklingpizza.addToppings(Toppings.Ost);
        Kycklingpizza.addToppings(Toppings.Tomatsås);

        ToppingChoice Margherita = new ToppingChoice("Margarita", 30);
        Margherita.addToppings(Toppings.Ost);
        Margherita.addToppings(Toppings.Tomatsås);

        ToppingChoice Ohyeah = new ToppingChoice("oh Yeah Specialare", 80);
        Ohyeah.addToppings(Toppings.Tomatsås);
        Ohyeah.addToppings(Toppings.Skinka);



        ToppingChoice Malmo = new ToppingChoice("malmö special", 150);
        Malmo.addToppings(Toppings.Räkor);
        Malmo.addToppings(Toppings.Skinka);
        Malmo.addToppings(Toppings.Kebab);


        ToppingChoice Tonis_pizza = new ToppingChoice("Tonis tonfisk pizza", 40);
        Tonis_pizza.addToppings(Toppings.Räkor);
        Tonis_pizza.addToppings(Toppings.tonfisk);



        ToppingChoice Capricciosa = new ToppingChoice("Capricciosa", 86);
        Capricciosa.addToppings(Toppings.Tomatsås);
        Capricciosa.addToppings(Toppings.Ost);
        Capricciosa.addToppings(Toppings.Skinka);



        menuListan.add(Vesuvio);
        menuListan.add(Capricciosa);
        menuListan.add(Kycklingpizza);
        menuListan.add(Ohyeah);
        menuListan.add(Malmo);
        menuListan.add(Tonis_pizza);

    }

    public ArrayList<ToppingChoice> getPizzaAlt()
    {
        return menuListan;
    }

    public ArrayList<Order> getOrderList()
    {
        return bestListan;
    }


    public void addOrder(Order order)
    {
        order.setID(IDCounter);
        IDCounter++;
        bestListan.add(order);
    }

    public ToppingChoice getPizzaInList(int index)
    {
        return menuListan.get(index);
    }

    public Order getOrder(int index)
    {
        return bestListan.get(index);
    }
}
