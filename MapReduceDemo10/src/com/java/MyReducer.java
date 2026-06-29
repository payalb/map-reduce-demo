package com.java;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

//key in, valuein, keyout, valueout
public class MyReducer extends Reducer<IntWritable, Text,  Text,NullWritable> {

@Override
protected void reduce(IntWritable key, Iterable<Text> values, Reducer<IntWritable, Text, Text,NullWritable >.Context context)
		throws IOException, InterruptedException {
	NullWritable nullWritable = NullWritable.get();
	for(Text value: values)
	context.write( value, nullWritable);
}

}
