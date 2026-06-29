package com.java;

import java.io.IOException;
import java.util.Scanner;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.HColumnDescriptor;
import org.apache.hadoop.hbase.HTableDescriptor;
import org.apache.hadoop.hbase.KeyValue;
import org.apache.hadoop.hbase.MasterNotRunningException;
import org.apache.hadoop.hbase.ZooKeeperConnectionException;
import org.apache.hadoop.hbase.client.Delete;
import org.apache.hadoop.hbase.client.HBaseAdmin;
import org.apache.hadoop.hbase.client.HTable;
import org.apache.hadoop.hbase.client.Put;
import org.apache.hadoop.hbase.client.Result;
import org.apache.hadoop.hbase.client.ResultScanner;
import org.apache.hadoop.hbase.client.Scan;
import org.apache.hadoop.hbase.util.Bytes;

public class MyClient {
	private static Configuration conf = null;

	/* Initialization */

	static {
		conf = HBaseConfiguration.create();
		conf.clear();
		conf.set("hbase.zookeeper.quorum", "ip-20-0-31-210.ec2.internal");
		conf.set("hbase.zookeeper.property.clientPort", "2181");
	}

	/* Create a table */
	public static void creatTable(String tableName, int cfsize, String[] familys) throws Exception {

		HBaseAdmin admin = new HBaseAdmin(conf);
		if (admin.tableExists(tableName)) {
			System.out.println("table already exists!");
		}

		else {
			HTableDescriptor tableDesc = new HTableDescriptor(tableName);
			for (int i = 0; i < cfsize; i++) {
				tableDesc.addFamily(new HColumnDescriptor(familys[i]));
			}
			admin.createTable(tableDesc);
			System.out.println("create table " + tableName + " ok.");
		}
	}

	public static void putTable(String tableName, String rowKey, String family, String qualifier, String value)
			throws Exception {
		try {
			HTable table = new HTable(conf, tableName);
			Put put = new Put(Bytes.toBytes(rowKey));
			put.add(Bytes.toBytes(family), Bytes.toBytes(qualifier), Bytes.toBytes(value));
			table.put(put);
			System.out.println("insert record " + rowKey + " to table " + tableName + " ok.");
			table.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void deleteValue(String tableName, String rowKey, String family, String qualifier)
			throws IOException {
		HTable table = new HTable(conf, tableName);
		Delete del = new Delete(rowKey.getBytes());
		del.deleteColumn(Bytes.toBytes(family), Bytes.toBytes(qualifier));
		table.delete(del);
		System.out.println("delete record " + rowKey + " ok.");
		table.close();
	}

	public static void deleteCF(String tableName, String family) throws IOException {
		HBaseAdmin admin = new HBaseAdmin(conf);
		admin.deleteColumn(tableName, family);
		System.out.println("delete family " + family + " ok.");

	}

	public static void deleteTable(String tableName) throws IOException {

		// Creating HBaseAdmin object
		HBaseAdmin admin = new HBaseAdmin(conf);

		admin.disableTable(tableName);
		admin.deleteTable(tableName);
		System.out.println("Table deleted");
	}

	public static void printData(String tableName) {
		try {
			HTable table = new HTable(conf, tableName);
			Scan s = new Scan();
			ResultScanner ss = table.getScanner(s);
			for (Result r : ss) {
				for (KeyValue kv : r.raw()) {
					System.out.print(new String(kv.getRow()) + " ");
					System.out.print(new String(kv.getFamily()) + ":");
					System.out.print(new String(kv.getQualifier()) + " ");
					System.out.print(kv.getTimestamp() + " ");
					System.out.println(new String(kv.getValue()));
				}
			}
			table.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public static void main(String[] arg) throws Exception {
		while (true) {
			System.out.println("Choose the options:");
			System.out.println("1. Create Table");
			System.out.println("2. Add data to the Table");
			System.out.println("3. Delete Table");
			System.out.println("4. Delete Value");
			System.out.println("5. Delete CF");
			System.out.println("6. Print Data");
			System.out.println("7. Exit");
			Scanner sc = new Scanner(System.in);
			int option = sc.nextInt();

			switch (option) {
			case 1: {
				System.out.println("Enter tablename, no of column family and name of column families as args");

				String tablename = sc.next();
				int size = sc.nextInt();
				String[] arr = new String[size];
				for (int i = 0; i < size; i++) {
					arr[i] = sc.next();
				}
				MyClient.creatTable(tablename, size, arr);

				break;
			}
			case 2: {
				System.out.println("Enter tablename, row key,  column family, ColumnQualifier and value as args");
				String tablename = sc.next();
				String rowkey = sc.next();
				String cf = sc.next();
				String cq = sc.next();
				String val = sc.next();
				MyClient.putTable(tablename, rowkey, cf, cq, val);
				break;
			}
			case 3: {
				System.out.println("Enter tablename");
				String tablename = sc.next();
				MyClient.deleteTable(tablename);
				break;
			}
			case 4: {
				System.out.println("Enter tablename, rowkey, column family and column qualifier as args");

				String tablename = sc.next();
				String rowkey = sc.next();
				String cf = sc.next();
				String cq = sc.next();
				MyClient.deleteValue(tablename, rowkey, cf, cq);
				break;
			}

			case 5: {
				System.out.println("Enter tablename,  column family as args");

				String tablename = sc.next();
				String cf = sc.next();
				MyClient.deleteCF(tablename, cf);
				break;
			}
			case 6: {
				System.out.println("Enter tablename as args");
				String tablename = sc.next();
				MyClient.printData(tablename);
				break;
			}
			case 7: {
				System.exit(0);
			}
			}
		}
	}
}
