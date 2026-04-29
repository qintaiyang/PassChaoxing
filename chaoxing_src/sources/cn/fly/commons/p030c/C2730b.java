package cn.fly.commons.p030c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.p028a.C2714l;
import cn.fly.commons.p030c.AbstractC2736h;

/* renamed from: cn.fly.commons.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2730b extends AbstractC2736h {
    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public Intent mo3024a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(C2714l.m2750a("027dEelegem(dMelel=hke3edemed7g-eeejKdgAejedgjehWkk_elekJj"), C2714l.m2750a("043d!elegem?d,elelQhkeEedemedRg<eeejLdgIejedgjeh)kkYelek_j=emgmWg:eeejOdg4ffedfm]gZekeeej*dg")));
        return intent;
    }

    public C2730b(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public AbstractC2736h.b mo3025a(IBinder iBinder) {
        AbstractC2736h.b bVar = new AbstractC2736h.b();
        bVar.f2976a = m3045a(C2714l.m2750a("004RelQeFejed"), iBinder, C2714l.m2750a("044dNelegemTd,elelWhkeKedemedBgCeeej5dgTejedgjeh?kkIelekSjFemffgmPgBeeejBdgVffedidWefeHfk4gBek"), 2, this.f2969b);
        return bVar;
    }
}
