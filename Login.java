
package bank.management.system;

import javax.swing.*;
import java.awt.*;//for Image as it does not come under Swing(awt-abstract wwindow toolkit which is java's original GUI allows to create windows,buttons,checkboxes,menus etc)
import java.awt.event.*;//for implementing ActionListener interface
//we still can't use ActionListener interface becuase as its an interface we need to override all its methdds and stuufs only then it can be used 
//because it has all abstract methods(just diclared not defined) so we have to override it
import java.sql.*;
public class Login extends JFrame implements ActionListener{//JFrame is a window in a swing application  its top level container that holds other swing components (blank canvas), 
//Action Listener is an interface which will tell us when a user performs any kind of action on frame
    
    JButton login , signup , clear;//declared buttons globally so that we can use them outside the constructor too 
    //after this remove from local see we have commented out it
    JTextField cardTextField;//defining globally 
    JPasswordField pinTextField;
    
    Login(){
        
        setTitle("ATUTOMATED TELLER MACHINE");
        
        setLayout(null);//all frames has some layout(gridlayout,custom layout etc) so before we start customizing it make it null or the positions might not be the way we want it
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));//ImageIcon
        Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);//Image cannot be used with JLabel
        //100 , 100 is width and hieght respectively and Image.SCALE_DEFAULT is used for scaling it that way to its default width and height
        ImageIcon i3 = new ImageIcon(i2);//as we cannot use Image with JLabel directly like ImageIcon , we first converted it to ImageIcon and the use it with JLabel
        JLabel label = new JLabel(i3);//this is because we cannot add an icon directly in an framework thats the reason we used JLabel and then used its obj in add()
        label.setBounds(70, 10, 100, 100);//setting the position of image 70 , 10 are left and top distances within the frame(as we are taking it with label) 100 , 100 are width and height of icon , 
        //using setBounds()method as our layout is null
        add(label);//for adding image on frame
        
        JLabel text = new JLabel("Welcome to ATM");//JLabel's one the major use is to provide a label in a frame 
        text.setFont(new Font("Osward",Font.BOLD,38));//changing the font type and size
        text.setBounds(200, 40, 400, 40);//we have to specify the location within the frame using setBounds method as our layout is null
        add(text);//this is compulsary without this label wont be added to the frame
        
        
        JLabel cardno = new JLabel("Card No:");//JLabel's one the major use is to provide a label in a frame 
        cardno.setFont(new Font("Raleway",Font.BOLD,28));//changing the font type and size
        cardno.setBounds(120, 150, 150, 30);//we have to specify the location within the frame using setBounds method as our layout is null
        add(cardno);//this is compulsary without this label wont be added to the frame
        
        
        //JTextField 
        cardTextField = new JTextField();//for textBoxes
        cardTextField.setBounds(300, 150, 230, 30);//300-left , 150-top , 250-length of textfield , 30-height 
        cardTextField.setFont(new Font("Arial",Font.BOLD,14));//for setting the font size within textfield
        add(cardTextField);
        
        JLabel pin = new JLabel("PIN:");//JLabel's one the major use is to provide a label in a frame 
        pin.setFont(new Font("Raleway",Font.BOLD,28));//changing the font type and size
        pin.setBounds(120, 220, 250, 30);//we have to specify the location within the frame using setBounds method as our layout is null
        add(pin);//this is compulsary without this label wont be added to the frame
        
        
        //JPasswordField 
        pinTextField = new JPasswordField();//for Password
        pinTextField.setBounds(300, 220, 230, 30);//300-left , 150-top , 250-length of textfield , 30-height 
        pinTextField.setFont(new Font("Arial",Font.BOLD,14));
        add(pinTextField);
        
        //JButton 
        login = new JButton("SIGN IN");//JButton is for creating buttons
        login.setBounds(300, 300, 100, 30);
        login.setBackground(Color.BLACK);//background color of button
        login.setForeground(Color.WHITE);//textcolor of button
        login.addActionListener(this);//it tells us wheather any action is performed or not when we click on button
        add(login);
        
        //JButton 
        clear = new JButton("CLEAR");//JButton is for creating buttons
        clear.setBounds(430, 300, 100, 30);
        clear.setBackground(Color.BLACK);//background color of button
        clear.setForeground(Color.WHITE);//textcolor of button
        clear.addActionListener(this);//it tells us wheather any action is performed or not when we click on button
        add(clear);
        
        //JButton 
        signup = new JButton("SIGN UP");//JButton is for creating buttons
        signup.setBounds(300, 350, 230, 30);
        signup.setBackground(Color.BLACK);//background color of button
        signup.setForeground(Color.WHITE);//textcolor of button
        signup.addActionListener(this);//it tells us wheather any action is performed or not when we click on button
        add(signup);
        
        
        getContentPane().setBackground(Color.WHITE);//getContentPane is used so that whatever changes are been made are aplicable all over frame
        
        setSize(800,480);//frame size
        setVisible(true);//to show it on window screen cause bydefault its false
        setLocation(350,200);//to change the location of orign of frame
    }
    
    public void actionPerformed(ActionEvent ae){//this is the abstract method which has to be there for ActionListener to work , things inside this will tell what to do once an button is clicked
        if (ae.getSource()==clear){
            cardTextField.setText("");
            pinTextField.setText("");
        }else if (ae.getSource() == login){
            Conn conn=new Conn();
            String cardnumber = cardTextField.getText();
            String pinnumber = pinTextField.getText();
            String query = "select * from login where cardnumber = '"+cardnumber+"' and pin = '"+pinnumber+"'";
            try{
                ResultSet rs = conn.s.executeQuery(query);
                if(rs.next()){
                    setVisible(false);
                    new Transactions(pinnumber).setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null,"Incorrect Card Number or Pin");
                }
            }catch(Exception e){
                System.out.println(e);
            }
            
            
        }else if(ae.getSource() == signup){
            setVisible(false);
            new SignupOne().setVisible(true);
        }
    }
    
    public static void main(String args[]){
        new Login();//constructor
    }
    
}
