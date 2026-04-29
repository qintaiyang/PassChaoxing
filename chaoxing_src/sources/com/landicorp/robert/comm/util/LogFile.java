package com.landicorp.robert.comm.util;

import android.os.Environment;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LogFile {
    private static String logFolder = new String("LogOfSwipJar");

    public static void writeLog(String str) throws IOException {
        writeLog(new Date().toLocaleString(), str);
    }

    public static byte[] readLog(String str) throws IOException {
        StringBuilder sb2 = new StringBuilder(String.valueOf(Environment.getExternalStorageDirectory().getPath()));
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append(logFolder);
        sb2.append(str2);
        sb2.append(str);
        File file = new File(sb2.toString());
        if (file.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[(int) file.length()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                return bArr;
            } catch (FileNotFoundException | IOException unused) {
                return null;
            }
        }
        return null;
    }

    public static void writeLog(String str, String str2) throws IOException {
        writeLog("StringLog.txt", str, str2);
    }

    public static void writeLog(String str, String str2, String str3) throws IOException {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        StringBuilder sb2 = new StringBuilder(String.valueOf(externalStorageDirectory.getPath()));
        String str4 = File.separator;
        sb2.append(str4);
        sb2.append(logFolder);
        File file = new File(sb2.toString());
        File file2 = new File(String.valueOf(externalStorageDirectory.getPath()) + str4 + logFolder + str4 + str);
        if (!file.exists()) {
            file.mkdirs();
            try {
                file2.createNewFile();
            } catch (IOException unused) {
            }
        }
        try {
            FileWriter fileWriter = new FileWriter(file2, true);
            fileWriter.write("[" + str2 + "] : " + str3 + "\r\n");
            fileWriter.close();
        } catch (IOException unused2) {
        }
    }

    public static void writeLog(byte[] bArr) throws IOException {
        Date date = new Date();
        writeLog("byteLog" + date.getMonth() + date.getDay() + date.getHours(), bArr, true);
    }

    public static void writeLog(String str, byte[] bArr) throws IOException {
        writeLog(str, bArr, true);
    }

    public static void writeLog(String str, byte[] bArr, boolean z11) throws IOException {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        StringBuilder sb2 = new StringBuilder(String.valueOf(externalStorageDirectory.getPath()));
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append(logFolder);
        File file = new File(sb2.toString());
        File file2 = new File(String.valueOf(externalStorageDirectory.getPath()) + str2 + logFolder + str2 + str);
        if (!file.exists()) {
            file.mkdirs();
            try {
                file2.createNewFile();
            } catch (IOException unused) {
            }
        }
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file2, z11)));
            dataOutputStream.write(bArr);
            dataOutputStream.close();
        } catch (Exception unused2) {
        }
    }
}
