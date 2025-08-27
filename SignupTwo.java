package bank.management.system;

import java.awt.*;
import javax.swing.*;
import java.util.*;//for Random ( class used for generating random numbers)
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
public class SignupTwo extends JFrame implements ActionListener {

    JTextField pan,aadharTextField;
    JButton next;
    JRadioButton eyes,eno,syes,sno;
    JComboBox religion,category,ocupation,education,salary;
    String formno;
    
    SignupTwo(String formno){//contrustor
        this.formno = formno;
        
        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
     
        
        JLabel additionalDetails = new JLabel("Page 1: Additional Details");
        additionalDetails.setFont(new Font("Ralway",Font.BOLD,22));
        additionalDetails.setBounds(290, 80, 400, 30);
        add(additionalDetails);
        
        JLabel rel= new JLabel("Religion: ");
        rel.setFont(new Font("Ralway",Font.BOLD,20));
        rel.setBounds(100, 140, 100, 30);
        add(rel);
        
        String valReligion[]={"Hindu","Muslim","Sikh","Christian","Other"};
        religion=new JComboBox(valReligion);
        religion.setBounds(300, 140, 400, 30);
        religion.setBackground(Color.WHITE);
        add(religion);
        
        
        JLabel cat = new JLabel("Category: ");
        cat.setFont(new Font("Ralway",Font.BOLD,20));
        cat.setBounds(100, 190, 200, 30);
        add(cat);
        
        String valcategory[]={"General","OBC","SC","ST","Other"};
        category=new JComboBox(valcategory);
        category.setBounds(300, 190, 400, 30);
        add(category);
        
        JLabel income= new JLabel("Income: ");
        income.setFont(new Font("Ralway",Font.BOLD,20));
        income.setBounds(100, 240, 200, 30);
        add(income);
        
        String salarycategory[]={"Null","<1,50,000","<2,50,00","<5,00,000","Upto 10,00,000"};
        salary=new JComboBox(salarycategory);
        salary.setBounds(300, 240, 400, 30);
        add(salary);
        
        JLabel educational= new JLabel("Educational: ");
        educational.setFont(new Font("Ralway",Font.BOLD,20));
        educational.setBounds(100, 290, 200, 30);
        add(educational);
        
        
        JLabel qualification= new JLabel("Qualification: ");
        qualification.setFont(new Font("Ralway",Font.BOLD,20));
        qualification.setBounds(100, 340, 200, 30);
        add(qualification);
        
        String educationValues[]={"Non-Graduate","Graduate","Post-Graduation","Doctrate","Others"};
        education=new JComboBox(educationValues);
        education.setBounds(300, 340, 400, 30);
        add(education);
        
        
        JLabel occupation= new JLabel("Occupation: ");
        occupation.setFont(new Font("Ralway",Font.BOLD,20));
        occupation.setBounds(100, 390, 200, 30);
        add(occupation);
        
        String ocupationValues[]={"Salaried","Self-Employed","Bussiness","Student","Retired","Others"};
        ocupation=new JComboBox(ocupationValues);
        ocupation.setBounds(300, 390, 400, 30);
        add(ocupation);
        
        
        JLabel panno= new JLabel("PAN Number: ");
        panno.setFont(new Font("Ralway",Font.BOLD,20));
        panno.setBounds(100, 440, 200, 30);
        add(panno);
        
        pan = new JTextField();
        pan.setFont(new Font("Raleway",Font.BOLD,14));
        pan.setBounds(300, 440, 400, 30);
        add(pan);
        
        JLabel aadhar= new JLabel("Aadhar Number: ");
        aadhar.setFont(new Font("Ralway",Font.BOLD,20));
        aadhar.setBounds(100, 490, 200, 30);
        add(aadhar);
        
        aadharTextField = new JTextField();
        aadharTextField.setFont(new Font("Raleway",Font.BOLD,14));
        aadharTextField.setBounds(300, 490, 400, 30);
        add(aadharTextField);
        
        JLabel seniorCitizen= new JLabel("Senior Citizin: ");
        seniorCitizen.setFont(new Font("Ralway",Font.BOLD,20));
        seniorCitizen.setBounds(100, 540, 200, 30);
        add(seniorCitizen);
        
        syes = new JRadioButton("Yes");
        syes.setBounds(300,540,100,30);
        syes.setBackground(Color.WHITE);
        add(syes);
        
        sno = new JRadioButton("No");
        sno.setBounds(450,540,100,30);
        sno.setBackground(Color.white);
        add(sno);
        
       
        
        ButtonGroup srcitizen = new ButtonGroup();
        srcitizen.add(syes);
        srcitizen.add(sno);
        
        
        JLabel existingAccount= new JLabel("Existing Account: ");
        existingAccount.setFont(new Font("Ralway",Font.BOLD,20));
        existingAccount.setBounds(100, 590, 200, 30);
        add(existingAccount);
        
        eyes = new JRadioButton("Yes");
        eyes.setBounds(300,590,100,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);
        
        eno = new JRadioButton("No");
        eno.setBounds(450,590,100,30);
        eno.setBackground(Color.white);
        add(eno);
        
       
        
        ButtonGroup exitingaccgroup = new ButtonGroup();
        exitingaccgroup.add(eyes);
        exitingaccgroup.add(eno);
        
        
        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);
        
        getContentPane().setBackground(Color.WHITE);//changing the color of frame 
        
        setSize(850,800);//Size of frame
        setLocation(350,10);//changing its origin as it always starts from top left of screen
        setVisible(true);//setting visiblity true
        
    }
    
    public void actionPerformed(ActionEvent ae){
        String sreligion=(String)religion.getSelectedItem();
        String scategory=(String)category.getSelectedItem();
        String sincome=(String)salary.getSelectedItem();
        String seducation=(String)education.getSelectedItem();
        String soccupation=(String)ocupation.getSelectedItem();
        String seniorcitizen=null;
        if(syes.isSelected()){
            seniorcitizen="Yes";
        }else if(sno.isSelected()){
            seniorcitizen="No";
        }
        String existingaccount=null;
        if(eyes.isSelected()){
            existingaccount="Yes";
        }else if(eno.isSelected()){
            existingaccount="No";
        }
        
        String span=pan.getText();
        String saadhar=aadharTextField.getText();
        
        
        
        try{
                Conn c = new Conn();
                String query="insert into signuptwo values('"+formno+"', '"+sreligion+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"','"+span+"','"+saadhar+"','"+seniorcitizen+"','"+existingaccount+"')";
                c.s.executeUpdate(query);
                
                //Signup3 object
                setVisible(false);
                new SignupThree(formno).setVisible(true);
            
        }catch(Exception e){
            System.out.println(e);
        }
    }
    
    public static void main(String args[]){
        new SignupTwo("");
    }
    
}

