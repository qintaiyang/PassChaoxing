package cn.com.chinatelecom.account.api.p023d;

import android.content.Context;
import cn.com.chinatelecom.account.api.Helper;
import cn.com.chinatelecom.account.api.p020a.C2632c;

/* renamed from: cn.com.chinatelecom.account.api.d.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2660k implements InterfaceC2658i {
    @Override // cn.com.chinatelecom.account.api.p023d.InterfaceC2658i
    /* renamed from: a */
    public String mo2258a(Context context, String str, String str2, String str3, long j2, boolean z, String str4) {
        return Helper.dnepah(context, str, str2, str3, j2, false, z, str4);
    }

    @Override // cn.com.chinatelecom.account.api.p023d.InterfaceC2658i
    /* renamed from: a */
    public String mo2259a(String str, String str2) {
        try {
            byte[] bArrDnepmret = Helper.dnepmret(C2632c.m2091a(str), str2);
            return bArrDnepmret == null ? "" : new String(bArrDnepmret);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    @Override // cn.com.chinatelecom.account.api.p023d.InterfaceC2658i
    /* renamed from: a */
    public String mo2260a(boolean z) {
        return Helper.cepahsul(z);
    }
}
