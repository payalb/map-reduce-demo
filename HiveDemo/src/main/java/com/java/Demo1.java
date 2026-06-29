package com.java;

import org.apache.hadoop.hive.ql.exec.UDF;
import org.apache.hadoop.io.ObjectWritable;

public class Demo1 extends UDF{
	
	public ObjectWritable evaluate(ObjectWritable t) {
		Object o=t.get();
		
	}
}
