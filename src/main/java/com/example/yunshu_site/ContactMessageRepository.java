package com.example.yunshu_site;



import org.springframework.data.jpa.repository.JpaRepository;

// 只要继承了 JpaRepository，Spring 就自动帮你写好了增、删、改、查的代码！
public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {
}