Wordpackage com.wordsearch.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import com.wordsearch.databean.LetterPosition;
import com.wordsearch.databean.WordResult;
import com.wordsearch.handler.WordSearchHandler;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class WordSearchRouter {
	@Autowired
	private WordSearchHandler workSearchHandler;

	/**
	 * This will bring up the main interface page.
	 * 
	 */
    @GetMapping("/WordSearch")
    public String showHomePage(Model model) {
        return "WordSearch"; 
    }
    
    /*
     * This will process the file and match the words
     */
    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(HttpServletRequest request, HttpServletResponse response, @RequestParam("inputWordFile") MultipartFile inputWordFile, @RequestParam("displayType") String displayType) {
    	StringBuffer buffer = new StringBuffer();
        if (inputWordFile.isEmpty()) {
            return new ResponseEntity<>("Please select a file to upload.", HttpStatus.BAD_REQUEST);
        }
        List<WordResult> resultList = workSearchHandler.processRequest(request, response, inputWordFile);
        
        if ((resultList != null) && (resultList.size() > 0)) {
        	for (WordResult wordResultItem: resultList) {
    			buffer.append("\"" + wordResultItem.getWord() + "\" Found: " + (wordResultItem.getLetterPositionList().size() > 0? "True": "False") + "\n");
    			Integer letterPositionListSize = wordResultItem.getLetterPositionList().size();
    			if (letterPositionListSize > 0) {
            		if (displayType.equals("1")) {
            			for (LetterPosition letterPos: wordResultItem.getLetterPositionList()) {
            				buffer.append(letterPos.getLetter() + " " + letterPos.getxCoordinate() + ":" + letterPos.getyCoordinate() + "::: ");
            			}
            		} else if (displayType.equals("2")) {
            			LetterPosition firstOne = wordResultItem.getLetterPositionList().get(0);
            			buffer.append(firstOne.getLetter() + " " + firstOne.getxCoordinate() + ":" + firstOne.getyCoordinate() + "::: ");
            			if (wordResultItem.getLetterPositionList().size() > 1) {
            				LetterPosition lastOne = wordResultItem.getLetterPositionList().get(letterPositionListSize - 1);
            				buffer.append(lastOne.getLetter() + " " + lastOne.getxCoordinate() + ":" + lastOne.getyCoordinate() + "::: ");
            			}
            		}
            		buffer.append("\n");
    			}    			
        	}
        }
        
    	return new ResponseEntity<>("File uploaded successfully: " + buffer.toString(), HttpStatus.OK);
    }
}