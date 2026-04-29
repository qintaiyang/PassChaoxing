package com.landicorp.robert.comm.util;

import android.os.Build;
import android.os.Environment;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LogUtil {
    private static LogUtil instance;
    private static File outputDir;

    public static void writeLog(String str, String str2, String str3, String str4) throws IOException {
        File file = new File(str);
        if (mkdirs(file)) {
            File file2 = new File(String.valueOf(file.getPath()) + File.separator + str2);
            try {
                file2.createNewFile();
                try {
                    FileWriter fileWriter = new FileWriter(file2, true);
                    fileWriter.write("[" + str3 + "] : " + str4 + "\r\n");
                    fileWriter.close();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
    }

    public static boolean mkdirs(File file) {
        if (file == null) {
            return false;
        }
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        return file.isDirectory();
    }

    public static boolean setOutputDir(String str) {
        File file = new File(str);
        if (!mkdirs(file)) {
            return false;
        }
        outputDir = file;
        return true;
    }

    private LogUtil() throws IOException {
        File file = new File(String.valueOf(Environment.getExternalStorageDirectory().getPath()) + File.separator + ("CommDebug_" + Build.BRAND + "_" + Build.MODEL));
        outputDir = file;
        if (!file.exists()) {
            outputDir.mkdirs();
            try {
                outputDir.createNewFile();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    public static void writeLog(String str, String str2, short[] sArr, boolean z11) throws IOException {
        writeLog(str, str2, StringUtil.shortArrayToByteArray(sArr), z11);
    }

    public static void writeLog(String str, String str2, byte[] bArr, boolean z11) throws IOException {
        File file = new File(str);
        if (mkdirs(file)) {
            File file2 = new File(String.valueOf(file.getPath()) + File.separator + str2);
            try {
                if (!file2.exists() || !file2.isFile()) {
                    file2.createNewFile();
                }
                try {
                    DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file2, z11)));
                    dataOutputStream.write(bArr);
                    dataOutputStream.close();
                } catch (Exception unused) {
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }
}
