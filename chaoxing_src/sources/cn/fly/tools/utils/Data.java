package cn.fly.tools.utils;

import android.text.TextUtils;
import android.util.Base64;
import cn.fly.commons.C3391r;
import cn.fly.commons.C3397x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;
import java.util.zip.CRC32;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Data implements PublicMemberKeeper {
    public static String AES128Decode(String str, byte[] bArr) throws Throwable {
        if (str == null || bArr == null) {
            return null;
        }
        return new String(AES128Decode(str.getBytes("UTF-8"), bArr), "UTF-8").trim();
    }

    public static byte[] AES128Encode(String str, String str2) throws Throwable {
        if (str == null || str2 == null) {
            return null;
        }
        byte[] bytes = str.getBytes("UTF-8");
        byte[] bArr = new byte[16];
        System.arraycopy(bytes, 0, bArr, 0, Math.min(bytes.length, 16));
        return AES128Encode(bArr, str2);
    }

    public static String MD5(String str) {
        byte[] bArrRawMD5;
        if (str == null || (bArrRawMD5 = rawMD5(str)) == null) {
            return null;
        }
        return bytesToHexFaster(bArrRawMD5);
    }

    public static byte[] SHA1(String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return SHA1(str.getBytes("utf-8"));
    }

    public static String byteToHex(byte[] bArr) {
        return byteToHex(bArr, 0, bArr.length);
    }

    public static byte[] rawMD5(String str) {
        if (str == null) {
            return null;
        }
        try {
            return rawMD5(str.getBytes("utf-8"));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    public static String urlEncode(String str) {
        try {
            return urlEncode(str, "utf-8");
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    public static String AES128PaddingDecode(byte[] bArr, byte[] bArr2) throws Throwable {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        byte[] bArr3 = new byte[16];
        System.arraycopy(bArr, 0, bArr3, 0, Math.min(bArr.length, 16));
        return new String(paddingDecode(bArr3, bArr2), "UTF-8").trim();
    }

    public static String Base64AES(String str, String str2) {
        String strEncodeToString = null;
        try {
            strEncodeToString = Base64.encodeToString(AES128Encode(str2, str), 0);
            return strEncodeToString.contains("\n") ? strEncodeToString.replace("\n", "") : strEncodeToString;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return strEncodeToString;
        }
    }

    public static String CRC32(byte[] bArr) throws Throwable {
        CRC32 crc32 = new CRC32();
        crc32.update(bArr);
        long value = crc32.getValue();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("%02x", Integer.valueOf(((byte) (value >>> 56)) & 255)));
        sb2.append(String.format("%02x", Integer.valueOf(((byte) (value >>> 48)) & 255)));
        sb2.append(String.format("%02x", Integer.valueOf(((byte) (value >>> 40)) & 255)));
        sb2.append(String.format("%02x", Integer.valueOf(((byte) (value >>> 32)) & 255)));
        sb2.append(String.format("%02x", Integer.valueOf(((byte) (value >>> 24)) & 255)));
        sb2.append(String.format("%02x", Integer.valueOf(((byte) (value >>> 16)) & 255)));
        sb2.append(String.format("%02x", Integer.valueOf(((byte) (value >>> 8)) & 255)));
        sb2.append(String.format("%02x", Integer.valueOf(((byte) value) & 255)));
        while (sb2.charAt(0) == '0') {
            sb2 = sb2.deleteCharAt(0);
        }
        return sb2.toString().toLowerCase();
    }

    public static byte[] EncodeNoPadding(String str, String str2) throws Throwable {
        if (str == null || str2 == null) {
            return null;
        }
        byte[] bytes = str.getBytes("UTF-8");
        byte[] bArr = new byte[16];
        System.arraycopy(bytes, 0, bArr, 0, Math.min(bytes.length, 16));
        int length = 16 - (str2.length() % 16);
        StringBuilder sb2 = new StringBuilder(str2);
        for (int i11 = 0; i11 < length; i11++) {
            sb2.append(" ");
        }
        byte[] bytes2 = sb2.toString().getBytes("UTF-8");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, C3397x.m6972b("003_ecfhdk"));
        Cipher cipher = getCipher(C3397x.m6972b("003Jecfhdk") + C3397x.m6972b("003k$fhdc") + C3397x.m6972b("005'eiEk%dfcjfk") + C3397x.m6972b("006cMcbcbch%d4di"), C3397x.m6972b("002Yeidc"));
        cipher.init(1, secretKeySpec);
        return cipher.doFinal(bytes2);
    }

    public static String byteToHex(byte[] bArr, int i11, int i12) {
        StringBuffer stringBuffer = new StringBuffer();
        if (bArr == null) {
            return stringBuffer.toString();
        }
        while (i11 < i12) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(bArr[i11])));
            i11++;
        }
        return stringBuffer.toString();
    }

    public static String bytesToHexFaster(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        int i11 = 0;
        for (byte b11 : bArr) {
            cArr2[i11] = cArr[(b11 >>> 4) & 15];
            cArr2[i11 + 1] = cArr[b11 & 15];
            i11 += 2;
        }
        return new String(cArr2);
    }

    public static byte[] paddingDecode(byte[] bArr, byte[] bArr2) throws Throwable {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, C3397x.m6972b("003=ecfhdk"));
        Cipher cipher = getCipher(C3397x.m6972b("003.ecfhdk") + C3397x.m6972b("003kFfhdc") + C3397x.m6972b("008(eiTk%fkhbdcdkhjfk") + C3397x.m6972b("006c=cbcbchTdGdi"), C3397x.m6972b("002(eidc"));
        cipher.init(2, secretKeySpec);
        return cipher.doFinal(bArr2);
    }

    public static String MD5(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return MD5(bArr, 0, bArr.length);
    }

    public static Cipher getCipher(String str, String str2) throws Throwable {
        Cipher cipher = null;
        if (!TextUtils.isEmpty(str2)) {
            try {
                Provider provider = Security.getProvider(str2);
                if (provider != null) {
                    cipher = Cipher.getInstance(str, provider);
                }
            } catch (Throwable unused) {
            }
        }
        if (cipher == null) {
            return Cipher.getInstance(str, str2);
        }
        return cipher;
    }

    public static byte[] rawMD5(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return rawMD5(bArr, 0, bArr.length);
    }

    public static String urlEncode(String str, String str2) throws Throwable {
        String strEncode = TextUtils.isEmpty(str) ? "" : URLEncoder.encode(str, str2);
        return TextUtils.isEmpty(strEncode) ? strEncode : strEncode.replace("+", "%20");
    }

    public static byte[] AES128Decode(byte[] bArr, byte[] bArr2) throws Throwable {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        byte[] bArr3 = new byte[16];
        System.arraycopy(bArr, 0, bArr3, 0, Math.min(bArr.length, 16));
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr3, C3397x.m6972b("003Decfhdk"));
        Cipher cipher = getCipher(C3397x.m6972b("0030ecfhdk") + C3397x.m6972b("003kWfhdc") + C3397x.m6972b("005Hei5k7dfcjfk") + C3397x.m6972b("006c2cbcbchGd>di"), C3397x.m6972b("002.eidc"));
        cipher.init(2, secretKeySpec);
        byte[] bArr4 = new byte[cipher.getOutputSize(bArr2.length)];
        cipher.doFinal(bArr4, cipher.update(bArr2, 0, bArr2.length, bArr4, 0));
        return bArr4;
    }

    public static String MD5(byte[] bArr, int i11, int i12) {
        byte[] bArrRawMD5;
        if (bArr == null || (bArrRawMD5 = rawMD5(bArr, i11, i12)) == null) {
            return null;
        }
        return bytesToHexFaster(bArrRawMD5);
    }

    public static byte[] SHA1(byte[] bArr) throws Throwable {
        MessageDigest messageDigest = MessageDigest.getInstance(C3397x.m6972b("005;dkejecgjge"));
        messageDigest.update(bArr);
        return messageDigest.digest();
    }

    public static byte[] rawMD5(byte[] bArr, int i11, int i12) {
        ByteArrayInputStream byteArrayInputStream;
        if (bArr == null) {
            return null;
        }
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr, i11, i12);
            try {
                byte[] bArrRawMD5 = rawMD5(byteArrayInputStream);
                C3391r.m6924a(byteArrayInputStream);
                return bArrRawMD5;
            } catch (Throwable th2) {
                th = th2;
                try {
                    FlyLog.getInstance().m7936w(th);
                    C3391r.m6924a(byteArrayInputStream);
                    return null;
                } catch (Throwable th3) {
                    C3391r.m6924a(byteArrayInputStream);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            byteArrayInputStream = null;
        }
    }

    public static byte[] AES128Encode(byte[] bArr, String str) throws Throwable {
        if (bArr == null || str == null) {
            return null;
        }
        return AES128Encode(bArr, str.getBytes("UTF-8"));
    }

    public static String MD5(File file) {
        FileInputStream fileInputStream;
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArrRawMD5 = rawMD5(fileInputStream);
                C3391r.m6924a(fileInputStream);
                if (bArrRawMD5 == null) {
                    return null;
                }
                return bytesToHexFaster(bArrRawMD5);
            } catch (Throwable th2) {
                th = th2;
                try {
                    FlyLog.getInstance().m7936w(th);
                    C3391r.m6924a(fileInputStream);
                    return null;
                } catch (Throwable th3) {
                    C3391r.m6924a(fileInputStream);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    public static byte[] AES128Encode(byte[] bArr, byte[] bArr2) throws Throwable {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, C3397x.m6972b("003]ecfhdk"));
        Cipher cipher = getCipher(C3397x.m6972b("0035ecfhdk") + C3397x.m6972b("003kNfhdc") + C3397x.m6972b("008(ei2k7fkhbdcdkhjfk") + C3397x.m6972b("006cZcbcbch?dGdi"), C3397x.m6972b("002Xeidc"));
        cipher.init(1, secretKeySpec);
        byte[] bArr3 = new byte[cipher.getOutputSize(bArr2.length)];
        cipher.doFinal(bArr3, cipher.update(bArr2, 0, bArr2.length, bArr3, 0));
        return bArr3;
    }

    public static byte[] rawMD5(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            byte[] bArr = new byte[1024];
            MessageDigest messageDigest = MessageDigest.getInstance(C3397x.m6972b("003-gbekgh"));
            int i11 = inputStream.read(bArr);
            while (i11 != -1) {
                messageDigest.update(bArr, 0, i11);
                i11 = inputStream.read(bArr);
            }
            return messageDigest.digest();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    public static void AES128Decode(String str, InputStream inputStream, OutputStream outputStream) throws Throwable {
        if (str == null) {
            return;
        }
        AES128Decode(str.getBytes("UTF-8"), inputStream, outputStream);
    }

    public static void AES128Decode(byte[] bArr, InputStream inputStream, OutputStream outputStream) throws Throwable {
        CipherInputStream cipherInputStream;
        if (bArr == null || inputStream == null || outputStream == null) {
            return;
        }
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, 16));
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, C3397x.m6972b("0035ecfhdk"));
        Cipher cipher = getCipher(C3397x.m6972b("003Eecfhdk") + C3397x.m6972b("003kKfhdc") + C3397x.m6972b("008:ei?kMfkhbdcdkhjfk") + C3397x.m6972b("006cMcbcbchZd1di"), C3397x.m6972b("002+eidc"));
        cipher.init(2, secretKeySpec);
        CipherInputStream cipherInputStream2 = null;
        try {
            cipherInputStream = new CipherInputStream(inputStream, cipher);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr3 = new byte[1024];
            for (int i11 = cipherInputStream.read(bArr3); i11 != -1; i11 = cipherInputStream.read(bArr3)) {
                outputStream.write(bArr3, 0, i11);
            }
            outputStream.flush();
            C3391r.m6924a(cipherInputStream);
        } catch (Throwable th3) {
            th = th3;
            cipherInputStream2 = cipherInputStream;
            C3391r.m6924a(cipherInputStream2);
            throw th;
        }
    }
}
