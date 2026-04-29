package cn.fly.commons.p078c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.p076a.C3313l;
import cn.fly.commons.p078c.AbstractC3335h;

/* renamed from: cn.fly.commons.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3329b extends AbstractC3335h {
    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: a */
    public Intent mo6595a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(C3313l.m6341a("027dEelegem(dMelel=hke3edemed7g-eeejKdgAejedgjehWkk_elekJj"), C3313l.m6341a("043d!elegem?d,elelQhkeEedemedRg<eeejLdgIejedgjeh)kkYelek_j=emgmWg:eeejOdg4ffedfm]gZekeeej*dg")));
        return intent;
    }

    public C3329b(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: a */
    public AbstractC3335h.b mo6596a(IBinder iBinder) {
        AbstractC3335h.b bVar = new AbstractC3335h.b();
        bVar.f4925a = m6615a(C3313l.m6341a("004RelQeFejed"), iBinder, C3313l.m6341a("044dNelegemTd,elelWhkeKedemedBgCeeej5dgTejedgjeh?kkIelekSjFemffgmPgBeeejBdgVffedidWefeHfk4gBek"), 2, this.f4918b);
        return bVar;
    }
}
