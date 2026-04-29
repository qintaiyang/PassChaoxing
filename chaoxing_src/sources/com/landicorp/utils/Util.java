package com.landicorp.utils;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Environment;
import android.util.Log;
import com.alibaba.android.arouter.utils.C3734b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"NewApi"})
@TargetApi(9)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class Util {
    private static final String DEBUG_TAG = "landi_Util";
    private static final char[] HEX = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static int BCDtoInt(byte[] bArr, int i11, int i12) {
        int i13 = i12 + i11;
        int i14 = 0;
        while (i11 < i13) {
            byte b11 = bArr[i11];
            int i15 = (b11 >> 4) & 15;
            int i16 = b11 & 15;
            if (i15 > 9 || i16 > 9) {
                return -1;
            }
            i14 = (i14 * 100) + (i15 * 10) + i16;
            i11++;
        }
        return i14;
    }

    public static boolean testBit(byte b11, int i11) {
        byte b12 = (byte) ((1 << i11) & 255);
        return (b11 & b12) == b12;
    }

    public static String toBCDString(byte[] bArr) {
        return toBCDString(bArr, 0, bArr.length);
    }

    public static String toGBKString(byte[] bArr, int i11, int i12) {
        try {
            return new String(bArr, i11, i12, "GBK");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static String toHexString(byte... bArr) {
        return (bArr == null || bArr.length == 0) ? "" : toHexString(bArr, 0, bArr.length);
    }

    public static int toInt(byte[] bArr, int i11, int i12) {
        int i13 = i12 + i11;
        int i14 = 0;
        while (i11 < i13) {
            i14 = (i14 << 8) | (bArr[i11] & 255);
            i11++;
        }
        return i14;
    }

    public static int toIntR(byte[] bArr, int i11, int i12) {
        int i13 = 0;
        while (i11 >= 0 && i12 > 0) {
            i13 = (i13 << 8) | (bArr[i11] & 255);
            i11--;
            i12--;
        }
        return i13;
    }

    public static int BCDtoInt(byte... bArr) {
        return BCDtoInt(bArr, 0, bArr.length);
    }

    public static String _FILE_() {
        return new Exception().getStackTrace()[1].getFileName();
    }

    public static String _FUNC_() {
        return new Exception().getStackTrace()[1].getMethodName();
    }

    public static int _LINE_() {
        return new Exception().getStackTrace()[1].getLineNumber();
    }

    @SuppressLint({"SimpleDateFormat"})
    public static String _TIME_() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format((Date) new java.sql.Date(System.currentTimeMillis()));
    }

    public static String byte2string(byte[] bArr, Boolean bool) {
        StringBuilder sb2 = new StringBuilder();
        if (bArr == null) {
            return "";
        }
        if (!bool.booleanValue()) {
            return new String(bArr, 0, bArr.length);
        }
        for (byte b11 : bArr) {
            sb2.append(String.valueOf(Integer.toHexString(b11 & 255)) + " ");
        }
        return "0x" + new String(sb2.toString());
    }

    public static String ensureString(String str) {
        return str == null ? "" : str;
    }

    public static String getFileMethodLine() {
        StackTraceElement stackTraceElement = new Exception().getStackTrace()[1];
        StringBuffer stringBuffer = new StringBuffer("[");
        stringBuffer.append(stackTraceElement.getFileName());
        stringBuffer.append("|");
        stringBuffer.append(stackTraceElement.getMethodName());
        stringBuffer.append("|");
        stringBuffer.append(stackTraceElement.getLineNumber());
        stringBuffer.append("] ");
        return stringBuffer.toString();
    }

    public static String getMethodLine() {
        StackTraceElement stackTraceElement = new Exception().getStackTrace()[1];
        StringBuffer stringBuffer = new StringBuffer("[");
        stringBuffer.append(stackTraceElement.getMethodName());
        stringBuffer.append("|");
        stringBuffer.append(stackTraceElement.getLineNumber());
        stringBuffer.append("] ");
        return stringBuffer.toString();
    }

    public static boolean isNotBlank(String str) {
        return str != null && str.trim().length() > 0;
    }

    public static String toBCDString(byte[] bArr, int i11, int i12) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            byte b11 = bArr[i13];
            stringBuffer.append((char) (((b11 >> 4) & 15) + 48));
            stringBuffer.append((char) ((b11 & 15) + 48));
        }
        return stringBuffer.toString();
    }

    public static byte[] toBytes(int i11) {
        return new byte[]{(byte) ((i11 >>> 24) & 255), (byte) ((i11 >>> 16) & 255), (byte) ((i11 >>> 8) & 255), (byte) (i11 & 255)};
    }

    public static String toHexString(byte[] bArr, int i11, int i12) {
        char[] cArr = new char[i12 * 2];
        int i13 = i12 + i11;
        int i14 = 0;
        while (i11 < i13) {
            byte b11 = bArr[i11];
            int i15 = i14 + 1;
            char[] cArr2 = HEX;
            cArr[i14] = cArr2[(b11 >> 4) & 15];
            i14 += 2;
            cArr[i15] = cArr2[b11 & 15];
            i11++;
        }
        return new String(cArr);
    }

    public static String toHexStringR(byte[] bArr, int i11, int i12) {
        char[] cArr = new char[i12 * 2];
        int i13 = 0;
        for (int i14 = (i12 + i11) - 1; i14 >= i11; i14--) {
            byte b11 = bArr[i14];
            int i15 = i13 + 1;
            char[] cArr2 = HEX;
            cArr[i13] = cArr2[(b11 >> 4) & 15];
            i13 += 2;
            cArr[i15] = cArr2[b11 & 15];
        }
        return new String(cArr);
    }

    public static int toInt(byte... bArr) {
        int i11 = 0;
        for (byte b11 : bArr) {
            i11 = (i11 << 8) | (b11 & 255);
        }
        return i11;
    }

    public static int toIntR(byte... bArr) {
        return toIntR(bArr, bArr.length - 1, bArr.length);
    }

    public static String toStringR(int i11) {
        StringBuilder sb2 = new StringBuilder(16);
        sb2.append('0');
        for (long j11 = 4294967295L & i11; j11 != 0; j11 /= 100) {
            sb2.append((int) (j11 % 100));
        }
        return sb2.toString();
    }

    private Util() {
    }

    public static byte[] StringtoBCD(String str) {
        int length;
        int length2;
        str.getClass();
        int i11 = 0;
        if (str.contains(C3734b.f7400h)) {
            int iIndexOf = str.indexOf(46);
            byte[] bytes = (String.valueOf(str.substring(0, iIndexOf)) + str.substring(iIndexOf + 1, str.length())).getBytes();
            if (bytes.length % 2 == 0) {
                length2 = bytes.length / 2;
            } else {
                length2 = (bytes.length / 2) + 1;
            }
            int i12 = length2;
            byte[] bArr = new byte[i12];
            while (i11 < i12) {
                if (bytes.length % 2 == 0) {
                    int i13 = i11 * 2;
                    bArr[i11] = (byte) ((bytes[i13 + 1] - 48) | ((bytes[i13] - 48) << 4));
                } else if (i11 == 0) {
                    bArr[i11] = (byte) (bytes[i11 * 2] - 48);
                } else {
                    int i14 = i11 * 2;
                    bArr[i11] = (byte) ((bytes[i14] - 48) | ((bytes[i14 - 1] - 48) << 4));
                }
                i11++;
            }
            return bArr;
        }
        byte[] bytes2 = str.getBytes();
        if (bytes2.length % 2 == 0) {
            length = bytes2.length / 2;
        } else {
            length = (bytes2.length / 2) + 1;
        }
        byte[] bArr2 = new byte[length];
        while (i11 < length) {
            if (bytes2.length % 2 == 0) {
                int i15 = i11 * 2;
                bArr2[i11] = (byte) ((bytes2[i15 + 1] - 48) | ((bytes2[i15] - 48) << 4));
            } else if (i11 == 0) {
                bArr2[i11] = (byte) (bytes2[i11 * 2] - 48);
            } else {
                int i16 = i11 * 2;
                bArr2[i11] = (byte) ((bytes2[i16] - 48) | ((bytes2[i16 - 1] - 48) << 4));
            }
            i11++;
        }
        return bArr2;
    }

    public static String getSDPath() {
        if (Environment.getExternalStorageState().equals("mounted")) {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            Log.e(DEBUG_TAG, "sdCard path=" + externalStorageDirectory.toString());
            Log.e(DEBUG_TAG, "DataDirectory path=" + Environment.getDataDirectory().toString());
            Log.e(DEBUG_TAG, "RootDirectory path=" + Environment.getRootDirectory().toString());
            Log.e(DEBUG_TAG, "DownloadCacheDirectory path=" + Environment.getDownloadCacheDirectory().toString());
            return externalStorageDirectory.toString();
        }
        Log.e(DEBUG_TAG, "sdCard is not Exist");
        return null;
    }

    public static int parseInt(String str, int i11, int i12) {
        try {
            return Integer.valueOf(str, i11).intValue();
        } catch (Exception unused) {
            return i12;
        }
    }

    @SuppressLint({"NewApi"})
    @TargetApi(9)
    public static void saveDataToFile(byte[] bArr, String str, String str2) throws IOException {
        String sDPath = getSDPath();
        StringBuilder sb2 = new StringBuilder(String.valueOf(sDPath));
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append(str);
        File file = new File(sb2.toString());
        File file2 = new File(String.valueOf(sDPath) + str3 + str + str3 + str2);
        if (!file.exists()) {
            Log.w(DEBUG_TAG, "dir=" + file.getAbsolutePath() + "/ not exist,creat it");
            file.mkdirs();
            file.setReadable(true);
            file.setWritable(true);
        } else {
            Log.w(DEBUG_TAG, "dir=" + file.getAbsolutePath() + "/ exist");
        }
        if (!file2.exists()) {
            Log.w(DEBUG_TAG, "file=" + file2.getAbsolutePath() + " not exist,creat it");
            try {
                file2.createNewFile();
                file2.setReadable(true);
                file2.setWritable(true);
            } catch (IOException e11) {
                e11.printStackTrace();
                Log.e(DEBUG_TAG, "File.createNewFile() failed!---IOException");
                return;
            }
        } else {
            Log.w(DEBUG_TAG, "file=" + file2.getAbsolutePath() + " exist");
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (FileNotFoundException e12) {
            e12.printStackTrace();
        } catch (IOException e13) {
            e13.printStackTrace();
        }
    }

    public static String toGBKString(byte[] bArr) {
        try {
            return new String(bArr, 0, bArr.length, "GBK");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
