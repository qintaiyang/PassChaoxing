package p584ft;

import com.chaoxing.core.util.C6782k;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33154n {
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m134638c(File file) throws NoSuchAlgorithmException, IOException {
        StringBuffer stringBuffer;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            DigestInputStream digestInputStream = new DigestInputStream(new FileInputStream(file), messageDigest);
            byte[] bArr = new byte[8986];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (digestInputStream.read(bArr) != -1) {
                byteArrayOutputStream.write(bArr);
            }
            byte[] bArrDigest = messageDigest.digest();
            stringBuffer = new StringBuffer();
            for (byte b11 : bArrDigest) {
                try {
                    String hexString = Integer.toHexString(b11 & 255);
                    if (hexString.length() == 1) {
                        hexString = "0" + hexString;
                    }
                    stringBuffer.append(hexString);
                } catch (IOException e11) {
                    e = e11;
                    e.printStackTrace();
                    if (stringBuffer != null) {
                    }
                } catch (NoSuchAlgorithmException e12) {
                    e = e12;
                    e.printStackTrace();
                    if (stringBuffer != null) {
                    }
                }
            }
        } catch (IOException e13) {
            e = e13;
            stringBuffer = null;
        } catch (NoSuchAlgorithmException e14) {
            e = e14;
            stringBuffer = null;
        }
        if (stringBuffer != null) {
            return stringBuffer.toString();
        }
        return null;
    }

    /* renamed from: d */
    public static int m134639d(String md5) {
        if (md5 == null) {
            return 0;
        }
        String strReplaceAll = md5.replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        if (strReplaceAll.length() == 0) {
            return 0;
        }
        if (strReplaceAll.length() >= 8) {
            strReplaceAll = strReplaceAll.substring(strReplaceAll.length() - 7);
        }
        return (int) Long.parseLong(strReplaceAll, 16);
    }

    /* renamed from: e */
    public static String m134640e(String str) throws NoSuchAlgorithmException {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer("");
            for (int i11 = 0; i11 < bArrDigest.length; i11++) {
                int i12 = bArrDigest[i11];
                if (i12 < 0) {
                    i12 += 256;
                }
                if (i12 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i12));
            }
            return stringBuffer.toString().substring(8, 24);
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public static String m134641f(String str) throws NoSuchAlgorithmException {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer("");
            for (int i11 = 0; i11 < bArrDigest.length; i11++) {
                int i12 = bArrDigest[i11];
                if (i12 < 0) {
                    i12 += 256;
                }
                if (i12 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i12));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static int m134636a(String url) {
        return Math.abs(m134639d(m134641f(url)));
    }

    /* renamed from: b */
    public static int m134637b(String coverUrl, String bookUrl) {
        if (!C6782k.m24737l(coverUrl)) {
            return Math.abs(m134639d(m134641f(coverUrl)));
        }
        return Math.abs(m134639d(m134641f(bookUrl)));
    }
}
