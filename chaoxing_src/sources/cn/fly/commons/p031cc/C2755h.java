package cn.fly.commons.p031cc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2755h extends BroadcastReceiver implements InterfaceC2766s<C2755h> {

    /* renamed from: a */
    private C2759l f2998a;

    /* renamed from: a */
    public void m3094a(C2759l c2759l) {
        this.f2998a = c2759l;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f2998a != null) {
            try {
                ArrayList<Object> arrayList = new ArrayList<>(1);
                arrayList.add(intent);
                this.f2998a.m3096a("onReceive", arrayList);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // cn.fly.commons.p031cc.InterfaceC2766s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3078a(C2755h c2755h, Class<C2755h> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if (!"setHandler".equals(str) || objArr.length != 1 || (obj = objArr[0]) == null || !(obj instanceof C2759l)) {
            return false;
        }
        c2755h.m3094a((C2759l) obj);
        return true;
    }
}
