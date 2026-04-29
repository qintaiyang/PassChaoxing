package cn.fly.commons.p030c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.C2788n;
import cn.fly.commons.p030c.AbstractC2736h;

/* renamed from: cn.fly.commons.c.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2743o extends AbstractC2736h {
    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public Intent mo3024a() {
        Intent intent = new Intent();
        intent.setClassName(C2788n.m3334a("035a<bibdbjdg]bObddgbe_c]chbjKbc(babhbibgbabjbaKd;bbbg;ad2bgbadgPdYbhbbbg.ad"), C2788n.m3334a("051aMbibdbjdgFbNbddgbeVcXchbj5bc=babhbibgbabjba)d<bbbgFadVbgbadgIdRbhbbbg ad'bjdj'd.bbbgRadQccbacj+dAbhbbbgWad"));
        return intent;
    }

    public C2743o(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public AbstractC2736h.b mo3025a(IBinder iBinder) {
        AbstractC2736h.b bVar = new AbstractC2736h.b();
        bVar.f2976a = m3045a(C2788n.m3334a("004Ibi5bBbgba"), iBinder, C2788n.m3334a("052a0bibdbjdgDbKbddgbeQcTchbj2bc(babhbibgbabjba2dMbbbg@adRbgbadg9d(bhbbbgZadIbjccdj%dVbbbg0adCccbacj)d6bhbbbgAad"), 1, new String[0]);
        return bVar;
    }
}
