package cn.fly.commons.p045c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.C2870m;
import cn.fly.commons.p045c.AbstractC2819h;
import com.alipay.sdk.app.PayTask;

/* renamed from: cn.fly.commons.c.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2821j extends AbstractC2819h {
    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public Intent mo3304a() {
        Intent intent = new Intent();
        intent.setClassName(C2870m.m3590a("023eGfmfhfniffifkfnfe*hVfffk-eh?fkfehk9hQflfffkMeh"), C2870m.m3590a("039eHfmfhfniffifkfnfeKh5fffk0ehLfkfehk;hNflfffkCeh.fnhn h<fffk2ehRfkfegn>hAflfffk6eh"));
        return intent;
    }

    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: c */
    public long mo3326c() {
        return PayTask.f7964j;
    }

    public C2821j(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public AbstractC2819h.b mo3305a(IBinder iBinder) {
        String strM3590a = C2870m.m3590a("042e^fmfhfniffifkfnfePh4fffkEeh+fkfehkEh]flfffk3eh.fngghn>hWfffkPehMfkfegg)gkh3flgh(feh");
        AbstractC2819h.b bVar = new AbstractC2819h.b();
        bVar.f3218a = m3324a(C2870m.m3590a("004:fmCf+fkfe"), iBinder, strM3590a, 1, new String[0]);
        return bVar;
    }
}
