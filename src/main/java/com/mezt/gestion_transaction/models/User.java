/**
 * 
 */
package com.mezt.gestion_transaction.models;

/**
 * Description de la classe User
 *@author meza
 *@since Apr 16, 2026
 */
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "users")
public class User {

	@Id	
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;
	private String email;
	private Double balance; // Solde pour les transactions
}