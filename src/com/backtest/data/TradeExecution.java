package com.backtest.data;

public class TradeExecution {
	private final String entryDate;
	private final String entryTime;
	private final String action;
	private final String typeOfBOCandle;
	private final String range;
	private final String dayRange;
	private final String sizeBO;
	private final String sizeBOwithWicks;
	private final String exitDate;
	private final String exitTime;
	private final String duration;
	private final String reversal;
	private final String outcome;
	private final String outcomeValue;
	
	/**
	 * Constructor for TradeExecution
	 * @param entryDate
	 * @param entryTime
	 * @param action
	 * @param exitDate
	 * @param exitTime
	 * @param duration
	 * @param reversal
	 * @param outcome
	 * @param outcomeValue
	 */
	public TradeExecution(String entryDate, String entryTime, String action, String exitDate, String exitTime,
			String duration, String reversal, String outcome, String outcomeValue, String range, String sizeBO, String sizeBOwithWicks, String typeOfBOCandle, String dayRange) {
		super();
		this.entryDate = entryDate;
		this.entryTime = entryTime;
		this.action = action;
		this.typeOfBOCandle = typeOfBOCandle;
		this.exitDate = exitDate;
		this.exitTime = exitTime;
		this.duration = duration;
		this.reversal = reversal;
		this.outcome = outcome;
		this.outcomeValue = outcomeValue;
		this.range = range;
		this.sizeBO = sizeBO;
		this.sizeBOwithWicks = sizeBOwithWicks;

		this.dayRange = dayRange;
	}

	public final String getTypeOfBOCandle() {
		return typeOfBOCandle;
	}

	public final String getSizeBO() {
		return sizeBO;
	}

	public final String getSizeBOwithWicks() {
		return sizeBOwithWicks;
	}

	@Override
	public String toString() {
		return "TradeExecution [entryDate=" + entryDate + ", entryTime=" + entryTime + ", action=" + action
				+ ", exitDate=" + exitDate + ", exitTime=" + exitTime + ", duration=" + duration + ", reversal="
				+ reversal + ", outcome=" + outcome + ", outcomeValue=" + outcomeValue + "]";
	}

	public final String getEntryDate() {
		return entryDate;
	}

	public final String getEntryTime() {
		return entryTime;
	}

	public final String getAction() {
		return action;
	}

	public final String getExitDate() {
		return exitDate;
	}

	public final String getExitTime() {
		return exitTime;
	}

	public final String getDuration() {
		return duration;
	}

	public final String getReversal() {
		return reversal;
	}

	public final String getOutcome() {
		return outcome;
	}

	public final String getOutcomeValue() {
		return outcomeValue;
	}

	public final String getRange() {
		return range;
	}

	public String getDayRange() {
		return dayRange;
	}
	

}
