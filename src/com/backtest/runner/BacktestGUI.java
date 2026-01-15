package com.backtest.runner;

import java.awt.BorderLayout;
import java.awt.Desktop;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;

import com.backtest.data.DataFile;
import com.backtest.data.OHLC;
import com.backtest.data.TradeExecution;
import com.backtest.file.csv.CSVReader;
import com.backtest.file.csv.CSVWriter;
import com.backtest.process.BackTestProcessor;
import com.backtest.process.FCTBackTestProcessor;

public class BacktestGUI {
String filename;

DataFile data;
	
	public BacktestGUI(){
		
		
		JFrame frame = new JFrame();
		JLabel labelFileName = new JLabel("Filename");
		JButton button = new JButton("...");
		JTextField fieldFileName = new JTextField(10);
		JLabel labelProfit = new JLabel("TP"); 
		JLabel labelLoss = new JLabel("SL"); 
		JLabel labelSpread = new JLabel("Spread"); 
		JTextField fieldProfit = new JTextField(8); 
		JTextField fieldLoss = new JTextField(8); 
		JTextField fieldSpread = new JTextField(8); 
		String[] choices = { "S1", "FCT" };
		JComboBox<String> jComboBox = new JComboBox<>(choices);
		jComboBox.setBounds(80, 50, 140, 20);

		
		 button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		            JFileChooser fileChooser = new JFileChooser();
		            FileNameExtensionFilter xmlFilter = new FileNameExtensionFilter("*.csv", "csv");
		            fileChooser.setFileFilter(xmlFilter);
		            int option = fileChooser.showOpenDialog(frame);
		            if(option == JFileChooser.APPROVE_OPTION){
		               File file = fileChooser.getSelectedFile();
		               fieldFileName.setText(file.getAbsolutePath());
		       		fieldProfit.setText("400");
		    		fieldLoss.setText("2000");
		    		fieldSpread.setText("40");
		            }else{
		            	fieldFileName.setText("");
		            }

	            	filename = fieldFileName.getText();
	            	data = new CSVReader().readCSV(filename);
			
	      }});
		
		JPanel panel = new JPanel();
		panel.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
		panel.setLayout(new FlowLayout());
		
		panel.add(labelFileName);
		panel.add(fieldFileName);
		panel.add(button);

		JPanel panel2 = new JPanel();
		panel2.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));

		panel2.add(jComboBox);
		
		JPanel panel3 = new JPanel();
		panel3.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
		panel3.setLayout(new FlowLayout());
		panel3.add(labelProfit);
		panel3.add(fieldProfit);
		panel3.add(labelLoss);
		panel3.add(fieldLoss);
		panel3.add(labelSpread);
		panel3.add(fieldSpread);

		
		
		JPanel panel4 = new JPanel();
		JButton processButton = new JButton("Process");

		

		processButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	String profit = fieldProfit.getText();
        		String loss = fieldLoss.getText();
        		String spread = fieldSpread.getText();
String strat = jComboBox.getSelectedItem().toString();
				List<TradeExecution> result = null;
        		if(strat=="S1")
        		{
        			result = new BackTestProcessor().process(data, loss,profit, spread);
        		}
        		else if (strat=="FCT")
        		{
        			result = new FCTBackTestProcessor().process(data, loss,profit, spread);}
        			
            	// parent component of the dialog
            	 
            	String filename = strat+" "+profit+"-"+loss+".csv";
            	new CSVWriter().writeCSV(result,filename);
            	try {
					Desktop.getDesktop().open(new File(filename));
				} catch (IOException e1) {
					e1.printStackTrace();
				}
            }
        });
		panel4.add(processButton);
		
		frame.add(panel, BorderLayout.PAGE_START);
		frame.add(panel2, BorderLayout.BEFORE_LINE_BEGINS);
		frame.add(panel3, BorderLayout.CENTER);
		frame.add(panel4, BorderLayout.PAGE_END);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.pack();
		frame.setVisible(true);
		
	}
	
	
	public static void main(String[] args) {
		new BacktestGUI();

	}


}
