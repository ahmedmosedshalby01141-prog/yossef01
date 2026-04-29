package com.missiri.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String phone;
    private String teacher;
    private String dar;
    private Integer parts;
    
    @Column(columnDefinition = "LONGTEXT") // لحفظ الصور بصيغة Base64
    private String photo;
    
    private String status = "PENDING"; // الحالة (انتظار، مقبول، مرفوض)
    private String username;
    private String password;
    
    @Column(columnDefinition = "TEXT")
    private String privateMessage = "سيتم مراجعة طلبك قريباً";
}
