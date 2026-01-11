package com.isai.demoenvioemails.controllers;

import com.isai.demoenvioemails.services.IEmailService;
import com.isai.demoenvioemails.services.models.EmailDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1/enviar-mail")
public class EmailController {

  @Autowired
  private IEmailService emailService;

  @RequestMapping(method = RequestMethod.POST)
  private ResponseEntity<String> enviarEmail(
      @RequestBody EmailDTO emailDTO
  ) {
    emailService.enviarCorreo(emailDTO);
    return new ResponseEntity<>("Email enviado exitosamente!", HttpStatus.OK);
  }

}
