package com.mobassera.tickets.services.impl;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.UUID;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import javax.imageio.ImageIO;

import org.springframework.stereotype.Service;
import com.mobassera.tickets.repositories.QrCodeRepository;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.mobassera.tickets.domain.entities.QrCode;
import com.mobassera.tickets.domain.entities.Ticket;
import com.mobassera.tickets.enums.QrCodeStatus;
import com.mobassera.tickets.exceptions.QrCodeGenerationException;
import com.mobassera.tickets.services.QrCodeService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QrCodeServiceImpl implements QrCodeService {

    private final QRCodeWriter qrCodeWriter;
    private final QrCodeRepository qrCodeRepository;
    private static final int QR_HEIGHT = 200;
    private static final int QR_WIDTH = 200;

    private String generateQrCodeImage(UUID qrCodeId) throws WriterException, IOException {
        BitMatrix bitMatrix = qrCodeWriter.encode(qrCodeId.toString(), BarcodeFormat.QR_CODE, QR_WIDTH, QR_HEIGHT);
        BufferedImage qrCodeImage = MatrixToImageWriter.toBufferedImage(bitMatrix);
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            ImageIO.write(qrCodeImage, "PNG", baos);
            byte[] qrCodeBytes = baos.toByteArray();
            return java.util.Base64.getEncoder().encodeToString(qrCodeBytes);
        }
    }

    @Override
    public QrCode generateQrCode(Ticket ticket) {
        try {
            UUID qrCodeId = UUID.randomUUID();
            String qrCodeImage = generateQrCodeImage(qrCodeId);
            QrCode qrCode = new QrCode();
            qrCode.setId(qrCodeId);
            qrCode.setStatus(QrCodeStatus.ACTIVE);
            qrCode.setValue(qrCodeImage);
            qrCode.setTicket(ticket);
            
            return qrCodeRepository.saveAndFlush(qrCode);
        } catch (WriterException | IOException e) {
            throw new QrCodeGenerationException("Failed to generate QR code image", e);
        }

    }

}
