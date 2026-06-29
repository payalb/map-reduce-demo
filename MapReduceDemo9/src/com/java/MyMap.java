package com.java;

import java.io.IOException;

import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//TextInputFormat expects Value as Text.

public class MyMap extends  Mapper<LongWritable, Text, Text, Text> {
	
	
	
	Logger logger= LoggerFactory.getLogger(MyMap.class);
	@Override
	protected void map(LongWritable key, Text value,
			Mapper<LongWritable, Text, Text, Text>.Context context)
			throws IOException, InterruptedException {
			
			String row = value.toString();
			if(key.get()==0) {
				return;
			}
			String[] cols=row.split(",");
			context.write(new Text(cols[7]), new Text(cols[5]+":"+cols[0]));
	}
	
	
}
