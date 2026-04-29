package cn.fly.commons.p046cc;

import cn.fly.commons.BinderC2877t;
import cn.fly.commons.p043a.C2797l;
import java.util.concurrent.CountDownLatch;

/* renamed from: cn.fly.commons.cc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2832b implements InterfaceC2849s<BinderC2877t> {
    @Override // cn.fly.commons.p046cc.InterfaceC2849s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3357a(BinderC2877t binderC2877t, Class<BinderC2877t> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if (C2797l.m3050a("004JfkEgj)gm").equals(str)) {
            objArr2[0] = binderC2877t.m3652a();
        } else if (C2797l.m3050a("008*gj;gj3gfOejdi").equals(str) && objArr != null && objArr.length == 1) {
            objArr2[0] = binderC2877t.m3651a((CountDownLatch) objArr[0]);
        } else {
            if (!C2797l.m3050a("005.ejgjfm[kj").equals(str)) {
                return false;
            }
            objArr2[0] = Boolean.valueOf(binderC2877t.m3655b());
        }
        return true;
    }
}
