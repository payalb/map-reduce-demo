package com.java;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//TextInputFormat expects Value as Text.

public class MyMap extends  Mapper<LongWritable, Text, Text, IntWritable> {
	
	enum Person{
		DUNCAN, MALCOLM;
		Person(){
			
		}

		
	}
	
	Logger logger= LoggerFactory.getLogger(MyMap.class);
	@Override
	protected void map(LongWritable key, Text value,
			Mapper<LongWritable, Text, Text, IntWritable>.Context context)
			throws IOException, InterruptedException {
			String row = value.toString();
    		if(row.trim().startsWith(Person.MALCOLM.name())) {
    			context.getCounter(Person.MALCOLM).increment(1);	
    	}else if(row.trim().startsWith(Person.DUNCAN.name())) {
    		context.getCounter(Person.DUNCAN).increment(1);
    	}
	}
	
	
}
