package cn.fly.commons.p045c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.p043a.C2797l;
import cn.fly.commons.p045c.AbstractC2819h;

/* renamed from: cn.fly.commons.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2813b extends AbstractC2819h {
    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public Intent mo3304a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(C2797l.m3050a("027dEelegem(dMelel=hke3edemed7g-eeejKdgAejedgjehWkk_elekJj"), C2797l.m3050a("043d!elegem?d,elelQhkeEedemedRg<eeejLdgIejedgjeh)kkYelek_j=emgmWg:eeejOdg4ffedfm]gZekeeej*dg")));
        return intent;
    }

    public C2813b(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public AbstractC2819h.b mo3305a(IBinder iBinder) {
        AbstractC2819h.b bVar = new AbstractC2819h.b();
        bVar.f3218a = m3324a(C2797l.m3050a("004RelQeFejed"), iBinder, C2797l.m3050a("044dNelegemTd,elelWhkeKedemedBgCeeej5dgTejedgjeh?kkIelekSjFemffgmPgBeeejBdgVffedidWefeHfk4gBek"), 2, this.f3211b);
        return bVar;
    }
}
