package com.chaoxing.android.content;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.security.auth.x500.X500Principal;
import kotlin.text.C36700v0;
import p540e9.C32783f;
import p540e9.C32784g;
import p563f2.C32947a;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SpProvider extends ContentProvider {

    /* renamed from: c */
    public static final String f18917c = "SpProvider";

    /* renamed from: d */
    public static final String f18918d = "cx_key_sp";

    /* renamed from: f */
    public static final String f18920f = "aes_key";

    /* renamed from: g */
    public static final String f18921g = "cx_sp";

    /* renamed from: h */
    public static final String f18922h = "key";

    /* renamed from: a */
    public String f18924a;

    /* renamed from: b */
    public String f18925b;

    /* renamed from: e */
    public static final UriMatcher f18919e = new UriMatcher(-1);

    /* renamed from: i */
    public static final char[] f18923i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'A', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '`', '!', '@', '#', '$', '%', '^', C36700v0.f136560d, '*', '(', ')', '-', C32947a.f126952h, '[', ']', '.', '/', '~', '{', '}', '|', ':', C36700v0.f136561e, C36700v0.f136562f, '?'};

    /* renamed from: b */
    public final String m22185b(String encryptedAesKey, KeyPair keyPair) throws Exception {
        byte[] bArrDecode = Base64.decode(encryptedAesKey, 0);
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, keyPair.getPrivate());
        return new String(cipher.doFinal(bArrDecode), StandardCharsets.UTF_8);
    }

    /* renamed from: c */
    public final KeyPair m22186c() throws InvalidKeySpecException, NoSuchAlgorithmException {
        PublicKey publicKeyGeneratePublic;
        KeyFactory keyFactory;
        PrivateKey privateKeyGeneratePrivate = null;
        try {
            keyFactory = KeyFactory.getInstance(C32950d.f126955a);
            publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(Base64.decode("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCwo3538KMCQoYovswZ2seb6PVb\nXvhW4lokEebcHZqroj47gp32UL2u1OEmzjdFL7hhBeZWVxGaosMXm3Lx4meHj7mY\n/FHpnLlj67MstanB9JFy+UG0JNfuh6AtyhR1bNNUlKUgyKXP22q1yQMK8kYG0XXg\nmyO5g79mIKtW//TCFQIDAQAB", 0)));
        } catch (Exception e11) {
            e = e11;
            publicKeyGeneratePublic = null;
        }
        try {
            privateKeyGeneratePrivate = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(Base64.decode("MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBALCjfnfwowJChii+\nzBnax5vo9Vte+FbiWiQR5twdmquiPjuCnfZQva7U4SbON0UvuGEF5lZXEZqiwxeb\ncvHiZ4ePuZj8UemcuWPrsyy1qcH0kXL5QbQk1+6HoC3KFHVs01SUpSDIpc/barXJ\nAwryRgbRdeCbI7mDv2Ygq1b/9MIVAgMBAAECgYAXOkilKQWmhGzz6rMYK0bYX7fz\n/fcWJcnIuHntNA9kxn78gF6ZR2DKHsBExBVMicvrJkV10RlFhmW1MwHYgPcwCmqG\nQqDjVj2rgxbkW/fxHa/dutlVD3Yfi2+bqmzqjCvWBNbgU75FeP5r1G8rTYL7zM5g\nbLXv25P3W031QQuVgQJBANoVcte1xtin12/HzzimVLB+GBkZw6G6KZURs/2kPlBw\npOjf/4oYi1y+hKJ2OuaCeBDLoRpr4Yh6Im78hGnpGuUCQQDPWWP0gz5q7D8MsNy4\nWwZv82jQ2x/Wuy1ngGwS4ceBbnGgViz9PesakauhNAByADx5qgiECM2ok4otN79O\nqydxAkEAmO9nrPwt6Suy+hGuMTT7uRWEQr39okHR/Vb/2US/6ltEWocTRj22JaD5\nlJDC93nRRz31yXiUHchAs4JkPX2aPQJAYHwYJw9rXBXSwPULwD2bIT0C6S0OA73V\nwvPfVmn5jCD4fsOa67yESji+xKSOEH5LpdGZZNcz293Lzn7CZrj+AQJAZGyNGuNx\neZfPruMG5e6M1gdqbclfCpDnuKbEfzNeECPoBLzvMxBDKstZDKu/O4T4CX6tRaNW\n0B4urkypgncvEw==", 0)));
        } catch (Exception e12) {
            e = e12;
            e.printStackTrace();
            return new KeyPair(publicKeyGeneratePublic, privateKeyGeneratePrivate);
        }
        return new KeyPair(publicKeyGeneratePublic, privateKeyGeneratePrivate);
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String selection, @Nullable String[] selectionArgs) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues values) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues values, @Nullable String selection, @Nullable String[] selectionArgs) {
        return 0;
    }

    /* renamed from: d */
    public static String m22183d(int length) {
        StringBuilder sb2 = new StringBuilder();
        Random random = new Random();
        for (int i11 = 0; i11 < length; i11++) {
            char[] cArr = f18923i;
            sb2.append(cArr[random.nextInt(cArr.length)]);
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public final void m22184a(KeyPair keyPair) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            String strM22183d = m22183d(16);
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, keyPair.getPublic());
            Charset charset = StandardCharsets.UTF_8;
            getContext().getSharedPreferences(f18921g, 0).edit().putString("key", new String(Base64.encode(cipher.doFinal(strM22183d.getBytes(charset)), 0), charset)).apply();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: f */
    public final KeyPair m22188f() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, UnrecoverableEntryException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias(f18918d)) {
                KeyStore.Entry entry = keyStore.getEntry(f18918d, null);
                if (entry instanceof KeyStore.PrivateKeyEntry) {
                    return new KeyPair(((KeyStore.PrivateKeyEntry) entry).getCertificate().getPublicKey(), ((KeyStore.PrivateKeyEntry) entry).getPrivateKey());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: g */
    public final void m22189g() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry(f18918d);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        f18919e.match(uri);
        return "vnd.android.cursor.dir/" + this.f18924a + ".key";
    }

    /* renamed from: h */
    public final void m22190h() {
        synchronized (SpProvider.class) {
            try {
                if (this.f18925b != null) {
                    return;
                }
                String strM22187e = m22187e();
                KeyPair keyPairM22191i = strM22187e == null ? m22191i() : m22188f();
                if (keyPairM22191i == null) {
                    keyPairM22191i = m22186c();
                }
                if (strM22187e == null) {
                    m22184a(keyPairM22191i);
                }
                try {
                    this.f18925b = m22185b(m22187e(), keyPairM22191i);
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22908e(f18917c, "解密SP密钥失败", e11);
                    m22189g();
                    KeyPair keyPairM22186c = m22186c();
                    m22184a(keyPairM22186c);
                    try {
                        this.f18925b = m22185b(m22187e(), keyPairM22186c);
                    } catch (Exception unused) {
                        C6335d.m22919d().m23008u().mo22908e(f18917c, "生成SP密钥失败", e11);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public final KeyPair m22191i() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(C32950d.f126955a, "AndroidKeyStore");
                C32784g.m133277a();
                keyPairGenerator.initialize(C32783f.m133276a(f18918d, 3).setDigests("SHA-256", "SHA-512").setEncryptionPaddings("PKCS1Padding").build());
                return keyPairGenerator.generateKeyPair();
            }
            KeyPairGenerator keyPairGenerator2 = KeyPairGenerator.getInstance(C32950d.f126955a, "AndroidKeyStore");
            Calendar calendar = Calendar.getInstance();
            calendar.add(1, -20);
            Date time = calendar.getTime();
            calendar.add(1, 40);
            keyPairGenerator2.initialize(new KeyPairGeneratorSpec.Builder(getContext()).setAlias(f18918d).setSubject(new X500Principal("CN=cx_key_sp")).setSerialNumber(BigInteger.TEN).setStartDate(time).setEndDate(calendar.getTime()).build());
            return keyPairGenerator2.generateKeyPair();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        String str = getContext().getPackageName() + ".sp.provider";
        this.f18924a = str;
        f18919e.addURI(str, "key/#", 1);
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] projection, @Nullable String selection, @Nullable String[] selectionArgs, @Nullable String sortOrder) {
        if (f18919e.match(uri) != 1) {
            return null;
        }
        if (this.f18925b == null) {
            m22190h();
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"aes_key"});
        matrixCursor.addRow(new String[]{this.f18925b});
        return matrixCursor;
    }

    /* renamed from: e */
    public final String m22187e() {
        return getContext().getSharedPreferences(f18921g, 0).getString("key", null);
    }
}
