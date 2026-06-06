package com.wordsearch.databean;

/*
 * This will keep track of the letter position in the grid
 */
public class LetterPosition {
	private String letter;
	private Integer xCoordinate;
	private Integer yCoordinate;

	public LetterPosition(String letter, Integer xCoordinate, Integer yCoordinate) {
		this.letter = letter;
		this.xCoordinate = xCoordinate;
		this.yCoordinate = yCoordinate;
	}
	
	public String getLetter() {
		return letter;
	}

	public void setLetter(String letter) {
		this.letter = letter;
	}

	public Integer getxCoordinate() {
		return xCoordinate;
	}

	public void setxCoordinate(Integer xCoordinate) {
		this.xCoordinate = xCoordinate;
	}

	public Integer getyCoordinate() {
		return yCoordinate;
	}

	public void setyCoordinate(Integer yCoordinate) {
		this.yCoordinate = yCoordinate;
	}
}
