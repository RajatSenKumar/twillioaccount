package com.twilliosms.controller;

import com.twilliosms.exception.SmsException;
import com.twilliosms.payload.SmsRequest;
import com.twilliosms.service.SmsService;
import com.twilliosms.exception.TwilioApiException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("api/sms")
public class SmsController {

    private static final Logger logger = LoggerFactory.getLogger(SmsController.class);

    @Autowired
    private SmsService smsService;

    @PostMapping("/send")
    @CacheEvict(value = "smsCache", key = "#smsRequest.to + '-' + #smsRequest.message")
    public ResponseEntity<String> sendSms(@RequestBody SmsRequest smsRequest) {
        try {
            logger.info("Request to send SMS to: {}", smsRequest.getTo());
            smsService.sendSms(smsRequest.getTo(), smsRequest.getMessage());
            return new ResponseEntity<>("SMS sent successfully", HttpStatus.OK);
        } catch (SmsException | TwilioApiException e) {
            logger.error("Error sending SMS: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error occurred while sending SMS: {}", e.getMessage());
            throw new SmsException("Unexpected error occurred while sending SMS.", e);
        } finally {
            logger.debug("Finished SMS sending process for: {}", smsRequest.getTo());
        }
    }
}