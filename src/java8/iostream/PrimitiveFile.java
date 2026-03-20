package java8.iostream;

import java.io.*;

public class PrimitiveFile {
    public static void main(String[] args) throws IOException {

        //12Vijay89.88

        //create a data stream

        FileOutputStream fileOutputStream = new FileOutputStream("/Users/tushar/Desktop/student.dat");

        //layring of stream

        DataOutputStream dataOutputStream = new DataOutputStream(fileOutputStream);

        dataOutputStream.writeInt(12);

        dataOutputStream.writeChars("Vijay");

        dataOutputStream.writeDouble(89.88);

        dataOutputStream.close();

        fileOutputStream.close();

        FileInputStream fileInputStream = new FileInputStream("/Users/tushar/Desktop/student.dat");

        DataInputStream dataInputStream = new DataInputStream(fileInputStream);

        int rollno = dataInputStream.readInt();

        //byte[] array = new byte[6];

        //dataInputStream.read(array, 0, 5);

        //String name = new String(array);

        // String name = dataInputStream.readUTF();

        char[] namechars = new char[5];

        for(int i=0; i<5; i++)

            namechars[i] = dataInputStream.readChar();

        String name = new String(namechars);

        double marks = dataInputStream.readDouble();

        System.out.println(rollno + " " + name + " "+ marks);

    }
}
