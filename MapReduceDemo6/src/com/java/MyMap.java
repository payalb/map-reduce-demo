package com.java;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;

import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//TextInputFormat expects Value as Text.

public class MyMap extends  Mapper<LongWritable, Text, Text, DoubleWritable> {
	private Map<String, String> abMap = new HashMap<String, String>();
	Logger logger= LoggerFactory.getLogger(MyMap.class);
	int count=0;
	@Override
	protected void map(LongWritable key, Text value,
			Mapper<LongWritable, Text, Text, DoubleWritable>.Context context)
			throws IOException, InterruptedException {
		if(key.get()==0|| value.toString().trim().length()==0) {
			return;
		}
		logger.info(value+"being processed");
		String row = value.toString();
    	String[] tokens = row.split(",");
    	String deptno = tokens[7];
    	double salary =Double.parseDouble(tokens[5]);
    	String location=abMap.get(deptno);
  	  	context.write(new Text(location),new DoubleWritable(salary));
	}
	
	@Override
	protected void setup(Mapper<LongWritable, Text, Text, DoubleWritable>.Context context)
			throws IOException, InterruptedException {
		URI[] files = context.getCacheFiles();
		for(URI file: files) {
			if(file.getPath().contains("dept.csv")) {
				BufferedReader reader = new BufferedReader(new FileReader(file.getPath()));
				String line = reader.readLine();
				while(line != null) {
					String[] tokens = line.split(",");
					String deptno = tokens[0];
					String location = tokens[2];
					abMap.put(deptno, location);
					line = reader.readLine();
				}
			}
		
		}
		if (abMap.isEmpty()) {
			throw new IOException("Unable to load department data.");
		}
	}

}
