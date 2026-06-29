package com.java;

import java.io.IOException;
import java.net.URISyntaxException;

import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;
import org.apache.hadoop.mapreduce.lib.output.TextOutputFormat;

public class MyMain {
	public static void main(String[] args) throws IOException, URISyntaxException, ClassNotFoundException, InterruptedException {
		 Job job = Job.getInstance();
		  
		  job.setJarByClass(MyMain.class); job.setReducerClass(MyReducer.class);
		  job.setMapperClass(MyMap.class); job.setMapOutputKeyClass(IntWritable.class);
		  job.setMapOutputValueClass(Text.class);
		  job.setOutputKeyClass(Text.class); job.setJobName("job15");
		  job.setOutputValueClass(NullWritable.class);
		  job.setNumReduceTasks(4);
		  job.setPartitionerClass(MyPartitioner.class);
		  job.setOutputFormatClass(TextOutputFormat.class); 
		  Path outputPath=new	  Path(args[1]); 
		  FileInputFormat.setInputDirRecursive(job, true);
		  FileInputFormat.addInputPaths(job, args[0]);
		  FileOutputFormat.setOutputPath(job, outputPath);
		  
		  job.waitForCompletion(true);
	}

}
