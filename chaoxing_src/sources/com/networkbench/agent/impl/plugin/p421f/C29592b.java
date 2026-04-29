package com.networkbench.agent.impl.plugin.p421f;

import android.content.Context;
import com.networkbench.agent.impl.crash.C29223c;
import com.networkbench.agent.impl.crash.C29230j;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.plugin.EnumC29586e;
import com.networkbench.com.google.gson.JsonArray;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29592b extends AbstractC29599i {

    /* renamed from: a */
    public static final String f111746a = "crashSceneInfo";

    /* renamed from: g */
    private C29230j f111747g;

    /* renamed from: h */
    private C29223c f111748h;

    public C29592b(C29223c c29223c, Context context) {
        super(EnumC29586e.after_crash);
        this.f111748h = c29223c;
        this.f111747g = new C29230j(context, f111746a);
    }

    /* renamed from: b */
    public void m119050b() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC29614h abstractC29614h : this.f111764b) {
            if (abstractC29614h.f111860l) {
                if (abstractC29614h.f111857i.m117729a()) {
                    AbstractC29599i.f111763d.mo117454a("crash add extension data: key:" + abstractC29614h.f111857i.f110517e + ", pluginClassName:" + abstractC29614h.getClass().getName());
                    this.f111748h.m117342d().put(abstractC29614h.f111857i.f110517e, C29596f.m119053a(abstractC29614h));
                } else {
                    arrayList.add(abstractC29614h);
                }
            }
        }
        if (arrayList.size() > 0) {
            JsonArray jsonArray = new JsonArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jsonArray.add(((AbstractC29614h) it.next()).asJson());
            }
            AbstractC29599i.f111763d.mo117454a("crash add independence data into:" + jsonArray.toString());
            this.f111747g.mo117377a(String.valueOf(System.currentTimeMillis()), jsonArray.toString());
        }
    }

    @Override // com.networkbench.agent.impl.plugin.p421f.AbstractC29599i
    /* renamed from: a */
    public void mo119049a() {
    }
}
