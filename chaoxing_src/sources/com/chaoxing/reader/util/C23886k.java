package com.chaoxing.reader.util;

import android.content.Context;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23886k {
    @Nullable
    /* renamed from: b */
    public static String m97102b(String fileName) {
        int iLastIndexOf;
        if (fileName == null || (iLastIndexOf = fileName.lastIndexOf(46)) == -1) {
            return null;
        }
        return fileName.substring(iLastIndexOf);
    }

    /* renamed from: c */
    public static String m97103c(File file) throws NoSuchAlgorithmException, IOException {
        if (file == null || !file.exists() || !file.isFile()) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[file.length() < ((long) 262144) ? (int) file.length() : 262144];
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i11);
            }
            fileInputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b11)));
            }
            return sb2.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: d */
    public static String m97104d(File file, int length) throws NoSuchAlgorithmException, IOException {
        int i11;
        if (file == null || !file.exists() || !file.isFile()) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[file.length() < ((long) 262144) ? (int) file.length() : 262144];
            int i12 = 0;
            while (true) {
                int i13 = fileInputStream.read(bArr);
                if (i13 == -1 || (i11 = length - i12) <= 0) {
                    break;
                }
                if (i11 < i13) {
                    i13 = i11;
                }
                messageDigest.update(bArr, 0, i13);
                i12 += i13;
            }
            fileInputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b11)));
            }
            return sb2.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: e */
    public static String m97105e(InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[262144];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i11);
            }
            inputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b11)));
            }
            return sb2.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: f */
    public static String m97106f(String str) throws NoSuchAlgorithmException {
        if (str == null) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b11)));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static void m97101a(Context context, String src, String dst) throws Throwable {
        InputStream inputStreamOpen = context.getAssets().open(src);
        File parentFile = new File(dst).getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(dst);
        byte[] bArr = new byte[1048576];
        while (true) {
            int i11 = inputStreamOpen.read(bArr);
            if (i11 != -1) {
                fileOutputStream.write(bArr, 0, i11);
            } else {
                fileOutputStream.close();
                inputStreamOpen.close();
                return;
            }
        }
    }
}
