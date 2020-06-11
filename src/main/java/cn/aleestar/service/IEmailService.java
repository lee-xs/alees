package cn.aleestar.service;

public interface IEmailService {

    /**
     * 发送普通邮件
     * @param toEmail
     * @param subject
     * @param content
     */
    void sendSimpleEmail(String toEmail, String subject, String content);

    /**
     * 发送html邮件
     * @param toEmail
     * @param subject
     * @param url
     * @param title
     */
    void sendHtmlMail(String[] toEmail, String subject, String url, String title);

    /**
     * 发送附件邮件
     * @param toEmail
     * @param subject
     * @param content
     */
    void sendFileMail(String toEmail, String subject, String content);
}
