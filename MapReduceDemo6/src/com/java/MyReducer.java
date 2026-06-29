package com.java;

import java.io.IOException;

import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

//key in, valuein, keyout, valueout
public class MyReducer extends Reducer<Text, DoubleWritable, Text, Text> {

	@Override
	protected void reduce(Text location, Iterable<DoubleWritable> values,
			Reducer<Text, DoubleWritable, Text, Text>.Context context) throws IOException, InterruptedException {
		double salary=0;
		int emp=0;	
		for (DoubleWritable d : values) {
			salary += d.get();
			emp+=1;
		}
		String value= emp+"\t"+salary;
		context.write(location, new Text(value));
	}

}
