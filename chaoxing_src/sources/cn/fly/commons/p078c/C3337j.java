package cn.fly.commons.p078c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.C3386m;
import cn.fly.commons.p078c.AbstractC3335h;

/* renamed from: cn.fly.commons.c.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3337j extends AbstractC3335h {
    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: a */
    public Intent mo6595a() {
        Intent intent = new Intent();
        intent.setClassName(C3386m.m6881a("023eGfmfhfniffifkfnfe*hVfffk-eh?fkfehk9hQflfffkMeh"), C3386m.m6881a("039eHfmfhfniffifkfnfeKh5fffk0ehLfkfehk;hNflfffkCeh.fnhn h<fffk2ehRfkfegn>hAflfffk6eh"));
        return intent;
    }

    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: c */
    public long mo6617c() {
        return 3000L;
    }

    public C3337j(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: a */
    public AbstractC3335h.b mo6596a(IBinder iBinder) {
        String strM6881a = C3386m.m6881a("042e^fmfhfniffifkfnfePh4fffkEeh+fkfehkEh]flfffk3eh.fngghn>hWfffkPehMfkfegg)gkh3flgh(feh");
        AbstractC3335h.b bVar = new AbstractC3335h.b();
        bVar.f4925a = m6615a(C3386m.m6881a("004:fmCf+fkfe"), iBinder, strM6881a, 1, new String[0]);
        return bVar;
    }
}
