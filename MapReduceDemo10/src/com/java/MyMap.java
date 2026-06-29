package com.java;

import java.io.IOException;
import java.time.LocalDate;

import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//TextInputFormat expects Value as Text.

public class MyMap extends  Mapper<LongWritable, Text, IntWritable, Text> {
	
	
	
	Logger logger= LoggerFactory.getLogger(MyMap.class);
	@Override
	protected void map(LongWritable key, Text value,
			Mapper<LongWritable, Text, IntWritable, Text>.Context context)
			throws IOException, InterruptedException {
			
			String row = value.toString();
			if(key.get()==0) {
				return;
			}
			String[] cols=row.split(",");
			if(!cols[4].equalsIgnoreCase("India")) {
				return;
			}
			
			context.write(new IntWritable(LocalDate.parse(cols[0]).getYear()),value);
	}
	
	
}
