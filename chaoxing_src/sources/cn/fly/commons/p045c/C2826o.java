package cn.fly.commons.p045c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.C2871n;
import cn.fly.commons.p045c.AbstractC2819h;

/* renamed from: cn.fly.commons.c.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2826o extends AbstractC2819h {
    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public Intent mo3304a() {
        Intent intent = new Intent();
        intent.setClassName(C2871n.m3606a("035a<bibdbjdg]bObddgbe_c]chbjKbc(babhbibgbabjbaKd;bbbg;ad2bgbadgPdYbhbbbg.ad"), C2871n.m3606a("051aMbibdbjdgFbNbddgbeVcXchbj5bc=babhbibgbabjba)d<bbbgFadVbgbadgIdRbhbbbg ad'bjdj'd.bbbgRadQccbacj+dAbhbbbgWad"));
        return intent;
    }

    public C2826o(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public AbstractC2819h.b mo3305a(IBinder iBinder) {
        AbstractC2819h.b bVar = new AbstractC2819h.b();
        bVar.f3218a = m3324a(C2871n.m3606a("004Ibi5bBbgba"), iBinder, C2871n.m3606a("052a0bibdbjdgDbKbddgbeQcTchbj2bc(babhbibgbabjba2dMbbbg@adRbgbadg9d(bhbbbgZadIbjccdj%dVbbbg0adCccbacj)d6bhbbbgAad"), 1, new String[0]);
        return bVar;
    }
}
