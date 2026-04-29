package com.huawei.hms.scankit.p319p;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsApp;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27575a1 {

    /* renamed from: c */
    private static final String f103863c = "a1";

    /* renamed from: a */
    private String f103864a = "UNKNOWN";

    /* renamed from: b */
    private String f103865b;

    /* renamed from: a */
    public String m111007a() {
        return this.f103865b;
    }

    /* renamed from: a */
    private void m111005a(Context context, boolean z11) {
        if (context != null) {
            try {
                this.f103865b = GrsApp.getInstance().getIssueCountryCode(context);
                if (m111006b()) {
                    Logger.m109878i(f103863c, "getCountryCode unknown");
                }
            } catch (NullPointerException unused) {
                Logger.m109882w(f103863c, "get CountryCode error");
            } catch (Exception unused2) {
                Logger.m109882w(f103863c, "get CountryCode error");
            }
        }
    }

    /* renamed from: b */
    private boolean m111006b() {
        return !"UNKNOWN".equals(this.f103865b);
    }

    public C27575a1(Context context, boolean z11) {
        this.f103865b = "UNKNOWN";
        m111005a(context, z11);
        this.f103865b = this.f103865b.toUpperCase(Locale.ENGLISH);
    }
}
