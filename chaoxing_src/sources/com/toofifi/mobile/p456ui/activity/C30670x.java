package com.toofifi.mobile.p456ui.activity;

import android.content.Context;
import com.chaoxing.mobile.clouddisk.p219ui.CategoryDocumentsListActivity;
import com.toofifi.mobile.utils.C30692h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import t20.C40134e;
import t20.C40135f;
import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.activity.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30670x extends Thread {

    /* renamed from: a */
    final /* synthetic */ Context f117287a;

    /* renamed from: a */
    final /* synthetic */ ServerScreenNewActivity f117288a;

    public C30670x(ServerScreenNewActivity serverScreenNewActivity, Context context) {
        this.f117288a = serverScreenNewActivity;
        this.f117287a = context;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        List<C40134e> listM124487f = C30692h.m124487f(this.f117287a);
        if (listM124487f != null && listM124487f.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < listM124487f.size(); i11++) {
                C40135f c40135f = new C40135f();
                c40135f.f146275c = listM124487f.get(i11).f146268a;
                c40135f.f146277e = listM124487f.get(i11).f146272e;
                c40135f.f146279g = listM124487f.get(i11).f146271d;
                c40135f.f146278f = listM124487f.get(i11).f146270c;
                c40135f.f146273a = 4;
                c40135f.f146274b = listM124487f.get(i11).f146269b;
                arrayList.add(c40135f);
            }
            if (this.f117288a.f117162k1 == null) {
                this.f117288a.f117162k1 = new HashMap();
            }
            this.f117288a.f117162k1.put(CategoryDocumentsListActivity.f35263u, arrayList);
        }
        this.f117288a.f117175s1.sendEmptyMessage(InterfaceC40426f.f147500h0);
    }
}
