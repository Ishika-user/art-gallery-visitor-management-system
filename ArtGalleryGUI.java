/**
 * ArtGalleryGUI.java
 * @author Ishika Bhattarai
 * A GUI-based visitor management system for an art gallery.
 * Allows registration, product handling, and visitor actions.
 */

 import java.awt.Color;
 import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
 import java.awt.event.ItemListener;
import java.io.FileReader;
 import java.io.IOException;
 import java.util.ArrayList;
 import java.util.Scanner;
 import javax.swing.BorderFactory;
 import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
 import javax.swing.JFrame;
 import javax.swing.JLabel;
import javax.swing.JOptionPane;
 import javax.swing.JPanel;
 import javax.swing.JRadioButton;
 import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

 
 
 public class ArtGalleryGUI extends JFrame {
 
     // Panels
     private JPanel visitorDetailsPanel, taskPanel, fieldPanel, productPanel, displayPanel;
 
     // Labels and TextFields for Visitor Information
     private JLabel visitorID, fullName, contactNumber, genderLabel, dateLabel, ticketTypeLabel, ticketPriceLabel;
     private JTextField visitorIDTF, fullNameTF, contactNumberTF, ticketPriceTF;
     private JTextArea outputArea;
 
     // ComboBoxes for date and ticket selection
     private JComboBox<String> dayCombo, monthCombo, yearCombo, ticketTypeCombo;
 
     // Radio buttons for gender selection
     private JRadioButton maleRadio, femaleRadio, othersRadio;
     private ButtonGroup genderGroup; 
     
 
     // Labels and TextFields for Product Info
     private JLabel artworkNameLabel, artworkPriceLabel, cancelReasonLabel;
     private JTextField artworkNameTF, artworkPriceTF, cancelReasonTF;
 
     // Buttons
     private JButton assignAdvisorBtn, checkUpgradeBtn, calculateDiscountBtn, calculateRewardBtn, displayBtn;
     private JButton saveBtn,  clearBtn , generateBillBtn;
     private JButton readFromFileButton;


 
     // Visitor list storage
     private ArrayList<ArtGalleryVisitor> artGalleryVisitors = new ArrayList<>();
 
     /**
      * Constructor
      */
     public ArtGalleryGUI() {
 
         //Creating Frame
         setTitle("Art Gallery Visitor Management System");
         setSize(1350, 780);
         setLayout(null);
         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         getContentPane().setBackground(new Color(245, 245, 245));
 
         Font titleFont = new Font("SansSerif", Font.BOLD, 16);
         getContentPane().setBackground(new Color(210, 210, 210));

 
         //Creating visitor DsetailsPanel 
         visitorDetailsPanel = new JPanel(null);
         visitorDetailsPanel.setBounds(20, 20, 333, 480);
         visitorDetailsPanel.setBackground(Color.WHITE);
         visitorDetailsPanel.setBorder(BorderFactory.createTitledBorder(null, "Visitor Details", TitledBorder.LEFT, TitledBorder.TOP, titleFont, Color.BLACK));
 
        //creating Jlabel and Jtextfield for Visitor id in visitorDetailsPanel
        visitorID = new JLabel("Visitor ID:");
         visitorID.setBounds(20, 30, 100, 20);
         visitorDetailsPanel.add(visitorID);
         visitorIDTF = new JTextField();
         visitorIDTF.setBounds(130, 30, 160, 25);
         visitorDetailsPanel.add(visitorIDTF);
 
        //creating Jlabel and Jtextfield for full name in visitorDetailsPanel
         fullName = new JLabel("Full Name:");
         fullName.setBounds(20, 70, 100, 20);
         visitorDetailsPanel.add(fullName);
         fullNameTF = new JTextField();
         fullNameTF.setBounds(130, 70, 160, 25);
         visitorDetailsPanel.add(fullNameTF);
 
         // creating Jlabel and Jtextfield for contact number visitorDetailsPanel
         contactNumber = new JLabel("Contact:");
         contactNumber.setBounds(20, 110, 100, 20);
         visitorDetailsPanel.add(contactNumber);
         contactNumberTF = new JTextField();
         contactNumberTF.setBounds(130, 110, 160, 25);
         visitorDetailsPanel.add(contactNumberTF);
 
         //Creating JLabel and JRadioButtons for Gender
         genderLabel = new JLabel("Gender:");
         genderLabel.setBounds(20, 150, 100,20);
         visitorDetailsPanel.add(genderLabel);
         maleRadio = new JRadioButton("Male");
         maleRadio.setBounds(130, 150, 60, 20);
         femaleRadio = new JRadioButton("Female");
         femaleRadio.setBounds(190, 150, 80, 20);
         othersRadio = new JRadioButton("Others");
         othersRadio.setBounds(270, 150, 120,20);
         genderGroup = new ButtonGroup();
         genderGroup.add(maleRadio);
         genderGroup.add(femaleRadio);
         genderGroup.add(othersRadio);
         maleRadio.setBackground(Color.WHITE);
         femaleRadio.setBackground(Color.WHITE);
         othersRadio.setBackground(Color.WHITE);
         visitorDetailsPanel.add(maleRadio);
         visitorDetailsPanel.add(femaleRadio);
         visitorDetailsPanel.add(othersRadio);
 
         //Creating JLabel and JComboBoxes for Registration Date (Day, Month, Year) in visitorDetailsPanel
         dateLabel = new JLabel("Date:");
         dateLabel.setBounds(20, 190, 100, 20);
         visitorDetailsPanel.add(dateLabel);
         String[] days = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"};
         String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
         String[] years = {"2022", "2023", "2024", "2025", "2026", "2027"};
         dayCombo = new JComboBox<>(days);
         dayCombo.setBounds(130, 190, 50, 25);
         monthCombo = new JComboBox<>(months);
         monthCombo.setBounds(190, 190, 60, 25);
         yearCombo = new JComboBox<>(years);
         yearCombo.setBounds(260, 190, 60, 25);
         visitorDetailsPanel.add(dayCombo);
         visitorDetailsPanel.add(monthCombo);
         visitorDetailsPanel.add(yearCombo);
 
         //Creating JLabel and JComboBox for Ticket Type Selection visitorDetailsPanel
         ticketTypeLabel = new JLabel("Ticket Type:");
         ticketTypeLabel.setBounds(20, 230, 100, 20);
         visitorDetailsPanel.add(ticketTypeLabel);
         ticketTypeCombo = new JComboBox<>(new String[]{"Standard", "Elite"});
         ticketTypeCombo.setBounds(130, 230, 160, 25);
         visitorDetailsPanel.add(ticketTypeCombo);
 
         //Creating JLabel and JTextField for Displaying Ticket Price in visitorDetailsPanel
         ticketPriceLabel = new JLabel("Price:");
         ticketPriceLabel.setBounds(20, 270, 100, 20);
         visitorDetailsPanel.add(ticketPriceLabel);  
         ticketPriceTF = new JTextField(000);
         ticketPriceTF.setBounds(130, 270, 160, 25);
         ticketPriceTF.setEditable(false);
         visitorDetailsPanel.add(ticketPriceTF);


         // Item listener for Ticket Type and Ticket Price
         ticketTypeCombo.addItemListener(new ItemListener() {
        @Override
        public void itemStateChanged(ItemEvent e) {
            String selectedType = (String) ticketTypeCombo.getSelectedItem();
            switch (selectedType) {

                case "Standard":
                    ticketPriceTF.setText("Rs 1000");
                    break;

                case "Elite":
                    ticketPriceTF.setText("Rs 2000");
                    break;

                default:
                    ticketPriceTF.setText("Rs 0000");
              }
        }
        });
    

         //adding add visitor button in visitorDetailsPanel
         JButton addVisitorBtn = new JButton("Add Visitor");
         addVisitorBtn.setBounds(50, 330, 110, 30);
         visitorDetailsPanel.add(addVisitorBtn);  

        // action Listener for Add visitor button
addVisitorBtn.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String idStr = visitorIDTF.getText();
            if (idStr.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Visitor ID cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int id = Integer.parseInt(idStr);
            for (ArtGalleryVisitor visitor : artGalleryVisitors) {
                if (visitor.getVisitorId() == id) {
                    JOptionPane.showMessageDialog(null, "Visitor ID already exists", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            String name = fullNameTF.getText();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Full Name cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String gender = maleRadio.isSelected() ? "Male" :
                            femaleRadio.isSelected() ? "Female" :
                            othersRadio.isSelected() ? "Others" : "";
            if (gender.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select a gender", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String contact = contactNumberTF.getText();
            if (contact.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Contact Number cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String date = dayCombo.getSelectedItem() + " " + monthCombo.getSelectedItem() + ", " + yearCombo.getSelectedItem();
            String type = (String) ticketTypeCombo.getSelectedItem();
            String priceStr = ticketPriceTF.getText().replace("Rs ", "");
            double price = Double.parseDouble(priceStr);

            ArtGalleryVisitor newVisitor;
            if (type.equalsIgnoreCase("Standard")) {
                newVisitor = new StandardVisitor(id, name, gender, contact, date, price, type);
                JOptionPane.showMessageDialog(null, "Standard Visitor added successfully.");
            } else {
                newVisitor = new EliteVisitor(id, name, gender, contact, date, price, type);
                JOptionPane.showMessageDialog(null, "Elite Visitor added successfully.");
            }

            artGalleryVisitors.add(newVisitor);

            outputArea.append("New Visitor Added: " + name + " (ID: " + id + ", Type: " + type + ")\n");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Invalid Visitor ID format", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});

    
         //adding Log visit button in visitorDetailsPanel
         JButton logVisitBtn = new JButton("Log Visit");
         logVisitBtn.setBounds(170, 330, 110, 30);
         visitorDetailsPanel.add(logVisitBtn);

        //Action listener for Log visit button
        logVisitBtn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String visitorIDText = visitorIDTF.getText();
                if (visitorIDText.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Visitor ID cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
    
                int visitorID = Integer.parseInt(visitorIDText);

                ArtGalleryVisitor matchedVisitor = null;
                for (ArtGalleryVisitor visitor : artGalleryVisitors) {
                    if (visitor.getVisitorId() == visitorID) {
                        matchedVisitor = visitor;
                        break;
                    }
                }

                if (matchedVisitor != null) {
                    matchedVisitor.logVisit();
                    JOptionPane.showMessageDialog(null, "Visit logged successfully for Visitor ID: " + visitorID, "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Visitor ID " + visitorID + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
    
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Invalid Visitor ID format. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    });
    
/**
 * Creating Product panel which includes Jbuttons, jlabel and jtextfield related to buying products
 */
        productPanel = new JPanel(null);
        productPanel.setBounds(20, 520, 640, 190);
        productPanel.setBackground(Color.WHITE);
        productPanel.setBorder(BorderFactory.createTitledBorder(null, "Product Details", TitledBorder.LEFT, TitledBorder.TOP, titleFont, Color.BLACK));

        //Creating Jlabel and Jtextfield for Artwork name in productPanel
        artworkNameLabel = new JLabel("Artwork Name:");
        artworkNameLabel.setBounds(20, 30, 120, 20);
        artworkNameTF = new JTextField();
        artworkNameTF.setBounds(150, 30, 180, 25);
        productPanel.add(artworkNameLabel);
        productPanel.add(artworkNameTF);

        //Creating Jlabel and Jtextfield for Cancel reason in productPanel
        cancelReasonLabel = new JLabel("Cancel Reason:");
        cancelReasonLabel.setBounds(350, 30, 120, 20);
        cancelReasonTF = new JTextField();
        cancelReasonTF.setBounds(470, 30, 140, 25);
        productPanel.add(cancelReasonLabel);
        productPanel.add(cancelReasonTF);


        //Creating Jlabel and Jtextfield for Artwork price in productPanel
        artworkPriceLabel = new JLabel("Price:");
        artworkPriceLabel.setBounds(20, 70, 120, 20);
        artworkPriceTF = new JTextField();
        artworkPriceTF.setBounds(150, 70, 180, 25);
        productPanel.add(artworkPriceLabel);
        productPanel.add(artworkPriceTF);


        //Creating buy button in productPanel
        JButton buyBtn = new JButton("Buy Product");
        buyBtn.setBounds(350, 70, 120, 30);
        productPanel.add(buyBtn);

        // Action Listener for buy product button
buyBtn.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String visitorIdText = visitorIDTF.getText().trim();
            if (visitorIdText.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Visitor ID cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int visitorId = Integer.parseInt(visitorIdText);

            String artworkName = artworkNameTF.getText().trim();
            if (artworkName.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter an artwork name", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String artworkPriceText = artworkPriceTF.getText().trim();
            if (artworkPriceText.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter an artwork price", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double artworkPrice = Double.parseDouble(artworkPriceText);
            if (artworkPrice <= 0) {
                JOptionPane.showMessageDialog(null, "Artwork price must be greater than zero", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            ArtGalleryVisitor foundVisitor = null;
            for (ArtGalleryVisitor v : artGalleryVisitors) {
                if (v.getVisitorId() == visitorId) { foundVisitor = v; break; }
            }

            if (foundVisitor != null) {
                String msg = foundVisitor.buyProduct(artworkName, artworkPrice);
                JOptionPane.showMessageDialog(null, msg, "Purchase", JOptionPane.INFORMATION_MESSAGE);

                if (msg.toLowerCase().startsWith("purchase successful")) {
                    outputArea.append(
                        "Visitor ID " + visitorId + " purchased artwork: " + artworkName +
                        " (Rs " + String.format("%.2f", artworkPrice) + ")\n"
                    );
                }
            } else {
                JOptionPane.showMessageDialog(null, "Visitor ID " + visitorId + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Invalid input. Please ensure Visitor ID and Artwork Price are valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});

    
    //Cancel product button in productPanel
        JButton cancelBtn = new JButton("Cancel Product");
        cancelBtn.setBounds(480, 70, 130, 30);
        productPanel.add(cancelBtn);


        //Action listener for Cancel product button
        // Action listener for Cancel product button
cancelBtn.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String visitorIdText = visitorIDTF.getText().trim();
            if (visitorIdText.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Visitor ID cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int visitorId = Integer.parseInt(visitorIdText);

            String artworkName = artworkNameTF.getText().trim();
            if (artworkName.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter an artwork name", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String cancelReason = cancelReasonTF.getText().trim();
            if (cancelReason.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter a cancellation reason", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            ArtGalleryVisitor matchedVisitor = null;
            for (ArtGalleryVisitor v : artGalleryVisitors) {
                if (v.getVisitorId() == visitorId) { matchedVisitor = v; break; }
            }

            if (matchedVisitor != null) {
                String msg = matchedVisitor.cancelProduct(artworkName, cancelReason);
                JOptionPane.showMessageDialog(null, msg, "Cancellation", JOptionPane.INFORMATION_MESSAGE);
                outputArea.append("Visitor ID " + visitorId + ": " + msg + "\n");
            } else {
                JOptionPane.showMessageDialog(null, "Visitor ID " + visitorId + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Invalid Visitor ID format. Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});

        
/** 
 * Creating Task panel that includes Jbuttons, JLabel and Jtextfields related to assigning tasks
*/
         taskPanel = new JPanel(null);
         taskPanel.setBounds(360, 20, 300, 270);
         taskPanel.setBackground(Color.WHITE);
         taskPanel.setBorder(BorderFactory.createTitledBorder(null, "Tasks", TitledBorder.LEFT, TitledBorder.TOP, titleFont, Color.BLACK));
 
         //Creating Jlabel and Jtextfield for visitor id in taskVisitor
         JLabel taskVisitorID = new JLabel("Visitor ID:");
         taskVisitorID.setBounds(30, 30, 100, 20);
         taskPanel.add(taskVisitorID);
         JTextField taskVisitorIDTF = new JTextField();
         taskVisitorIDTF.setBounds(130, 30, 130, 25);
         taskPanel.add(taskVisitorIDTF);

        //adding calculate reward button in taskPanel
         calculateRewardBtn = new JButton("Calculate Reward Points");
         calculateRewardBtn.setBounds(30, 190, 230, 30);
         taskPanel.add(calculateRewardBtn);


        // Action Listener for Calculate Reward Points button
        calculateRewardBtn.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
        try {
            String visitorIdText = taskVisitorIDTF.getText().trim();

            if (visitorIdText.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter a Visitor ID", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int visitorId = Integer.parseInt(visitorIdText);
            boolean found = false;

            for (ArtGalleryVisitor visitor : artGalleryVisitors) {
                if (visitor.getVisitorId() == visitorId) {
                    found = true;

                    visitor.calculateRewardPoint();

                    JOptionPane.showMessageDialog(null, 
                        "Reward points calculated successfully for Visitor ID: " + visitorId, 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);

                    outputArea.append("Reward points calculated for Visitor ID: " + visitorId +
                        ". Total Points: " + String.format("%.2f", visitor.getRewardPoints()) + "\n");

                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(null, "Visitor ID not found.", "Not Found", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Invalid Visitor ID. Please enter a valid number", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});
 

       //adding check upgrade button button in taskPanel
         checkUpgradeBtn = new JButton("Check Upgrade");
         checkUpgradeBtn.setBounds(30, 110, 230, 30);
         taskPanel.add(checkUpgradeBtn);
        
         //action listener for check upgrade button
        checkUpgradeBtn.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            try {
            String visitorIdText = taskVisitorIDTF.getText().trim();

            if (visitorIdText.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter a Visitor ID", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int visitorId = Integer.parseInt(visitorIdText);
            boolean found = false;

            for (ArtGalleryVisitor visitor : artGalleryVisitors) {
                if (visitor.getVisitorId() == visitorId) {
                    found = true;

                    if (visitor instanceof StandardVisitor) {
                        StandardVisitor standardVisitor = (StandardVisitor) visitor;
                        standardVisitor.checkDiscountUpgrade();
                        JOptionPane.showMessageDialog(null, "Discount upgrade check performed for Standard Visitor ID: " + visitorId, "Upgrade Checked", JOptionPane.INFORMATION_MESSAGE);
                        outputArea.append("Checked upgrade eligibility for Standard Visitor ID: " + visitorId + "\n");
                    } else {
                        JOptionPane.showMessageDialog(null, "This visitor is not a Standard Visitor.", "Visitor Type Error", JOptionPane.WARNING_MESSAGE);
                        outputArea.append("Visitor ID " + visitorId + " is not a Standard Visitor. Cannot check upgrade.\n");
                    }
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(null, "Visitor ID not found.", "Not Found", JOptionPane.ERROR_MESSAGE);
            }

             } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Invalid Visitor ID. Please enter a valid number", "Input Error", JOptionPane.ERROR_MESSAGE);
             } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
             }
        }
    });

        

         //adding calculate discount button in taskPanel
         calculateDiscountBtn = new JButton("Calculate Discount");
         calculateDiscountBtn.setBounds(30, 150, 230, 30);
         taskPanel.add(calculateDiscountBtn);

        // Action listener for Calculate Discount button in taskPanel
        calculateDiscountBtn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        try {
            String idText = taskVisitorIDTF.getText().trim();
            if (idText.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Visitor ID cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int visitorId = Integer.parseInt(idText);
            ArtGalleryVisitor matchedVisitor = null;

            for (ArtGalleryVisitor visitor : artGalleryVisitors) {
                if (visitor.getVisitorId() == visitorId) {
                    matchedVisitor = visitor;
                    break;
                }
            }

            if (matchedVisitor != null) {
                double discount = matchedVisitor.calculateDiscount();
                if (discount > 0) {
                    JOptionPane.showMessageDialog(null, 
                        String.format("Discount of Rs %.2f applied to Visitor ID: %d", discount, visitorId));
                } else {
                    JOptionPane.showMessageDialog(null, "No product purchased yet. Discount not applicable.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Visitor ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Invalid Visitor ID format. Please enter a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});

        //Adding display button in taskspanel
         displayBtn = new JButton("Display Details");
         displayBtn.setBounds(30, 70, 230, 30);
         taskPanel.add(displayBtn);

         // ActionListener for Display Details button
        displayBtn.addActionListener(new ActionListener() {
        @Override
         public void actionPerformed(ActionEvent e) {
        if (artGalleryVisitors.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No visitors found.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        outputArea.setText("===== All Visitor Details =====\n\n");

        for (ArtGalleryVisitor visitor : artGalleryVisitors) {
            outputArea.append(visitor.getDisplayDetails() + "\n-----------------------------\n\n");
        }
    }
});



     //adding Asign advisor button in taskPanel
     assignAdvisorBtn = new JButton("Assign Personal Art Advisor");
     assignAdvisorBtn.setBounds(30, 230, 230, 30);
     taskPanel.add(assignAdvisorBtn);

     //Action listener for assign advisor button in taskPanel
     assignAdvisorBtn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String visitorIdText = taskVisitorIDTF.getText().trim();
    
                if (visitorIdText.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter a Visitor ID", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
    
                int visitorId = Integer.parseInt(visitorIdText);
                ArtGalleryVisitor matchedVisitor = null;
    
                for (ArtGalleryVisitor visitor : artGalleryVisitors) {
                    if (visitor.getVisitorId() == visitorId) {
                        matchedVisitor = visitor;
                        break;
                    }
                }
    
                if (matchedVisitor == null) {
                    JOptionPane.showMessageDialog(null, "Visitor ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
    
        // Checking if the visitor is an instance of EliteVisitor
                if (matchedVisitor instanceof EliteVisitor) {
                    EliteVisitor eliteVisitor = (EliteVisitor) matchedVisitor;
                    eliteVisitor.assignPersonalArtAdvisor(); 
                    JOptionPane.showMessageDialog(null, "Personal Art Advisor assigned successfully to Elite Visitor ID: " + visitorId, "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "This operation is only available for Elite Visitors.", "Not Allowed", JOptionPane.WARNING_MESSAGE);
                }
    
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Invalid Visitor ID. Please enter a numeric value.", "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    });
    
   
//Creating field panel
         fieldPanel = new JPanel(null);
         fieldPanel.setBounds(360, 300, 300, 200);
         fieldPanel.setBackground(Color.WHITE);
         fieldPanel.setBorder(BorderFactory.createTitledBorder(null, "Fields", TitledBorder.LEFT, TitledBorder.TOP, titleFont, Color.BLACK));
 

         //adding save button in fieldPanel
         saveBtn = new JButton("Save to File");
         saveBtn.setBounds(30, 30, 230, 30);
         fieldPanel.add(saveBtn);

         saveBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String fileName = "VisitorDetails.txt";
                    java.io.PrintWriter writer = new java.io.PrintWriter(fileName);
        
                    // Header row with full field names (using naming style matching your UI labels)
                    writer.printf("%-6s %-20s %-10s %-15s %-15s %-12s %-12s %-10s %-14s %-12s %-13s %-20s %-10s %-10s\n",
                    "ID", "Full Name", "Gender", "Contact", "Reg Date", "Ticket Type",
                    "Ticket Cost", "Visit Ct", "Reward Pts", "Cancel Ct", "Cancel Lim",
                    "Artwork Name", "Active", "Bought");

                    for (ArtGalleryVisitor v : artGalleryVisitors) {
                        writer.printf("%-6d %-20s %-10s %-15s %-15s %-12s %-12.2f %-9s %-14.2f %-12d %-13d %-10s %-10s %-20s\n",
                                v.getVisitorId(),
                                v.getFullName(),
                                v.getGender(),
                                v.getContactNumber(),
                                v.getRegistrationDate(),
                                v.getTicketType(),
                                v.getTicketCost(),
                                v.getVisitCount(),
                                v.getRewardPoints(),
                                v.getCancelCount(),
                                v.getCancelLimit(),
                                (v.getArtworkName() != null ? v.getArtworkName() : "None"),
                                (v.getIsActive() ? "Yes" : "No"),
                                (v.getIsBought() ? "Yes" : "No")
                        );
                    }
        
                    writer.close();
                    JOptionPane.showMessageDialog(null, "Visitor details saved to " + fileName);
        
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error saving visitor details: " + ex.getMessage(),
                            "File Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        //adding  read button in fieldPanel
        readFromFileButton = new JButton("Read From File");
        readFromFileButton.setBounds(20, 90, 130, 30);
        fieldPanel.add(readFromFileButton);
        readFromFileButton.setBounds(30, 65, 230, 30);

        //Action listener for read button
         readFromFileButton.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent e) {
        JFrame fileFrame = new JFrame("Saved Visitor Records");
        fileFrame.setSize(800, 400);
        fileFrame.setLocationRelativeTo(null);

        JTextArea fileTextArea = new JTextArea();
        fileTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(fileTextArea);
        fileFrame.add(scrollPane);

        try {
            FileReader reader = new FileReader("VisitorDetails.txt");
            Scanner scanner = new Scanner(reader);
            while (scanner.hasNextLine()) {
                fileTextArea.append(scanner.nextLine() + "\n");
            }
            scanner.close();
            reader.close();
            fileFrame.setVisible(true);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error reading file: " + ex.getMessage());
        }
    }
});

        

        //adding generate bill button in fieldPanel
         generateBillBtn = new JButton("Generate Bill");
         generateBillBtn.setBounds(30, 100, 230, 30);
         fieldPanel.add(generateBillBtn);

         // Action Listener for Generate Bill button (paste inside your constructor where you add other listeners)
generateBillBtn.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        String idText = taskVisitorIDTF.getText().trim();

        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter Visitor ID", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int visitorId = Integer.parseInt(idText);

            // Find visitor by ID
            ArtGalleryVisitor matchedVisitor = null;
            for (ArtGalleryVisitor visitor : artGalleryVisitors) {
                if (visitor.getVisitorId() == visitorId) {
                    matchedVisitor = visitor;
                    break;
                }
            }

            if (matchedVisitor == null) {
                JOptionPane.showMessageDialog(null, "Visitor ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!matchedVisitor.getIsBought()) {
                JOptionPane.showMessageDialog(
                    null,
                    "No purchase found for this visitor. Please buy a product first.",
                    "No Purchase",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            matchedVisitor.calculateDiscount();
            matchedVisitor.generateBill();

            StringBuilder bill = new StringBuilder();
            bill.append("===== Art Gallery Bill =====\n\n");
            bill.append("Visitor ID: ").append(matchedVisitor.getVisitorId()).append("\n");
            bill.append("Visitor Name: ").append(matchedVisitor.getFullName()).append("\n");
            bill.append("Ticket Type: ").append(matchedVisitor.getTicketType()).append("\n");
            bill.append("Registration Date: ").append(matchedVisitor.getRegistrationDate()).append("\n\n");

            bill.append("Artwork Name: ").append(
                matchedVisitor.getArtworkName() == null ? "None" : matchedVisitor.getArtworkName()
            ).append("\n");

            bill.append(String.format("Artwork Price: Rs %.2f%n", matchedVisitor.getArtworkPrice()));
            bill.append(String.format("Discount Amount: Rs %.2f%n", matchedVisitor.getDiscountAmount()));
            bill.append(String.format("Final Price: Rs %.2f%n", matchedVisitor.getFinalPrice()));

            bill.append(String.format("Reward Points: %.2f%n", matchedVisitor.getRewardPoints()));
            outputArea.setText(bill.toString());

            String filename = "Bill_Visitor_" + visitorId + ".txt";
            try (java.io.FileWriter writer = new java.io.FileWriter(filename)) {
                writer.write(bill.toString());
                JOptionPane.showMessageDialog(null, "Bill generated and saved as: " + filename);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Failed to save bill file.", "File Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Invalid Visitor ID format. Please enter a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "An unexpected error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});
        //adding clear button in fields panel
        clearBtn = new JButton("Clear");
         clearBtn.setBounds(30, 140, 230, 30);
         fieldPanel.add(clearBtn);

         //Actionlistener for clear button

       clearBtn.addActionListener(new ActionListener() {
       @Override public void actionPerformed(ActionEvent e) {
        int confirm = JOptionPane.showConfirmDialog(null, "Clear all fields and display area?",
                "Confirm Clear", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        visitorIDTF.setText("");
        fullNameTF.setText("");
        contactNumberTF.setText("");
        genderGroup.clearSelection();
        dayCombo.setSelectedIndex(0);
        monthCombo.setSelectedIndex(0);
        yearCombo.setSelectedIndex(0);
        ticketTypeCombo.setSelectedIndex(0);
        ticketPriceTF.setText("");
        artworkNameTF.setText("");
        artworkPriceTF.setText("");
        cancelReasonTF.setText("");
        outputArea.setText(""); // clear display area too
        JOptionPane.showMessageDialog(null, "All fields have been cleared.", "Cleared", JOptionPane.INFORMATION_MESSAGE);
    }
});

        
/*Creating display panel for displaying all the outputs
 * ALl the outputs are displayed here after clicking the display button
 */
   displayPanel = new JPanel(null);
    displayPanel.setBounds(680, 20, 630, 670);
    displayPanel.setBackground(Color.WHITE);
    displayPanel.setBorder(BorderFactory.createTitledBorder(null, "Display Area", TitledBorder.LEFT, TitledBorder.TOP, titleFont, Color.BLACK));

    // Create outputArea
    outputArea = new JTextArea();
    outputArea.setEditable(false);
    outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));


    JScrollPane scroll = new JScrollPane(outputArea);
    scroll.setBounds(10, 20, 600, 620);
    displayPanel.add(scroll);

    // Add all panels to the frame
    add(visitorDetailsPanel);
    add(taskPanel);
    add(fieldPanel);
    add(productPanel);
    add(displayPanel);

    // Set frame visible
    setVisible(true);
}

   /**
   * Main method - Launches the application
   */
public static void main(String[] args) {
    new ArtGalleryGUI();
}
}
