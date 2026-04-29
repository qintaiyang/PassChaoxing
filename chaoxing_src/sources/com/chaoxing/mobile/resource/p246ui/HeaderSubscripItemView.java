package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HeaderSubscripItemView extends RelativeLayout {

    /* renamed from: a */
    public View f78689a;

    /* renamed from: b */
    public InterfaceC21407d f78690b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.HeaderSubscripItemView$a */
    public class ViewOnClickListenerC21404a implements View.OnClickListener {
        public ViewOnClickListenerC21404a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC21407d interfaceC21407d = HeaderSubscripItemView.this.f78690b;
            if (interfaceC21407d != null) {
                interfaceC21407d.mo84478b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.HeaderSubscripItemView$b */
    public class ViewOnClickListenerC21405b implements View.OnClickListener {
        public ViewOnClickListenerC21405b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC21407d interfaceC21407d = HeaderSubscripItemView.this.f78690b;
            if (interfaceC21407d != null) {
                interfaceC21407d.mo84479c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.HeaderSubscripItemView$c */
    public class ViewOnClickListenerC21406c implements View.OnClickListener {
        public ViewOnClickListenerC21406c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC21407d interfaceC21407d = HeaderSubscripItemView.this.f78690b;
            if (interfaceC21407d != null) {
                interfaceC21407d.mo84480d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.HeaderSubscripItemView$d */
    public interface InterfaceC21407d {
        /* renamed from: a */
        void mo84477a();

        /* renamed from: b */
        void mo84478b();

        /* renamed from: c */
        void mo84479c();

        /* renamed from: d */
        void mo84480d();
    }

    public HeaderSubscripItemView(Context context) {
        this(context, null);
    }

    public HeaderSubscripItemView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m84471a() {
        this.f78689a.findViewById(C8207R.id.llContentView).setVisibility(8);
    }

    /* renamed from: b */
    public final void m84472b() {
        View viewFindViewById = this.f78689a.findViewById(C8207R.id.rlItem1);
        ((ImageView) this.f78689a.findViewById(C8207R.id.ivItem1)).setImageResource(C8207R.drawable.ic_recent_used);
        ((TextView) this.f78689a.findViewById(C8207R.id.tvItem1)).setText(getContext().getString(C8207R.string.bookCollections_RecentlyViewed));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC21404a());
    }

    /* renamed from: c */
    public final void m84473c() {
        View viewFindViewById = this.f78689a.findViewById(C8207R.id.rlItem2);
        ((ImageView) this.f78689a.findViewById(C8207R.id.ivItem2)).setImageResource(C8207R.drawable.ic_folder_download);
        ((TextView) this.f78689a.findViewById(C8207R.id.tvItem2)).setText(getContext().getString(C8207R.string.mine_header_download));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC21405b());
    }

    /* renamed from: d */
    public final void m84474d() {
        View viewFindViewById = this.f78689a.findViewById(C8207R.id.rlItem3);
        ((ImageView) this.f78689a.findViewById(C8207R.id.ivItem3)).setImageResource(C8207R.drawable.ic_folder_yunpan);
        ((TextView) this.f78689a.findViewById(C8207R.id.tvItem3)).setText(getContext().getString(C8207R.string.mine_header_clond));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC21406c());
    }

    /* renamed from: f */
    public void m84476f() {
        this.f78689a.findViewById(C8207R.id.llContentView).setVisibility(0);
    }

    public void setOnItemClickListener(InterfaceC21407d onItemClickListener) {
        this.f78690b = onItemClickListener;
    }

    public HeaderSubscripItemView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f78689a = LayoutInflater.from(context).inflate(C8207R.layout.header_item_subscript_view, (ViewGroup) this, true);
        m84475e();
    }

    /* renamed from: e */
    public final void m84475e() {
        m84472b();
        m84473c();
        m84474d();
    }
}
