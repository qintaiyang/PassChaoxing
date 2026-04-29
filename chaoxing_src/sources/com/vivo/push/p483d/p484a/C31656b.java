package com.vivo.push.p483d.p484a;

import android.text.TextUtils;
import com.vivo.push.p483d.C31658b;
import com.vivo.push.restructure.request.p492a.p493a.C31751a;
import com.vivo.push.restructure.request.p492a.p493a.InterfaceC31752b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.d.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31656b implements InterfaceC31752b {

    /* renamed from: a */
    public static final InterfaceC31752b.a<C31656b> f121385a = new C31657c();

    /* renamed from: b */
    private String f121386b;

    /* renamed from: c */
    private List<C31658b> f121387c;

    /* renamed from: d */
    private int f121388d;

    public C31656b(String str, List<C31658b> list, int i11) {
        new ArrayList();
        this.f121386b = str;
        this.f121388d = i11;
        this.f121387c = list;
    }

    @Override // com.vivo.push.restructure.request.p492a.p493a.InterfaceC31752b
    /* renamed from: a */
    public final void mo127771a(C31751a c31751a) {
        c31751a.m127987a(this.f121386b);
        c31751a.m127984a(this.f121388d);
        c31751a.m127988a(this.f121387c);
    }

    /* renamed from: a */
    public final List<String> m127770a() {
        ArrayList arrayList = new ArrayList();
        Iterator<C31658b> it = this.f121387c.iterator();
        while (it.hasNext()) {
            String strM127775b = it.next().m127775b();
            if (!TextUtils.isEmpty(strM127775b)) {
                arrayList.add(strM127775b);
            }
        }
        return arrayList;
    }

    public C31656b(C31751a c31751a) throws JSONException {
        this.f121387c = new ArrayList();
        this.f121386b = c31751a.m127990c();
        this.f121388d = c31751a.m127983a();
        c31751a.m127986a(C31658b.f121389a, this.f121387c);
    }
}
