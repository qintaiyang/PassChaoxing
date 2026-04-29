package ie;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import m30.C37625g;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ie.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33956b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ie.b$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ View.OnClickListener f129423a;

        public a(final View.OnClickListener val$listener) {
            this.f129423a = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!C33956b.m137114b()) {
                this.f129423a.onClick(v11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ie.b$b */
    public class b implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ AdapterView.OnItemClickListener f129424a;

        public b(final AdapterView.OnItemClickListener val$listener) {
            this.f129424a = val$listener;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (!C33956b.m137114b()) {
                this.f129424a.onItemClick(parent, view, position, id2);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ie.b$c */
    public class c implements InterfaceC37621c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC37621c f129425a;

        public c(final InterfaceC37621c val$listener) {
            this.f129425a = val$listener;
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            if (!C33956b.m137114b()) {
                this.f129425a.mo20919a(view, adapterPosition);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ie.b$d */
    public class d implements InterfaceC37623e {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC37623e f129426a;

        public d(final InterfaceC37623e val$listener) {
            this.f129426a = val$listener;
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int adapterPosition) {
            if (!C33956b.m137114b()) {
                this.f129426a.mo23861a7(menuBridge, adapterPosition);
            }
        }
    }

    /* renamed from: b */
    public static boolean m137114b() {
        return C33957c.m137119a(C33960f.f129428a + C33956b.class.getSimpleName(), 300L);
    }

    /* renamed from: c */
    public static void m137115c(View view, View.OnClickListener listener) {
        if (view == null) {
            return;
        }
        if (listener == null) {
            view.setOnClickListener(null);
        } else {
            view.setOnClickListener(new a(listener));
        }
    }

    /* renamed from: d */
    public static void m137116d(ListView view, AdapterView.OnItemClickListener listener) {
        if (view == null) {
            return;
        }
        if (listener == null) {
            view.setOnItemClickListener(null);
        }
        view.setOnItemClickListener(new b(listener));
    }

    /* renamed from: e */
    public static void m137117e(SwipeRecyclerView view, InterfaceC37621c listener) {
        if (view == null) {
            return;
        }
        if (listener == null) {
            view.setOnItemClickListener(null);
        }
        view.setOnItemClickListener(new c(listener));
    }

    /* renamed from: f */
    public static void m137118f(SwipeRecyclerView view, InterfaceC37623e listener) {
        if (view == null) {
            return;
        }
        if (listener == null) {
            view.setOnItemMenuClickListener(null);
        }
        view.setOnItemMenuClickListener(new d(listener));
    }
}
