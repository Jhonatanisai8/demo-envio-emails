package com.isai.demoenvioemails.services;

import com.isai.demoenvioemails.services.models.EmailDTO;

public interface IEmailService {
  void enviarCorreo(EmailDTO emailDTO);
}
