package cn.fly.commons.p031cc;

import cn.fly.FlySDK;
import cn.fly.tools.utils.SharePrefrenceHelper;

/* renamed from: cn.fly.commons.cc.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2753f {

    /* renamed from: a */
    private final SharePrefrenceHelper f2997a;

    /* renamed from: a */
    public void m3086a(String str, long j2) {
        this.f2997a.putLong(str, Long.valueOf(j2));
    }

    /* renamed from: b */
    public long m3091b(String str, long j2) {
        return this.f2997a.getLong(str, j2);
    }

    /* renamed from: a */
    public void m3085a(String str, int i2) {
        this.f2997a.putInt(str, Integer.valueOf(i2));
    }

    /* renamed from: b */
    public int m3090b(String str, int i2) {
        return this.f2997a.getInt(str, i2);
    }

    public C2753f(String str, int i2) {
        SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
        this.f2997a = sharePrefrenceHelper;
        sharePrefrenceHelper.open(str, i2);
    }

    /* renamed from: a */
    public void m3089a(String str, boolean z) {
        this.f2997a.putBoolean(str, Boolean.valueOf(z));
    }

    /* renamed from: b */
    public boolean m3093b(String str, boolean z) {
        return this.f2997a.getBoolean(str, z);
    }

    /* renamed from: a */
    public void m3088a(String str, String str2) {
        if (str2 == null) {
            this.f2997a.remove(str);
        } else {
            this.f2997a.putString(str, str2);
        }
    }

    /* renamed from: b */
    public String m3092b(String str, String str2) {
        return this.f2997a.getString(str, str2);
    }

    /* renamed from: a */
    public void m3087a(String str, Object obj) {
        this.f2997a.put(str, obj);
    }

    /* renamed from: a */
    public Object m3083a(String str) {
        return this.f2997a.get(str);
    }

    /* renamed from: a */
    public void m3084a() {
        this.f2997a.clear();
    }
}
