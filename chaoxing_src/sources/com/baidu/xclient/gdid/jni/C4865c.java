package com.baidu.xclient.gdid.jni;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.sec.privacy.p165e.C4801a;
import com.baidu.xclient.gdid.p173j.C4860d;
import java.security.SecureRandom;

/* renamed from: com.baidu.xclient.gdid.jni.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4865c {

    /* renamed from: a */
    public static volatile C4865c f13785a;

    /* renamed from: b */
    public Native f13786b = new Native();

    /* renamed from: c */
    public Context f13787c;

    /* renamed from: d */
    public String f13788d;

    /* renamed from: e */
    public String f13789e;

    /* renamed from: f */
    public String f13790f;

    /* renamed from: g */
    public String f13791g;

    /* renamed from: h */
    public String f13792h;

    /* renamed from: i */
    public String f13793i;

    /* renamed from: a */
    public static C4865c m13882a(Context context) {
        if (f13785a == null) {
            synchronized (C4865c.class) {
                try {
                    if (f13785a == null) {
                        f13785a = new C4865c(context);
                    }
                } finally {
                }
            }
        }
        return f13785a;
    }

    /* renamed from: b */
    public String m13887b() {
        String str = null;
        try {
            str = (String) this.f13786b.jnictl(6, null, null, null);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
        return str == null ? "" : str;
    }

    /* renamed from: c */
    public int m13889c() {
        String str = null;
        try {
            str = (String) this.f13786b.jnictl(7, null, null, null);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
        if (str == null) {
            return 0;
        }
        return Integer.parseInt(str);
    }

    /* renamed from: d */
    public String m13891d() {
        String str = null;
        try {
            str = (String) this.f13786b.jnictl(14, null, null, null);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
        return TextUtils.isEmpty(str) ? "" : str;
    }

    /* renamed from: e */
    public String m13893e() {
        try {
            return (String) this.f13786b.jnictl(17, null, null, null);
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return "";
        }
    }

    /* renamed from: a */
    public Object m13883a(int i9, Object obj, Object obj2, Object obj3) {
        try {
            return this.f13786b.jnictl(i9, obj, obj2, obj3);
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return null;
        }
    }

    /* renamed from: b */
    public String m13888b(String str) {
        String str2 = null;
        try {
            byte[] bArr = (byte[]) this.f13786b.jnictl(9, str, null, null);
            if (bArr != null) {
                str2 = new String(bArr);
            }
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
        return str2 == null ? "" : str2;
    }

    /* renamed from: c */
    public String m13890c(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f13786b.jnictl(10, str, null, null);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
        return str2 == null ? "" : str2;
    }

    /* renamed from: d */
    public String m13892d(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f13786b.jnictl(11, str, null, null);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
        return str2 == null ? "" : str2;
    }

    /* renamed from: e */
    public String m13894e(String str) {
        String str2;
        try {
            str2 = (String) this.f13786b.jnictl(13, str, null, null);
        } catch (Throwable th) {
            C4860d.m13849a(th);
            str2 = "";
        }
        return TextUtils.isEmpty(str2) ? "|" : str2;
    }

    /* renamed from: f */
    public String m13895f() {
        if (!C4801a.m13532a(this.f13787c).mo13499a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f13788d)) {
            this.f13788d = m13890c("ro.product.manufacturer");
        }
        if (TextUtils.isEmpty(this.f13788d)) {
            this.f13788d = Build.MANUFACTURER;
        }
        return this.f13788d;
    }

    /* renamed from: g */
    public String m13896g() {
        if (!C4801a.m13532a(this.f13787c).mo13499a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f13789e)) {
            this.f13789e = m13890c("ro.product.name");
        }
        if (TextUtils.isEmpty(this.f13789e)) {
            this.f13789e = Build.PRODUCT;
        }
        return this.f13789e;
    }

    /* renamed from: h */
    public String m13897h() {
        if (!C4801a.m13532a(this.f13787c).mo13499a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f13790f)) {
            this.f13790f = m13890c("ro.hardware");
        }
        if (TextUtils.isEmpty(this.f13790f)) {
            this.f13790f = Build.HARDWARE;
        }
        return this.f13790f;
    }

    /* renamed from: i */
    public String m13898i() {
        if (!C4801a.m13532a(this.f13787c).mo13499a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f13791g)) {
            this.f13791g = m13890c("ro.product.device");
        }
        if (TextUtils.isEmpty(this.f13791g)) {
            this.f13791g = Build.DEVICE;
        }
        return this.f13791g;
    }

    /* renamed from: j */
    public String m13899j() {
        if (!C4801a.m13532a(this.f13787c).mo13499a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f13792h)) {
            this.f13792h = m13890c("ro.product.board");
        }
        if (TextUtils.isEmpty(this.f13792h)) {
            this.f13792h = Build.BOARD;
        }
        return this.f13792h;
    }

    /* renamed from: k */
    public String m13900k() {
        if (!C4801a.m13532a(this.f13787c).mo13499a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f13793i)) {
            this.f13793i = m13890c("ro.product.brand");
        }
        if (TextUtils.isEmpty(this.f13793i)) {
            this.f13793i = Build.BRAND;
        }
        return this.f13793i;
    }

    public C4865c(Context context) {
        this.f13787c = context;
    }

    /* renamed from: a */
    public String m13884a() {
        return this.f13786b.m13863a();
    }

    /* renamed from: a */
    public String m13885a(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f13786b.jnictl(8, str, null, null);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
        return str2 == null ? "" : str2;
    }

    /* renamed from: a */
    public byte[] m13886a(byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    byte[] bArr2 = new byte[8];
                    new SecureRandom().nextBytes(bArr2);
                    byte[] bArr3 = new byte[bArr.length + 8];
                    System.arraycopy(bArr2, 0, bArr3, 0, 8);
                    System.arraycopy(bArr, 0, bArr3, 8, bArr.length);
                    return (byte[]) this.f13786b.jnictl(12, bArr3, null, null);
                }
            } catch (Throwable th) {
                C4860d.m13849a(th);
            }
        }
        return null;
    }
}
