package com.chaoxing.mobile.resource.flower;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.flower.C21120c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.flower.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21125h {

    /* renamed from: a */
    public Context f77607a;

    /* renamed from: c */
    public C21121d f77609c = C21121d.m83436d();

    /* renamed from: d */
    public C21120c f77610d = C21120c.m83426a();

    /* renamed from: b */
    public List<SubFlowerData> f77608b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.h$a */
    public class a implements C21120c.d {

        /* renamed from: a */
        public final /* synthetic */ d f77611a;

        public a(final d val$loaderListener) {
            this.f77611a = val$loaderListener;
        }

        @Override // com.chaoxing.mobile.resource.flower.C21120c.d
        /* renamed from: a */
        public void mo83434a(String errorMsg) {
            d dVar = this.f77611a;
            if (dVar != null) {
                dVar.mo83487a(errorMsg);
            }
        }

        @Override // com.chaoxing.mobile.resource.flower.C21120c.d
        /* renamed from: b */
        public void mo83435b(List<SubFlowerData> subjectFlowers) {
            if (subjectFlowers == null || subjectFlowers.isEmpty()) {
                return;
            }
            C21125h.this.f77608b.addAll(subjectFlowers);
            d dVar = this.f77611a;
            if (dVar != null) {
                dVar.mo83488b(subjectFlowers);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.flower.h$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f77613a;

        public b(final String val$title) {
            this.f77613a = val$title;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C21125h.this.m83485h(this.f77613a, (SubFlowerData) v11.getTag());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.h$c */
    public interface c {
        /* renamed from: a */
        void mo83486a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.h$d */
    public interface d {
        /* renamed from: a */
        void mo83487a(String errorMsg);

        /* renamed from: b */
        void mo83488b(List<SubFlowerData> subjectFlowers);
    }

    /* renamed from: c */
    public final SubFlowerData m83480c(String itemKey) {
        List<SubFlowerData> list = this.f77608b;
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < this.f77608b.size(); i11++) {
                if (this.f77608b.get(i11).getKey().equals(itemKey)) {
                    return this.f77608b.get(i11);
                }
            }
        }
        return null;
    }

    /* renamed from: e */
    public void m83482e(LifecycleOwner owner, List<Resource> resources, final d loaderListener) {
        if (resources == null || resources.isEmpty()) {
            return;
        }
        this.f77610d.m83429d(this.f77607a, owner, "100000001", resources, new a(loaderListener));
    }

    /* renamed from: f */
    public final void m83483f(ViewSubPetal flowerView, final String title) {
        flowerView.setOnClickListener(new b(title));
    }

    /* renamed from: g */
    public void m83484g(List<SubFlowerData> flowerStaticDatas) {
        this.f77608b = flowerStaticDatas;
    }

    /* renamed from: h */
    public final void m83485h(String title, SubFlowerData flowerData) {
        DialogC21126i dialogC21126i = new DialogC21126i(this.f77607a);
        dialogC21126i.setCanceledOnTouchOutside(true);
        dialogC21126i.m83492d(title, flowerData);
        dialogC21126i.show();
        C6778g.m24682d().m24683a(dialogC21126i);
    }

    public C21125h(Context mContext) {
        this.f77607a = mContext;
    }

    /* renamed from: d */
    public void m83481d(ViewSubPetal flowerView, String key, String title, c callBack) {
        RatioData[] ratioDataArrM83442g;
        SubFlowerData subFlowerDataM83480c = m83480c(key);
        if (flowerView != null && subFlowerDataM83480c != null && (ratioDataArrM83442g = this.f77609c.m83442g(flowerView.getContext(), subFlowerDataM83480c)) != null) {
            flowerView.setVisibility(0);
            flowerView.setTag(subFlowerDataM83480c);
            flowerView.m83406k(new float[]{ratioDataArrM83442g[0].getRatio(), ratioDataArrM83442g[1].getRatio(), ratioDataArrM83442g[2].getRatio(), ratioDataArrM83442g[3].getRatio()}, new int[]{ratioDataArrM83442g[0].getStage(), ratioDataArrM83442g[1].getStage(), ratioDataArrM83442g[2].getStage(), ratioDataArrM83442g[3].getStage()});
            m83483f(flowerView, title);
            if (callBack != null) {
                callBack.mo83486a();
            }
        }
    }
}
