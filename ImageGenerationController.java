package in.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.ashokit.service.OpenAIService;

@Controller
public class ImageGenerationController {

	@Autowired
	private OpenAIService openAiService;

	@GetMapping("/imageGenerator")
	public String showImageGeneratorPage() {
		return "imageGenerator";
	}

	@PostMapping("/imageGenerator")
	public String generateImage(@RequestParam String prompt, Model model) {
		String imageUrl = openAiService.generateImage(prompt);
		System.out.println("Response : "+ imageUrl);
		model.addAttribute("image", imageUrl);
		return "imageGenerator";
	}
}
