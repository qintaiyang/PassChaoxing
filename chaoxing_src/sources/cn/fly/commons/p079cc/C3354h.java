package cn.fly.commons.p079cc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3354h extends BroadcastReceiver implements InterfaceC3365s<C3354h> {

    /* renamed from: a */
    private C3358l f4947a;

    /* renamed from: a */
    public void m6664a(C3358l c3358l) {
        this.f4947a = c3358l;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f4947a != null) {
            try {
                ArrayList<Object> arrayList = new ArrayList<>(1);
                arrayList.add(intent);
                this.f4947a.m6666a("onReceive", arrayList);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // cn.fly.commons.p079cc.InterfaceC3365s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo6648a(C3354h c3354h, Class<C3354h> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if (!"setHandler".equals(str) || objArr.length != 1 || (obj = objArr[0]) == null || !(obj instanceof C3358l)) {
            return false;
        }
        c3354h.m6664a((C3358l) obj);
        return true;
    }
}
