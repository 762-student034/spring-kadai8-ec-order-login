package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

import lombok.Data;

@Entity
@Table(name = "items")
@Data
public class Item {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id; // 商品ID

//	@Column(name = "category_id")
//	private Integer categoryId; // カテゴリーID
	
	@ManyToOne
	@JoinColumn(name="category_id", referencedColumnName="id")
	private Category category;

	private String name; // 商品名

	private Integer price; // 価格

	@Transient // 永続化対象外
	private Integer quantity; // 数量
}
