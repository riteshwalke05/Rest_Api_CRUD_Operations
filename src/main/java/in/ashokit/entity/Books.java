package in.ashokit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="Books_TBL")
public class Books {
	@Id
	private Integer bId;
	private String bName;
	private String autherName;
	private Double bPrice;
	

}
