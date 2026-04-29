package cn.fly.commons.p079cc;

import cn.fly.commons.BinderC3393t;
import cn.fly.commons.p076a.C3313l;
import java.util.concurrent.CountDownLatch;

/* renamed from: cn.fly.commons.cc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3348b implements InterfaceC3365s<BinderC3393t> {
    @Override // cn.fly.commons.p079cc.InterfaceC3365s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo6648a(BinderC3393t binderC3393t, Class<BinderC3393t> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if (C3313l.m6341a("004JfkEgj)gm").equals(str)) {
            objArr2[0] = binderC3393t.m6943a();
        } else if (C3313l.m6341a("008*gj;gj3gfOejdi").equals(str) && objArr != null && objArr.length == 1) {
            objArr2[0] = binderC3393t.m6942a((CountDownLatch) objArr[0]);
        } else {
            if (!C3313l.m6341a("005.ejgjfm[kj").equals(str)) {
                return false;
            }
            objArr2[0] = Boolean.valueOf(binderC3393t.m6946b());
        }
        return true;
    }
}
