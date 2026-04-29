package p871q2;

import android.os.Environment;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import p907r2.C39380a;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C39171a {
    /* renamed from: a */
    public static File m159568a() {
        try {
            return (File) Environment.class.getMethod(new String(C39380a.m160166a("Z2V0RXh0ZXJuYWxTdG9yYWdlRGlyZWN0b3J5")), null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static boolean m159571d(String str) {
        int length;
        if (str != null && (length = str.length()) != 0) {
            for (int i11 = 0; i11 < length; i11++) {
                if (!Character.isWhitespace(str.charAt(i11))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: j */
    public static String m159577j(String str) throws NoSuchAlgorithmException {
        try {
            if (m159571d(str)) {
                return null;
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(str.getBytes("UTF-8"));
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b11)));
            }
            return sb2.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: k */
    public static String m159578k(String str) throws IOException {
        try {
            byte[] bArrArray = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(str.length()).array();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes("UTF-8"));
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            byte[] bArr = new byte[byteArrayOutputStream.toByteArray().length + 4];
            System.arraycopy(bArrArray, 0, bArr, 0, 4);
            System.arraycopy(byteArrayOutputStream.toByteArray(), 0, bArr, 4, byteArrayOutputStream.toByteArray().length);
            return Base64.encodeToString(bArr, 8);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static String m159569b(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    /* renamed from: c */
    public static String m159570c(Map<String, String> map, String str, String str2) {
        String str3;
        return (map == null || (str3 = map.get(str)) == null) ? str2 : str3;
    }

    /* renamed from: e */
    public static boolean m159572e(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    /* renamed from: f */
    public static String m159573f(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod(C40592d.f148095f, String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: i */
    public static String m159576i(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: g */
    public static boolean m159574g(String str) {
        if (!m159571d(str)) {
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public static boolean m159575h(String str) {
        for (byte b11 : str.getBytes()) {
            if ((b11 >= 0 && b11 <= 31) || b11 >= Byte.MAX_VALUE) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: l */
    public static String m159579l(String str) throws IOException {
        if (m159571d(str)) {
            return "";
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes("utf-8"));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = byteArrayInputStream.read(bArr, 0, 1024);
                if (i11 != -1) {
                    gZIPOutputStream.write(bArr, 0, i11);
                } else {
                    gZIPOutputStream.flush();
                    gZIPOutputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                    byteArrayInputStream.close();
                    return new String(Base64.encode(byteArray, 2));
                }
            }
        } catch (Exception unused) {
            return "";
        }
    }
}
