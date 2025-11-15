package com.twilliosms.service;

import com.twilio.Twilio;
import com.twilio.exception.ApiException;
import com.twilio.rest.api.v2010.account.Message;
import com.twilliosms.exception.SmsException;
import com.twilliosms.exception.TwilioApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class SmsService {

    private static final Logger logger = LoggerFactory.getLogger(SmsService.class);

    @Value("${twilio.accountSid}")
    private String accountSid;

    @Value("${twilio.authToken}")
    private String authToken;

    @Value("${twilio.phoneNumber}")
    private String twilioPhoneNumber;

    @Cacheable(value = "smsCache", key = "#to + '-' + #message")
    public void sendSms(String to, String message) {
        try {
            Twilio.init(accountSid, authToken);
            logger.debug("Twilio initialized with SID: {}", accountSid);
            Message twilioMessage = Message.creator(
                    new com.twilio.type.PhoneNumber(to),
                    new com.twilio.type.PhoneNumber(twilioPhoneNumber),
                    message
            ).create();
            logger.info("SMS sent successfully. SID: {}", twilioMessage.getSid());
        } catch (ApiException e) {
            logger.error("Twilio API exception: {}", e.getMessage());
            throw new TwilioApiException("Twilio API error: " + e.getMessage(), e);
        } catch (Exception e) {
            logger.error("Unexpected error while sending SMS: {}", e.getMessage());
            throw new SmsException("Error sending SMS: " + e.getMessage(), e);
        } finally {
            logger.debug("Finished attempting to send SMS to: {}", to);
        }
    }
}