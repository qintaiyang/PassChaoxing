package cn.fly.commons.p079cc;

import android.net.ConnectivityManager;
import android.net.Network;
import cn.fly.commons.p076a.C3313l;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3359m implements InterfaceC3365s<C3359m> {

    /* renamed from: a */
    private C3358l f4950a;

    /* renamed from: a */
    private ConnectivityManager.NetworkCallback m6667a() {
        return new ConnectivityManager.NetworkCallback() { // from class: cn.fly.commons.cc.m.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                super.onAvailable(network);
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(network);
                C3359m.this.f4950a.m6666a(C3313l.m6341a("011=el.f*geee;e<ej3he8ggVhg"), arrayList);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                super.onLost(network);
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(network);
                C3359m.this.f4950a.m6666a(C3313l.m6341a("0067elQf+gfelgj0j"), arrayList);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                super.onUnavailable();
            }
        };
    }

    /* renamed from: a */
    public void m6669a(C3358l c3358l) {
        this.f4950a = c3358l;
    }

    @Override // cn.fly.commons.p079cc.InterfaceC3365s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo6648a(C3359m c3359m, Class<C3359m> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if ("setHandler".equals(str) && objArr.length == 1 && (obj = objArr[0]) != null && (obj instanceof C3358l)) {
            c3359m.m6669a((C3358l) obj);
        } else {
            if (!C3313l.m6341a("0190ejUf>ej0jAfh9gj:ghelekfife1ehh(gg*edGfi").equals(str) || objArr.length != 0) {
                return false;
            }
            objArr2[0] = c3359m.m6667a();
        }
        return true;
    }
}
