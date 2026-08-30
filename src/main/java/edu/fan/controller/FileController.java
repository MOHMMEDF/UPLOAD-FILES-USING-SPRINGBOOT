package edu.fan.controller;

import java.io.File;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class FileController {

	@Value("${location}")
	String location;
	
	@PostMapping("/uploadFile")
	public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file){
		
		if(file .isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("file must  cannot be empty !...");
		}
		
		else {
			try {
				// 1
				String filePath=location+""+File.separator+file.getOriginalFilename();
				// file complete path with filename
				
				// 2
				File destination=new File(filePath);
				// take this file & create file object  and save to destination variable 
				//3
				file.transferTo(destination);
				
				// file coming from html form move to destination location 
				// 4
				
				return ResponseEntity.ok("File Uploaded successfully !..."+file.getOriginalFilename());
				
			} catch (Exception e) {
				e.printStackTrace();
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Some thing went wrong !...");
			}
			
		}
	}
}
