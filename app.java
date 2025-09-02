public class app {
    
}
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class PaymentQRCodeGenerator {
    public static void main(String[] args) {
        String paymentUrl = "upi://pay?pa=yourupiid@bank&pn=YourName&am=100&cu=INR"; // Example UPI payment URL
        int width = 300;
        int height = 300;

        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        try {
            BitMatrix bitMatrix = qrCodeWriter.encode(paymentUrl, BarcodeFormat.QR_CODE, width, height);
            BufferedImage qrImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    qrImage.setRGB(x, y, bitMatrix.get(x, y) ? 0xFF000000 : 0xFFFFFFFF);
                }
            }

            ImageIO.write(qrImage, "png", new File("payment_qr.png"));
            System.out.println("QR Code generated: payment_qr.png");
        } catch (WriterException | IOException e) {
            e.printStackTrace();
        }
    }
}