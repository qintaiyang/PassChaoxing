package cn.fly.commons.p078c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.p076a.C3313l;
import cn.fly.commons.p078c.AbstractC3335h;

/* renamed from: cn.fly.commons.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3328a extends AbstractC3335h {
    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: a */
    public Intent mo6595a() {
        Intent intent = new Intent(C3313l.m6341a("030dIelegemQeGgjehgjemeggjUeEem*edjFejel-fLemgefefehjfmfmeigmffgm"));
        intent.setComponent(new ComponentName(C3313l.m6341a("029d elegemNeIgjehgjemeggj=e,emfmeh0kkhg<eg=gfje2ekfdgmffgm"), C3313l.m6341a("053dTelegem!eLgjehgjemeggjFeOemfmeh[kkhgYegQgfjeKekfdgmffgmemfmeh2kkhg7eg2gfje9ekfdgmffgmfmSg-ekeeejGdg")));
        return intent;
    }

    public C3328a(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: a */
    public AbstractC3335h.b mo6596a(IBinder iBinder) {
        AbstractC3335h.b bVar = new AbstractC3335h.b();
        bVar.f4925a = m6615a(C3313l.m6341a("004AelWe$ejed"), iBinder, C3313l.m6341a("047d-elegemJeUgjehgjemeggjQeZemfmehDkkhgUegRgfje2ekfdgmffgmemffgmejedgeejed5h<ff)fjg6ekfg(edg"), 3, new String[0]);
        return bVar;
    }
}
