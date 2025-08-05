package rest.stop.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Entity
@Data
public class RestStop {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long restStopId;
	private String interstate;
	private String mileMarker;
	private String state;
	private String country;
	
	
	
// here we add a one to many relationship with review, also need to create a join column here 
// I believe the "tostring" "EqualsandHashCode.exclude" are to prevent recursion	
	
	@EqualsAndHashCode.Exclude
	@ToString.Exclude
	@OneToMany(mappedBy = "restStop", cascade = CascadeType.ALL)

	private Set<Review> reviews = new HashSet<>();
	
	@EqualsAndHashCode.Exclude
	@ToString.Exclude
	@ManyToMany(cascade = CascadeType.PERSIST)
	@JoinTable(name = "rest_stop_features", 
	joinColumns = @JoinColumn(name = "rest_stop_id"),
	inverseJoinColumns = @JoinColumn(name = "feature_id"))
private Set<Feature> features = new HashSet<>();

	

}
