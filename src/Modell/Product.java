/*
Namn: Mirvaes Mukuri
Dator ID: Al0106
Program: DT
 */

package Modell;

public abstract class Product implements InterfaceProduct
{
    protected double PizzaPrice;
    protected String NumName;

    @Override
    public double getPrice()
    {
        return PizzaPrice;
    }

    @Override
    public void setPrice(double price)
    {
        this.PizzaPrice = price;
    }

    @Override
    public String getName()
    {
        return NumName;
    }

    @Override
    public void setName(String name)
    {
        this.NumName = name;
    }

}