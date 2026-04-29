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
public class C7877j {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.OutputStream, java.util.zip.GZIPOutputStream] */
    /* renamed from: e */
    public static byte[] m26021e(byte[] bArr) throws Throwable {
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
            } catch (Throwable th) {
                th = th;
                gZIPOutputStream = byteArray;
            }
        } catch (IOException e10) {
            e = e10;
            bArr2 = null;
        }
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.finish();
            byteArray = byteArrayOutputStream.toByteArray();
            for (int i9 = 0; i9 < byteArray.length; i9++) {
                byteArray[i9] = (byte) (byteArray[i9] ^ 5);
            }
            try {
                gZIPOutputStream.close();
                byteArrayOutputStream.close();
            } catch (IOException e11) {
                DebugLog.LogE(e11);
            }
        } catch (IOException e12) {
            e = e12;
            bArr2 = byteArray;
            outputStream = gZIPOutputStream;
            DebugLog.LogE(e);
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e13) {
                    DebugLog.LogE(e13);
                    byteArray = bArr2;
                    return byteArray;
                }
            }
            byteArrayOutputStream.close();
            byteArray = bArr2;
            return byteArray;
        } catch (Throwable th2) {
            th = th2;
            if (gZIPOutputStream != null) {
                try {
                    gZIPOutputStream.close();
                } catch (IOException e14) {
                    DebugLog.LogE(e14);
                    throw th;
                }
            }
            byteArrayOutputStream.close();
            throw th;
        }
        return byteArray;
    }

    /* renamed from: b */
    public static synchronized String m26018b(String str) {
        StringBuffer stringBuffer;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                char[] charArray = str.toCharArray();
                byte[] bArr = new byte[charArray.length];
                for (int i9 = 0; i9 < charArray.length; i9++) {
                    bArr[i9] = (byte) charArray[i9];
                }
                byte[] bArrDigest = messageDigest.digest(bArr);
                stringBuffer = new StringBuffer();
                for (byte b2 : bArrDigest) {
                    int i10 = b2 & 255;
                    if (i10 < 16) {
                        stringBuffer.append("0");
                    }
                    stringBuffer.append(Integer.toHexString(i10));
                }
            } catch (Exception e10) {
                DebugLog.LogE(e10);
                return "";
            }
        } catch (Throwable th) {
            throw th;
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static byte[] m26019c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        for (int i9 = 0; i9 < bArr.length; i9++) {
            bArr[i9] = (byte) (bArr[i9] ^ 5);
        }
        return bArr;
    }

    /* renamed from: d */
    public static synchronized String m26020d(String str) {
        try {
            DebugLog.LogD("cut16MD5 start:" + str);
            String strM26018b = m26018b(str);
            DebugLog.LogD("cut16MD5 start:" + strM26018b);
            StringBuffer stringBuffer = new StringBuffer();
            if (strM26018b != null && strM26018b.length() != 0) {
                DebugLog.LogD("cut16MD5 md5 size is:" + strM26018b.length());
                for (int i9 = 0; i9 < strM26018b.length(); i9++) {
                    if (i9 % 2 == 0) {
                        DebugLog.LogD("cut16MD5 result i:" + strM26018b.charAt(i9));
                        stringBuffer.append(strM26018b.charAt(i9));
                    }
                    DebugLog.LogD("cut16MD5 result i = :" + i9);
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
    public static String m26017a(File file) throws Throwable {
        Throwable th;
        Exception exc;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            if (!file.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Exception e10) {
                exc = e10;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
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
            } catch (Exception e11) {
                exc = e11;
                try {
                    exc.printStackTrace();
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream2 = fileInputStream;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (IOException e12) {
                            e12.printStackTrace();
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                if (fileInputStream != null) {
                }
            }
        } catch (IOException e13) {
            e13.printStackTrace();
        }
    }
}
