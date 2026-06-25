import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.text.*;

public class HospitalManageFrame extends Frame{

CardLayout card;
Panel mainPanel;
JLabel clockLabel;

public HospitalManageFrame(){

setTitle("Hospital Management System");
setSize(750,650);
setLayout(new BorderLayout());
addWindowListener(new WindowAdapter() {
public void windowClosing(WindowEvent e){
System.exit(0);
}});



Panel topPanel = new Panel();
Label titleLabel = new Label("Hospital Management System",Label.CENTER);
titleLabel.setFont(new Font("Arial",Font.BOLD,24));
topPanel.add(titleLabel,BorderLayout.CENTER);


clockLabel = new JLabel();
topPanel.add(clockLabel, BorderLayout.EAST);
startClock();




Panel menuPanel = new Panel();
JButton btnHome = new JButton("Home");
JButton btnPatient = new JButton("Patient Management");
JButton btnAppointment = new JButton("Book Appointment");
JButton btnApmbulenc = new JButton("Book Amulance");
JButton btnPrescription = new JButton("Prescription");

btnHome.setBackground(new Color(200,220,240));
btnPatient.setBackground(new Color(200,220,240));
btnAppointment.setBackground(new Color(200,220,240));
btnApmbulenc.setBackground(new Color(200,220,240));
btnPrescription.setBackground(new Color(200,220,240));


menuPanel.add(btnHome);
menuPanel.add(btnPatient);
menuPanel.add(btnAppointment);
menuPanel.add(btnApmbulenc);
menuPanel.add(btnPrescription);





Panel nortWrapper = new Panel(new BorderLayout());
nortWrapper.add(topPanel,BorderLayout.CENTER);
nortWrapper.add(menuPanel,BorderLayout.SOUTH);
add(nortWrapper,BorderLayout.NORTH);




card = new CardLayout();
mainPanel = new Panel();
mainPanel.setLayout(card);
mainPanel.setBackground(new Color(240,250,255));


mainPanel.add(homePanel(), "Home");
mainPanel.add(patientManagementPanel(), "PatientManagement");
mainPanel.add(appointmentPanel(), "Appointment");
mainPanel.add(ambulancePanel(), "Ambulance");
mainPanel.add(PresciptionPanel(), "Prescription");

add(mainPanel,BorderLayout.CENTER);
btnHome.addActionListener(e->card.show(mainPanel,"Home"));
btnPatient.addActionListener(e->card.show(mainPanel,"PatientManagement"));
btnAppointment.addActionListener(e->card.show(mainPanel,"Appointment"));
btnApmbulenc.addActionListener(e->card.show(mainPanel,"Ambulance"));
btnPrescription.addActionListener(e->card.show(mainPanel,"Prescription"));

setVisible(true);

}

Panel homePanel(){
Panel hp = new Panel(new FlowLayout(FlowLayout.CENTER,20,200));
hp.add(new Label("Welcome to Hospital Management System - OOPS GUI Project by TEAM 15",Label.CENTER));
hp.setFont(new Font("Arial",Font.BOLD,15));
return hp;
}

Panel PresciptionPanel(){
Panel pp = new Panel(new GridLayout(9,2,10,10));

pp.add(new Label("Patient Name: ",Label.RIGHT));
JTextField pName = new JTextField(20);
pp.add(pName);

pp.add(new Label("Paitent Age: ",Label.RIGHT));
JTextField pAge = new JTextField(3);
pp.add(pAge);

pp.add(new Label("Medicines: ",Label.RIGHT));
pp.add(new JTextField(30));

pp.add(new Label("Dosage Instructions: ",Label.RIGHT));
JComboBox<String> dosageCombo = new JComboBox<>();
dosageCombo.addItem("Once a day");
dosageCombo.addItem("Twice a day");
dosageCombo.addItem("Thrice a day");
pp.add(dosageCombo);

pp.add(new Label("Duration (days): ",Label.RIGHT));
pp.add(new JTextField(5));

pp.add(new Label("Follow up on", Label.RIGHT));
pp.add(new JTextField(15));

pp.add(new Label("Doctor Name: ",Label.RIGHT));
JComboBox<String> doctorCombo = new JComboBox<>();
doctorCombo.addItem("Dr. Gupta");
doctorCombo.addItem("Dr. Sharma");
doctorCombo.addItem("Dr. Reddy");
doctorCombo.addItem("Dr. Mishra");
doctorCombo.addItem("Dr. Khan");
pp.add(doctorCombo);


JButton generateBtn = new JButton("Generate Prescription");
generateBtn.setBackground(new Color(210,235,225));
pp.add(generateBtn);

JLabel msg1 = new JLabel();
pp.add(msg1);
generateBtn.addActionListener(e->{
if(pName.getText().trim().isEmpty() || pAge.getText().trim().isEmpty()) {
    msg1.setText("Please fill all required fields.");
} else {
    msg1.setText("Prescription Generated.");
}
});



Panel warapper = new Panel(new FlowLayout(FlowLayout.CENTER,20,100));
warapper.add(pp);
return warapper;
}

Panel patientManagementPanel(){
Panel pmp = new Panel(new GridLayout(7,2,5,10));  
pmp.add(new Label("Patient Name: ",Label.RIGHT));
TextField nameField = new TextField("",20);
pmp.add(nameField);

pmp.add(new Label("Age : ",Label.RIGHT));
TextField ageField = new TextField("",3);
pmp.add(ageField);

pmp.add(new Label("Blood Group: ",Label.RIGHT));
Choice BloodGroupChoice = new Choice();
BloodGroupChoice.add("A+");
BloodGroupChoice.add("A-"); 
BloodGroupChoice.add("B+");
BloodGroupChoice.add("B-");
BloodGroupChoice.add("O+");
BloodGroupChoice.add("O-");
BloodGroupChoice.add("AB+");
BloodGroupChoice.add("AB-");
pmp.add(BloodGroupChoice);





pmp.add(new Label("Contact Number: ",Label.RIGHT));
TextField contactField = new TextField("",15);
pmp.add(contactField);


pmp.add(new Label("Gender : ",Label.RIGHT));
Choice Genderofperson = new Choice();
Genderofperson.add("Male");
Genderofperson.add("Female"); 
Genderofperson.add("Other");
pmp.add(Genderofperson);

pmp.add(new Label("Disease: ",Label.RIGHT));
TextField diseaseField = new TextField("",20);
pmp.add(diseaseField);


JButton updatebtn= new JButton("Update Patient Info");
updatebtn.setBackground(new Color(210,235,225));
pmp.add(updatebtn);

JLabel msg =  new JLabel();
pmp.add(msg);



updatebtn.addActionListener(e->{
if(nameField.getText().trim().isEmpty() || ageField.getText().trim().isEmpty() || contactField.getText().trim().isEmpty() || diseaseField.getText().trim().isEmpty()) {
msg.setText("Please fill all required fields.");
} else {
String name = ((TextField)pmp.getComponent(1)).getText();
String age = ((TextField)pmp.getComponent(3)).getText();
msg.setText("Patient Info Updated: " + name + ", Age: " + age );
}
});

Panel warapper = new Panel(new FlowLayout(FlowLayout.CENTER,20,100));
warapper.add(pmp);
return warapper;
}



Panel appointmentPanel(){
Panel ap = new Panel(new GridLayout(9,2,10,10));
ap.add(new Label("Paitent Name: ",Label.RIGHT));
TextField pname = new TextField(20);
ap.add(pname);


Choice deparment = new Choice();
deparment.add("Cardiology");
deparment.add("Neurology");
deparment.add("Orthopedics");

ap.add(new Label("Department: ",Label.RIGHT));
ap.add(deparment);


Choice last_visit = new Choice();
last_visit.add("First Time");
last_visit.add("Follow-up");
ap.add(new Label("Last Visit: ",Label.RIGHT));
ap.add(last_visit);


Choice time_slot = new Choice();
time_slot.add("10:00 AM - 11:00 AM");
time_slot.add("11:00 AM - 12:00 PM");
time_slot.add("02:00 PM - 03:00 PM");
time_slot.add("03:00 PM - 04:00 PM");
ap.add(new Label("Time Slot: ",Label.RIGHT));
ap.add(time_slot);



ap.add(new Label("Doctor Name: ",Label.RIGHT));
JComboBox<String> doctorCombo = new JComboBox<>();
doctorCombo.addItem("Dr. Gupta");
doctorCombo.addItem("Dr. Sharma");
doctorCombo.addItem("Dr. Reddy");
doctorCombo.addItem("Dr. Mishra");
doctorCombo.addItem("Dr. Khan");
ap.add(doctorCombo);

JButton bookBtn = new JButton("Book Appointment");
bookBtn.setBackground(new Color(210,235,225));
JLabel msg =  new JLabel();

ap.add(bookBtn);
ap.add(msg);

bookBtn.addActionListener(e->{
if(pname.getText().trim().isEmpty()) {  
msg.setText("Please enter patient name.");
}else {
String name = pname.getText();
msg.setText("Appointment booked for " + name);
}
});

Panel warapper = new Panel(new FlowLayout(FlowLayout.CENTER,20,100));
warapper.add(ap);
return warapper;
}






Panel ambulancePanel(){


Panel ambp = new Panel(new GridLayout(6,2,10,10));


ambp.add(new Label("Location of emergency: ",Label.RIGHT));
TextField locationField = new TextField("",30);
ambp.add(locationField);



ambp.add(new Label("Contact Number: ",Label.RIGHT));
TextField contactField = new TextField("",15);
ambp.add(contactField);

ambp.add(new Label("Type of emergency: ",Label.RIGHT));
Choice emergencyType = new Choice();
emergencyType.add("Medical Emergency");
emergencyType.add("Accident");
emergencyType.add("Fire Injury");
emergencyType.add("Others");
ambp.add(emergencyType);

ambp.add(new Label("Patient Condition: ",Label.RIGHT));
Choice patientCondition = new Choice();
patientCondition.add("Critical");
patientCondition.add("Stable");
patientCondition.add("Minor Injuries");
ambp.add(patientCondition);


JButton requestBtn = new JButton("Request Ambulance");
requestBtn.setBackground(new Color(210,235,225));
ambp.add(requestBtn);

JLabel msg =  new JLabel();
ambp.add(msg);
requestBtn.addActionListener(e->{
if(locationField.getText().trim().isEmpty()   || contactField.getText().trim().isEmpty()) {
msg.setText("Please fill all required fields.");
}else {
String location = locationField.getText();
msg.setText("Ambulance requested to " + location);
}
});


Panel warapper = new Panel(new FlowLayout(FlowLayout.CENTER,20,100));
warapper.add(ambp);

return warapper;
}



void startClock(){

SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy | HH:mm:ss");

Timer t = new Timer(1000, e->{
clockLabel.setText(sdf.format(new Date()));
});
t.start();

}



}