package com.cpLab10Sec3.entity;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
 ;

@Entity
@Table(name="customer")
public class Customer {

	@Id
	@GeneratedValue (strategy= GenerationType.AUTO)
	private long id;
	@Column(name="name")
	private String name;
	@Column(name="email")
	private String email;
	@OneToOne(mappedBy = "customer",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY)
  private Address address;

  public void setAddress(Address address) {
    if (address == null) {
      if (this.address != null) this.address.setCustomer(null);
      this.address = null;
    } else {
      address.setCustomer(this);
      this.address = address;
    }
  }

	public Customer() {
		
	}
	public Customer(String name, String email) {
		this.email=email;
		this.name= name;
	}
	public long getId() { return id;}
//	@JsonProperty("customerName")
	public String getName() { return name;}
	//@JsonProperty("email")
	public String getEmail() { return email;}
	public void setId(long id) { this.id=id;}
	//@JsonProperty("customerName")
	public void setName(String name) { this.name=name;}
	//@JsonProperty("email")
	public void setEmail(String email) { this.email=email;}
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", email=" + email + "]";
	}

	public Address getAddress() {
		return address;
	}
	
}
