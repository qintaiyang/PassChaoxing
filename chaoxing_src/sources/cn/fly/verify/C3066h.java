package cn.fly.verify;

import cn.fly.verify.util.C3107l;

/* renamed from: cn.fly.verify.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3066h {
    /* renamed from: a */
    public static AbstractC3119w m5557a(int i9, String str, String str2, int i10, Integer num, String str3, C3080u c3080u) {
        AbstractC3119w abstractC3119wM5104a;
        if (i10 == 1) {
            abstractC3119wM5104a = C3042ab.m5099d().m5104a(str, str2);
            abstractC3119wM5104a.f5093i = C3107l.m5788a(i9);
        } else {
            abstractC3119wM5104a = i9 == 1 ? C3042ab.m5099d().m5104a(str, str2) : i9 == 2 ? C3044ad.m5145d().m5150a(str, str2) : i9 == 3 ? C3043ac.m5119d().m5139a(str, str2) : null;
        }
        abstractC3119wM5104a.f5088d = i10;
        abstractC3119wM5104a.f5089e = num;
        abstractC3119wM5104a.f5090f = str3;
        abstractC3119wM5104a.m5868a(c3080u);
        C3067i.m5558a().m5568b(i9);
        return abstractC3119wM5104a;
    }
}
