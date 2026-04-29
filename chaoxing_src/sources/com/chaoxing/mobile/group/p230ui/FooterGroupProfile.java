package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.ViewFlipper;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FooterGroupProfile extends RelativeLayout {

    /* renamed from: k */
    public static final int f51510k = 0;

    /* renamed from: l */
    public static final int f51511l = 1;

    /* renamed from: m */
    public static final int f51512m = 2;

    /* renamed from: n */
    public static final int f51513n = 3;

    /* renamed from: o */
    public static final String f51514o = "199315";

    /* renamed from: a */
    public Context f51515a;

    /* renamed from: b */
    public View f51516b;

    /* renamed from: c */
    public int f51517c;

    /* renamed from: d */
    public ViewFlipper f51518d;

    /* renamed from: e */
    public View f51519e;

    /* renamed from: f */
    public View f51520f;

    /* renamed from: g */
    public View f51521g;

    /* renamed from: h */
    public View f51522h;

    /* renamed from: i */
    public Button f51523i;

    /* renamed from: j */
    public InterfaceC14828d f51524j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.FooterGroupProfile$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC14825a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC14825a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FooterGroupProfile footerGroupProfile = FooterGroupProfile.this;
            footerGroupProfile.f51517c = footerGroupProfile.getHeight();
            FooterGroupProfile.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.FooterGroupProfile$b */
    public class ViewOnClickListenerC14826b implements View.OnClickListener {
        public ViewOnClickListenerC14826b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FooterGroupProfile.this.m57284g();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.FooterGroupProfile$c */
    public class ViewOnClickListenerC14827c implements View.OnClickListener {
        public ViewOnClickListenerC14827c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FooterGroupProfile.this.f51524j.mo57287c();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.FooterGroupProfile$d */
    public interface InterfaceC14828d {
        /* renamed from: b */
        void mo57286b();

        /* renamed from: c */
        void mo57287c();
    }

    public FooterGroupProfile(Context context) {
        this(context, null);
    }

    /* renamed from: g */
    public void m57284g() {
        m57285h(1);
        this.f51524j.mo57286b();
    }

    public FooterGroupProfile(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public void m57280c() {
        this.f51522h.setVisibility(8);
    }

    /* renamed from: d */
    public final void m57281d(Context context) {
        this.f51515a = context;
        this.f51516b = LayoutInflater.from(context).inflate(C8207R.layout.footer_group_profile, (ViewGroup) null);
        addView(this.f51516b, new RelativeLayout.LayoutParams(-1, -2));
        m57282e(this.f51516b);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC14825a());
    }

    /* renamed from: e */
    public final void m57282e(View view) {
        this.f51518d = (ViewFlipper) view.findViewById(C8207R.id.vfLoad);
        View viewFindViewById = view.findViewById(C8207R.id.viewLoad);
        this.f51519e = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC14826b());
        this.f51520f = view.findViewById(C8207R.id.viewLoading);
        this.f51521g = view.findViewById(C8207R.id.viewNoDataHint);
        this.f51522h = view.findViewById(C8207R.id.viewQuit);
        Button button = (Button) view.findViewById(C8207R.id.btnQuit);
        this.f51523i = button;
        button.setOnClickListener(new ViewOnClickListenerC14827c());
        this.f51522h.setVisibility(8);
    }

    /* renamed from: h */
    public void m57285h(int status) {
        this.f51518d.setVisibility(0);
        if (status == 0) {
            this.f51518d.setDisplayedChild(0);
            return;
        }
        if (status == 1) {
            this.f51518d.setDisplayedChild(1);
        } else if (status == 2) {
            this.f51518d.setDisplayedChild(2);
        } else {
            this.f51518d.setVisibility(8);
        }
    }

    public void setOptionListener(InterfaceC14828d optionListener) {
        this.f51524j = optionListener;
    }

    public FooterGroupProfile(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m57281d(context);
    }

    /* renamed from: f */
    public void m57283f(Group group, int from) {
        if (group.getGroupAuth() == null) {
            new GroupAuth();
        }
    }
}
