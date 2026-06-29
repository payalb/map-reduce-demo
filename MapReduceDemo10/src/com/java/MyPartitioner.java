package com.java;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Partitioner;

public class MyPartitioner extends Partitioner<IntWritable, Text>{

	
	@Override
	public int getPartition(IntWritable key, Text value, int numPartitions) {
		int red=-1;
		int year=key.get();
		if(year>=1700 && year<=1799) {
			red=0;
		}else if(year>=1800 && year<=1899) {
			red=1;
		}else if(year>=1900 && year<=1999) {
			red=2;
		}else{
			red=3;
		}
		return red;
	}

}
