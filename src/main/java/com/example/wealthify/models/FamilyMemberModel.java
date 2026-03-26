package com.example.wealthify.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Entity
@Data
@Table(name = "family_member")
public class FamilyMemberModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int id;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "primary_member", referencedColumnName = "id")
    public UserModel primary_member;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "secondary_member", referencedColumnName = "id")
    public UserModel secondary_member;

    private Boolean is_active = true;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @CreationTimestamp
    @Column(updatable = false)
    private Date created_at;


}
