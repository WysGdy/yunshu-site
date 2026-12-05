package com.example.yunshu_site;

import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity // 告诉 JPA 这是一个数据库表
public class ContactMessage {

    @Id // 主键
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 自动递增
    private Long id;

    private String name;
    private String company;
    private String email;

    @Column(length = 1000) // 限制长度，防止内容太长
    private String message;

    private LocalDateTime createTime; // 记录提交时间

    // 下面全选，按 Alt + Insert (Windows) 自动生成 Getter 和 Setter，以及无参构造函数
    public ContactMessage() {
        this.createTime = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }

}
