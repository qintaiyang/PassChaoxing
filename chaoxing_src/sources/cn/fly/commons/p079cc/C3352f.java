package cn.fly.commons.p079cc;

import cn.fly.FlySDK;
import cn.fly.tools.utils.SharePrefrenceHelper;

/* renamed from: cn.fly.commons.cc.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3352f {

    /* renamed from: a */
    private final SharePrefrenceHelper f4946a;

    /* renamed from: a */
    public void m6656a(String str, long j11) {
        this.f4946a.putLong(str, Long.valueOf(j11));
    }

    /* renamed from: b */
    public long m6661b(String str, long j11) {
        return this.f4946a.getLong(str, j11);
    }

    /* renamed from: a */
    public void m6655a(String str, int i11) {
        this.f4946a.putInt(str, Integer.valueOf(i11));
    }

    /* renamed from: b */
    public int m6660b(String str, int i11) {
        return this.f4946a.getInt(str, i11);
    }

    public C3352f(String str, int i11) {
        SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
        this.f4946a = sharePrefrenceHelper;
        sharePrefrenceHelper.open(str, i11);
    }

    /* renamed from: a */
    public void m6659a(String str, boolean z11) {
        this.f4946a.putBoolean(str, Boolean.valueOf(z11));
    }

    /* renamed from: b */
    public boolean m6663b(String str, boolean z11) {
        return this.f4946a.getBoolean(str, z11);
    }

    /* renamed from: a */
    public void m6658a(String str, String str2) {
        if (str2 == null) {
            this.f4946a.remove(str);
        } else {
            this.f4946a.putString(str, str2);
        }
    }

    /* renamed from: b */
    public String m6662b(String str, String str2) {
        return this.f4946a.getString(str, str2);
    }

    /* renamed from: a */
    public void m6657a(String str, Object obj) {
        this.f4946a.put(str, obj);
    }

    /* renamed from: a */
    public Object m6653a(String str) {
        return this.f4946a.get(str);
    }

    /* renamed from: a */
    public void m6654a() {
        this.f4946a.clear();
    }
}
