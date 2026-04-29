package cn.fly.verify;

import cn.fly.verify.util.C3623l;

/* renamed from: cn.fly.verify.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3582h {
    /* renamed from: a */
    public static AbstractC3635w m8848a(int i11, String str, String str2, int i12, Integer num, String str3, C3596u c3596u) {
        AbstractC3635w abstractC3635wM8395a;
        if (i12 == 1) {
            abstractC3635wM8395a = C3558ab.m8390d().m8395a(str, str2);
            abstractC3635wM8395a.f6800i = C3623l.m9079a(i11);
        } else {
            abstractC3635wM8395a = i11 == 1 ? C3558ab.m8390d().m8395a(str, str2) : i11 == 2 ? C3560ad.m8436d().m8441a(str, str2) : i11 == 3 ? C3559ac.m8410d().m8430a(str, str2) : null;
        }
        abstractC3635wM8395a.f6795d = i12;
        abstractC3635wM8395a.f6796e = num;
        abstractC3635wM8395a.f6797f = str3;
        abstractC3635wM8395a.m9159a(c3596u);
        C3583i.m8849a().m8859b(i11);
        return abstractC3635wM8395a;
    }
}
