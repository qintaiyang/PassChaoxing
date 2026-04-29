package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import ax.C2815a;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.EmptyObserver;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1063wv.C41243d;
import p748lo.C37487b0;
import p748lo.C37495f0;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SORT_COMMON_USE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23162d extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.d$a */
    public class a implements InterfaceC39210l<CallData<List<Resource>>, List<Resource>> {
        public a() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Resource> invoke(CallData<List<Resource>> input) {
            if (input != null) {
                return input.getData();
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.d$b */
    public class b implements InterfaceC40731c<List<Resource>> {

        /* renamed from: a */
        public final /* synthetic */ String f85541a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.d$b$a */
        public class a extends C2815a<List<Resource>> {
            public a() {
            }
        }

        public b(final String val$json) {
            this.f85541a = val$json;
        }

        /* renamed from: a */
        public List<Resource> m92942a() throws Throwable {
            List<Resource> list;
            NBSRunnableInstrumentation.preRunMethod(this);
            Context applicationContext = C23162d.this.f84530a.getApplicationContext();
            String strOptString = new JSONObject(this.f85541a).optString("data");
            List<Resource> list2 = null;
            if (C33960f.m137139o(strOptString)) {
                list = (List) C41243d.m166798a().m107936s(strOptString, new a().m2969g());
            } else {
                list = null;
            }
            boolean zM154279X = false;
            if (list != null && !list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator<Resource> it = list.iterator();
                while (it.hasNext()) {
                    Resource next = it.next();
                    if (next.getTopsign() >= 1 && next.getSpeTop() == 1) {
                        arrayList.add(next);
                        it.remove();
                    } else if (next.getTopsign() <= 0) {
                        it.remove();
                    }
                }
                list.addAll(0, arrayList);
                if (!list.isEmpty()) {
                    zM154279X = C37487b0.m154230T().m154279X(applicationContext, list);
                }
            }
            if (zM154279X) {
                list2 = list;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return list2;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ List<Resource> doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Resource> listM92942a = m92942a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM92942a;
        }
    }

    /* renamed from: I */
    public static void m92939I(List<Resource> resourceList) {
        if (resourceList != null) {
            C37495f0.m154285o().m154287B(resourceList).observeForever(new EmptyObserver());
        }
    }

    /* renamed from: J */
    public final LiveData<List<Resource>> m92940J(String json) {
        return Transformations.map(C40729a.m165577c(new b(json)).execute(), new a());
    }

    public C23162d(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public static /* synthetic */ void m92937G(C23162d c23162d, List list) {
        int i11;
        c23162d.getClass();
        m92939I(list);
        try {
            JSONObject jSONObject = new JSONObject();
            if (list != null) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            jSONObject.put("result", i11);
            c23162d.m91916q(jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C33960f.m137127c(value)) {
            return;
        }
        m92940J(value).observe(m91910k(), new Observer() { // from class: com.chaoxing.mobile.webapp.jsprotocal.resource.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C23162d.m92937G(this.f85539a, (List) obj);
            }
        });
    }
}
