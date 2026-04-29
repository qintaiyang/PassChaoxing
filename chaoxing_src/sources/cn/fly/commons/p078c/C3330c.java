package cn.fly.commons.p078c;

import android.content.Context;
import cn.fly.commons.C3386m;
import cn.fly.commons.p078c.AbstractC3335h;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.ReflectHelper;

/* renamed from: cn.fly.commons.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3330c extends AbstractC3335h {
    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: b */
    public AbstractC3335h.b mo6597b() {
        Object objInvokeInstanceMethodNoThrow;
        AbstractC3335h.b bVar = new AbstractC3335h.b();
        Object systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe(C3386m.m6881a("008Kgj<h:geglfiNf.flfe"));
        if (systemServiceSafe != null && (objInvokeInstanceMethodNoThrow = ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C3386m.m6881a("010^fmhhRkfZfk+g^ij,f)fkfe"), null, new Object[0])) != null) {
            bVar.f4925a = objInvokeInstanceMethodNoThrow.toString();
        }
        return bVar;
    }

    public C3330c(Context context) {
        super(context);
    }
}
