package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class navbar {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank
	private String src;

	@Size(min = 2, max = 30)
	private String alt;

	@Size(min = 2, max = 30)
	private String brandName;

	@Size(min = 2, max = 20)
	private String item1;

	@Size(min = 2, max = 20)
	private String item2;

	@Size(min = 2, max = 20)
	private String item3;

	@Size(min = 2, max = 20)
	private String item4;

	@Size(min = 2, max = 20)
	private String buttonText;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getSrc() {
		return src;
	}

	public void setSrc(String src) {
		this.src = src;
	}

	public String getAlt() {
		return alt;
	}

	public void setAlt(String alt) {
		this.alt = alt;
	}

	public String getBrandName() {
		return brandName;
	}

	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}

	public String getItem1() {
		return item1;
	}

	public void setItem1(String item1) {
		this.item1 = item1;
	}

	public String getItem2() {
		return item2;
	}

	public void setItem2(String item2) {
		this.item2 = item2;
	}

	public String getItem3() {
		return item3;
	}

	public void setItem3(String item3) {
		this.item3 = item3;
	}

	public String getItem4() {
		return item4;
	}

	public void setItem4(String item4) {
		this.item4 = item4;
	}

	public String getButtonText() {
		return buttonText;
	}

	public void setButtonText(String buttonText) {
		this.buttonText = buttonText;
	}

	public navbar(Integer id, @NotBlank String src, @Size(min = 2, max = 30) String alt,
			@Size(min = 2, max = 30) String brandName, @Size(min = 2, max = 20) String item1,
			@Size(min = 2, max = 20) String item2, @Size(min = 2, max = 20) String item3,
			@Size(min = 2, max = 20) String item4, @Size(min = 2, max = 20) String buttonText) {
		super();
		this.id = id;
		this.src = src;
		this.alt = alt;
		this.brandName = brandName;
		this.item1 = item1;
		this.item2 = item2;
		this.item3 = item3;
		this.item4 = item4;
		this.buttonText = buttonText;
	}

	public navbar() {
		super();
	}
}