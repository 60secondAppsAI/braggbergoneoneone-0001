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
@Table(name="news_articles")
@Getter @Setter @NoArgsConstructor
public class NewsArticle {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="news_article_id")
	private Integer newsArticleId;
    
  	@Column(name="title")
	private String title;
    
  	@Column(name="content")
	private String content;
    
  	@Column(name="publication_date")
	private Date publicationDate;
    
	




}
