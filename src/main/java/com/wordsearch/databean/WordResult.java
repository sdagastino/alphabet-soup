package com.wordsearch.databean;

import java.util.ArrayList;
import java.util.List;

/*
 * This is used to keep track of the word and the letters per grid location
 */
public class WordResult {
	private String word;
	private List<LetterPosition> letterPositionList;

	public WordResult(String word) {
		this.word = word;
	}
	
	public String getWord() {
		return word;
	}

	public void setWord(String word) {
		this.word = word;
	}

	public void addLetterPosition(String letter, Integer xCoordinate, Integer yCoordinate) {
		// double check if there is a duplicate
		Boolean duplicateFound = Boolean.FALSE;
		for (LetterPosition letterPosItem: getLetterPositionList()) {
			if ((letterPosItem.getLetter().equals(letter)) && (letterPosItem.getxCoordinate() == xCoordinate) & (letterPosItem.getyCoordinate() == yCoordinate)) {
				duplicateFound = Boolean.TRUE;
				break;
			}
		}
		if (!duplicateFound) {
			getLetterPositionList().add(new LetterPosition(letter, xCoordinate, yCoordinate));
		}
	}
	
	public List<LetterPosition> getLetterPositionList() {
		if (letterPositionList == null) {
			letterPositionList = new ArrayList<LetterPosition>();
		}
		
		return letterPositionList;
	}

	public void setLetterPositionList(List<LetterPosition> letterPositionList) {
		this.letterPositionList = letterPositionList;
	}
}