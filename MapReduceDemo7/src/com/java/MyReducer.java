package com.java;

import java.io.IOException;

import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

//key in, valuein, keyout, valueout
public class MyReducer extends Reducer<Text, Text, Text, Text> {

	@Override
	protected void reduce(Text key, Iterable<Text> values, Reducer<Text, Text, Text, Text>.Context context)
			throws IOException, InterruptedException {
		StringBuilder paths=new StringBuilder();
			for(Text t: values) {
				paths.append(t+"\t");
			}
			context.write(key, new Text(paths.toString()));
		}

}
