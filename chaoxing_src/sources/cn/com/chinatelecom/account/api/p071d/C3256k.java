package cn.com.chinatelecom.account.api.p071d;

import android.content.Context;
import cn.com.chinatelecom.account.api.Helper;
import cn.com.chinatelecom.account.api.p068a.C3228c;

/* renamed from: cn.com.chinatelecom.account.api.d.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3256k implements InterfaceC3254i {
    @Override // cn.com.chinatelecom.account.api.p071d.InterfaceC3254i
    /* renamed from: a */
    public String mo5854a(Context context, String str, String str2, String str3, long j11, boolean z11, String str4) {
        return Helper.dnepah(context, str, str2, str3, j11, false, z11, str4);
    }

    @Override // cn.com.chinatelecom.account.api.p071d.InterfaceC3254i
    /* renamed from: a */
    public String mo5855a(String str, String str2) {
        try {
            byte[] bArrDnepmret = Helper.dnepmret(C3228c.m5687a(str), str2);
            return bArrDnepmret == null ? "" : new String(bArrDnepmret);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    @Override // cn.com.chinatelecom.account.api.p071d.InterfaceC3254i
    /* renamed from: a */
    public String mo5856a(boolean z11) {
        return Helper.cepahsul(z11);
    }
}
