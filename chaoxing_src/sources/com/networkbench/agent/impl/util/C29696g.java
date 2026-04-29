package com.networkbench.agent.impl.util;

import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29696g {

    /* renamed from: a */
    private static final String f112195a = "AES/CBC/PKCS5Padding";

    /* renamed from: b */
    private static final String f112196b = "AES";

    /* renamed from: c */
    private static final InterfaceC29242e f112197c = C29243f.m117462a();

    /* renamed from: d */
    private String f112198d;

    /* renamed from: e */
    private PublicKey f112199e;

    /* renamed from: f */
    private byte[] f112200f;

    /* renamed from: a */
    public String m119786a() {
        return this.f112198d;
    }

    /* renamed from: b */
    public byte[] m119790b() throws Exception {
        byte[] bArr = this.f112200f;
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = m119782a(false, 16).getBytes();
        this.f112200f = bytes;
        return bytes;
    }

    /* renamed from: c */
    public String m119791c(String str) throws Exception {
        if (str == null) {
            throw new IllegalArgumentException("encrypt aes content is null");
        }
        f112197c.mo117454a("generateAESKey aes content:" + str);
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, m119792c());
            return C29703n.m119807a(cipher.doFinal(str.getBytes("utf-8")));
        } catch (Throwable th2) {
            f112197c.mo117455a("encryptContentRsa error:", th2);
            throw new C29693d(th2);
        }
    }

    /* renamed from: e */
    public static String m119785e(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    /* renamed from: a */
    public String m119787a(String str) throws C29693d {
        if (str == null) {
            throw new IllegalArgumentException("encrypt aes content is null");
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(m119790b(), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(m119790b());
            Cipher cipher = Cipher.getInstance(f112195a);
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return C29703n.m119807a(cipher.doFinal(str.getBytes("utf-8")));
        } catch (Throwable th2) {
            f112197c.mo117455a("encryptContentAES error", th2);
            throw new C29693d(th2);
        }
    }

    public C29696g(String str) throws Exception {
        this.f112198d = str;
        m119792c();
    }

    /* renamed from: d */
    public static String m119784d(String str) {
        if (C29682ag.m119682r(str)) {
            return "";
        }
        String strM119785e = m119785e(str);
        if (strM119785e.length() >= 24) {
            return strM119785e.substring(8, 24);
        }
        return strM119785e;
    }

    /* renamed from: b */
    public String m119789b(String str) throws C29693d {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(m119790b(), "AES");
            Cipher cipher = Cipher.getInstance(f112195a);
            cipher.init(2, secretKeySpec, new IvParameterSpec(m119790b()));
            return new String(cipher.doFinal(C29703n.m119808a(str)));
        } catch (Throwable th2) {
            f112197c.mo117455a("decryptContentAES error", th2);
            throw new C29693d(th2);
        }
    }

    /* renamed from: c */
    public PublicKey m119792c() throws Exception {
        if (this.f112199e == null) {
            this.f112199e = KeyFactory.getInstance(C32950d.f126955a).generatePublic(new X509EncodedKeySpec(C29703n.m119808a(this.f112198d)));
        }
        return this.f112199e;
    }

    /* renamed from: a */
    public static String m119782a(boolean z11, int i11) {
        String str;
        String str2 = z11 ? "1234567890" : "1234567890abcdefghijkmnpqrstuvwxyz";
        int length = str2.length();
        boolean z12 = true;
        do {
            str = "";
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                int iFloor = (int) Math.floor(Math.random() * length);
                char cCharAt = str2.charAt(iFloor);
                if ('0' <= cCharAt && cCharAt <= '9') {
                    i12++;
                }
                str = str + str2.charAt(iFloor);
            }
            if (i12 >= 2) {
                z12 = false;
            }
        } while (z12);
        return str;
    }

    /* renamed from: b */
    public static String m119783b(String str, String str2) {
        if (str != null) {
            try {
                String strM119784d = m119784d(str2);
                SecretKeySpec secretKeySpec = new SecretKeySpec(strM119784d.getBytes("utf-8"), "AES");
                IvParameterSpec ivParameterSpec = new IvParameterSpec(strM119784d.getBytes("utf-8"));
                Cipher cipher = Cipher.getInstance(f112195a);
                cipher.init(1, secretKeySpec, ivParameterSpec);
                String strM119619b = C29682ag.m119619b(cipher.doFinal(str.getBytes("utf-8")));
                f112197c.mo117454a("encryptResourceAES key : " + strM119619b);
                return strM119619b;
            } catch (Throwable th2) {
                f112197c.mo117455a("encryptContentAES error", th2);
                return "";
            }
        }
        throw new IllegalArgumentException("encrypt aes content is null");
    }

    /* renamed from: a */
    public String m119788a(String str, String str2) throws C29693d {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes("utf-8"), "AES");
            Cipher cipher = Cipher.getInstance(f112195a);
            cipher.init(2, secretKeySpec, new IvParameterSpec(m119790b()));
            return new String(cipher.doFinal(C29703n.m119808a(str)));
        } catch (Throwable th2) {
            f112197c.mo117455a("decryptContentAES error", th2);
            throw new C29693d(th2);
        }
    }
}
