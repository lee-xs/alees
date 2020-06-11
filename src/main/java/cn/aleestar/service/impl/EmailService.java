package cn.aleestar.service.impl;

import cn.aleestar.service.IEmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

@Service
public class EmailService implements IEmailService {

    @Autowired
    private JavaMailSender mailSender;

    /**
     * 发送邮箱
     */
    @Value("${spring.mail.username}")
    private String mailFrom;

    @Override
    public void sendSimpleEmail(String toEmail, String subject, String content) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(mailFrom);
        message.setTo(toEmail);
        message.setSubject(subject);
        message.setText(content);
        mailSender.send(message);
    }

    @Override
    public void sendHtmlMail(String[] toEmail, String subject, String url, String title) {
        MimeMessage mimeMessage = mailSender.createMimeMessage();

        String content = "<div style=\"width: 50%; margin: 20px auto; background: Azure;\">\n" +
                "        <h1 style=\"color:#fff;background: #51a0e3;line-height:70px;font-size:24px;font-weight:normal;padding-left:40px;margin:0\">Aleestar博客通知</h1>\n" +
                "        <div class=\"emailtext\" style=\"background:Azure; padding:20px 32px 40px;\">\n" +
                "            <p style=\"color: #6e6e6e;font-size:13px;line-height:24px;\">发布文章</p>\n" +
                "            <p style=\"color: #6e6e6e;font-size:13px;line-height:24px;padding:10px 20px;background:#f8f8f8;margin:0px\">《<a href=\""+ url +"\" rel=\"noopener\" target=\"_blank\">"+ title +"</a>》</p>\n" +
                "            <p style=\"color: #6e6e6e;font-size:13px;line-height:24px;\">快来围观鸭！</p>\n" +
                "            <p style=\"color: #6e6e6e;font-size:13px;line-height:24px;\">(此邮件由系统自动发出, 请勿回复。)</p>\n" +
                "        </div>\n" +
                "        <p style=\"color: #6e6e6e; font-size:13px; line-height:24px; text-align:right; padding: 0 20px 20px 0;\">邮件来自：<a href=\"https://aleestar.cn\" style=\"color:#51a0e3;text-decoration:none\" rel=\"noopener\" target=\"_blank\">Aleester</a></p>\n" +
                "    </div>";

        try{
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
            helper.setFrom(mailFrom);
            helper.setTo(toEmail);
            helper.setSubject(subject);
            helper.setText(content, true);
            mailSender.send(mimeMessage);
        }catch (MessagingException e){
            e.printStackTrace();
        }
    }

    @Override
    public void sendFileMail(String toEmail, String subject, String content) {

    }


}
