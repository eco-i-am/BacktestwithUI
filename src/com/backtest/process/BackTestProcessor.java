package com.backtest.process;

import java.util.ArrayList;
import java.util.List;

import com.backtest.data.DataFile;
import com.backtest.data.OHLC;
import com.backtest.data.TradeExecution;

public class BackTestProcessor {

	public List<TradeExecution> process(DataFile data ,String stopLoss, String takeProfit, String textSpread){
		
		List<TradeExecution> result = new ArrayList();
		Double support = null;
		Double resistance = null;
		Double nextSupport = null;
		Double nextResistance = null;
		Double threshold = 0.5;
		Double SL = Double.parseDouble(stopLoss);
		Double TP = Double.parseDouble(takeProfit);
		Double spread =Double.parseDouble(textSpread);
		Double range = null;
		Double highToday = null;
		Double lowToday = null;
		int multiplier = (int) Math.pow(10, data.getDecimal());

		boolean hasBuy = false;
		boolean hasSell = false;
		
		List <OHLC>input =data.getData();
		
		for(int current= 0;current<input.size(); current++) {
			OHLC candle = input.get(current);
			String direction = getDirection(candle);
			double openPrice = candle.getOpen();
			double closePrice = candle.getClose();
			double highPrice = candle.getHigh();
			double lowPrice = candle.getLow();
			double sizeBO = (candle.getHigh() - candle.getLow())*100;

			double sizeBOwick = Math.abs(candle.getOpen() - candle.getClose())*100;
			String typeOfBOCandle = candle.getOpen()>candle.getClose() ? "BEAR" : "BULL";

			
			//update support and resistance after period separator
			if(current>2 && !input.get(current-1).getDate().equals(input.get(current-2).getDate())) 
			{
/**
				System.out.println("date-1:"+input.get(current-1).getDate());
				System.out.println("date-2:"+input.get(current-2).getDate());
				System.out.println("date:"+input.get(current).getDate());
				System.out.println("time:"+input.get(current).getTime());
				System.out.println("S:"+nextSupport);
				System.out.println("R:"+nextResistance);
				
				**/

				highToday = highPrice;
				lowToday = lowPrice;
				if (!hasSell && !hasBuy)
				{
					result.add(new TradeExecution(input.get(current-2).getDate(), "", "NO TRADE", "", "", "", "", "", "", String.valueOf(range),String.valueOf(sizeBO),String.valueOf(sizeBOwick),"",""));

				}
				support = nextSupport;
				resistance =nextResistance;
				range = (resistance - support)*100;
				hasSell = false;
				hasBuy = false;
				if (getDirection(input.get(current-1))=="UP")
				{
					nextSupport = input.get(current-1).getOpen();
					nextResistance = input.get(current-1).getClose();
				}
				else {
					nextResistance = input.get(current-1).getOpen();
					nextSupport = input.get(current-1).getClose();
				}
				
			}
			//getting next support and resistance
			if("UP".equals(direction)) {
				if (nextSupport == null ||openPrice< nextSupport) {
					//System.out.println("NS:"+openPrice);
					nextSupport = openPrice;
				}else if(nextResistance == null||closePrice >nextResistance){
					//System.out.println("NR:"+closePrice);
					nextResistance = closePrice;
				}
			}
			
			else if("DOWN".equals(direction)){
				if(nextSupport == null || closePrice < nextSupport)

				{
					//System.out.println("NS:"+closePrice);
					nextSupport = closePrice;
				}else if(nextResistance == null|| openPrice > nextResistance) {
					//System.out.println("NR:"+openPrice);
					nextResistance = openPrice;
				}
			}
			
			
			if(highToday != null && highPrice>highToday)
			{

				highToday = highPrice;
			}

			if(lowToday != null && lowPrice<lowToday)
			{
				lowToday = lowPrice;
			}
			
			
			
			if (support!=null && resistance!=null && current+1 < input.size())
			{
				//check if has buy and exceed resistance
				if (!hasBuy && ((openPrice+closePrice)*threshold)>resistance)
				{
					//System.out.println("buy");
					OHLC executionCandle = input.get(current+1);
					//System.out.println(executionCandle);
						// traverse next candle check if it hits SL or TP or if last data
						//do buy on next candle
						int highestGain=0;
						int highestLoss=0;
						for (int nextCandle =1; nextCandle + current < input.size(); nextCandle++ )
						{
							OHLC exitCandle = input.get(nextCandle +current);
							if((exitCandle.getHigh()-executionCandle.getOpen())*multiplier>highestGain)
							{
								highestGain = (int) ((exitCandle.getHigh()-executionCandle.getOpen())*multiplier);
							}
							
							if((executionCandle.getOpen()-exitCandle.getLow())*multiplier>highestLoss)
							{
								highestLoss = (int) ((executionCandle.getOpen()-exitCandle.getLow())*multiplier);
							}
							if(((exitCandle.getHigh()-executionCandle.getOpen())*multiplier)>(TP+spread))
							{
								result.add(new TradeExecution(executionCandle.getDate(), executionCandle.getTime(), "BUY", exitCandle.getDate(), exitCandle.getTime(), String.valueOf( nextCandle -1), String.valueOf(highestLoss), "TP", takeProfit, String.valueOf(range),String.valueOf(sizeBO),String.valueOf(sizeBOwick),typeOfBOCandle,String.valueOf((executionCandle.getOpen() - lowToday)*100)));
								break;
							}
							else if(((executionCandle.getOpen()-exitCandle.getLow())*multiplier)>(SL-spread))
							{
								result.add(new TradeExecution(executionCandle.getDate(), executionCandle.getTime(), "BUY", exitCandle.getDate(), exitCandle.getTime(), String.valueOf( nextCandle -1), String.valueOf(highestGain), "SL", "-"+stopLoss, String.valueOf(range),String.valueOf(sizeBO),String.valueOf(sizeBOwick),typeOfBOCandle,String.valueOf((executionCandle.getOpen() - lowToday)*100)));
								break;
							}else if(nextCandle + current == input.size())
							{		
								result.add(new TradeExecution(executionCandle.getDate(), executionCandle.getTime(), "BUY", "-", "-", "-", "Reversal", "Open", "-", String.valueOf(range),String.valueOf(sizeBO),String.valueOf(sizeBOwick),typeOfBOCandle,String.valueOf((executionCandle.getOpen() - lowToday)*100)));
								break;
							}
						}			
					hasBuy = true;
				}
				
			
				
				//check if has sell and exceed support
				if (!hasSell && ((openPrice+closePrice)*threshold)<support && current+1 < input.size())
				{

					OHLC executionCandle = input.get(current+1);

					//System.out.println("sell");
					//System.out.println(executionCandle);
					// traverse next candle check if it hits SL or TP or if last data
					//do sell on next candle

					int highestGain=0;
					int highestLoss=0;
					for (int nextCandle =1; nextCandle + current < input.size(); nextCandle++ )
					{
						OHLC exitCandle = input.get(nextCandle +current);
						if((executionCandle.getOpen()-exitCandle.getLow())*multiplier>highestGain)
						{
							highestGain = (int) ((executionCandle.getOpen()-exitCandle.getLow())*100);
						}
						
						if((exitCandle.getHigh()-executionCandle.getOpen())*multiplier>highestLoss)
						{
							highestLoss = (int) ((exitCandle.getHigh()-executionCandle.getOpen())*100);
						}
						//System.out.println("O-L"+((executionCandle.getOpen()-exitCandle.getLow())*100));
						//System.out.println("H-O"+((exitCandle.getHigh()-executionCandle.getOpen())*100));
						if(((executionCandle.getOpen()-exitCandle.getLow())*multiplier)>(TP+spread))
						{
							result.add(new TradeExecution(executionCandle.getDate(), executionCandle.getTime(), "SELL", exitCandle.getDate(), exitCandle.getTime(), String.valueOf( nextCandle -1), String.valueOf( highestLoss), "TP", takeProfit, String.valueOf(range),String.valueOf(sizeBO),String.valueOf(sizeBOwick),typeOfBOCandle,String.valueOf((highToday- executionCandle.getOpen() )*100)));
							break;
						}
						else if(((exitCandle.getHigh()-executionCandle.getOpen())*multiplier)>(SL-spread))
						{
							result.add(new TradeExecution(executionCandle.getDate(), executionCandle.getTime(), "SELL", exitCandle.getDate(), exitCandle.getTime(), String.valueOf( nextCandle -1), String.valueOf( highestGain), "SL", "-"+stopLoss, String.valueOf(range),String.valueOf(sizeBO),String.valueOf(sizeBOwick),typeOfBOCandle,String.valueOf((highToday- executionCandle.getOpen() )*100)));
							break;
						}else if(nextCandle + current == input.size())
						{		
							result.add(new TradeExecution(executionCandle.getDate(), executionCandle.getTime(), "SELL", "-", "-", "-", "Reversal", "Open", "-", String.valueOf(range),String.valueOf(sizeBO),String.valueOf(sizeBOwick),typeOfBOCandle,String.valueOf((highToday- executionCandle.getOpen() )*100)));
							break;
						}
					}	

					hasSell = true;
				}

				
			}
			
			
			
			
			
		}
		
		
		return result;
		
	}

	private String getDirection(OHLC item) {
		String direction = null;
		
		if (item.getOpen()>item.getClose()) {
			direction = "DOWN";}
			else if(item.getOpen()<item.getClose())  {
				direction = "UP";
				}
			else if(item.getOpen()==item.getClose()) {
				direction = "STALE";
			}
		return direction;
	};

}
