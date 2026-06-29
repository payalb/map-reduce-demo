package com.java;

import java.io.IOException;

import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

//key in, valuein, keyout, valueout
public class MyReducer extends Reducer<Text, Text, Text, Text> {

	@Override
	protected void reduce(Text key, Iterable<Text> values,
			Reducer<Text, Text, Text, Text>.Context context)
			throws IOException, InterruptedException {

		double max = 0;
		int empNo = 0;
		for (Text t : values) {
			String[] arr = t.toString().split(":");
			double sal = Double.parseDouble(arr[0]);
			if (max < sal) {
				max = sal;
				empNo = Integer.parseInt(arr[1]);
			}
		}
		context.write(key, new Text(empNo + " " + max));
	}

}
