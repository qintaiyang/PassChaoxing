package cn.fly.commons.p030c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.p028a.C2714l;
import cn.fly.commons.p030c.AbstractC2736h;

/* renamed from: cn.fly.commons.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2729a extends AbstractC2736h {
    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public Intent mo3024a() {
        Intent intent = new Intent(C2714l.m2750a("030dIelegemQeGgjehgjemeggjUeEem*edjFejel-fLemgefefehjfmfmeigmffgm"));
        intent.setComponent(new ComponentName(C2714l.m2750a("029d elegemNeIgjehgjemeggj=e,emfmeh0kkhg<eg=gfje2ekfdgmffgm"), C2714l.m2750a("053dTelegem!eLgjehgjemeggjFeOemfmeh[kkhgYegQgfjeKekfdgmffgmemfmeh2kkhg7eg2gfje9ekfdgmffgmfmSg-ekeeejGdg")));
        return intent;
    }

    public C2729a(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public AbstractC2736h.b mo3025a(IBinder iBinder) {
        AbstractC2736h.b bVar = new AbstractC2736h.b();
        bVar.f2976a = m3045a(C2714l.m2750a("004AelWe$ejed"), iBinder, C2714l.m2750a("047d-elegemJeUgjehgjemeggjQeZemfmehDkkhgUegRgfje2ekfdgmffgmemffgmejedgeejed5h<ff)fjg6ekfg(edg"), 3, new String[0]);
        return bVar;
    }
}
