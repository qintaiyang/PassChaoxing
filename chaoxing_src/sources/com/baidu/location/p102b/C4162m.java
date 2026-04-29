package com.baidu.location.p102b;

import android.util.Base64;
import com.baidu.location.Jni;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.baidu.location.b.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4162m {

    /* renamed from: a */
    private boolean f9242a;

    /* renamed from: b */
    private String[] f9243b;

    /* renamed from: com.baidu.location.b.m$a */
    public static class a {

        /* renamed from: a */
        private static C4162m f9244a = new C4162m();
    }

    private C4162m() {
        this.f9242a = false;
        this.f9243b = null;
        try {
            String str = Jni.getldkaiv();
            if (str == null || !str.contains("|")) {
                return;
            }
            String[] strArrSplit = str.split("\\|");
            this.f9243b = strArrSplit;
            if (strArrSplit == null || strArrSplit.length != 2) {
                return;
            }
            this.f9242a = true;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: a */
    public static C4162m m9751a() {
        return a.f9244a;
    }

    /* renamed from: b */
    public synchronized String m9753b(String str) {
        if (!this.f9242a) {
            return null;
        }
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f9243b[1].getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.f9243b[0].getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str, 0)), "UTF-8");
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public synchronized String m9752a(String str) {
        if (this.f9242a) {
            try {
                IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f9243b[1].getBytes("UTF-8"));
                SecretKeySpec secretKeySpec = new SecretKeySpec(this.f9243b[0].getBytes("UTF-8"), "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                cipher.init(1, secretKeySpec, ivParameterSpec);
                return Base64.encodeToString(cipher.doFinal(str.getBytes()), 0);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    public boolean m9754b() {
        return this.f9242a;
    }
}
