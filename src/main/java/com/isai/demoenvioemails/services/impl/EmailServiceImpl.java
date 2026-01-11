package com.isai.demoenvioemails.services.impl;

import com.isai.demoenvioemails.services.IEmailService;
import com.isai.demoenvioemails.services.models.EmailDTO;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
public class EmailServiceImpl implements IEmailService {

  private final JavaMailSender mailSender;
  private final TemplateEngine templateEngine;

  private static final Logger logger = LoggerFactory.getLogger(EmailServiceImpl.class);
  private final JavaMailSender javaMailSender;

  public EmailServiceImpl(JavaMailSender mailSender, TemplateEngine templateEngine, JavaMailSender javaMailSender) {
    this.mailSender = mailSender;
    this.templateEngine = templateEngine;
    this.javaMailSender = javaMailSender;
  }

  @Override
  public void enviarCorreo(EmailDTO emailDTO) {
    try {
      MimeMessage message = mailSender.createMimeMessage();
      MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
      helper.setTo(emailDTO.getDestinatario());
      helper.setSubject(emailDTO.getAsunto());
      Context context = new Context();
      context.setVariable("mensaje", emailDTO.getMensaje());
      String contenidoHTML = templateEngine.process("email", context);
      helper.setText(contenidoHTML, true);
      javaMailSender.send(message);
      logger.info("Correo Enviado ");
    } catch (Exception e) {
      logger.error("Error en EmailServiceImpl: " + e.getMessage());
    }

  }

}
