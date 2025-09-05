package APIController.controller;

import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import APIController.model.dto.TranslationRequest;
import APIController.model.dto.TranslationResponse;
import APIController.service.TranslationService;

import org.json.JSONObject;

@RestController
@RequestMapping("/api")
@Validated
public class TranslationController {

    @Autowired
    private TranslationService producer;

    @PostMapping("/translate")
    public TranslationResponse translate(@RequestBody @Valid TranslationRequest request) {
        JSONObject json = new JSONObject();
        json.put("sourceLang", request.getSourceLang());
        json.put("targetLang", request.getTargetLang());
        json.put("text", request.getText());

        String translated = producer.sendTranslationRequest(json.toString());
        return new TranslationResponse(translated);
    }
}
