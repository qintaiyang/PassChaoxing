package cn.fly.commons.p078c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.C3386m;
import cn.fly.commons.p078c.AbstractC3335h;

/* renamed from: cn.fly.commons.c.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3341n extends AbstractC3335h {
    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: a */
    public Intent mo6595a() {
        Intent intent = new Intent(C3386m.m6881a("022!fgfkgjfifnhk8hPflfffk$ehXfnNfekOfkfmOg5fnfkfe"));
        intent.setPackage(C3386m.m6881a("011e^fmfhfnfgfkgjfifnfkfe"));
        return intent;
    }

    public C3341n(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: a */
    public AbstractC3335h.b mo6596a(IBinder iBinder) {
        AbstractC3335h.b bVar = new AbstractC3335h.b();
        bVar.f4925a = m6615a(C3386m.m6881a("004DfmJf>fkfe"), iBinder, C3386m.m6881a("026e8fmfhfnfgfkgjfifnfkfefnggijhfgghnggFgkhEflgh[feh"), 3, new String[0]);
        return bVar;
    }
}
