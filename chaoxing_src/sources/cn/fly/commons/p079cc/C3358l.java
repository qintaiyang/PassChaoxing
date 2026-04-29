package cn.fly.commons.p079cc;

import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3358l {

    /* renamed from: a */
    public a f4949a;

    /* renamed from: cn.fly.commons.cc.l$a */
    public interface a {
        /* renamed from: a */
        Object mo6647a(String str, ArrayList<Object> arrayList);
    }

    /* renamed from: a */
    public Object m6666a(String str, ArrayList<Object> arrayList) {
        a aVar = this.f4949a;
        if (aVar == null) {
            return null;
        }
        return aVar.mo6647a(str, arrayList);
    }

    public C3358l(a aVar) {
        this.f4949a = aVar;
    }
}
