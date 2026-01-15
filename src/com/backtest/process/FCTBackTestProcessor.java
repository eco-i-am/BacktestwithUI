package com.backtest.process;

import java.util.ArrayList;
import java.util.List;

import com.backtest.data.DataFile;
import com.backtest.data.OHLC;
import com.backtest.data.TradeExecution;

public class FCTBackTestProcessor {

	public List<TradeExecution> process(DataFile data ,String stopLoss, String takeProfit, String textSpread){
		
		List<TradeExecution> result = new ArrayList();
		Double support = null;
		Double resistance = null;
		Double nextSupport = 0.00;
		Double nextResistance = 0.00;
		Double SL = Double.parseDouble(stopLoss);
		Double TP = Double.parseDouble(takeProfit);
		Double spread =Double.parseDouble(textSpread);
		Double range = null;
		Double previousDayOpeningPrice = null;
		Double previousDayClosingPrice;

		
		int multiplier = (int) Math.pow(10, data.getDecimal());

		List <OHLC>input =data.getData();
		
		for(int current= 0;current<input.size(); current++) {
			OHLC candle = input.get(current);
			String direction = getDirection(candle);
			double openPrice = candle.getOpen();
			double closePrice = candle.getClose();
			
			
			//update opening and closing price
			
			//if opening is greater than closing buy 2nd candle
			
			if(current ==0)
			{
				previousDayOpeningPrice = openPrice;
			}
			
			if(current>2 && !input.get(current-1).getDate().equals(input.get(current-2).getDate())) 
			{
				previousDayClosingPrice = input.get(current-1).getClose();
				
				
				
				support = nextSupport;
				resistance =nextResistance;
				System.out.println(input.get(current).getDate()+": R:"+ resistance+" ,S:"+support);
				range = (resistance - support)*100;
				if (getDirection(input.get(current-1))=="UP")
				{
					nextSupport = input.get(current-1).getOpen();
					nextResistance = input.get(current-1).getClose();
				}
				else {
					nextResistance = input.get(current-1).getOpen();
					nextSupport = input.get(current-1).getClose();
				}
				
				
				if(previousDayOpeningPrice>previousDayClosingPrice)
				{
					OHLC executionCandle = input.get(current);
					int highestGain=0;
					int highestLoss=0;
					for (int nextCandle =1; nextCandle + current < input.size(); nextCandle++ )
					{
						OHLC exitCandle = input.get(nextCandle +current);
						if((exitCandle.getHigh()-executionCandle.getOpen())*multiplier>highestGain)
						{
							highestGain = (int) ((exitCandle.getHigh()-executionCandle.getOpen())*multiplier);
						}
						
						if((exitCandle.getLow()-executionCandle.getOpen())*multiplier>highestLoss)
						{
							highestLoss = (int) ((exitCandle.getLow()-executionCandle.getOpen())*multiplier);
						}
						if(((exitCandle.getHigh()-executionCandle.getOpen())*multiplier)>(TP+spread))
						{
							result.add(new TradeExecution(executionCandle.getDate(), executionCandle.getTime(), "BUY", exitCandle.getDate(), exitCandle.getTime(), String.valueOf( nextCandle -1), String.valueOf(highestLoss), "TP", takeProfit, String.valueOf(range),"n/a","n/a","n/a",""));
							break;
						}
						else if(((executionCandle.getOpen()-exitCandle.getLow())*multiplier)>(SL-spread))
						{
							result.add(new TradeExecution(executionCandle.getDate(), executionCandle.getTime(), "BUY", exitCandle.getDate(), exitCandle.getTime(), String.valueOf( nextCandle -1), String.valueOf(highestGain), "SL", "-"+stopLoss, String.valueOf(range),"n/a","n/a","n/a",""));
							break;
						}else if(nextCandle + current == input.size())
						{		
							result.add(new TradeExecution(executionCandle.getDate(), executionCandle.getTime(), "BUY", "-", "-", "-", "Reversal", "Open", "-", String.valueOf(range),"n/a","n/a","n/a",""));
							break;
						}
					}	
				}
					
				
				else {

					OHLC executionCandle = input.get(current);


					int highestGain=0;
					int highestLoss=0;
					for (int nextCandle =0; nextCandle + current < input.size(); nextCandle++ )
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
							result.add(new TradeExecution(executionCandle.getDate(), executionCandle.getTime(), "SELL", exitCandle.getDate(), exitCandle.getTime(), String.valueOf( nextCandle), String.valueOf( highestLoss), "TP", takeProfit, String.valueOf(range),"n/a","n/a","n/a",""));
							break;
						}
						else if(((exitCandle.getHigh()-executionCandle.getOpen())*multiplier)>(SL-spread))
						{
							result.add(new TradeExecution(executionCandle.getDate(), executionCandle.getTime(), "SELL", exitCandle.getDate(), exitCandle.getTime(), String.valueOf( nextCandle), String.valueOf( highestGain), "SL", "-"+stopLoss, String.valueOf(range),"n/a","n/a","n/a",""));
							break;
						}else if(nextCandle + current == input.size())
						{		
							result.add(new TradeExecution(executionCandle.getDate(), executionCandle.getTime(), "SELL", "-", "-", "-", "Reversal", "Open", "-", String.valueOf(range),"n/a","n/a","n/a",""));
							break;
						}
					}	
					
				}

				
				previousDayOpeningPrice = input.get(current-1).getOpen();
			
				
				
			}
				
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
