package com.baidu.location.p135b;

import android.util.Base64;
import com.baidu.location.Jni;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* renamed from: com.baidu.location.b.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4688m {

    /* renamed from: a */
    private boolean f10969a;

    /* renamed from: b */
    private String[] f10970b;

    /* renamed from: com.baidu.location.b.m$a */
    public static class a {

        /* renamed from: a */
        private static C4688m f10971a = new C4688m();
    }

    private C4688m() {
        this.f10969a = false;
        this.f10970b = null;
        try {
            String str = Jni.getldkaiv();
            if (str == null || !str.contains("|")) {
                return;
            }
            String[] strArrSplit = str.split("\\|");
            this.f10970b = strArrSplit;
            if (strArrSplit == null || strArrSplit.length != 2) {
                return;
            }
            this.f10969a = true;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public static C4688m m13032a() {
        return a.f10971a;
    }

    /* renamed from: b */
    public synchronized String m13034b(String str) {
        if (!this.f10969a) {
            return null;
        }
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f10970b[1].getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.f10970b[0].getBytes("UTF-8"), C37811a.f139583c);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str, 0)), "UTF-8");
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public synchronized String m13033a(String str) {
        if (this.f10969a) {
            try {
                IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f10970b[1].getBytes("UTF-8"));
                SecretKeySpec secretKeySpec = new SecretKeySpec(this.f10970b[0].getBytes("UTF-8"), C37811a.f139583c);
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                cipher.init(1, secretKeySpec, ivParameterSpec);
                return Base64.encodeToString(cipher.doFinal(str.getBytes()), 0);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    public boolean m13035b() {
        return this.f10969a;
    }
}
