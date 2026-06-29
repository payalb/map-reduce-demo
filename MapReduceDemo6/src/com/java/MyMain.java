package com.java;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;
import org.apache.hadoop.mapreduce.lib.output.TextOutputFormat;

public class MyMain {
	public static void main(String[] args) throws IOException, URISyntaxException, ClassNotFoundException, InterruptedException {
		
		  Job job = Job.getInstance(); job.addCacheFile(new URI(args[2]));
		  
		  job.setJarByClass(MyMain.class); job.setReducerClass(MyReducer.class);
		  job.setMapperClass(MyMap.class); job.setMapOutputKeyClass(Text.class);
		  job.setMapOutputValueClass(DoubleWritable.class);
		  job.setOutputKeyClass(Text.class); job.setJobName("empJob");
		  job.setOutputValueClass(Text.class);
		  job.setNumReduceTasks(1);
		  job.setOutputFormatClass(TextOutputFormat.class); 
		  Path outputPath=new	  Path(args[1]); 
		  FileInputFormat.addInputPaths(job, args[0]);
		  FileOutputFormat.setOutputPath(job, outputPath);
		  
		  job.waitForCompletion(true);
		 
		
	}

}
