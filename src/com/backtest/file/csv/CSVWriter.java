package com.backtest.file.csv;

import java.io.FileWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.backtest.data.TradeExecution;

public class CSVWriter {

	
public void writeCSV(List<TradeExecution> items, String file) {
	FileWriter csvWriter;
	try {
		csvWriter = new FileWriter(file);

		csvWriter.append("Entry Date");
		csvWriter.append(",");
		csvWriter.append("Year");
		csvWriter.append(",");
		csvWriter.append("Day");
		csvWriter.append(",");
		csvWriter.append("Entry Time");
		csvWriter.append(",");
		csvWriter.append("Action");		
		csvWriter.append(",");
		csvWriter.append("BO Type");
		csvWriter.append(",");
		csvWriter.append("Range of Previous");
		csvWriter.append(",");
		csvWriter.append("Range Today");
		csvWriter.append(",");
		csvWriter.append("BO Size with wicks");
		csvWriter.append(",");
		csvWriter.append("BO size");
		csvWriter.append(",");
		csvWriter.append("Exit Date");
		csvWriter.append(",");
		csvWriter.append("Exit Time");
		csvWriter.append(",");
		csvWriter.append("Duration");
		csvWriter.append(",");
		csvWriter.append("Reversal");
		csvWriter.append(",");
		csvWriter.append("Result");
		csvWriter.append(",");
		csvWriter.append("Result Value");
		csvWriter.append("\n");

		for (TradeExecution rowData : items) {
			csvWriter.append(rowData.getEntryDate().replace(".", "-"));

			
			csvWriter.append(",");

			csvWriter.append(rowData.getEntryDate().toString().substring(0, 4));
			csvWriter.append(",");
			  String inputDate = rowData.getEntryDate();
			  SimpleDateFormat format1 = new SimpleDateFormat("yyyy.MM.dd");
			  Date dt1 = null;
			try {
				dt1 = format1.parse(inputDate);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			  DateFormat format2 = new SimpleDateFormat("EEE"); 
			csvWriter.append(format2.format(dt1));
			csvWriter.append(",");
			csvWriter.append(rowData.getEntryTime());
			csvWriter.append(",");
			csvWriter.append(rowData.getAction());
			csvWriter.append(",");
			csvWriter.append(rowData.getTypeOfBOCandle());
			csvWriter.append(",");
			csvWriter.append(rowData.getRange());
			csvWriter.append(",");
			csvWriter.append(rowData.getDayRange());
			csvWriter.append(",");
			csvWriter.append(rowData.getSizeBO());
			csvWriter.append(",");
			csvWriter.append(rowData.getSizeBOwithWicks());
			csvWriter.append(",");
			csvWriter.append(rowData.getExitDate().replace(".", "-"));
			csvWriter.append(",");
			csvWriter.append(rowData.getExitTime());
			csvWriter.append(",");
			csvWriter.append(rowData.getDuration());
			csvWriter.append(",");
			csvWriter.append(rowData.getReversal());
			csvWriter.append(",");
			csvWriter.append(rowData.getOutcome());
			csvWriter.append(",");
			csvWriter.append(rowData.getOutcomeValue());
		    csvWriter.append("\n");
		}

		csvWriter.flush();
		csvWriter.close();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}	
	
}
