package main.java.com.example.models;

import java.util.Objects;

public class Products {
	private Long id;
	private String name;
	private Double price;
	private Integer stock;

	public Long getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public Double getPrice() {
		return price;
	}
	public Integer getStock() {
		return stock;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public void setStock(Integer stock) {
		this.stock = stock;
	}

	@Override
	public String toString() {
		return "{id: "+id+", name: "+name+", price: "+price+", stock: "+stock+"}";
	}
	@Override
	public boolean equals(Object obj) {
		if (obj == this)
			return true;
		if (obj == null || obj.getClass() != getClass())
			return false;
		Products pr = (Products)obj;
		return Objects.equals(this.id, pr.id);
	}
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
}
