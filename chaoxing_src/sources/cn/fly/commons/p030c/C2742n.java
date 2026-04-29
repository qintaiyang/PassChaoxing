package cn.fly.commons.p030c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.C2787m;
import cn.fly.commons.p030c.AbstractC2736h;

/* renamed from: cn.fly.commons.c.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2742n extends AbstractC2736h {
    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public Intent mo3024a() {
        Intent intent = new Intent(C2787m.m3318a("022!fgfkgjfifnhk8hPflfffk$ehXfnNfekOfkfmOg5fnfkfe"));
        intent.setPackage(C2787m.m3318a("011e^fmfhfnfgfkgjfifnfkfe"));
        return intent;
    }

    public C2742n(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public AbstractC2736h.b mo3025a(IBinder iBinder) {
        AbstractC2736h.b bVar = new AbstractC2736h.b();
        bVar.f2976a = m3045a(C2787m.m3318a("004DfmJf>fkfe"), iBinder, C2787m.m3318a("026e8fmfhfnfgfkgjfifnfkfefnggijhfgghnggFgkhEflgh[feh"), 3, new String[0]);
        return bVar;
    }
}
