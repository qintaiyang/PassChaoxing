package cn.fly.commons.p046cc;

import cn.fly.FlySDK;
import cn.fly.tools.utils.SharePrefrenceHelper;

/* renamed from: cn.fly.commons.cc.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2836f {

    /* renamed from: a */
    private final SharePrefrenceHelper f3239a;

    /* renamed from: a */
    public void m3365a(String str, long j9) {
        this.f3239a.putLong(str, Long.valueOf(j9));
    }

    /* renamed from: b */
    public long m3370b(String str, long j9) {
        return this.f3239a.getLong(str, j9);
    }

    /* renamed from: a */
    public void m3364a(String str, int i9) {
        this.f3239a.putInt(str, Integer.valueOf(i9));
    }

    /* renamed from: b */
    public int m3369b(String str, int i9) {
        return this.f3239a.getInt(str, i9);
    }

    public C2836f(String str, int i9) {
        SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
        this.f3239a = sharePrefrenceHelper;
        sharePrefrenceHelper.open(str, i9);
    }

    /* renamed from: a */
    public void m3368a(String str, boolean z9) {
        this.f3239a.putBoolean(str, Boolean.valueOf(z9));
    }

    /* renamed from: b */
    public boolean m3372b(String str, boolean z9) {
        return this.f3239a.getBoolean(str, z9);
    }

    /* renamed from: a */
    public void m3367a(String str, String str2) {
        if (str2 == null) {
            this.f3239a.remove(str);
        } else {
            this.f3239a.putString(str, str2);
        }
    }

    /* renamed from: b */
    public String m3371b(String str, String str2) {
        return this.f3239a.getString(str, str2);
    }

    /* renamed from: a */
    public void m3366a(String str, Object obj) {
        this.f3239a.put(str, obj);
    }

    /* renamed from: a */
    public Object m3362a(String str) {
        return this.f3239a.get(str);
    }

    /* renamed from: a */
    public void m3363a() {
        this.f3239a.clear();
    }
}
