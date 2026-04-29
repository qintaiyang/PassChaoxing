package com.baidu.platform.comapi.util;

import com.alibaba.fastjson2.InterfaceC3877j;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MD5 {

    /* renamed from: a */
    protected static final char[] f15223a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    private static String m16540a(byte[] bArr) {
        return m16541a(bArr, 0, bArr.length);
    }

    public static String getFileMD5String(File file) throws IOException {
        return getFileMD5String(file, 131072);
    }

    public static String getFileMD5StringNIO(File file) throws IOException {
        return getFileMD5StringNIO(file, 131072);
    }

    public static String getMD5String(String str) {
        return getMD5String(str.getBytes());
    }

    public static String getSignMD5String(String str) {
        return URLEncodeUtils.generateSign(1, str);
    }

    public static String getWebSignMD5String(String str) {
        return URLEncodeUtils.generateSign(2, str);
    }

    public static String signOpra(String str) {
        return URLEncodeUtils.generateSign(3, str);
    }

    /* renamed from: a */
    private static String m16541a(byte[] bArr, int i11, int i12) {
        StringBuffer stringBuffer = new StringBuffer(i12 * 2);
        int i13 = i12 + i11;
        while (i11 < i13) {
            m16542a(bArr[i11], stringBuffer);
            i11++;
        }
        return stringBuffer.toString();
    }

    public static String getFileMD5String(File file, int i11) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException unused) {
            messageDigest = null;
        }
        if (messageDigest == null) {
            return "";
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[i11];
        while (true) {
            int i12 = fileInputStream.read(bArr);
            if (i12 <= 0) {
                fileInputStream.close();
                try {
                    return m16540a(messageDigest.digest());
                } catch (Exception e11) {
                    throw new IOException(e11.toString());
                }
            }
            messageDigest.update(bArr, 0, i12);
        }
    }

    public static String getFileMD5StringNIO(File file, int i11) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException unused) {
            messageDigest = null;
        }
        if (messageDigest == null) {
            return "";
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        FileChannel channel = fileInputStream.getChannel();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i11);
        for (int i12 = channel.read(byteBufferAllocate); i12 != -1; i12 = channel.read(byteBufferAllocate)) {
            byteBufferAllocate.flip();
            messageDigest.update(byteBufferAllocate);
            if (!byteBufferAllocate.hasRemaining()) {
                byteBufferAllocate.clear();
            }
        }
        fileInputStream.close();
        try {
            return m16540a(messageDigest.digest());
        } catch (Exception e11) {
            throw new IOException(e11.toString());
        }
    }

    public static String getMD5String(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException unused) {
            messageDigest = null;
        }
        if (messageDigest == null) {
            return "";
        }
        messageDigest.update(bArr);
        try {
            return m16540a(messageDigest.digest());
        } catch (Exception unused2) {
            return "";
        }
    }

    public static boolean checkPassword(String str, String str2) {
        return getMD5String(str).equals(str2);
    }

    public static String getMD5String16(String str) throws NoSuchAlgorithmException {
        String mD5String = getMD5String(str.getBytes());
        if (mD5String.length() == 32) {
            return mD5String.substring(8, 24);
        }
        return null;
    }

    /* renamed from: a */
    private static void m16542a(byte b11, StringBuffer stringBuffer) {
        char[] cArr = f15223a;
        char c11 = cArr[(b11 & InterfaceC3877j.a.f7822b0) >> 4];
        char c12 = cArr[b11 & 15];
        stringBuffer.append(c11);
        stringBuffer.append(c12);
    }
}
