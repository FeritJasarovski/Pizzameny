
package View;

import Controller.Controller;

import javax.swing.*;
//import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI extends JFrame implements ActionListener {

    private Controller controller;
    private JPanel mainPanel;
    private JPanel lowPanel;

    private JButton addBUTTON, removeBUTTON, checkoutBUTTON, viewOrderBUTTON;
    private JLabel totalLabel;

    private JPanel centralPanel, panelPRODUCT, amountPanel, bestPanel;
    private JList<String> productList, AntalList, BestList;

    public GUI(Controller controller)
    {
        this.controller = controller;
        mainPanel = new JPanel();
        mainPanel.setBorder(BorderFactory.createEmptyBorder(4, 4, 3, 2));
        mainPanel.setLayout(new BorderLayout());

        centralPanel = new JPanel();
        centralPanel.setLayout(new GridLayout(1, 2));

        panelPRODUCT = new JPanel();
        panelPRODUCT.setBorder(BorderFactory.createTitledBorder("Pizza Meny"));
        panelPRODUCT.setLayout(new BorderLayout());
        productList = new JList<>();
        JScrollPane scroll = new JScrollPane(productList);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        panelPRODUCT.add(scroll);


        amountPanel = new JPanel();
        amountPanel.setBorder(BorderFactory.createTitledBorder("Valda Pizzor"));
        amountPanel.setLayout(new BorderLayout());
        AntalList = new JList<>();
        scroll = new JScrollPane(AntalList);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        totalLabel = new JLabel(" Totala Kostnad: ");
        amountPanel.add(scroll);
        amountPanel.add(totalLabel, BorderLayout.PAGE_END);

        bestPanel = new JPanel();
        bestPanel.setBorder(BorderFactory.createTitledBorder(" Beställningar "));
        bestPanel.setLayout(new GridLayout(2,1));
        BestList = new JList<>();
        scroll = new JScrollPane(BestList);
        scroll.setHorizontalScrollBarPolicy((JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED));
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        bestPanel.add(scroll);
        mainPanel.add(bestPanel, BorderLayout.LINE_END);


        centralPanel.add(panelPRODUCT);
        centralPanel.add(amountPanel);
        mainPanel.add(centralPanel, BorderLayout.CENTER);

        lowPanel = new JPanel();
        lowPanel.setLayout(new FlowLayout());
        mainPanel.add(lowPanel, BorderLayout.PAGE_END);


        addBUTTON = new JButton(" Lägg till ");
        addBUTTON.addActionListener(this);
        removeBUTTON = new JButton(" Ta bort ");
        removeBUTTON.addActionListener(this);
        checkoutBUTTON = new JButton(" Bekräfta "); //CheckOut
        checkoutBUTTON.addActionListener(this);
        viewOrderBUTTON = new JButton(" Mina Beställningar ");
        viewOrderBUTTON.addActionListener(this);


        lowPanel.add(addBUTTON);
        lowPanel.add(removeBUTTON);
        lowPanel.add(checkoutBUTTON);
        lowPanel.add(viewOrderBUTTON);

        setTitle("  Pizza resturante   ");
        setPreferredSize(new Dimension(900, 350));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(mainPanel);
        pack(); //Hämtar rutan
        setVisible(true);
    }


    private void addProduct()
    {
        int index = productList.getSelectedIndex();
        if(index > -1)
        {
            String input = JOptionPane.showInputDialog(this,
                    "Ange antal pizzor: ");
            int amount = 0;

            try
            {
                amount = Integer.parseInt(input);
            }
            catch (NumberFormatException e)
            {
                JOptionPane.showMessageDialog(this,
                        "Ogiltigt antal");
                amount = 0;
            }

            if(amount > 0)
                controller.addProduct(index, amount);
        }
    }





private void remove()
    {
        int index = AntalList.getSelectedIndex();
        if (index > -1)
        {
            String input = JOptionPane.showInputDialog(this,
                    " Ange antal att Ta bort ");
            int amount1 = 0;

            try
            {
                amount1 = Integer.parseInt(input);
            }
            catch (NumberFormatException e)
            {
                JOptionPane.showMessageDialog(this,
                        "Ogiltig Antal");
                amount1 = 0;
            }

            if(amount1 > 0)
                controller.removeProduct(index, amount1);
        }
    }


    private void checkout()
    {
        boolean okOrder = controller.Check();
        if(!okOrder)
        {
            JOptionPane.showMessageDialog(this,
                    "Kvitto är inte möjligt, välj Pizza");
        }
    }

    private void viewBestallning()
    {
        int i = BestList.getSelectedIndex();
        if(i > -1)
        {
            String receiptText = controller.viewOrder(i);

            if(receiptText != null)
            {
                JOptionPane.showMessageDialog(this,
                        receiptText, "Kvitto", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }


    @Override
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == addBUTTON)
        {
            addProduct();
        }
        else if (e.getSource() == removeBUTTON)
        {
            remove();
        }
        else if (e.getSource() == checkoutBUTTON){
            checkout();
        }
        else if (e.getSource() == viewOrderBUTTON)
        {
            viewBestallning();
        }
    }




    public void updateProductList(String[] list)
    {
        productList.setListData(list);
    }

    public void updateCartList(String[] list)
    {
        AntalList.setListData(list);
    }

    public void updateOrderList(String[] list)
    {
        BestList.setListData(list);
    }

    public void updateTotal(double total){
        totalLabel.setText(String.format("Total Kostnad: %.1f kr", total));
    }


}