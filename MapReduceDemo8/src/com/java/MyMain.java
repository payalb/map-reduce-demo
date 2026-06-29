package com.java;

import java.io.IOException;
import java.net.URISyntaxException;

import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

import com.java.MyMap.Person;

public class MyMain {
	public static void main(String[] args) throws IOException, URISyntaxException, ClassNotFoundException, InterruptedException {
		  Job job = Job.getInstance();
		  
		  job.setJarByClass(MyMain.class); 
		  job.setMapperClass(MyMap.class); 
		  job.setMapOutputKeyClass(Text.class);
		  job.setMapOutputValueClass(IntWritable.class);
		  job.setNumReduceTasks(0);
		  Path outputPath=new	  Path(args[1]); 
		  FileInputFormat.addInputPaths(job, args[0]);
		  FileOutputFormat.setOutputPath(job, outputPath);
		  
		  boolean success=job.waitForCompletion(true);
		 if(success) {
			 System.out.println(
					 "DUNCAN "+job.getCounters().findCounter(Person.DUNCAN).getValue());
			 System.out.println(
					 "MALCOLM "+job.getCounters().findCounter(Person.MALCOLM).getValue());
			System.exit(0);
		 }else {
			 System.exit(1);
		 }
		
	}

}
