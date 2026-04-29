package cn.fly.commons.p045c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.p043a.C2797l;
import cn.fly.commons.p045c.AbstractC2819h;

/* renamed from: cn.fly.commons.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2812a extends AbstractC2819h {
    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public Intent mo3304a() {
        Intent intent = new Intent(C2797l.m3050a("030dIelegemQeGgjehgjemeggjUeEem*edjFejel-fLemgefefehjfmfmeigmffgm"));
        intent.setComponent(new ComponentName(C2797l.m3050a("029d elegemNeIgjehgjemeggj=e,emfmeh0kkhg<eg=gfje2ekfdgmffgm"), C2797l.m3050a("053dTelegem!eLgjehgjemeggjFeOemfmeh[kkhgYegQgfjeKekfdgmffgmemfmeh2kkhg7eg2gfje9ekfdgmffgmfmSg-ekeeejGdg")));
        return intent;
    }

    public C2812a(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public AbstractC2819h.b mo3305a(IBinder iBinder) {
        AbstractC2819h.b bVar = new AbstractC2819h.b();
        bVar.f3218a = m3324a(C2797l.m3050a("004AelWe$ejed"), iBinder, C2797l.m3050a("047d-elegemJeUgjehgjemeggjQeZemfmehDkkhgUegRgfje2ekfdgmffgmemffgmejedgeejed5h<ff)fjg6ekfg(edg"), 3, new String[0]);
        return bVar;
    }
}
