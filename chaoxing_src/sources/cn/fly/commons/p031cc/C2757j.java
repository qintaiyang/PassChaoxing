package cn.fly.commons.p031cc;

import android.database.ContentObserver;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2757j extends ContentObserver implements InterfaceC2766s<C2757j> {

    /* renamed from: a */
    private C2759l f2999a;

    public C2757j() {
        super(null);
    }

    /* renamed from: a */
    public void m3095a(C2759l c2759l) {
        this.f2999a = c2759l;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        if (this.f2999a != null) {
            ArrayList<Object> arrayList = new ArrayList<>(1);
            arrayList.add(Boolean.valueOf(z));
            this.f2999a.m3096a("onChange", arrayList);
        }
    }

    @Override // cn.fly.commons.p031cc.InterfaceC2766s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3078a(C2757j c2757j, Class<C2757j> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if (!"setHandler".equals(str) || objArr.length != 1 || (obj = objArr[0]) == null || !(obj instanceof C2759l)) {
            return false;
        }
        c2757j.m3095a((C2759l) obj);
        return true;
    }
}
