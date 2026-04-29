package com.coralline.sea01;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25327k {

    /* renamed from: e */
    public static C25327k f96408e;

    /* renamed from: a */
    public final File f96409a;

    /* renamed from: b */
    public final List<String> f96410b;

    /* renamed from: c */
    public final String f96411c;

    /* renamed from: d */
    public final C25324j f96412d;

    /* renamed from: d */
    public static synchronized boolean m103554d() {
        try {
            if (f96408e == null) {
                C25327k c25327k = new C25327k();
                f96408e = c25327k;
                boolean zM103557c = c25327k.m103557c();
                if (!zM103557c) {
                    C25334m0.m103569a("-104");
                }
                return zM103557c;
            }
        } catch (Exception e11) {
            C25334m0.m103569a("-103#" + e11);
        }
        return false;
    }

    /* renamed from: a */
    public final InterfaceC25330l m103555a() {
        String str = this.f96409a.getAbsolutePath() + "/.a";
        Context context = C25348r.f96470g.f96472a;
        StringBuilder sbM103473a = C25291a.m103473a("configure");
        sbM103473a.append(C25348r.m103603d());
        return this.f96412d.m103541a(this.f96411c, this.f96410b, str, "adesc", context.getAssets(), sbM103473a.toString());
    }

    /* renamed from: b */
    public final InterfaceC25330l m103556b() {
        String str = this.f96409a.getAbsolutePath() + "/.l";
        return this.f96412d.m103542a(this.f96411c, this.f96410b, str, "ldesc", str, "ldesc");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m103557c() throws PackageManager.NameNotFoundException {
        int i11;
        boolean z11;
        PackageInfo packageInfo;
        C25321i c25321i;
        if (C25348r.f96470g.f96474c.f96354c) {
            InterfaceC25330l interfaceC25330lM103556b = m103556b();
            InterfaceC25330l interfaceC25330lM103555a = m103555a();
            C25321i c25321i2 = (C25321i) interfaceC25330lM103556b;
            try {
                if (c25321i2.m103530f() && c25321i2.m103525b()) {
                    C25321i c25321i3 = (C25321i) interfaceC25330lM103555a;
                    if (c25321i3.m103530f() && c25321i3.m103525b() && c25321i3.m103521a(c25321i2) != 10010 && c25321i2.m103529e() && c25321i2.m103527c()) {
                        c25321i3.m103522a();
                    }
                    return true;
                }
                c25321i = (C25321i) interfaceC25330lM103555a;
            } catch (Exception unused) {
            }
            if (c25321i.m103528d() && c25321i.m103530f() && c25321i.m103525b() && c25321i.m103529e() && c25321i.m103527c()) {
                c25321i.m103526b(c25321i2);
            } else {
                if (!c25321i2.m103528d() || !c25321i2.m103529e() || !c25321i2.m103527c()) {
                    C25334m0.m103569a(C25325j0.m103544b("extension load failed : sandbox error <" + c25321i2.f96377j + ">, assets error <" + c25321i.f96377j + ">"));
                    return false;
                }
                c25321i.m103522a();
            }
            return true;
        }
        InterfaceC25330l interfaceC25330lM103556b2 = m103556b();
        C25321i c25321i4 = (C25321i) m103555a();
        C25321i c25321i5 = (c25321i4.m103530f() && c25321i4.m103525b()) ? c25321i4 : null;
        Context context = C25348r.f96470g.f96472a;
        int iM103537d = c25321i4.f96371d.m103537d();
        C25321i c25321i6 = (C25321i) interfaceC25330lM103556b2;
        int iM103537d2 = c25321i6.f96371d.m103537d();
        int iM103576b = C25337n0.m103576b("app_last_version", 0);
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
        } catch (Exception unused2) {
        }
        if (packageInfo != null) {
            i11 = packageInfo.versionCode;
            if (i11 <= 0) {
                i11 = 0;
            }
        }
        if (iM103576b == 0) {
            C25337n0.m103574a("app_last_version", i11);
            z11 = iM103537d > iM103537d2;
        } else {
            if (i11 > iM103576b) {
                C25337n0.m103574a("app_last_version", i11);
            }
        }
        C25348r.f96470g.m103605a(c25321i5 != null ? c25321i5.f96371d.m103537d() : 0, c25321i5 != null ? c25321i5.f96372e.m103537d() : 0);
        if (z11 && c25321i4.m103528d() && ((c25321i5 == null || c25321i4.m103521a(c25321i5) == 10010) && c25321i4.m103529e() && c25321i4.m103527c())) {
            if (c25321i4.m103526b(interfaceC25330lM103556b2)) {
                return true;
            }
        } else {
            if (!c25321i4.m103528d() || !c25321i4.m103529e() || !c25321i4.m103527c()) {
                StringBuilder sbM103473a = C25291a.m103473a("extension load failed. sandbox : <");
                sbM103473a.append(c25321i6.f96377j);
                sbM103473a.append(">, assets : <");
                sbM103473a.append(c25321i4.f96377j);
                sbM103473a.append(">");
                try {
                    C25334m0.m103569a(C25325j0.m103544b(sbM103473a.toString()));
                } catch (Exception unused3) {
                }
                return false;
            }
            if (c25321i4.m103526b(interfaceC25330lM103556b2)) {
                return true;
            }
        }
        C25291a.m103473a("write assets extension to sandbox error. ").append(c25321i4.f96377j);
        return true;
    }

    public C25327k() {
        Context context = C25348r.f96470g.f96472a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getFilesDir().getParent());
        sb2.append("/");
        StringBuilder sbM103473a = C25291a.m103473a(".RiskStub");
        sbM103473a.append(C25348r.m103603d());
        sb2.append(sbM103473a.toString());
        File file = new File(sb2.toString());
        this.f96409a = file;
        if (!file.isDirectory() && !file.mkdirs()) {
            C25291a.m103473a("extension dir create failed ").append(file.getAbsolutePath());
        }
        StringBuilder sbM103473a2 = C25291a.m103473a("RiskStub");
        sbM103473a2.append(C25348r.m103603d());
        sbM103473a2.append(".dex");
        String string = sbM103473a2.toString();
        StringBuilder sbM103473a3 = C25291a.m103473a("libRiskStub");
        sbM103473a3.append(C25348r.m103603d());
        sbM103473a3.append(".so");
        this.f96410b = Arrays.asList(string, sbM103473a3.toString());
        this.f96411c = Build.CPU_ABI;
        this.f96412d = new C25324j();
    }
}
