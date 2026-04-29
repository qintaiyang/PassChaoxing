package cn.fly.commons.p030c;

import android.content.Context;
import cn.fly.commons.C2787m;
import cn.fly.commons.p030c.AbstractC2736h;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ReflectHelper;

/* renamed from: cn.fly.commons.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2731c extends AbstractC2736h {
    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: b */
    public AbstractC2736h.b mo3027b() {
        Object objInvokeInstanceMethodNoThrow;
        AbstractC2736h.b bVar = new AbstractC2736h.b();
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(C2787m.m3318a("008Kgj<h:geglfiNf.flfe"));
        if (systemServiceSafe != null && (objInvokeInstanceMethodNoThrow = ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C2787m.m3318a("010^fmhhRkfZfk+g^ij,f)fkfe"), (Object) null, new Object[0])) != null) {
            bVar.f2976a = objInvokeInstanceMethodNoThrow.toString();
        }
        return bVar;
    }

    public C2731c(Context context) {
        super(context);
    }
}
