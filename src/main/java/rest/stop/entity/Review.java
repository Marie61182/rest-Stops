package rest.stop.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Entity
@Data


public class Review {
	
// adding annotations to make JPA work
	
// telling JPA where the identity/primary key column is	
@Id
// generated value tells JPA how the Key is managed, in this case MYSql is going to manage it
@GeneratedValue(strategy = GenerationType.IDENTITY)
	
// adding the fields that are the entity relationship diagram (ERD)
	private Long reviewId;
	private String reviewerName;
	private String comments;
	
//adding a list of RestStops, JPA is managing this relationship, one to many relationship between review and Rest Stop, use "set" of RestStops 	
	
	//this is to prevent recursion
	@EqualsAndHashCode.Exclude
	@ToString.Exclude
	
	// creating the many to one relationship here (this I think is the other end of the one to many in rest stop, give it the name of the java variable in this case "review", also here we are specifying a "Cascade" strategy allowing us to delete or add a review it will affect the child rows as well 
	@ManyToOne (cascade = CascadeType.ALL)
	@JoinColumn(name = "rest_stop_id", nullable = false)
	
	private RestStop restStop;

	

	

}

