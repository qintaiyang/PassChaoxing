package cn.fly.commons.p045c;

import android.content.Context;
import cn.fly.commons.C2870m;
import cn.fly.commons.p045c.AbstractC2819h;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.ReflectHelper;

/* renamed from: cn.fly.commons.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2814c extends AbstractC2819h {
    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: b */
    public AbstractC2819h.b mo3306b() {
        Object objInvokeInstanceMethodNoThrow;
        AbstractC2819h.b bVar = new AbstractC2819h.b();
        Object systemServiceSafe = C2963DH.SyncMtd.getSystemServiceSafe(C2870m.m3590a("008Kgj<h:geglfiNf.flfe"));
        if (systemServiceSafe != null && (objInvokeInstanceMethodNoThrow = ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C2870m.m3590a("010^fmhhRkfZfk+g^ij,f)fkfe"), null, new Object[0])) != null) {
            bVar.f3218a = objInvokeInstanceMethodNoThrow.toString();
        }
        return bVar;
    }

    public C2814c(Context context) {
        super(context);
    }
}
