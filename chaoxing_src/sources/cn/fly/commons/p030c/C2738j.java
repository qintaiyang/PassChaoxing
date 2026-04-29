package cn.fly.commons.p030c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.C2787m;
import cn.fly.commons.p030c.AbstractC2736h;

/* renamed from: cn.fly.commons.c.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2738j extends AbstractC2736h {
    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public Intent mo3024a() {
        Intent intent = new Intent();
        intent.setClassName(C2787m.m3318a("023eGfmfhfniffifkfnfe*hVfffk-eh?fkfehk9hQflfffkMeh"), C2787m.m3318a("039eHfmfhfniffifkfnfeKh5fffk0ehLfkfehk;hNflfffkCeh.fnhn h<fffk2ehRfkfegn>hAflfffk6eh"));
        return intent;
    }

    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: c */
    public long mo3047c() {
        return 3000L;
    }

    public C2738j(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public AbstractC2736h.b mo3025a(IBinder iBinder) {
        String strM3318a = C2787m.m3318a("042e^fmfhfniffifkfnfePh4fffkEeh+fkfehkEh]flfffk3eh.fngghn>hWfffkPehMfkfegg)gkh3flgh(feh");
        AbstractC2736h.b bVar = new AbstractC2736h.b();
        bVar.f2976a = m3045a(C2787m.m3318a("004:fmCf+fkfe"), iBinder, strM3318a, 1, new String[0]);
        return bVar;
    }
}
