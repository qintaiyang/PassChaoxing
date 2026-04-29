package com.coralline.sea01;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.lang.ref.SoftReference;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.x1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC25368x1 {

    /* renamed from: a */
    public static final byte[] f96542a = new byte[0];

    /* renamed from: b */
    public static final byte[] f96543b = new byte[0];

    /* renamed from: c */
    public static SoftReference<byte[]> f96544c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.x1$a */
    public static class a {

        /* renamed from: h */
        public static volatile a f96545h;

        /* renamed from: i */
        public static final Long f96546i = 120000L;

        /* renamed from: j */
        public static final byte[] f96547j = new byte[0];

        /* renamed from: a */
        public SharedPreferences f96548a;

        /* renamed from: b */
        public SharedPreferences f96549b;

        /* renamed from: c */
        public SharedPreferences f96550c;

        /* renamed from: d */
        public final byte[] f96551d = new byte[0];

        /* renamed from: e */
        public final byte[] f96552e = new byte[0];

        /* renamed from: f */
        public final byte[] f96553f = new byte[0];

        /* renamed from: g */
        public Context f96554g;

        /* renamed from: a */
        public static a m103686a(Context context) {
            a aVar;
            if (f96545h != null) {
                return f96545h;
            }
            synchronized (f96547j) {
                try {
                    if (f96545h == null) {
                        f96545h = new a(context);
                    }
                    aVar = f96545h;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return aVar;
        }

        /* renamed from: b */
        public void m103689b(String str) {
            synchronized (this.f96551d) {
                try {
                    SharedPreferences sharedPreferences = this.f96549b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("get_a_book", str).commit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: c */
        public void m103691c() {
            synchronized (this.f96553f) {
                try {
                    SharedPreferences sharedPreferences = this.f96548a;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putLong("read_first_chapter_time", System.currentTimeMillis()).apply();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: d */
        public String m103693d() {
            String string;
            synchronized (this.f96552e) {
                try {
                    SharedPreferences sharedPreferences = this.f96550c;
                    if (sharedPreferences == null) {
                        string = "";
                    } else {
                        string = sharedPreferences.getString("read_first_chapter", "");
                        if (!TextUtils.isEmpty(string)) {
                            string = AbstractC25368x1.m103684d(string, AbstractC25368x1.m103685d(this.f96554g));
                        }
                    }
                } finally {
                }
            }
            return string;
        }

        /* renamed from: a */
        public void m103687a() {
            synchronized (this.f96553f) {
                try {
                    SharedPreferences sharedPreferences = this.f96548a;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putBoolean("has_read_first_chapter", true).apply();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: b */
        public boolean m103690b() {
            boolean z11;
            synchronized (this.f96553f) {
                try {
                    SharedPreferences sharedPreferences = this.f96548a;
                    z11 = false;
                    if (sharedPreferences != null) {
                        long j11 = sharedPreferences.getLong("read_first_chapter_time", -1L);
                        if (j11 >= 0 && j11 + f96546i.longValue() > System.currentTimeMillis()) {
                            z11 = true;
                        }
                    }
                } finally {
                }
            }
            return z11;
        }

        /* renamed from: c */
        public void m103692c(String str) {
            synchronized (this.f96552e) {
                try {
                    SharedPreferences sharedPreferences = this.f96550c;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("read_first_chapter", AbstractC25368x1.m103683c(str, AbstractC25368x1.m103685d(this.f96554g))).apply();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: d */
        public void m103694d(String str) {
            synchronized (this.f96553f) {
                this.f96548a.edit().putString("read_second_chapter", str).apply();
            }
        }

        /* renamed from: e */
        public String m103695e() {
            String string;
            synchronized (this.f96553f) {
                string = this.f96548a.getString("read_second_chapter", "");
            }
            return string;
        }

        /* renamed from: f */
        public String m103696f() {
            synchronized (this.f96553f) {
                try {
                    SharedPreferences sharedPreferences = this.f96548a;
                    if (sharedPreferences == null) {
                        return null;
                    }
                    String string = sharedPreferences.getString("catch_a_cat", null);
                    if (string == null) {
                        string = AbstractC25368x1.m103671a(AbstractC25368x1.m103673a(16));
                        m103688a(string);
                    }
                    return string;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: g */
        public String m103697g() {
            synchronized (this.f96551d) {
                try {
                    SharedPreferences sharedPreferences = this.f96549b;
                    if (sharedPreferences == null) {
                        return null;
                    }
                    return sharedPreferences.getString("get_a_book", null);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: h */
        public boolean m103698h() {
            synchronized (this.f96553f) {
                try {
                    SharedPreferences sharedPreferences = this.f96548a;
                    if (sharedPreferences == null) {
                        return false;
                    }
                    return sharedPreferences.getBoolean("has_read_first_chapter", false);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public a(Context context) {
            this.f96548a = null;
            this.f96549b = null;
            this.f96550c = null;
            try {
                this.f96554g = context.getApplicationContext();
                Context contextM103704b = AbstractC25371y1.m103704b(context);
                this.f96548a = contextM103704b.getSharedPreferences("identifier_sp_story_book_file", 4);
                this.f96549b = contextM103704b.getSharedPreferences("identifier_hiad_sp_bed_rock_file", 4);
                this.f96550c = contextM103704b.getSharedPreferences("identifier_hiad_sp_red_stone_file", 4);
            } catch (Throwable th2) {
                StringBuilder sbM103473a = C25291a.m103473a("get SharedPreference error: ");
                sbM103473a.append(th2.getClass().getSimpleName());
                Log.w("Aes128", sbM103473a.toString());
            }
        }

        /* renamed from: a */
        public void m103688a(String str) {
            synchronized (this.f96553f) {
                try {
                    SharedPreferences sharedPreferences = this.f96548a;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("catch_a_cat", str).commit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: a */
    public static String m103669a(String str, String str2) {
        String strM103684d;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        synchronized (f96542a) {
            try {
                try {
                    strM103684d = m103684d(str, m103675a(str2));
                } catch (UnsupportedEncodingException unused) {
                    return null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM103684d;
    }

    /* renamed from: b */
    public static SecureRandom m103679b() {
        SecureRandom instanceStrong;
        try {
            instanceStrong = Build.VERSION.SDK_INT >= 26 ? SecureRandom.getInstanceStrong() : SecureRandom.getInstance("SHA1PRNG");
        } catch (Exception e11) {
            StringBuilder sbM103473a = C25291a.m103473a("getInstanceStrong, exception: ");
            sbM103473a.append(e11.getClass().getSimpleName());
            Log.w("Aes128", sbM103473a.toString());
            instanceStrong = null;
        }
        return instanceStrong == null ? new SecureRandom() : instanceStrong;
    }

    /* renamed from: c */
    public static String m103683c(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length != 0) {
            try {
                return m103672a() ? m103678b(str, bArr) : "";
            } catch (Exception e11) {
                StringBuilder sbM103473a = C25291a.m103473a("fail to cipher: ");
                sbM103473a.append(e11.getClass().getSimpleName());
                Log.w("Aes128", sbM103473a.toString());
            }
        }
        return "";
    }

    /* renamed from: d */
    public static String m103684d(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && str.length() >= 32 && bArr != null && bArr.length != 0) {
            try {
                return m103672a() ? m103670a(str, bArr) : "";
            } catch (Throwable th2) {
                StringBuilder sbM103473a = C25291a.m103473a("fail to decrypt: ");
                sbM103473a.append(th2.getClass().getSimpleName());
                Log.w("Aes128", sbM103473a.toString());
            }
        }
        return "";
    }

    /* renamed from: a */
    public static String m103671a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & 255);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static byte[] m103681b(String str) {
        byte[] bArr = new byte[0];
        try {
            return m103675a(str);
        } catch (Throwable th2) {
            StringBuilder sbM103473a = C25291a.m103473a("hex string 2 byte: ");
            sbM103473a.append(th2.getClass().getSimpleName());
            Log.e("Aes128", sbM103473a.toString());
            return bArr;
        }
    }

    /* renamed from: c */
    public static String m103682c(Context context) {
        String strM103684d;
        if (context == null) {
            return "";
        }
        synchronized (f96543b) {
            try {
                a aVarM103686a = a.m103686a(context);
                String strM103697g = aVarM103686a.m103697g();
                if (strM103697g == null) {
                    strM103684d = m103671a(m103673a(16));
                    aVarM103686a.m103689b(m103683c(strM103684d, m103680b(context)));
                } else {
                    strM103684d = m103684d(strM103697g, m103680b(context));
                    if (TextUtils.isEmpty(strM103684d)) {
                        strM103684d = m103671a(m103673a(16));
                        aVarM103686a.m103689b(m103683c(strM103684d, m103680b(context)));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM103684d;
    }

    /* renamed from: d */
    public static byte[] m103685d(Context context) {
        byte[] bArr;
        byte[] bArrM103681b;
        synchronized (f96543b) {
            SoftReference<byte[]> softReference = f96544c;
            bArr = softReference != null ? softReference.get() : null;
            if (bArr == null) {
                try {
                    bArrM103681b = m103675a(m103682c(context));
                } catch (UnsupportedEncodingException unused) {
                    Log.w("Aes128", "getWorkKeyBytes UnsupportedEncodingException");
                    Log.i("Aes128", "regenerateWorkKey");
                    a.m103686a(context).m103689b("");
                    bArrM103681b = m103681b(m103682c(context));
                    bArr = bArrM103681b;
                    f96544c = new SoftReference<>(bArr);
                    return bArr;
                } catch (Throwable th2) {
                    Log.w("Aes128", "getWorkKeyBytes " + th2.getClass().getSimpleName());
                    Log.i("Aes128", "regenerateWorkKey");
                    a.m103686a(context).m103689b("");
                    bArrM103681b = m103681b(m103682c(context));
                    bArr = bArrM103681b;
                    f96544c = new SoftReference<>(bArr);
                    return bArr;
                }
                bArr = bArrM103681b;
                f96544c = new SoftReference<>(bArr);
            }
        }
        return bArr;
    }

    /* renamed from: a */
    public static boolean m103672a() {
        return true;
    }

    /* renamed from: b */
    public static byte[] m103680b(Context context) {
        String str;
        if (context == null) {
            return new byte[0];
        }
        try {
            return SecretKeyFactory.getInstance(Build.VERSION.SDK_INT > 26 ? "PBKDF2WithHmacSHA256" : "PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(m103671a(m103674a(context)).toCharArray(), m103681b(a.m103686a(context).m103696f()), 10000, 256)).getEncoded();
        } catch (NoSuchAlgorithmException unused) {
            str = "get userRootKey NoSuchAlgorithmException";
            Log.w("Aes128", str);
            return null;
        } catch (InvalidKeySpecException unused2) {
            str = "get userRootKey InvalidKeySpecException";
            Log.w("Aes128", str);
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m103673a(int i11) {
        byte[] bArr = new byte[i11];
        m103679b().nextBytes(bArr);
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m103675a(String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        byte[] bytes = upperCase.getBytes("UTF-8");
        for (int i11 = 0; i11 < length; i11++) {
            StringBuilder sbM103473a = C25291a.m103473a("0x");
            int i12 = i11 * 2;
            sbM103473a.append(new String(new byte[]{bytes[i12]}, "UTF-8"));
            byte bByteValue = (byte) (Byte.decode(sbM103473a.toString()).byteValue() << 4);
            StringBuilder sbM103473a2 = C25291a.m103473a("0x");
            sbM103473a2.append(new String(new byte[]{bytes[i12 + 1]}, "UTF-8"));
            bArr[i11] = (byte) (Byte.decode(sbM103473a2.toString()).byteValue() ^ bByteValue);
        }
        return bArr;
    }

    /* renamed from: b */
    public static String m103678b(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrM103677a;
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16 || !m103672a()) {
            return "";
        }
        byte[] bArrM103673a = m103673a(12);
        if (!TextUtils.isEmpty(str) && bArr.length >= 16 && bArrM103673a.length >= 12 && m103672a()) {
            try {
                bArrM103677a = m103677a(str.getBytes("UTF-8"), bArr, bArrM103673a);
            } catch (UnsupportedEncodingException e11) {
                StringBuilder sbM103473a = C25291a.m103473a("GCM encrypt data error");
                sbM103473a.append(e11.getMessage());
                Log.e("Aes128", sbM103473a.toString());
            }
            if (bArrM103677a == null && bArrM103677a.length != 0) {
                return m103671a(bArrM103673a) + m103671a(bArrM103677a);
            }
        }
        Log.i("Aes128", "gcm encrypt param is not right");
        bArrM103677a = new byte[0];
        return bArrM103677a == null ? "" : "";
    }

    /* renamed from: a */
    public static byte[] m103676a(byte[] bArr, byte[] bArr2) {
        if (bArr.length <= bArr2.length) {
            bArr2 = bArr;
            bArr = bArr2;
        }
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArr3 = new byte[length];
        int i11 = 0;
        while (i11 < length2) {
            bArr3[i11] = (byte) (bArr2[i11] ^ bArr[i11]);
            i11++;
        }
        while (i11 < bArr.length) {
            bArr3[i11] = bArr[i11];
            i11++;
        }
        return bArr3;
    }

    /* renamed from: a */
    public static byte[] m103674a(Context context) {
        a aVarM103686a = a.m103686a(context);
        String strM103695e = aVarM103686a.m103695e();
        if (TextUtils.isEmpty(strM103695e)) {
            try {
                SecureRandom secureRandomM103679b = m103679b();
                StringBuilder sb2 = new StringBuilder();
                for (int i11 = 0; i11 < 64; i11++) {
                    sb2.append(Integer.toHexString(secureRandomM103679b.nextInt(16)));
                }
                strM103695e = sb2.toString();
            } catch (Throwable th2) {
                StringBuilder sbM103473a = C25291a.m103473a("generate aes key1 err:");
                sbM103473a.append(th2.getClass().getSimpleName());
                Log.w("Aes128", sbM103473a.toString());
                strM103695e = "";
            }
            AbstractC25371y1.f96561a.execute(new RunnableC25365w1(aVarM103686a, strM103695e));
        }
        return m103676a(m103676a(m103681b(strM103695e), m103681b("245d64e65dc9fe70d4d62aa6b941221fa92a3fb07db7a4858e43bf1dbf2972e9")), m103681b("9b38b1ce5d9b5bba1a6539ad75eae153555c74f5b95e6cdfe5019a6a0e56f466"));
    }

    /* renamed from: a */
    public static String m103670a(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strSubstring;
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16 && m103672a()) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, C37811a.f139583c);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                if (TextUtils.isEmpty(str) || str.length() < 24) {
                    Log.i("Aes128", "IV is invalid.");
                    strSubstring = "";
                } else {
                    strSubstring = str.substring(0, 24);
                }
                String strSubstring2 = (TextUtils.isEmpty(str) || str.length() < 24) ? "" : str.substring(24);
                if (!TextUtils.isEmpty(strSubstring) && !TextUtils.isEmpty(strSubstring2)) {
                    cipher.init(2, secretKeySpec, new GCMParameterSpec(128, m103681b(strSubstring)));
                    return new String(cipher.doFinal(m103681b(strSubstring2)), "UTF-8");
                }
                Log.i("Aes128", "ivParameter or encrypedWord is null");
                return "";
            } catch (UnsupportedEncodingException e11) {
                e = e11;
                StringBuilder sbM103473a = C25291a.m103473a("GCM decrypt data exception: ");
                sbM103473a.append(e.getMessage());
                Log.e("Aes128", sbM103473a.toString());
                return "";
            } catch (GeneralSecurityException e12) {
                e = e12;
                StringBuilder sbM103473a2 = C25291a.m103473a("GCM decrypt data exception: ");
                sbM103473a2.append(e.getMessage());
                Log.e("Aes128", sbM103473a2.toString());
                return "";
            }
        }
        return "";
    }

    /* renamed from: a */
    public static byte[] m103677a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr == null || bArr.length == 0) {
            Log.i("Aes128", "encrypt, contentBytes invalid.");
            return new byte[0];
        }
        if (bArr2 == null || bArr2.length < 16) {
            Log.i("Aes128", "encrypt, keyBytes invalid.");
            return new byte[0];
        }
        if (!m103672a()) {
            Log.i("Aes128", "encrypt, osVersion too low.");
            return new byte[0];
        }
        if (bArr3 == null || bArr3.length < 12) {
            Log.i("Aes128", "encrypt, random invalid.");
            return new byte[0];
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, C37811a.f139583c);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArr3));
            return cipher.doFinal(bArr);
        } catch (GeneralSecurityException e11) {
            StringBuilder sbM103473a = C25291a.m103473a("GCM encrypt data error");
            sbM103473a.append(e11.getMessage());
            Log.e("Aes128", sbM103473a.toString());
            return new byte[0];
        }
    }
}
