
package Modell;

public class ToppingChoice extends Product {
    private final int MAX_ANTAL_TOPPINGS = 4;
    private Toppings[] ListTopping;
    private int NumToppings;


    public ToppingChoice(String name, double price) {
        this.NumName = name;
        this.PizzaPrice = price;
        ListTopping = new Toppings[MAX_ANTAL_TOPPINGS];
    }


    public void addToppings(Toppings topping)
    {
        if (NumToppings < ListTopping.length)
        {
            ListTopping[NumToppings] = topping;
            NumToppings++;
        }
    }


    @Override
    public String toString()
    {
        String toppingString = "";
        for (int i = 0; i <NumToppings; i++)
        {
            toppingString += ListTopping[i].toString() + ", ";

        }
        return String.format("%s %.2f kr %s" , NumName, PizzaPrice, toppingString);

    }
}



