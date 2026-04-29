package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
class LiveFilterView extends RelativeLayout {

    /* renamed from: a */
    public AdapterView<ListAdapter> f58769a;

    /* renamed from: b */
    public InterfaceC16471b f58770b;

    /* renamed from: c */
    public C16684q1 f58771c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveFilterView$a */
    public class C16470a implements AdapterView.OnItemClickListener {
        public C16470a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            LiveFilterView.this.f58771c.m64768b(position);
            LiveFilterView.this.f58771c.notifyDataSetChanged();
            if (LiveFilterView.this.f58770b != null) {
                LiveFilterView.this.f58770b.mo63789b(position);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveFilterView$b */
    public interface InterfaceC16471b {
        /* renamed from: b */
        void mo63789b(int selFilterPosition);
    }

    public LiveFilterView(Context context) {
        super(context);
    }

    public LiveFilterView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: c */
    public void m63786c(boolean isLandScape, int filterPosition) {
        if (isLandScape) {
            View.inflate(getContext(), C8207R.layout.view_filter_landscape, this);
            this.f58769a = (AdapterView) findViewById(C8207R.id.filter_listview);
            C16684q1 c16684q1 = new C16684q1(getContext(), isLandScape);
            this.f58771c = c16684q1;
            this.f58769a.setAdapter(c16684q1);
            m63787d();
            this.f58771c.m64768b(filterPosition);
            this.f58771c.notifyDataSetChanged();
            return;
        }
        View.inflate(getContext(), C8207R.layout.view_filter_portrait, this);
        this.f58769a = (AdapterView) findViewById(C8207R.id.filter_listview);
        C16684q1 c16684q12 = new C16684q1(getContext(), isLandScape);
        this.f58771c = c16684q12;
        this.f58769a.setAdapter(c16684q12);
        m63787d();
        this.f58771c.m64768b(filterPosition);
        this.f58771c.notifyDataSetChanged();
    }

    /* renamed from: d */
    public final void m63787d() {
        this.f58769a.setOnItemClickListener(null);
        this.f58769a.setOnItemClickListener(new C16470a());
    }

    /* renamed from: e */
    public void m63788e(InterfaceC16471b onLiveFilterListener) {
        this.f58770b = onLiveFilterListener;
    }

    public LiveFilterView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
}
