package cn.fly.commons.p045c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.C2870m;
import cn.fly.commons.p045c.AbstractC2819h;

/* renamed from: cn.fly.commons.c.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2825n extends AbstractC2819h {
    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public Intent mo3304a() {
        Intent intent = new Intent(C2870m.m3590a("022!fgfkgjfifnhk8hPflfffk$ehXfnNfekOfkfmOg5fnfkfe"));
        intent.setPackage(C2870m.m3590a("011e^fmfhfnfgfkgjfifnfkfe"));
        return intent;
    }

    public C2825n(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public AbstractC2819h.b mo3305a(IBinder iBinder) {
        AbstractC2819h.b bVar = new AbstractC2819h.b();
        bVar.f3218a = m3324a(C2870m.m3590a("004DfmJf>fkfe"), iBinder, C2870m.m3590a("026e8fmfhfnfgfkgjfifnfkfefnggijhfgghnggFgkhEflgh[feh"), 3, new String[0]);
        return bVar;
    }
}
