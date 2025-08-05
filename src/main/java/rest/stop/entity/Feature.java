package rest.stop.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Entity
@Data

public class Feature {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long featureId;
	private String featureName;
	
	@EqualsAndHashCode.Exclude
	@ToString.Exclude
	
	@ManyToMany(mappedBy = "features")
	private Set<RestStop> restStops = new HashSet<>();

	

}
