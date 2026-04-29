package com.huawei.hms.hatool;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27405b {

    /* renamed from: a */
    C27455s0 f103184a;

    /* renamed from: b */
    C27455s0 f103185b;

    /* renamed from: c */
    Context f103186c;

    /* renamed from: d */
    String f103187d;

    /* renamed from: a */
    public C27405b m110123a(int i11, String str) {
        C27460v.m110474c("hmsSdk", "Builder.setCollectURL(int type,String collectURL) is execute.TYPE : " + i11);
        if (!C27449p1.m110379b(str)) {
            str = "";
        }
        if (i11 == 0) {
            this.f103184a.m110429b(str);
            return this;
        }
        if (i11 != 1) {
            C27460v.m110479f("hmsSdk", "Builder.setCollectURL(int type,String collectURL): invalid type!");
            return this;
        }
        this.f103185b.m110429b(str);
        return this;
    }

    /* renamed from: a */
    public C27405b m110124a(String str) {
        C27460v.m110474c("hmsSdk", "Builder.setAppID is execute");
        this.f103187d = str;
        return this;
    }

    @Deprecated
    /* renamed from: b */
    public C27405b m110127b(boolean z11) {
        C27460v.m110474c("hmsSdk", "Builder.setEnableSN(boolean isReportSN) is execute.");
        this.f103184a.m110446j().m110270b(z11);
        this.f103185b.m110446j().m110270b(z11);
        return this;
    }

    @Deprecated
    /* renamed from: c */
    public C27405b m110128c(boolean z11) {
        C27460v.m110474c("hmsSdk", "Builder.setEnableUDID(boolean isReportUDID) is execute.");
        this.f103184a.m110446j().m110272c(z11);
        this.f103185b.m110446j().m110272c(z11);
        return this;
    }

    public C27405b(Context context) {
        if (context != null) {
            this.f103186c = context.getApplicationContext();
        }
        this.f103184a = new C27455s0();
        this.f103185b = new C27455s0();
    }

    @Deprecated
    /* renamed from: a */
    public C27405b m110125a(boolean z11) {
        C27460v.m110474c("hmsSdk", "Builder.setEnableImei(boolean isReportAndroidImei) is execute.");
        this.f103184a.m110446j().m110268a(z11);
        this.f103185b.m110446j().m110268a(z11);
        return this;
    }

    /* renamed from: a */
    public void m110126a() {
        if (this.f103186c == null) {
            C27460v.m110471b("hmsSdk", "analyticsConf create(): context is null,create failed!");
            return;
        }
        C27460v.m110474c("hmsSdk", "Builder.create() is execute.");
        C27469z0 c27469z0 = new C27469z0("_hms_config_tag");
        c27469z0.m110528b(new C27455s0(this.f103184a));
        c27469z0.m110526a(new C27455s0(this.f103185b));
        C27438m.m110315a().m110317a(this.f103186c);
        C27421g0.m110196a().m110199a(this.f103186c);
        C27450q.m110380c().m110381a(c27469z0);
        C27438m.m110315a().m110318a(this.f103187d);
    }
}
