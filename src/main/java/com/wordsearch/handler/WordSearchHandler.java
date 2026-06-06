package com.wordsearch.handler;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.nio.charset.StandardCharsets;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.wordsearch.databean.WordResult;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("wordSearchHandler")
public class WordSearchHandler {

	public List<WordResult> processRequest(HttpServletRequest request, HttpServletResponse response, MultipartFile inputFile) {
		List<WordResult> resultList = null;
		if (inputFile != null) {
			resultList = new ArrayList<WordResult>();
			try {
				String content = new String(inputFile.getBytes(), StandardCharsets.UTF_8);
				String[] tokens = Pattern.compile("\\s+").split(content);
				String[] dimensions = tokens[0].split("x");
				int rows = Integer.parseInt(dimensions[0]);
				int cols = Integer.parseInt(dimensions[1]);
				int totalGridCells = rows * cols;

				Stream<String> gridLinesStream = IntStream.range(0, rows).mapToObj(r -> {
					int startIdx = 1 + (r * cols);
					int endIdx = startIdx + cols;
					// Safely extract slice and join back with formatting spaces
					return String.join(" ", Arrays.copyOfRange(tokens, startIdx, endIdx));
				});
				char[][] grid = gridLinesStream.map(line -> line.replace(" ", "")) 
						.map(String::toCharArray) // Convert each dense string to a char[]
						.toArray(char[][]::new);

				// read all lines into the file
				List<String> wordList = new ArrayList<>();			    
			    // Try-with-resources ensures the input stream is closed automatically
			    try (BufferedReader reader = new BufferedReader(
			            new InputStreamReader(inputFile.getInputStream(), StandardCharsets.UTF_8))) {
			        
			        String line;
			        Integer lineRow = 0;
			        Integer startRow = rows + 1;
			        while ((line = reader.readLine()) != null) {
			        	if (lineRow++ >= startRow) {
			        		wordList.add(line.replaceAll(" ", ""));
			        	}
			        }
			    }
				
				for (String wordToFind: wordList) {
					wordToFind = wordToFind.replaceAll("", "");
					WordResult wordResult = new WordResult(wordToFind);
					resultList.add(wordResult);
					wordSearch(wordResult, grid, wordToFind);
				}
				
			} catch (IOException ioe) {
				// custom logging....
				ioe.printStackTrace();
			}
		}
		
		return resultList;
	}
	
	/*
	 * Iterate through the board see if the given word exists.
	 */
	protected void wordSearch(WordResult wordResult, char[][] board, String word) {
		int rows = board.length;
		int cols = board[0].length;
		Integer index = 0;
		for (int rowItem = 0; rowItem < rows; rowItem++) {
			for (int colItem = 0; colItem < cols; colItem++) {
				if (board[rowItem][colItem] == word.charAt(index)) {
					wordResult.addLetterPosition(String.valueOf(word.charAt(index)), rowItem, colItem);
					Boolean result = search(wordResult, board, word, rowItem, colItem, 0);
					if (result) {
						return;
					}
				}
			}
		}
	}

	/*
	 * this is a recursive process for looking for the letters of the word...
	 */
	protected Boolean search(WordResult wordResult, char[][] board, String word, int rowItem, int colItem, int index) {
		if (index == word.length()) {
			return true;
		}

		// Out of bounds or mismatch
		if (rowItem < 0 || rowItem >= board.length || colItem < 0 || colItem >= board[0].length || board[rowItem][colItem] != word.charAt(index)) {
			return false;
		}
		wordResult.addLetterPosition(String.valueOf(word.charAt(index)), rowItem, colItem);
		// Save for backTracking...
		char temp = board[rowItem][colItem];

		// Mark the current cell as visited using a placeholder character
		board[rowItem][colItem] = '#';

		// Recursively explore all 8 directions
		boolean found = search(wordResult, board, word, rowItem + 1, colItem, index + 1) || // Down
				search(wordResult, board, word, rowItem - 1, colItem, index + 1) || // Up
				search(wordResult, board, word, rowItem, colItem + 1, index + 1) || // Right
				search(wordResult, board, word, rowItem, colItem - 1, index + 1) || // Left
				search(wordResult, board, word, rowItem + 1, colItem + 1, index + 1) || // Down-Right (Diagonal)
				search(wordResult, board, word, rowItem - 1, colItem - 1, index + 1) || // Up-Left (Diagonal)
				search(wordResult, board, word, rowItem + 1, colItem - 1, index + 1) || // Down-Left (Diagonal)
				search(wordResult, board, word, rowItem - 1, colItem + 1, index + 1); // Up-Right (Diagonal)

		if (!found) {
			wordResult.getLetterPositionList().clear();
		}
		board[rowItem][colItem] = temp;

		return found;
	}
}
