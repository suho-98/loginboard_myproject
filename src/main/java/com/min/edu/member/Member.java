package com.min.edu.member;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Table(name="MEMBER")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="MEMBER_ID")
    private Long id;

    @Column(name = "MEMBER_LOGIN_ID")
    private String loginId;

    @Column(name = "MEMBER_PASSWORD")
    private String password;

    @Column(name = "MEMBER_NICKNAME")
    private String nickname;
    
    @Column(name = "ENROLL_DATE")
    private LocalDateTime createdAt;
}