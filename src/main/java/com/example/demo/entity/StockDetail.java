package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

import lombok.Data;

@Entity
@Table(name = "stock_detail")
@Data
public class StockDetail {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id; // カテゴリーID

	@Column(name="item_id")
	private Integer itemId;
	
	@Column(name="operation_type")
	private String operationType;
	
	@Column(name="altered_on")
	private LocalDateTime alteredOn;
	
	@Column(name="quantity_change")
	private Integer quantityChange;
	
	@Column(name="previous_quantity")
	private Integer previousQuantity;
	
	@Column(name="new_quantity")
	private Integer newQuantity;
	
	@Transient
	public Integer getAbsoluteQuantity() {
	    if (this.quantityChange == null) {
	        return 0;
	    }
	    return Math.abs(this.quantityChange);
	}


}

