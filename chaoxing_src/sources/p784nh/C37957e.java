package p784nh;

import android.content.Context;
import android.view.View;
import androidx.loader.app.LoaderManager;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.fanya.flower.ViewMoocPetal;
import com.chaoxing.mobile.fanya.flower.model.MoocMemberItem;
import com.chaoxing.mobile.fanya.flower.model.MoocStaticData;
import com.chaoxing.mobile.fanya.flower.model.MoocStaticDataItem;
import com.chaoxing.mobile.resource.flower.RatioData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p784nh.C37955c;
import p784nh.DialogC37956d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nh.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37957e {

    /* renamed from: a */
    public Context f140258a;

    /* renamed from: c */
    public C37958f f140260c;

    /* renamed from: e */
    public LoaderManager f140262e;

    /* renamed from: f */
    public c f140263f;

    /* renamed from: d */
    public C37955c f140261d = C37955c.m156340b();

    /* renamed from: b */
    public List<MoocStaticData> f140259b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.e$a */
    public class a implements C37955c.e {

        /* renamed from: a */
        public final /* synthetic */ d f140264a;

        public a(final d val$loaderListener) {
            this.f140264a = val$loaderListener;
        }

        @Override // p784nh.C37955c.e
        /* renamed from: a */
        public void mo156347a(String errorMsg) {
            d dVar = this.f140264a;
            if (dVar != null) {
                dVar.m156380a(errorMsg);
            }
        }

        @Override // p784nh.C37955c.e
        /* renamed from: b */
        public void mo156348b(List<MoocStaticData> studentFlowers) {
            if (studentFlowers != null) {
                C37957e.this.f140259b.addAll(studentFlowers);
                d dVar = this.f140264a;
                if (dVar != null) {
                    dVar.m156381b();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: nh.e$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f140266a;

        /* renamed from: b */
        public final /* synthetic */ boolean f140267b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: nh.e$b$a */
        public class a implements DialogC37956d.g {
            public a() {
            }

            @Override // p784nh.DialogC37956d.g
            /* renamed from: a */
            public void mo156370a() {
                if (C37957e.this.f140263f != null) {
                    C37957e.this.f140263f.mo34995a();
                }
            }
        }

        public b(final List val$studentFlowers, final boolean val$isTeacher) {
            this.f140266a = val$studentFlowers;
            this.f140267b = val$isTeacher;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC37956d dialogC37956d = new DialogC37956d(C37957e.this.f140258a);
            dialogC37956d.m156365n(this.f140266a, this.f140267b);
            dialogC37956d.m156368q(new a());
            dialogC37956d.show();
            C6778g.m24682d().m24683a(dialogC37956d);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.e$c */
    public interface c {
        /* renamed from: a */
        void mo34995a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.e$d */
    public interface d {
        /* renamed from: a */
        void m156380a(String errorMsg);

        /* renamed from: b */
        void m156381b();
    }

    /* renamed from: d */
    public final List<MoocStaticDataItem> m156375d(String uid) {
        List<MoocStaticData> list = this.f140259b;
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (int i11 = 0; i11 < this.f140259b.size(); i11++) {
            if (this.f140259b.get(i11).getUid().equals(uid)) {
                return this.f140259b.get(i11).getDataItems();
            }
        }
        return null;
    }

    /* renamed from: f */
    public void m156377f(List<MoocMemberItem> members, final d loaderListener) {
        this.f140261d.m156343d(this.f140258a, this.f140262e, members, new a(loaderListener));
    }

    /* renamed from: g */
    public final void m156378g(ViewMoocPetal flowerView, final List<MoocStaticDataItem> studentFlowers, final boolean isTeacher) {
        flowerView.setOnClickListener(new b(studentFlowers, isTeacher));
    }

    /* renamed from: h */
    public void m156379h(c callBack) {
        this.f140263f = callBack;
    }

    public C37957e(Context mContext, LoaderManager loaderManager) {
        this.f140258a = mContext;
        this.f140260c = C37958f.m156382a(mContext);
        this.f140262e = loaderManager;
    }

    /* renamed from: e */
    public void m156376e(ViewMoocPetal flowerView, String uid, boolean isTeacher) {
        RatioData[] ratioDataArrM156384c;
        List<MoocStaticDataItem> listM156375d = m156375d(uid);
        if (flowerView != null && listM156375d != null && (ratioDataArrM156384c = this.f140260c.m156384c(listM156375d)) != null) {
            flowerView.setVisibility(0);
            flowerView.m27570k(new float[]{ratioDataArrM156384c[0].getRatio(), ratioDataArrM156384c[1].getRatio(), ratioDataArrM156384c[2].getRatio()}, new int[]{ratioDataArrM156384c[0].getStage(), ratioDataArrM156384c[1].getStage(), ratioDataArrM156384c[2].getStage()});
            m156378g(flowerView, listM156375d, isTeacher);
        }
    }
}
