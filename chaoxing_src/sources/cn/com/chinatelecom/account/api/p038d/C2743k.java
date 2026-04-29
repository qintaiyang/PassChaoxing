package cn.com.chinatelecom.account.api.p038d;

import android.content.Context;
import cn.com.chinatelecom.account.api.Helper;
import cn.com.chinatelecom.account.api.p035a.C2715c;

/* renamed from: cn.com.chinatelecom.account.api.d.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2743k implements InterfaceC2741i {
    @Override // cn.com.chinatelecom.account.api.p038d.InterfaceC2741i
    /* renamed from: a */
    public String mo2563a(Context context, String str, String str2, String str3, long j9, boolean z9, String str4) {
        return Helper.dnepah(context, str, str2, str3, j9, false, z9, str4);
    }

    @Override // cn.com.chinatelecom.account.api.p038d.InterfaceC2741i
    /* renamed from: a */
    public String mo2564a(String str, String str2) {
        try {
            byte[] bArrDnepmret = Helper.dnepmret(C2715c.m2396a(str), str2);
            return bArrDnepmret == null ? "" : new String(bArrDnepmret);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    @Override // cn.com.chinatelecom.account.api.p038d.InterfaceC2741i
    /* renamed from: a */
    public String mo2565a(boolean z9) {
        return Helper.cepahsul(z9);
    }
}
