package com.braggbergoneoneone.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;



@Entity
@Table(name="article_comments")
@Getter @Setter @NoArgsConstructor
public class ArticleComment {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="article_comment_id")
	private Integer articleCommentId;
    
  	@Column(name="content")
	private String content;
    
  	@Column(name="comment_date")
	private Date commentDate;
    
	




}
