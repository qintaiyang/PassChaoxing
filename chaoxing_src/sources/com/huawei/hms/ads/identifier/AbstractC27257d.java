package com.huawei.hms.ads.identifier;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.bun.miitmdid.C5579R;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.UnsupportedEncodingException;
import java.lang.ref.SoftReference;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* renamed from: com.huawei.hms.ads.identifier.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27257d {

    /* renamed from: a */
    private static final byte[] f102641a = new byte[0];

    /* renamed from: b */
    private static final byte[] f102642b = new byte[0];

    /* renamed from: c */
    private static SoftReference<byte[]> f102643c;

    /* renamed from: com.huawei.hms.ads.identifier.d$a */
    public static class a {

        /* renamed from: a */
        private static final Long f102646a = 120000L;

        /* renamed from: h */
        private static final byte[] f102647h = new byte[0];

        /* renamed from: i */
        private static volatile a f102648i;

        /* renamed from: b */
        private SharedPreferences f102649b;

        /* renamed from: c */
        private SharedPreferences f102650c;

        /* renamed from: d */
        private SharedPreferences f102651d;

        /* renamed from: e */
        private final byte[] f102652e = new byte[0];

        /* renamed from: f */
        private final byte[] f102653f = new byte[0];

        /* renamed from: g */
        private final byte[] f102654g = new byte[0];

        /* renamed from: j */
        private Context f102655j;

        /* renamed from: a */
        public static a m109555a(Context context) {
            a aVar;
            if (f102648i != null) {
                return f102648i;
            }
            synchronized (f102647h) {
                try {
                    if (f102648i == null) {
                        f102648i = new a(context);
                    }
                    aVar = f102648i;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return aVar;
        }

        /* renamed from: b */
        public void m109558b() {
            synchronized (this.f102654g) {
                try {
                    SharedPreferences sharedPreferences = this.f102649b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putLong("read_first_chapter_time", System.currentTimeMillis()).apply();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: c */
        public void m109560c(String str) {
            synchronized (this.f102654g) {
                try {
                    SharedPreferences sharedPreferences = this.f102649b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("catch_a_cat", str).commit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: d */
        public void m109562d() {
            synchronized (this.f102654g) {
                try {
                    SharedPreferences sharedPreferences = this.f102649b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putBoolean("has_read_first_chapter", true).apply();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: a */
        public String m109556a() {
            String string;
            synchronized (this.f102653f) {
                try {
                    SharedPreferences sharedPreferences = this.f102651d;
                    if (sharedPreferences == null) {
                        string = "";
                    } else {
                        string = sharedPreferences.getString("read_first_chapter", "");
                        if (!TextUtils.isEmpty(string)) {
                            string = AbstractC27257d.m109525a(string, AbstractC27257d.m109529a(this.f102655j));
                        }
                    }
                } finally {
                }
            }
            return string;
        }

        /* renamed from: b */
        public void m109559b(String str) {
            synchronized (this.f102652e) {
                try {
                    SharedPreferences sharedPreferences = this.f102650c;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("get_a_book", str).commit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: c */
        public boolean m109561c() {
            boolean z11;
            synchronized (this.f102654g) {
                try {
                    SharedPreferences sharedPreferences = this.f102649b;
                    z11 = false;
                    if (sharedPreferences != null) {
                        long j11 = sharedPreferences.getLong("read_first_chapter_time", -1L);
                        if (j11 >= 0 && j11 + f102646a.longValue() > System.currentTimeMillis()) {
                            z11 = true;
                        }
                    }
                } finally {
                }
            }
            return z11;
        }

        /* renamed from: d */
        public void m109563d(String str) {
            synchronized (this.f102654g) {
                this.f102649b.edit().putString("read_second_chapter", str).apply();
            }
        }

        /* renamed from: e */
        public boolean m109564e() {
            synchronized (this.f102654g) {
                try {
                    SharedPreferences sharedPreferences = this.f102649b;
                    if (sharedPreferences == null) {
                        return false;
                    }
                    return sharedPreferences.getBoolean("has_read_first_chapter", false);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: f */
        public String m109565f() {
            synchronized (this.f102652e) {
                try {
                    SharedPreferences sharedPreferences = this.f102650c;
                    if (sharedPreferences == null) {
                        return null;
                    }
                    return sharedPreferences.getString("get_a_book", null);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: g */
        public String m109566g() {
            synchronized (this.f102654g) {
                try {
                    SharedPreferences sharedPreferences = this.f102649b;
                    if (sharedPreferences == null) {
                        return null;
                    }
                    String string = sharedPreferences.getString("catch_a_cat", null);
                    if (string == null) {
                        string = AbstractC27257d.m109526a(AbstractC27257d.m109527a());
                        m109560c(string);
                    }
                    return string;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: h */
        public String m109567h() {
            String string;
            synchronized (this.f102654g) {
                string = this.f102649b.getString("read_second_chapter", "");
            }
            return string;
        }

        private a(Context context) {
            this.f102649b = null;
            this.f102650c = null;
            this.f102651d = null;
            try {
                this.f102655j = context.getApplicationContext();
                Context contextM109568a = AbstractC27258e.m109568a(context);
                this.f102649b = contextM109568a.getSharedPreferences("identifier_sp_story_book_file", 4);
                this.f102650c = contextM109568a.getSharedPreferences("identifier_hiad_sp_bed_rock_file", 4);
                this.f102651d = contextM109568a.getSharedPreferences("identifier_hiad_sp_red_stone_file", 4);
            } catch (Throwable th2) {
                Log.w("Aes128", "get SharedPreference error: " + th2.getClass().getSimpleName());
            }
        }

        /* renamed from: a */
        public void m109557a(String str) {
            synchronized (this.f102653f) {
                try {
                    if (this.f102651d != null) {
                        byte[] bArrM109529a = AbstractC27257d.m109529a(this.f102655j);
                        this.f102651d.edit().putString("read_first_chapter", AbstractC27257d.m109539b(str, bArrM109529a)).apply();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: a */
    private static String m109523a(Context context, a aVar) {
        String strM109526a = m109526a(m109541b());
        aVar.m109559b(m109539b(strM109526a, m109552d(context)));
        return strM109526a;
    }

    /* renamed from: b */
    private static String m109537b(int i11) {
        try {
            SecureRandom secureRandomM109545c = m109545c();
            StringBuilder sb2 = new StringBuilder();
            for (int i12 = 0; i12 < i11; i12++) {
                sb2.append(Integer.toHexString(secureRandomM109545c.nextInt(16)));
            }
            return sb2.toString();
        } catch (Throwable th2) {
            Log.w("Aes128", "generate aes key1 err:" + th2.getClass().getSimpleName());
            return "";
        }
    }

    /* renamed from: c */
    private static String m109543c(String str) {
        if (!TextUtils.isEmpty(str) && str.length() >= 24) {
            return str.substring(0, 24);
        }
        Log.i("Aes128", "IV is invalid.");
        return "";
    }

    /* renamed from: d */
    private static String m109548d(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 24) ? "" : str.substring(24);
    }

    /* renamed from: a */
    public static String m109524a(String str, String str2) {
        String strM109525a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        synchronized (f102641a) {
            try {
                strM109525a = m109525a(str, m109542b(str2));
            } catch (Throwable th2) {
                Log.w("Aes128", "decrypt oaid ex: " + th2.getClass().getSimpleName());
                return null;
            }
        }
        return strM109525a;
    }

    /* renamed from: b */
    private static String m109538b(Context context) {
        String strM109523a;
        if (context == null) {
            return "";
        }
        synchronized (f102642b) {
            try {
                a aVarM109555a = a.m109555a(context);
                String strM109565f = aVarM109555a.m109565f();
                if (strM109565f != null) {
                    String strM109525a = m109525a(strM109565f, m109552d(context));
                    strM109523a = TextUtils.isEmpty(strM109525a) ? m109523a(context, aVarM109555a) : strM109525a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM109523a;
    }

    /* renamed from: c */
    private static String m109544c(String str, byte[] bArr) {
        byte[] bArrM109528a;
        byte[] bArrM109533a;
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16 || !m109551d() || (bArrM109533a = m109533a(str, bArr, (bArrM109528a = m109528a(12)))) == null || bArrM109533a.length == 0) {
            return "";
        }
        return m109526a(bArrM109528a) + m109526a(bArrM109533a);
    }

    /* renamed from: d */
    private static String m109549d(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16 && m109551d()) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, C37811a.f139583c);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                String strM109543c = m109543c(str);
                String strM109548d = m109548d(str);
                if (TextUtils.isEmpty(strM109543c) || TextUtils.isEmpty(strM109548d)) {
                    Log.i("Aes128", "ivParameter or encrypedWord is null");
                    return "";
                }
                cipher.init(2, secretKeySpec, m109550d(m109531a(strM109543c)));
                return new String(cipher.doFinal(m109531a(strM109548d)), "UTF-8");
            } catch (UnsupportedEncodingException e11) {
                e = e11;
                Log.e("Aes128", "GCM decrypt data exception: " + e.getMessage());
                return "";
            } catch (GeneralSecurityException e12) {
                e = e12;
                Log.e("Aes128", "GCM decrypt data exception: " + e.getMessage());
                return "";
            }
        }
        return "";
    }

    /* renamed from: a */
    public static String m109525a(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && str.length() >= 32 && bArr != null && bArr.length != 0) {
            try {
                if (m109551d()) {
                    return m109549d(str, bArr);
                }
            } catch (Throwable th2) {
                Log.w("Aes128", "fail to decrypt: " + th2.getClass().getSimpleName());
            }
        }
        return "";
    }

    /* renamed from: b */
    public static String m109539b(String str, byte[] bArr) {
        StringBuilder sb2;
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length != 0) {
            try {
                if (m109551d()) {
                    return m109544c(str, bArr);
                }
            } catch (Exception e11) {
                e = e11;
                sb2 = new StringBuilder();
                sb2.append("fail to cipher: ");
                sb2.append(e.getClass().getSimpleName());
                Log.w("Aes128", sb2.toString());
                return "";
            } catch (Throwable th2) {
                e = th2;
                sb2 = new StringBuilder();
                sb2.append("fail to cipher: ");
                sb2.append(e.getClass().getSimpleName());
                Log.w("Aes128", sb2.toString());
                return "";
            }
        }
        return "";
    }

    /* renamed from: c */
    private static SecureRandom m109545c() {
        SecureRandom instanceStrong;
        try {
            instanceStrong = Build.VERSION.SDK_INT >= 26 ? SecureRandom.getInstanceStrong() : SecureRandom.getInstance("SHA1PRNG");
        } catch (Exception e11) {
            Log.w("Aes128", "getInstanceStrong, exception: " + e11.getClass().getSimpleName());
            instanceStrong = null;
        }
        return instanceStrong == null ? new SecureRandom() : instanceStrong;
    }

    /* renamed from: d */
    private static AlgorithmParameterSpec m109550d(byte[] bArr) {
        return new GCMParameterSpec(128, bArr);
    }

    /* renamed from: e */
    private static byte[] m109553e(Context context) {
        return m109530a(context, m109554f(context));
    }

    /* renamed from: f */
    private static String m109554f(Context context) {
        final a aVarM109555a = a.m109555a(context);
        String strM109567h = aVarM109555a.m109567h();
        if (TextUtils.isEmpty(strM109567h)) {
            final String strM109537b = m109537b(64);
            AbstractC27258e.f102656a.execute(new Runnable() { // from class: com.huawei.hms.ads.identifier.d.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    aVarM109555a.m109563d(strM109537b);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            return strM109537b;
        }
        return strM109567h;
    }

    /* renamed from: a */
    public static String m109526a(byte[] bArr) {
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
    private static boolean m109540b(byte[] bArr) {
        return bArr != null && bArr.length >= 12;
    }

    /* renamed from: c */
    private static boolean m109546c(byte[] bArr) {
        return bArr != null && bArr.length >= 16;
    }

    /* renamed from: d */
    private static boolean m109551d() {
        return true;
    }

    /* renamed from: a */
    public static byte[] m109527a() {
        return m109528a(16);
    }

    /* renamed from: b */
    public static byte[] m109541b() {
        return m109528a(16);
    }

    /* renamed from: c */
    private static byte[] m109547c(Context context) {
        Log.i("Aes128", "regenerateWorkKey");
        a.m109555a(context).m109559b("");
        return m109531a(m109538b(context));
    }

    /* renamed from: d */
    private static byte[] m109552d(Context context) {
        String str;
        if (context == null) {
            return new byte[0];
        }
        a aVarM109555a = a.m109555a(context);
        try {
            return m109536a(m109526a(m109553e(context)).toCharArray(), m109531a(aVarM109555a.m109566g()));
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
    public static byte[] m109528a(int i11) {
        byte[] bArr = new byte[i11];
        m109545c().nextBytes(bArr);
        return bArr;
    }

    /* renamed from: b */
    public static byte[] m109542b(String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        byte[] bytes = upperCase.getBytes("UTF-8");
        for (int i11 = 0; i11 < length; i11++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("0x");
            int i12 = i11 * 2;
            sb2.append(new String(new byte[]{bytes[i12]}, "UTF-8"));
            bArr[i11] = (byte) (((byte) (Byte.decode(sb2.toString()).byteValue() << 4)) ^ Byte.decode("0x" + new String(new byte[]{bytes[i12 + 1]}, "UTF-8")).byteValue());
        }
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m109529a(Context context) {
        byte[] bArr;
        byte[] bArrM109547c;
        synchronized (f102642b) {
            SoftReference<byte[]> softReference = f102643c;
            bArr = softReference != null ? softReference.get() : null;
            if (bArr == null) {
                try {
                    bArrM109547c = m109542b(m109538b(context));
                } catch (UnsupportedEncodingException unused) {
                    Log.w("Aes128", "getWorkKeyBytes UnsupportedEncodingException");
                    bArrM109547c = m109547c(context);
                    bArr = bArrM109547c;
                    f102643c = new SoftReference<>(bArr);
                    return bArr;
                } catch (Throwable th2) {
                    Log.w("Aes128", "getWorkKeyBytes " + th2.getClass().getSimpleName());
                    bArrM109547c = m109547c(context);
                    bArr = bArrM109547c;
                    f102643c = new SoftReference<>(bArr);
                    return bArr;
                }
                bArr = bArrM109547c;
                f102643c = new SoftReference<>(bArr);
            }
        }
        return bArr;
    }

    /* renamed from: a */
    private static byte[] m109530a(Context context, String str) {
        return m109532a(str, context.getString(C5579R.string.identifier_hiad_str_2), context.getString(C5579R.string.identifier_hiad_str_3));
    }

    /* renamed from: a */
    public static byte[] m109531a(String str) {
        byte[] bArr = new byte[0];
        try {
            return m109542b(str);
        } catch (Throwable th2) {
            Log.e("Aes128", "hex string 2 byte: " + th2.getClass().getSimpleName());
            return bArr;
        }
    }

    /* renamed from: a */
    private static byte[] m109532a(String str, String str2, String str3) {
        byte[] bArrM109531a = m109531a(str);
        byte[] bArrM109531a2 = m109531a(str2);
        return m109534a(m109534a(bArrM109531a, bArrM109531a2), m109531a(str3));
    }

    /* renamed from: a */
    private static byte[] m109533a(String str, byte[] bArr, byte[] bArr2) {
        if (!TextUtils.isEmpty(str) && m109546c(bArr) && m109540b(bArr2) && m109551d()) {
            try {
                return m109535a(str.getBytes("UTF-8"), bArr, bArr2);
            } catch (UnsupportedEncodingException e11) {
                Log.e("Aes128", "GCM encrypt data error" + e11.getMessage());
            }
        } else {
            Log.i("Aes128", "gcm encrypt param is not right");
        }
        return new byte[0];
    }

    /* renamed from: a */
    private static byte[] m109534a(byte[] bArr, byte[] bArr2) {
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
    public static byte[] m109535a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String str;
        if (bArr == null || bArr.length == 0) {
            str = "encrypt, contentBytes invalid.";
        } else if (bArr2 == null || bArr2.length < 16) {
            str = "encrypt, keyBytes invalid.";
        } else if (!m109551d()) {
            str = "encrypt, osVersion too low.";
        } else if (bArr3 == null || bArr3.length < 12) {
            str = "encrypt, random invalid.";
        } else {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, C37811a.f139583c);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(1, secretKeySpec, m109550d(bArr3));
                return cipher.doFinal(bArr);
            } catch (GeneralSecurityException e11) {
                Log.e("Aes128", "GCM encrypt data error" + e11.getMessage());
            }
        }
        Log.i("Aes128", str);
        return new byte[0];
    }

    /* renamed from: a */
    public static byte[] m109536a(char[] cArr, byte[] bArr) {
        return SecretKeyFactory.getInstance(Build.VERSION.SDK_INT > 26 ? "PBKDF2WithHmacSHA256" : "PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(cArr, bArr, 10000, 256)).getEncoded();
    }
}
