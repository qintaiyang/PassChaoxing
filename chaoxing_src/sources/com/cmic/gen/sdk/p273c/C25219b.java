package com.cmic.gen.sdk.p273c;

import android.text.TextUtils;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.p273c.p275b.AbstractC25227h;
import com.cmic.gen.sdk.p273c.p275b.C25222c;
import com.cmic.gen.sdk.p273c.p275b.C25223d;
import com.cmic.gen.sdk.p273c.p276c.C25232c;
import com.cmic.gen.sdk.p273c.p277d.C25236b;
import com.cmic.gen.sdk.p279e.C25244c;
import com.cmic.gen.sdk.p279e.C25259r;
import java.util.List;
import java.util.Map;
import p951t.C40111a;
import yt.C41767e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25219b {

    /* renamed from: a */
    private String f95793a;

    /* renamed from: b */
    private String f95794b;

    /* renamed from: a */
    public C25232c m103037a(C25232c c25232c, C25236b c25236b, C25198a c25198a) {
        List<String> list;
        Map<String, List<String>> mapM103134b = c25236b.m103134b();
        if (TextUtils.isEmpty(this.f95793a) && (list = mapM103134b.get("pplocation")) != null && list.size() > 0) {
            this.f95793a = list.get(0);
        }
        C25259r.m103265b(c25198a, String.valueOf(c25236b.m103133a()));
        List<String> list2 = mapM103134b.get("Location");
        if (list2 == null || list2.isEmpty()) {
            list2 = mapM103134b.get("Location".toLowerCase());
        }
        String strM102908b = c25198a.m102908b("operatortype", "0");
        if (list2 != null && list2.size() > 0) {
            String str = list2.get(0);
            this.f95794b = str;
            if (!TextUtils.isEmpty(str)) {
                if ("2".equals(strM102908b)) {
                    C25259r.m103261a(c25198a, "getUnicomMobile");
                } else if ("3".equals(strM102908b)) {
                    C25259r.m103261a(c25198a, "getTelecomMobile");
                } else {
                    C25259r.m103261a(c25198a, C41767e.f151484g);
                }
            }
        } else if ("2".equals(strM102908b)) {
            C25259r.m103261a(c25198a, "getUCMobileCostTime1");
        } else if ("3".equals(strM102908b)) {
            C25259r.m103261a(c25198a, "getTCMobileCostTime1");
        } else {
            C25259r.m103261a(c25198a, C41767e.f151484g);
        }
        C25244c.m103188b("Location", this.f95794b);
        C25232c c25232cM103036a = m103036a(this.f95794b, c25232c.m103124f(), "GET", new C25222c(c25232c.m103129k().mo103040a()));
        c25232cM103036a.m103117a(c25232c.m103126h());
        return c25232cM103036a;
    }

    /* renamed from: b */
    public C25232c m103039b(C25232c c25232c, C25236b c25236b, C25198a c25198a) {
        String strM102908b = c25198a.m102908b("operatortype", "0");
        if ("2".equals(strM102908b)) {
            C25259r.m103261a(c25198a, "getNewUnicomPhoneNumberNotify");
        } else if ("3".equals(strM102908b)) {
            C25259r.m103261a(c25198a, "getNewTelecomPhoneNumberNotify");
        } else {
            C25259r.m103261a(c25198a, C41767e.f151484g);
        }
        C25259r.m103265b(c25198a, String.valueOf(c25236b.m103133a()));
        C25223d c25223d = new C25223d(c25232c.m103129k().mo103040a(), "1.0", c25236b.m103135c());
        c25223d.m103075c(c25198a.m102907b("userCapaid"));
        c25223d.m103076d(c25198a.m102907b("operatortype"));
        if (c25198a.m102910c("logintype") == 3 || c25198a.m102909b("isRisk", false)) {
            c25223d.m103074b(C40111a.f146203m);
        } else {
            c25223d.m103074b("authz");
        }
        C25232c c25232cM103036a = m103036a(this.f95793a, c25232c.m103124f(), "POST", c25223d);
        c25232cM103036a.m103117a(c25232c.m103126h());
        this.f95793a = null;
        return c25232cM103036a;
    }

    /* renamed from: a */
    private C25232c m103036a(String str, String str2, String str3, AbstractC25227h abstractC25227h) {
        C25232c c25232c = new C25232c(str, abstractC25227h, str3, str2);
        if (str3.equals("GET")) {
            c25232c.m103118a("Content-Type", "application/x-www-form-urlencoded");
        }
        return c25232c;
    }

    /* renamed from: a */
    public String m103038a() {
        return this.f95793a;
    }
}
