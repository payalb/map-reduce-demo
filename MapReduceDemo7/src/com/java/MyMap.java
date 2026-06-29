package com.java;

import java.io.IOException;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.lib.input.FileSplit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//TextInputFormat expects Value as Text.

public class MyMap extends  Mapper<LongWritable, Text, Text, Text> {
	Logger logger= LoggerFactory.getLogger(MyMap.class);
	@Override
	protected void map(LongWritable key, Text value,
			Mapper<LongWritable, Text, Text, Text>.Context context)
			throws IOException, InterruptedException {
		String filename=((FileSplit)context.getInputSplit()).getPath().getName();
		String row = value.toString();
    	String[] tokens = row.split(",");
    	String firstName = tokens[0];
  	  	context.write(new Text(firstName),new Text(filename));
	}
	
	
}
