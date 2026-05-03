import java.awt.*;
import java.awt.event.*;

class example extends Frame implements ActionListener{
    //creating textfields for entering numbers and showing result
        TextField num_1 = new TextField(3);
        TextField num_2 = new TextField(3);
        TextField res_val = new TextField(3);
        //creating objects of buttons
        Button add = new Button("+");
        Button sub = new Button("-");
        Button mul = new Button("*");
        Button div = new Button("/");
        Button clear = new Button("CLEAR");
       //creating an object of font class
        Font f = new Font("Arial",Font.BOLD,18);
    //creatiing constructor 
    example(){
        //setting size of the frame
        setSize(1366,768);//683,393
        //tile of the frame
        setTitle("CALCULATOR");
        //Creating labels
        Label cal = new Label("CALCULATOR");
        Label n1 = new Label("Number 1");
        Label n2 = new Label("Number 2");
        Label res = new Label("Result");
        //setting font size and style of the labels
        cal.setFont(f);
        n1.setFont(f);
        n2.setFont(f);
        res.setFont(f);
        //adding all the labels to the frame
        add(cal);
        add(n1);
        add(n2);
        add(res);
        //setting boundries of the Labels
        cal.setBounds(600,50,140,30);
        n1.setBounds(520,100,100,30);
        n2.setBounds(520,150,100,30);
        res.setBounds(520,200,80,30);
        //adding textfields to the frame
        add(num_1);
        add(num_2);
        add(res_val);
        //adding font to the textfields
        num_1.setFont(f);
        num_2.setFont(f);
        res_val.setFont(f);
        //setting boundries of the textfields
        num_1.setBounds(660,100,100,30);
        num_2.setBounds(660,150,100,30);
        res_val.setBounds(660,200,100,30);
        //adding buttons to the frame
        add(add);
        add(sub);
        add(mul);
        add(div);
        add(clear);
        //setting boundaries of the buttons
        add.setBounds(480,250,80,30);
        sub.setBounds(580,250,80,30);
        mul.setBounds(680,250,80,30);
        div.setBounds(780,250,80,30);
        clear.setBounds(600,340,120,40);
       //seting font of the buttons
        add.setFont(new Font("Arial",Font.BOLD,23));
        sub.setFont(new Font("Arial",Font.BOLD,23));
        mul.setFont(new Font("Arial",Font.BOLD,23));
        div.setFont(new Font("Arial",Font.BOLD,23));
        clear.setFont(new Font("Arial",Font.BOLD,15));
        //adding action listener to the buttons
        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        clear.addActionListener(this);
        setLayout(null);
        setVisible(true);      
    }
    //defining action perforned method for performing operations on the numbers
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == clear){
            num_1.setText("");
            num_2.setText("");
            res_val.setText("");
            return;
        }
        double num1 = Double.parseDouble(num_1.getText());
        double num2 = Double.parseDouble(num_2.getText());
        double result = 0;
        if(e.getSource() == add) result = num1 + num2;
        else if(e.getSource() == sub) result = num1 - num2;
        else if(e.getSource() == mul) result = num1 * num2;
        else if(e.getSource() == div) result = num1 / num2;
        res_val.setEditable(false);
        res_val.setText(String.valueOf(result));
     }     
       public static void main(String[] args) {
        example e = new example();
       }
}