package cn.fly.commons.p046cc;

import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2842l {

    /* renamed from: a */
    public a f3242a;

    /* renamed from: cn.fly.commons.cc.l$a */
    public interface a {
        /* renamed from: a */
        Object mo3356a(String str, ArrayList<Object> arrayList);
    }

    /* renamed from: a */
    public Object m3375a(String str, ArrayList<Object> arrayList) {
        a aVar = this.f3242a;
        if (aVar == null) {
            return null;
        }
        return aVar.mo3356a(str, arrayList);
    }

    public C2842l(a aVar) {
        this.f3242a = aVar;
    }
}
