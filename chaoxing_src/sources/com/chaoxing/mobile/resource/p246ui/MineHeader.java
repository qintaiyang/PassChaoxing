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
import com.chaoxing.mobile.main.C16970h;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MineHeader extends RelativeLayout {

    /* renamed from: a */
    public View f78732a;

    /* renamed from: b */
    public InterfaceC21421g f78733b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MineHeader$a */
    public class ViewOnClickListenerC21415a implements View.OnClickListener {
        public ViewOnClickListenerC21415a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MineHeader.this.f78733b != null) {
                MineHeader.this.f78733b.m84521g();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MineHeader$b */
    public class ViewOnClickListenerC21416b implements View.OnClickListener {
        public ViewOnClickListenerC21416b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MineHeader.this.f78733b != null) {
                MineHeader.this.f78733b.m84524j();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MineHeader$c */
    public class ViewOnClickListenerC21417c implements View.OnClickListener {
        public ViewOnClickListenerC21417c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MineHeader.this.f78733b != null) {
                MineHeader.this.f78733b.m84526l();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MineHeader$d */
    public class ViewOnClickListenerC21418d implements View.OnClickListener {
        public ViewOnClickListenerC21418d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MineHeader.this.f78733b != null) {
                MineHeader.this.f78733b.m84523i();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MineHeader$e */
    public class ViewOnClickListenerC21419e implements View.OnClickListener {
        public ViewOnClickListenerC21419e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MineHeader.this.f78733b != null) {
                MineHeader.this.f78733b.m84525k();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MineHeader$f */
    public class ViewOnClickListenerC21420f implements View.OnClickListener {
        public ViewOnClickListenerC21420f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MineHeader.this.f78733b != null) {
                MineHeader.this.f78733b.m84517c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MineHeader$g */
    public interface InterfaceC21421g {
        /* renamed from: a */
        void m84515a();

        /* renamed from: b */
        void m84516b();

        /* renamed from: c */
        void m84517c();

        /* renamed from: d */
        void m84518d();

        /* renamed from: e */
        void m84519e();

        /* renamed from: f */
        void m84520f();

        /* renamed from: g */
        void m84521g();

        /* renamed from: h */
        void m84522h();

        /* renamed from: i */
        void m84523i();

        /* renamed from: j */
        void m84524j();

        /* renamed from: k */
        void m84525k();

        /* renamed from: l */
        void m84526l();
    }

    public MineHeader(Context context) {
        this(context, null);
    }

    public MineHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private void setupItem(View contentView) {
        View viewFindViewById = contentView.findViewById(C8207R.id.item);
        ((ImageView) contentView.findViewById(C8207R.id.iv_icon)).setImageResource(C8207R.drawable.ic_collection_book_shelf);
        ((TextView) contentView.findViewById(C8207R.id.tv_label)).setText(getContext().getString(C8207R.string.mine_title_collection));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC21415a());
    }

    private void setupItem2(View contentView) {
        View viewFindViewById = contentView.findViewById(C8207R.id.item_2);
        ((ImageView) contentView.findViewById(C8207R.id.iv_icon_2)).setImageResource(C8207R.drawable.ic_collection);
        ((TextView) contentView.findViewById(C8207R.id.tv_label_2)).setText(getContext().getString(C8207R.string.mine_header_collection));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC21416b());
    }

    private void setupItem3(View contentView) {
        View viewFindViewById = contentView.findViewById(C8207R.id.item_3);
        ((ImageView) contentView.findViewById(C8207R.id.iv_icon_3)).setImageResource(C8207R.drawable.ic_collection_note);
        ((TextView) contentView.findViewById(C8207R.id.tv_label_3)).setText(getContext().getString(C8207R.string.mine_title_booknote));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC21417c());
    }

    private void setupItem5(View contentView) {
        View viewFindViewById = contentView.findViewById(C8207R.id.item_5);
        ((ImageView) contentView.findViewById(C8207R.id.iv_icon_5)).setImageResource(C8207R.drawable.ic_collection_download);
        ((TextView) contentView.findViewById(C8207R.id.tv_label_5)).setText(getContext().getString(C8207R.string.mine_header_download));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC21418d());
    }

    private void setupItem6(View contentView) {
        View viewFindViewById = contentView.findViewById(C8207R.id.item_6);
        ((ImageView) contentView.findViewById(C8207R.id.iv_icon_6)).setImageResource(C8207R.drawable.ic_collection_creation);
        ((TextView) contentView.findViewById(C8207R.id.tv_label_6)).setText("创作");
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC21419e());
    }

    private void setupItem7(View contentView) {
        View viewFindViewById = contentView.findViewById(C8207R.id.item_7);
        ((ImageView) contentView.findViewById(C8207R.id.iv_icon_7)).setImageResource(C8207R.drawable.ic_collection_cloud);
        ((TextView) contentView.findViewById(C8207R.id.tv_label_7)).setText(getContext().getString(C8207R.string.mine_header_clond));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC21420f());
    }

    /* renamed from: b */
    public void m84511b() {
        this.f78732a.findViewById(C8207R.id.content_view).setBackgroundResource(C16970h.m65785g(getContext(), C8207R.color.background));
        ((TextView) this.f78732a.findViewById(C8207R.id.tv_label)).setTextColor(C16970h.m65782d(getContext(), C8207R.color.mineHeaderTextColor));
        ((TextView) this.f78732a.findViewById(C8207R.id.tv_label_2)).setTextColor(C16970h.m65782d(getContext(), C8207R.color.mineHeaderTextColor));
        ((TextView) this.f78732a.findViewById(C8207R.id.tv_label_3)).setTextColor(C16970h.m65782d(getContext(), C8207R.color.mineHeaderTextColor));
        ((TextView) this.f78732a.findViewById(C8207R.id.tv_label_5)).setTextColor(C16970h.m65782d(getContext(), C8207R.color.mineHeaderTextColor));
        ((TextView) this.f78732a.findViewById(C8207R.id.tv_label_6)).setTextColor(C16970h.m65782d(getContext(), C8207R.color.mineHeaderTextColor));
        ((TextView) this.f78732a.findViewById(C8207R.id.tv_label_7)).setTextColor(C16970h.m65782d(getContext(), C8207R.color.mineHeaderTextColor));
        this.f78732a.findViewById(C8207R.id.view_d1).setBackgroundResource(C16970h.m65785g(getContext(), C8207R.color.mineHeaderDividerColor));
        this.f78732a.findViewById(C8207R.id.view_d2).setBackgroundResource(C16970h.m65785g(getContext(), C8207R.color.mineHeaderDividerColor));
        this.f78732a.findViewById(C8207R.id.view_d4).setBackgroundResource(C16970h.m65785g(getContext(), C8207R.color.mineHeaderDividerColor));
        this.f78732a.findViewById(C8207R.id.view_d5).setBackgroundResource(C16970h.m65785g(getContext(), C8207R.color.mineHeaderDividerColor));
        this.f78732a.findViewById(C8207R.id.view_d6).setBackgroundResource(C16970h.m65785g(getContext(), C8207R.color.mineHeaderDividerColor));
        this.f78732a.findViewById(C8207R.id.view_d8).setBackgroundResource(C16970h.m65785g(getContext(), C8207R.color.mineHeaderDividerColor));
    }

    /* renamed from: c */
    public void m84512c() {
        this.f78732a.findViewById(C8207R.id.content_view).setVisibility(8);
    }

    /* renamed from: e */
    public void m84514e() {
        this.f78732a.findViewById(C8207R.id.content_view).setVisibility(0);
    }

    public void setOnItemClickedListener(InterfaceC21421g onItemClickedListener) {
        this.f78733b = onItemClickedListener;
    }

    public MineHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.header_my_collection, (ViewGroup) this, true);
        this.f78732a = viewInflate;
        m84513d(viewInflate);
    }

    /* renamed from: d */
    public final void m84513d(View contentView) {
        setupItem(contentView);
        setupItem2(contentView);
        setupItem3(contentView);
        setupItem5(contentView);
        setupItem6(contentView);
        setupItem7(contentView);
        m84511b();
    }

    private void setupItem4(View contentView) {
    }

    private void setupItem8(View contentView) {
    }
}
