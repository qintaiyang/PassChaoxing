package cn.fly.commons.p079cc;

import android.database.ContentObserver;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3356j extends ContentObserver implements InterfaceC3365s<C3356j> {

    /* renamed from: a */
    private C3358l f4948a;

    public C3356j() {
        super(null);
    }

    /* renamed from: a */
    public void m6665a(C3358l c3358l) {
        this.f4948a = c3358l;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z11) {
        if (this.f4948a != null) {
            ArrayList<Object> arrayList = new ArrayList<>(1);
            arrayList.add(Boolean.valueOf(z11));
            this.f4948a.m6666a("onChange", arrayList);
        }
    }

    @Override // cn.fly.commons.p079cc.InterfaceC3365s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo6648a(C3356j c3356j, Class<C3356j> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if (!"setHandler".equals(str) || objArr.length != 1 || (obj = objArr[0]) == null || !(obj instanceof C3358l)) {
            return false;
        }
        c3356j.m6665a((C3358l) obj);
        return true;
    }
}
