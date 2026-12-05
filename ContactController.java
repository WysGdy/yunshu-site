package com.example.yunshu_site;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ContactController {

    @Autowired
    private JavaMailSender mailSender; // 注入发邮件工具

    // 把刚才写的仓库注入进来
    @Autowired
    private ContactMessageRepository repository;

    @GetMapping("/contact")
    public String contactPage() {
        return "contact";
    }


    @PostMapping("/contact")
    public String submitContact(
            @RequestParam String name,
            @RequestParam String company,
            @RequestParam String email,
            @RequestParam String message
    ) {
        // 1. 先存进数据库
        ContactMessage msg = new ContactMessage();
        msg.setName(name);
        msg.setCompany(company);
        msg.setEmail(email);
        msg.setMessage(message);
        repository.save(msg);

        // 2. 给你的邮箱发通知！
        try {
            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setFrom("3130415284@qq.com");
            // 收件人：发给谁？直接发给你自己！
            mail.setTo("3130415284@qq.com");
            // 邮件标题
            mail.setSubject("【云枢科技】收到新询盘！来自: " + name);
            // 邮件正文
            mail.setText("姓名: " + name + "\n" +
                    "公司: " + company + "\n" +
                    "客户邮箱: " + email + "\n" +
                    "需求内容: " + message);

            mailSender.send(mail);
            System.out.println("邮件发送成功！");
        } catch (Exception e) {
            System.out.println("邮件发送失败：" + e.getMessage());
        }

        return "contact-success";
    }
}
