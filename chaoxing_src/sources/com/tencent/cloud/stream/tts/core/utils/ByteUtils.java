package com.tencent.cloud.stream.tts.core.utils;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ByteUtils {
    public static byte[] concat(byte[] bytes1, byte[] bytes2) {
        byte[] bArr = new byte[bytes1.length + bytes2.length];
        System.arraycopy(bytes1, 0, bArr, 0, bytes1.length);
        System.arraycopy(bytes2, 0, bArr, bytes1.length, bytes2.length);
        return bArr;
    }

    public static byte[] copy(byte[] bs2) {
        return Arrays.copyOf(bs2, bs2.length);
    }

    public static byte[] inputStream2ByteArray(String filePath) {
        return inputStream2ByteArray(new File(filePath));
    }

    public static List<byte[]> subToSmallBytes(byte[] bs2, int minLength, int maxLength) {
        int length = bs2.length;
        if (maxLength > length) {
            maxLength = length;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < length) {
            int randomValue = getRandomValue(minLength, maxLength);
            if (i11 + randomValue > length) {
                randomValue = length - i11;
            }
            arrayList.add(subBytes(bs2, i11, randomValue));
            i11 += randomValue;
        }
        return arrayList;
    }

    private static int getRandomValue(int minLength, int maxLength) {
        return new Random().nextInt(maxLength - minLength) + minLength;
    }

    public static byte[] subBytes(byte[] bs2, int startIndex, int length) {
        byte[] bArr = new byte[length];
        System.arraycopy(bs2, startIndex, bArr, 0, length);
        return bArr;
    }

    private static byte[] toByteArray(InputStream in2) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i11 = in2.read(bArr);
                if (i11 == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            } catch (IOException e11) {
                AAILogger.m122760e(AAILogger.class.getSimpleName(), "toByteArray IOException:" + Log.getStackTraceString(e11));
                return null;
            }
        }
    }

    public static byte[] inputStream2ByteArray(File file) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] byteArray = toByteArray(fileInputStream);
            fileInputStream.close();
            return byteArray;
        } catch (IOException e11) {
            AAILogger.m122760e(AAILogger.class.getSimpleName(), "inputStream2ByteArray IOException:" + Log.getStackTraceString(e11));
            return null;
        }
    }

    public static List<byte[]> subToSmallBytes(File file, int subLen) throws FileNotFoundException {
        return subToSmallBytes(new FileInputStream(file), subLen);
    }

    public static List<byte[]> subToSmallBytes(InputStream inputStream, int subLen) throws IOException {
        String simpleName;
        StringBuilder sb2;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                int iAvailable = inputStream.available();
                while (iAvailable > 0) {
                    byte[] bArr = new byte[subLen];
                    int i11 = inputStream.read(bArr);
                    if (i11 == subLen) {
                        arrayList.add(bArr);
                    } else if (i11 > 0) {
                        arrayList.add(subBytes(bArr, 0, i11));
                    }
                    iAvailable = inputStream.available();
                }
                try {
                    inputStream.close();
                    return arrayList;
                } catch (Exception e11) {
                    e = e11;
                    simpleName = AAILogger.class.getSimpleName();
                    sb2 = new StringBuilder();
                    sb2.append("subToSmallBytes IOException:");
                    sb2.append(Log.getStackTraceString(e));
                    AAILogger.m122760e(simpleName, sb2.toString());
                    return arrayList;
                }
            } catch (Throwable th2) {
                try {
                    inputStream.close();
                } catch (Exception e12) {
                    AAILogger.m122760e(AAILogger.class.getSimpleName(), "subToSmallBytes IOException:" + Log.getStackTraceString(e12));
                }
                throw th2;
            }
        } catch (IOException e13) {
            AAILogger.m122760e(AAILogger.class.getSimpleName(), "subToSmallBytes IOException:" + Log.getStackTraceString(e13));
            try {
                inputStream.close();
            } catch (Exception e14) {
                e = e14;
                simpleName = AAILogger.class.getSimpleName();
                sb2 = new StringBuilder();
                sb2.append("subToSmallBytes IOException:");
                sb2.append(Log.getStackTraceString(e));
                AAILogger.m122760e(simpleName, sb2.toString());
                return arrayList;
            }
            return arrayList;
        }
    }
}
