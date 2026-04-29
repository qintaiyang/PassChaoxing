package cn.fly.commons.p031cc;

import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2759l {

    /* renamed from: a */
    public a f3000a;

    /* renamed from: cn.fly.commons.cc.l$a */
    public interface a {
        /* renamed from: a */
        Object mo3077a(String str, ArrayList<Object> arrayList);
    }

    /* renamed from: a */
    public Object m3096a(String str, ArrayList<Object> arrayList) {
        a aVar = this.f3000a;
        if (aVar == null) {
            return null;
        }
        return aVar.mo3077a(str, arrayList);
    }

    public C2759l(a aVar) {
        this.f3000a = aVar;
    }
}
