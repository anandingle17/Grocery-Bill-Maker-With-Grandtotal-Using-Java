package project;
import java.awt.event.*;
import javax.swing.JOptionPane;
import java.awt.*;

class MyFrame extends Frame implements ActionListener
{
    Label L1,L2,L3;
    TextField T1,T2,T3;
    Button B1,B2,B3;
    TextArea TA;
    String entry="";
    int finaltotal=0;

    public MyFrame(){
        setTitle("Grocery Billing System");
        setLayout(new FlowLayout());

        L1=new Label("Enter product name:");
        T1=new TextField(20);
        L2=new Label("Enter quantity:");
        T2=new TextField(30);
        L3=new Label("Enter product price:");
        T3=new TextField(30);

        B1=new Button("add product");
        B2=new Button("show bill");
        B3=new Button("clear bill");

        TA=new TextArea(10,50);
        add(L1);
        add(T1);
        add(L2);
        add(T2);
        add(L3);
        add(T3);
        add(B1);
        add(B2);
        add(B3);
        add(TA);

        B1.addActionListener(this);
        B2.addActionListener(this);
        B3.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource()==B1){
            String pname=T1.getText();
            int pqty=Integer.parseInt(T2.getText());
            int pprice=Integer.parseInt(T3.getText());
            int total=pprice*pqty;
            finaltotal+=total;
            entry+="Name:"+String.format("%-10s", pname)+" price:"+String.format("%-10d", pprice)+" quantity:"+String.format("%-10d", pqty)+" Total:"+String.format("%-10d",total)+"\n";
            JOptionPane.showMessageDialog(null,"product added successfully");
            T1.setText("");
            T2.setText("");
            T3.setText("");
        }
         if(e.getSource()==B2){
            TA.setText("");
            TA.append(entry);
            TA.append("---------------------------------------"+"\n");
            TA.append("final total:"+String.format("%-10d", finaltotal));
        }
        if(e.getSource()==B3){
            TA.setText("");
            entry="";
            finaltotal=0;
        }
    }
}

class grocery{
    public static void main(String args[]){
        MyFrame frm=new MyFrame();
        frm.setSize(400,500);
        frm.setVisible(true);
    }
}