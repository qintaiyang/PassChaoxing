package cn.fly.commons.p031cc;

import android.net.ConnectivityManager;
import android.net.Network;
import cn.fly.commons.p028a.C2714l;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2760m implements InterfaceC2766s<C2760m> {

    /* renamed from: a */
    private C2759l f3001a;

    /* renamed from: a */
    private ConnectivityManager.NetworkCallback m3097a() {
        return new ConnectivityManager.NetworkCallback() { // from class: cn.fly.commons.cc.m.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                super.onAvailable(network);
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(network);
                C2760m.this.f3001a.m3096a(C2714l.m2750a("011=el.f*geee;e<ej3he8ggVhg"), arrayList);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                super.onLost(network);
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(network);
                C2760m.this.f3001a.m3096a(C2714l.m2750a("0067elQf+gfelgj0j"), arrayList);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                super.onUnavailable();
            }
        };
    }

    /* renamed from: a */
    public void m3099a(C2759l c2759l) {
        this.f3001a = c2759l;
    }

    @Override // cn.fly.commons.p031cc.InterfaceC2766s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3078a(C2760m c2760m, Class<C2760m> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if ("setHandler".equals(str) && objArr.length == 1 && (obj = objArr[0]) != null && (obj instanceof C2759l)) {
            c2760m.m3099a((C2759l) obj);
        } else {
            if (!C2714l.m2750a("0190ejUf>ej0jAfh9gj:ghelekfife1ehh(gg*edGfi").equals(str) || objArr.length != 0) {
                return false;
            }
            objArr2[0] = c2760m.m3097a();
        }
        return true;
    }
}
