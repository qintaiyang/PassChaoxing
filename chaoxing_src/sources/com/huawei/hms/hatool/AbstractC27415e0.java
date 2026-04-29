package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27415e0 {
    /* renamed from: a */
    private C27426i m110175a(int i11) {
        String strM110178f;
        if (i11 != 0) {
            strM110178f = m110178f();
            if (!TextUtils.isEmpty(strM110178f)) {
                return new C27426i(EnumC27412d0.UDID, strM110178f);
            }
        } else {
            strM110178f = "";
        }
        return new C27426i(EnumC27412d0.EMPTY, strM110178f);
    }

    /* renamed from: b */
    private C27426i m110176b(int i11) {
        String strM110178f;
        if ((i11 & 4) != 0) {
            strM110178f = m110178f();
            if (!TextUtils.isEmpty(strM110178f)) {
                return new C27426i(EnumC27412d0.UDID, strM110178f);
            }
        } else {
            strM110178f = "";
        }
        return new C27426i(EnumC27412d0.EMPTY, strM110178f);
    }

    /* renamed from: a */
    public abstract String mo110180a();

    /* renamed from: a */
    public abstract String mo110181a(String str);

    /* renamed from: b */
    public abstract String mo110182b();

    /* renamed from: c */
    public abstract String mo110183c();

    /* renamed from: d */
    public abstract int mo110184d();

    /* renamed from: a */
    public C27426i m110179a(Context context) {
        String strMo110183c = mo110183c();
        if (!TextUtils.isEmpty(strMo110183c)) {
            return new C27426i(EnumC27412d0.UDID, strMo110183c);
        }
        String strMo110180a = mo110180a();
        if (!TextUtils.isEmpty(strMo110180a)) {
            return new C27426i(EnumC27412d0.IMEI, strMo110180a);
        }
        boolean zM110177e = m110177e();
        String strMo110182b = mo110182b();
        return !TextUtils.isEmpty(strMo110182b) ? zM110177e ? new C27426i(EnumC27412d0.SN, strMo110182b) : new C27426i(EnumC27412d0.UDID, mo110181a(strMo110182b)) : zM110177e ? m110175a(mo110184d()) : m110176b(mo110184d());
    }

    /* renamed from: e */
    private boolean m110177e() {
        C27422g1 c27422g1M110420b = C27454s.m110415c().m110420b();
        if (TextUtils.isEmpty(c27422g1M110420b.m110227l())) {
            c27422g1M110420b.m110220h(AbstractC27444o.m110347a());
        }
        return !TextUtils.isEmpty(c27422g1M110420b.m110227l());
    }

    /* renamed from: f */
    private String m110178f() {
        C27422g1 c27422g1M110420b = C27454s.m110415c().m110420b();
        if (TextUtils.isEmpty(c27422g1M110420b.m110221i())) {
            c27422g1M110420b.m110214e(C27465x0.m110501c());
        }
        return c27422g1M110420b.m110221i();
    }
}
