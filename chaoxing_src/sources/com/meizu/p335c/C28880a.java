package com.meizu.p335c;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;
import org.json.JSONObject;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.meizu.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28880a {

    /* renamed from: j */
    private static C28880a f108728j;

    /* renamed from: k */
    private static final Object f108729k = new Object();

    /* renamed from: a */
    private byte[] f108730a;

    /* renamed from: b */
    private byte[] f108731b;

    /* renamed from: c */
    private byte[] f108732c;

    /* renamed from: d */
    private byte[] f108733d;

    /* renamed from: e */
    private byte[] f108734e;

    /* renamed from: f */
    private PublicKey f108735f;

    /* renamed from: g */
    private final SharedPreferences f108736g;

    /* renamed from: h */
    private final SharedPreferences f108737h;

    /* renamed from: i */
    private long f108738i = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.String] */
    /* renamed from: a */
    private String m115448a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                try {
                    int i11 = inputStream.read();
                    if (i11 == -1) {
                        inputStream = byteArrayOutputStream.toString();
                        byteArrayOutputStream.close();
                        return inputStream;
                    }
                    byteArrayOutputStream.write(i11);
                } catch (IOException unused) {
                    return inputStream;
                }
            } catch (IOException unused2) {
                inputStream = 0;
                byteArrayOutputStream.close();
                return inputStream;
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused3) {
                }
                throw th2;
            }
        }
    }

    /* renamed from: b */
    private PublicKey m115452b(Context context) {
        m115451a("load publicKey from preference");
        String string = this.f108737h.getString("publicKey", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return KeyFactory.getInstance(C32950d.f126955a).generatePublic(new X509EncodedKeySpec(Base64.decode(string, 2)));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException | Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    private void m115455c() throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        m115456d();
        m115453b();
    }

    /* renamed from: a */
    private void m115449a() throws IOException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(PushConstants.URL_DOWNLOAD_PUBLIC_KEY).openConnection());
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            try {
                httpURLConnection.setRequestMethod("GET");
            } catch (ProtocolException e11) {
                e11.printStackTrace();
            }
            httpURLConnection.setRequestProperty("Charset", "UTF-8");
            InputStream inputStream = null;
            try {
                m115451a("code = " + httpURLConnection.getResponseCode());
                inputStream = httpURLConnection.getInputStream();
                if (inputStream != null) {
                    String strM115448a = m115448a(inputStream);
                    m115451a("body = " + strM115448a);
                    if (!TextUtils.isEmpty(strM115448a)) {
                        try {
                            JSONObject jSONObject = new JSONObject(strM115448a);
                            if (jSONObject.getInt("code") == 200) {
                                String string = jSONObject.getString("value");
                                SharedPreferences.Editor editorEdit = this.f108737h.edit();
                                editorEdit.putString("publicKey", string);
                                editorEdit.apply();
                            }
                        } catch (Exception e12) {
                            m115454b("downloadPublicKey message error " + e12.getMessage());
                        }
                    }
                }
            } finally {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
                httpURLConnection.disconnect();
            }
        } catch (MalformedURLException unused2) {
        }
    }

    /* renamed from: b */
    private void m115453b() throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, this.f108735f);
            byte[] bArrDoFinal = cipher.doFinal(this.f108730a);
            this.f108731b = bArrDoFinal;
            this.f108733d = Base64.encode(bArrDoFinal, 2);
            m115451a("***** aKey64: " + new String(this.f108733d));
            SharedPreferences.Editor editorEdit = this.f108736g.edit();
            editorEdit.putString("aKey64", new String(this.f108733d));
            editorEdit.apply();
        } catch (InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    private void m115456d() throws NoSuchAlgorithmException {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(C37811a.f139583c);
            keyGenerator.init(128);
            byte[] encoded = keyGenerator.generateKey().getEncoded();
            this.f108730a = encoded;
            this.f108732c = Base64.encode(encoded, 2);
            m115451a("***** rKey64: " + new String(this.f108732c));
            SharedPreferences.Editor editorEdit = this.f108736g.edit();
            editorEdit.putString("rKey64", new String(this.f108732c));
            editorEdit.apply();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e */
    public static C28880a m115457e() {
        C28880a c28880a = f108728j;
        if (c28880a != null) {
            return c28880a;
        }
        throw new IllegalStateException("KeyMgr is not initialised - invoke at least once with parameterised init/get");
    }

    /* renamed from: h */
    private void m115458h() {
        m115451a("loadKeys");
        String string = this.f108736g.getString("sKey64", "");
        m115451a("saved sKey64: " + string);
        if (!TextUtils.isEmpty(string)) {
            this.f108734e = string.getBytes();
        }
        String string2 = this.f108736g.getString("aKey64", "");
        m115451a("saved aKey64: " + string2);
        if (!TextUtils.isEmpty(string2)) {
            byte[] bytes = string2.getBytes();
            this.f108733d = bytes;
            this.f108731b = Base64.decode(bytes, 2);
        }
        String string3 = this.f108736g.getString("rKey64", "");
        m115451a("saved rKey64: " + string3);
        if (TextUtils.isEmpty(string3)) {
            return;
        }
        byte[] bytes2 = string3.getBytes();
        this.f108732c = bytes2;
        this.f108730a = Base64.decode(bytes2, 2);
        m115451a("saved rKey: " + new String(this.f108730a));
    }

    /* renamed from: c */
    public void m115460c(String str) {
        this.f108734e = str.getBytes();
        SharedPreferences.Editor editorEdit = this.f108736g.edit();
        editorEdit.putString("sKey64", new String(this.f108734e));
        editorEdit.apply();
    }

    /* renamed from: f */
    public byte[] m115461f() {
        return this.f108733d;
    }

    /* renamed from: g */
    public byte[] m115462g() {
        return this.f108734e;
    }

    private C28880a(Context context) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, NumberFormatException, InvalidKeyException {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.x.y.1", 0);
        this.f108736g = sharedPreferences;
        this.f108737h = context.getSharedPreferences("com.x.y.2", 0);
        Integer.parseInt(sharedPreferences.getString("keyTimeout", "0"));
        sharedPreferences.getLong("createDate", 0L);
        m115458h();
        byte[] bArr = this.f108730a;
        if (bArr != null && bArr.length != 0) {
            byte[] bArr2 = this.f108731b;
            if (bArr2 == null || bArr2.length == 0) {
                PublicKey publicKeyM115452b = m115452b(context);
                this.f108735f = publicKeyM115452b;
                if (publicKeyM115452b != null) {
                    m115453b();
                    return;
                }
                return;
            }
            return;
        }
        PublicKey publicKeyM115452b2 = m115452b(context);
        this.f108735f = publicKeyM115452b2;
        if (publicKeyM115452b2 != null) {
            m115455c();
            return;
        }
        sharedPreferences.edit().clear().apply();
        try {
            m115449a();
            PublicKey publicKeyM115452b3 = m115452b(context);
            this.f108735f = publicKeyM115452b3;
            if (publicKeyM115452b3 != null) {
                m115455c();
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m115450a(Context context) {
        if (f108728j == null) {
            synchronized (f108729k) {
                try {
                    if (f108728j == null) {
                        f108728j = new C28880a(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: b */
    private void m115454b(String str) {
        DebugLogger.m115483e("HttpKeyMgr", str);
    }

    /* renamed from: a */
    private void m115451a(String str) {
        DebugLogger.m115482d("HttpKeyMgr", str);
    }

    /* renamed from: a */
    public byte[] m115459a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String str;
        byte[] bArr2 = this.f108730a;
        if (bArr2 == null || bArr2.length == 0) {
            str = "rKey null!";
        } else {
            if (bArr != null && bArr.length != 0) {
                m115451a(">>>>>>>>>> encrypt input >>>>>>>>>>\n" + new String(Base64.encode(bArr, 2)));
                m115451a("<<<<<<<<<< encrypt input <<<<<<<<<<");
                try {
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(1, new SecretKeySpec(this.f108730a, C37811a.f139583c), new IvParameterSpec(this.f108730a));
                    byte[] bArrDoFinal = cipher.doFinal(bArr);
                    m115451a(">>>>>>>>>> encrypt output >>>>>>>>>>\n" + new String(Base64.encode(bArrDoFinal, 2)));
                    m115451a("<<<<<<<<<< encrypt output <<<<<<<<<<");
                    return bArrDoFinal;
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | Exception e11) {
                    e11.printStackTrace();
                    return null;
                }
            }
            str = "input null!";
        }
        m115454b(str);
        return null;
    }
}
