package com.pratham.journalapp.Entity;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.annotation.Collation;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class Journal {



    @Id
    private  String id;

    private  String title;
    private String description;

    public String getTitle(){return  title;}
    public String getId(){return id; }
    public  String getDescription(){return  description;}

    public void setId(String id){this.id=id;}
    public void setTitle(String title){this.title=title;}
    public void setDescription(String description){this.description=description;}




}
