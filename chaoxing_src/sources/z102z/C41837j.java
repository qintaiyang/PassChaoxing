package z102z;

import com.iflytek.cloud.msc.util.log.DebugLog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z102z.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41837j {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.OutputStream, java.util.zip.GZIPOutputStream] */
    /* renamed from: e */
    public static byte[] m169209e(byte[] bArr) throws Throwable {
        byte[] bArr2;
        ?? gZIPOutputStream;
        byte[] byteArray = null;
        byteArray = null;
        OutputStream outputStream = null;
        if (bArr == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream = byteArray;
            }
        } catch (IOException e11) {
            e = e11;
            bArr2 = null;
        }
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.finish();
            byteArray = byteArrayOutputStream.toByteArray();
            for (int i11 = 0; i11 < byteArray.length; i11++) {
                byteArray[i11] = (byte) (byteArray[i11] ^ 5);
            }
            try {
                gZIPOutputStream.close();
                byteArrayOutputStream.close();
            } catch (IOException e12) {
                DebugLog.LogE(e12);
            }
        } catch (IOException e13) {
            e = e13;
            bArr2 = byteArray;
            outputStream = gZIPOutputStream;
            DebugLog.LogE(e);
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e14) {
                    DebugLog.LogE(e14);
                    byteArray = bArr2;
                    return byteArray;
                }
            }
            byteArrayOutputStream.close();
            byteArray = bArr2;
            return byteArray;
        } catch (Throwable th3) {
            th = th3;
            if (gZIPOutputStream != null) {
                try {
                    gZIPOutputStream.close();
                } catch (IOException e15) {
                    DebugLog.LogE(e15);
                    throw th;
                }
            }
            byteArrayOutputStream.close();
            throw th;
        }
        return byteArray;
    }

    /* renamed from: b */
    public static synchronized String m169206b(String str) {
        StringBuffer stringBuffer;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                char[] charArray = str.toCharArray();
                byte[] bArr = new byte[charArray.length];
                for (int i11 = 0; i11 < charArray.length; i11++) {
                    bArr[i11] = (byte) charArray[i11];
                }
                byte[] bArrDigest = messageDigest.digest(bArr);
                stringBuffer = new StringBuffer();
                for (byte b11 : bArrDigest) {
                    int i12 = b11 & 255;
                    if (i12 < 16) {
                        stringBuffer.append("0");
                    }
                    stringBuffer.append(Integer.toHexString(i12));
                }
            } catch (Exception e11) {
                DebugLog.LogE(e11);
                return "";
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static byte[] m169207c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        for (int i11 = 0; i11 < bArr.length; i11++) {
            bArr[i11] = (byte) (bArr[i11] ^ 5);
        }
        return bArr;
    }

    /* renamed from: d */
    public static synchronized String m169208d(String str) {
        try {
            DebugLog.LogD("cut16MD5 start:" + str);
            String strM169206b = m169206b(str);
            DebugLog.LogD("cut16MD5 start:" + strM169206b);
            StringBuffer stringBuffer = new StringBuffer();
            if (strM169206b != null && strM169206b.length() != 0) {
                DebugLog.LogD("cut16MD5 md5 size is:" + strM169206b.length());
                for (int i11 = 0; i11 < strM169206b.length(); i11++) {
                    if (i11 % 2 == 0) {
                        DebugLog.LogD("cut16MD5 result i:" + strM169206b.charAt(i11));
                        stringBuffer.append(strM169206b.charAt(i11));
                    }
                    DebugLog.LogD("cut16MD5 result i = :" + i11);
                }
                DebugLog.LogD("cut16MD5 result:" + ((Object) stringBuffer));
                return stringBuffer.toString();
            }
            return null;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m169205a(File file) throws Throwable {
        Throwable th2;
        Exception exc;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            if (!file.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Exception e11) {
                exc = e11;
                fileInputStream = null;
            } catch (Throwable th3) {
                th2 = th3;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                }
            }
            try {
                MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length());
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(map);
                String string = new BigInteger(1, messageDigest.digest()).toString(16);
                fileInputStream.close();
                return string;
            } catch (Exception e12) {
                exc = e12;
                try {
                    exc.printStackTrace();
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return null;
                } catch (Throwable th4) {
                    th2 = th4;
                    fileInputStream2 = fileInputStream;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                            throw th2;
                        } catch (IOException e13) {
                            e13.printStackTrace();
                            throw th2;
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th5) {
                th2 = th5;
                if (fileInputStream != null) {
                }
            }
        } catch (IOException e14) {
            e14.printStackTrace();
        }
    }
}
