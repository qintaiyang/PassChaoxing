package com.baidu.xclient.gdid.jni;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.sec.privacy.p198e.C5327a;
import com.baidu.xclient.gdid.p206j.C5386d;
import com.huawei.hms.android.SystemUtils;
import java.security.SecureRandom;

/* renamed from: com.baidu.xclient.gdid.jni.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5391c {

    /* renamed from: a */
    public static volatile C5391c f15512a;

    /* renamed from: b */
    public Native f15513b = new Native();

    /* renamed from: c */
    public Context f15514c;

    /* renamed from: d */
    public String f15515d;

    /* renamed from: e */
    public String f15516e;

    /* renamed from: f */
    public String f15517f;

    /* renamed from: g */
    public String f15518g;

    /* renamed from: h */
    public String f15519h;

    /* renamed from: i */
    public String f15520i;

    /* renamed from: a */
    public static C5391c m17163a(Context context) {
        if (f15512a == null) {
            synchronized (C5391c.class) {
                try {
                    if (f15512a == null) {
                        f15512a = new C5391c(context);
                    }
                } finally {
                }
            }
        }
        return f15512a;
    }

    /* renamed from: b */
    public String m17168b() {
        String str = null;
        try {
            str = (String) this.f15513b.jnictl(6, null, null, null);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
        return str == null ? "" : str;
    }

    /* renamed from: c */
    public int m17170c() {
        String str = null;
        try {
            str = (String) this.f15513b.jnictl(7, null, null, null);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
        if (str == null) {
            return 0;
        }
        return Integer.parseInt(str);
    }

    /* renamed from: d */
    public String m17172d() {
        String str = null;
        try {
            str = (String) this.f15513b.jnictl(14, null, null, null);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
        return TextUtils.isEmpty(str) ? "" : str;
    }

    /* renamed from: e */
    public String m17174e() {
        try {
            return (String) this.f15513b.jnictl(17, null, null, null);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return "";
        }
    }

    /* renamed from: a */
    public Object m17164a(int i11, Object obj, Object obj2, Object obj3) {
        try {
            return this.f15513b.jnictl(i11, obj, obj2, obj3);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return null;
        }
    }

    /* renamed from: b */
    public String m17169b(String str) {
        String str2 = null;
        try {
            byte[] bArr = (byte[]) this.f15513b.jnictl(9, str, null, null);
            if (bArr != null) {
                str2 = new String(bArr);
            }
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
        return str2 == null ? "" : str2;
    }

    /* renamed from: c */
    public String m17171c(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f15513b.jnictl(10, str, null, null);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
        return str2 == null ? "" : str2;
    }

    /* renamed from: d */
    public String m17173d(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f15513b.jnictl(11, str, null, null);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
        return str2 == null ? "" : str2;
    }

    /* renamed from: e */
    public String m17175e(String str) {
        String str2;
        try {
            str2 = (String) this.f15513b.jnictl(13, str, null, null);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            str2 = "";
        }
        return TextUtils.isEmpty(str2) ? "|" : str2;
    }

    /* renamed from: f */
    public String m17176f() {
        if (!C5327a.m16813a(this.f15514c).mo16780a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f15515d)) {
            this.f15515d = m17171c("ro.product.manufacturer");
        }
        if (TextUtils.isEmpty(this.f15515d)) {
            this.f15515d = Build.MANUFACTURER;
        }
        return this.f15515d;
    }

    /* renamed from: g */
    public String m17177g() {
        if (!C5327a.m16813a(this.f15514c).mo16780a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f15516e)) {
            this.f15516e = m17171c("ro.product.name");
        }
        if (TextUtils.isEmpty(this.f15516e)) {
            this.f15516e = Build.PRODUCT;
        }
        return this.f15516e;
    }

    /* renamed from: h */
    public String m17178h() {
        if (!C5327a.m16813a(this.f15514c).mo16780a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f15517f)) {
            this.f15517f = m17171c("ro.hardware");
        }
        if (TextUtils.isEmpty(this.f15517f)) {
            this.f15517f = Build.HARDWARE;
        }
        return this.f15517f;
    }

    /* renamed from: i */
    public String m17179i() {
        if (!C5327a.m16813a(this.f15514c).mo16780a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f15518g)) {
            this.f15518g = m17171c("ro.product.device");
        }
        if (TextUtils.isEmpty(this.f15518g)) {
            this.f15518g = Build.DEVICE;
        }
        return this.f15518g;
    }

    /* renamed from: j */
    public String m17180j() {
        if (!C5327a.m16813a(this.f15514c).mo16780a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f15519h)) {
            this.f15519h = m17171c("ro.product.board");
        }
        if (TextUtils.isEmpty(this.f15519h)) {
            this.f15519h = Build.BOARD;
        }
        return this.f15519h;
    }

    /* renamed from: k */
    public String m17181k() {
        if (!C5327a.m16813a(this.f15514c).mo16780a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f15520i)) {
            this.f15520i = m17171c(SystemUtils.PRODUCT_BRAND);
        }
        if (TextUtils.isEmpty(this.f15520i)) {
            this.f15520i = Build.BRAND;
        }
        return this.f15520i;
    }

    public C5391c(Context context) {
        this.f15514c = context;
    }

    /* renamed from: a */
    public String m17165a() {
        return this.f15513b.m17144a();
    }

    /* renamed from: a */
    public String m17166a(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f15513b.jnictl(8, str, null, null);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
        return str2 == null ? "" : str2;
    }

    /* renamed from: a */
    public byte[] m17167a(byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    byte[] bArr2 = new byte[8];
                    new SecureRandom().nextBytes(bArr2);
                    byte[] bArr3 = new byte[bArr.length + 8];
                    System.arraycopy(bArr2, 0, bArr3, 0, 8);
                    System.arraycopy(bArr, 0, bArr3, 8, bArr.length);
                    return (byte[]) this.f15513b.jnictl(12, bArr3, null, null);
                }
            } catch (Throwable th2) {
                C5386d.m17130a(th2);
            }
        }
        return null;
    }
}
