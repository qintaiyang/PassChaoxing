package cn.fly.commons.p046cc;

import android.net.ConnectivityManager;
import android.net.Network;
import cn.fly.commons.p043a.C2797l;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2843m implements InterfaceC2849s<C2843m> {

    /* renamed from: a */
    private C2842l f3243a;

    /* renamed from: a */
    private ConnectivityManager.NetworkCallback m3376a() {
        return new ConnectivityManager.NetworkCallback() { // from class: cn.fly.commons.cc.m.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                super.onAvailable(network);
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(network);
                C2843m.this.f3243a.m3375a(C2797l.m3050a("011=el.f*geee;e<ej3he8ggVhg"), arrayList);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                super.onLost(network);
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(network);
                C2843m.this.f3243a.m3375a(C2797l.m3050a("0067elQf+gfelgj0j"), arrayList);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                super.onUnavailable();
            }
        };
    }

    /* renamed from: a */
    public void m3378a(C2842l c2842l) {
        this.f3243a = c2842l;
    }

    @Override // cn.fly.commons.p046cc.InterfaceC2849s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3357a(C2843m c2843m, Class<C2843m> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if ("setHandler".equals(str) && objArr.length == 1 && (obj = objArr[0]) != null && (obj instanceof C2842l)) {
            c2843m.m3378a((C2842l) obj);
        } else {
            if (!C2797l.m3050a("0190ejUf>ej0jAfh9gj:ghelekfife1ehh(gg*edGfi").equals(str) || objArr.length != 0) {
                return false;
            }
            objArr2[0] = c2843m.m3376a();
        }
        return true;
    }
}
