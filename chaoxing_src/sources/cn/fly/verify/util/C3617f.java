package cn.fly.verify.util;

import android.util.Base64;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FlyRSA;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.math.BigInteger;
import java.util.Random;

/* renamed from: cn.fly.verify.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3617f {

    /* renamed from: a */
    private static final Random f6760a = new Random();

    /* renamed from: b */
    private static final FlyRSA f6761b = new FlyRSA(1024);

    /* renamed from: c */
    private static final BigInteger f6762c = new BigInteger("d008219b14c84872559aaf9e69d1348175289c186912da64b2393bab376bb0d6b471220cb29cbc9875b148b593eb9d7c4c359549a1aff22f6de9d18d22f0b6cb", 16);

    /* renamed from: d */
    private static final BigInteger f6763d = new BigInteger("1f228b2b8fbb7317674db20bab1d4b0f0ddb3e1f3a93177f1821c026ffd7c6b782be720a308ab69bf6c631c3c0c4d68bf9d92ddaaf712a032d591ba1c296df13332a23e37b281e5fd9b93ab016dd3efc5de45e264ed692ac63ac40013f507cd272b7aeeb85be9fe2f31f11b8c55d904b5331932c70c7cf3f2b05cb802f6b89a7", 16);

    /* renamed from: a */
    public static String m9053a(String str) throws Throwable {
        return m9057c(m9054a(), str);
    }

    /* renamed from: a */
    public static byte[] m9054a() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        Random random = f6760a;
        random.setSeed(System.currentTimeMillis());
        dataOutputStream.writeLong(random.nextLong());
        dataOutputStream.writeLong(random.nextLong());
        dataOutputStream.flush();
        dataOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    public static String m9056b(byte[] bArr, String str) {
        String str2 = "";
        try {
            new DataOutputStream(new ByteArrayOutputStream());
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(Base64.decode(str, 2)));
            while (dataInputStream.available() > 0) {
                int i11 = dataInputStream.readInt();
                dataInputStream.readFully(new byte[i11], 0, i11);
                int i12 = dataInputStream.readInt();
                byte[] bArr2 = new byte[i12];
                dataInputStream.readFully(bArr2, 0, i12);
                str2 = new String(Data.AES128Decode(bArr, bArr2));
            }
        } catch (Throwable unused) {
        }
        return str2;
    }

    /* renamed from: c */
    private static String m9057c(byte[] bArr, String str) throws Throwable {
        byte[] bytes = str.getBytes("utf-8");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        byte[] bArrEncode = f6761b.encode(bArr, f6762c, f6763d);
        dataOutputStream.writeInt(bArrEncode.length);
        dataOutputStream.write(bArrEncode);
        byte[] bArrAES128Encode = Data.AES128Encode(bArr, bytes);
        dataOutputStream.writeInt(bArrAES128Encode.length);
        dataOutputStream.write(bArrAES128Encode);
        dataOutputStream.flush();
        dataOutputStream.close();
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
    }

    /* renamed from: a */
    public static String[] m9055a(byte[] bArr, String str) throws Throwable {
        return new String[]{C3612a.m9019a(bArr), m9057c(bArr, str)};
    }
}
