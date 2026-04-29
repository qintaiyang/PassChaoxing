package cn.fly.commons.p046cc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2838h extends BroadcastReceiver implements InterfaceC2849s<C2838h> {

    /* renamed from: a */
    private C2842l f3240a;

    /* renamed from: a */
    public void m3373a(C2842l c2842l) {
        this.f3240a = c2842l;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f3240a != null) {
            try {
                ArrayList<Object> arrayList = new ArrayList<>(1);
                arrayList.add(intent);
                this.f3240a.m3375a("onReceive", arrayList);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // cn.fly.commons.p046cc.InterfaceC2849s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3357a(C2838h c2838h, Class<C2838h> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if (!"setHandler".equals(str) || objArr.length != 1 || (obj = objArr[0]) == null || !(obj instanceof C2842l)) {
            return false;
        }
        c2838h.m3373a((C2842l) obj);
        return true;
    }
}
