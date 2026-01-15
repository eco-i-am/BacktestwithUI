package com.backtest.data;

import java.util.List;

public class DataFile {
	
	private final List<OHLC> data;
	
	private final int decimal;
	
	private final String timeFrame;

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((data == null) ? 0 : data.hashCode());
		result = prime * result + decimal;
		result = prime * result + ((timeFrame == null) ? 0 : timeFrame.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DataFile other = (DataFile) obj;
		if (data == null) {
			if (other.data != null)
				return false;
		} else if (!data.equals(other.data))
			return false;
		if (decimal != other.decimal)
			return false;
		if (timeFrame == null) {
			if (other.timeFrame != null)
				return false;
		} else if (!timeFrame.equals(other.timeFrame))
			return false;
		return true;
	}

	public final List<OHLC> getData() {
		return data;
	}

	public final int getDecimal() {
		return decimal;
	}

	public final String getTimeFrame() {
		return timeFrame;
	}

	public DataFile(List<OHLC> data, int decimal, String timeFrame) {
		super();
		this.data = data;
		this.decimal = decimal;
		this.timeFrame = timeFrame;
	}
	
	
}
