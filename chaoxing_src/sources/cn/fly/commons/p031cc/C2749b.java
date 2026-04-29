package cn.fly.commons.p031cc;

import cn.fly.commons.BinderC2794t;
import cn.fly.commons.p028a.C2714l;
import java.util.concurrent.CountDownLatch;

/* renamed from: cn.fly.commons.cc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2749b implements InterfaceC2766s<BinderC2794t> {
    @Override // cn.fly.commons.p031cc.InterfaceC2766s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3078a(BinderC2794t binderC2794t, Class<BinderC2794t> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if (C2714l.m2750a("004JfkEgj)gm").equals(str)) {
            objArr2[0] = binderC2794t.m3381a();
        } else if (C2714l.m2750a("008*gj;gj3gfOejdi").equals(str) && objArr != null && objArr.length == 1) {
            objArr2[0] = binderC2794t.m3380a((CountDownLatch) objArr[0]);
        } else {
            if (!C2714l.m2750a("005.ejgjfm[kj").equals(str)) {
                return false;
            }
            objArr2[0] = Boolean.valueOf(binderC2794t.m3384b());
        }
        return true;
    }
}
