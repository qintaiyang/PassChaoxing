package cn.fly.commons.p046cc;

import android.database.ContentObserver;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2840j extends ContentObserver implements InterfaceC2849s<C2840j> {

    /* renamed from: a */
    private C2842l f3241a;

    public C2840j() {
        super(null);
    }

    /* renamed from: a */
    public void m3374a(C2842l c2842l) {
        this.f3241a = c2842l;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z9) {
        if (this.f3241a != null) {
            ArrayList<Object> arrayList = new ArrayList<>(1);
            arrayList.add(Boolean.valueOf(z9));
            this.f3241a.m3375a("onChange", arrayList);
        }
    }

    @Override // cn.fly.commons.p046cc.InterfaceC2849s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3357a(C2840j c2840j, Class<C2840j> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if (!"setHandler".equals(str) || objArr.length != 1 || (obj = objArr[0]) == null || !(obj instanceof C2842l)) {
            return false;
        }
        c2840j.m3374a((C2842l) obj);
        return true;
    }
}
