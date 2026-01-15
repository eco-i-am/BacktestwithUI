package com.backtest.file.csv;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

import com.backtest.data.DataFile;
import com.backtest.data.OHLC;

public class CSVReader {

	public DataFile readCSV(String fileName) {
		
		DataFile result;
		int decimal = 0;
		
		
		List<OHLC> data = new ArrayList<>();
        BufferedReader br;
		try {
			br = new BufferedReader(new FileReader(fileName));

        	String line = br.readLine();
        	while (line != null) {

                String[] attributes = line.split(",");
                
                if (decimal< noOfDecimal(attributes[2]))
                {
                	decimal= noOfDecimal(attributes[2]);
                }
                OHLC ohlc= new OHLC(attributes[0], attributes[1], Double.parseDouble(attributes[2]), Double. parseDouble(attributes[3]), Double. parseDouble(attributes[4]), Double. parseDouble(attributes[5]), Double. parseDouble(attributes[6]));
                data.add(ohlc);
                line = br.readLine();
        	}
        
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
		
		result = new DataFile(data, decimal, "H1");
		return result;
		
	}
	
	public static int noOfDecimal(String d) {
		int n2=0;
		String s=d;
		StringTokenizer t=new StringTokenizer(s,".");
		String s1=t.nextToken();
		String s2=t.nextToken();
		n2=s2.length();
		if(s1.charAt(0)=='0') {
		}
		if(n2!=1)
		if(s2.charAt(s2.length()-1)=='0')
		n2=s2.length()-1;
		return n2;
		}

	
	private String getTimeFrame() {
		return "H1";
	}
	
}
