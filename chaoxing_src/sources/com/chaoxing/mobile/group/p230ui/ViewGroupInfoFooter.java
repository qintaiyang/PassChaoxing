package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewGroupInfoFooter extends RelativeLayout {

    /* renamed from: a */
    public Context f55433a;

    /* renamed from: b */
    public View f55434b;

    /* renamed from: c */
    public int f55435c;

    /* renamed from: d */
    public RelativeLayout f55436d;

    /* renamed from: e */
    public TextView f55437e;

    /* renamed from: f */
    public RelativeLayout f55438f;

    /* renamed from: g */
    public RelativeLayout f55439g;

    /* renamed from: h */
    public RelativeLayout f55440h;

    /* renamed from: i */
    public Button f55441i;

    /* renamed from: j */
    public Group f55442j;

    /* renamed from: k */
    public View f55443k;

    /* renamed from: l */
    public TextView f55444l;

    /* renamed from: m */
    public TextView f55445m;

    /* renamed from: n */
    public InterfaceC15772g f55446n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoFooter$a */
    public class ViewOnClickListenerC15766a implements View.OnClickListener {
        public ViewOnClickListenerC15766a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoFooter$b */
    public class ViewTreeObserverOnGlobalLayoutListenerC15767b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC15767b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewGroupInfoFooter viewGroupInfoFooter = ViewGroupInfoFooter.this;
            viewGroupInfoFooter.f55435c = viewGroupInfoFooter.getHeight();
            ViewGroupInfoFooter.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoFooter$c */
    public class ViewOnClickListenerC15768c implements View.OnClickListener {
        public ViewOnClickListenerC15768c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ViewGroupInfoFooter.this.m60967m();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoFooter$d */
    public class ViewOnClickListenerC15769d implements View.OnClickListener {
        public ViewOnClickListenerC15769d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewGroupInfoFooter.this.f55446n != null) {
                ViewGroupInfoFooter.this.f55446n.mo57483a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoFooter$e */
    public class ViewOnClickListenerC15770e implements View.OnClickListener {
        public ViewOnClickListenerC15770e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewGroupInfoFooter.this.f55446n != null) {
                ViewGroupInfoFooter.this.f55446n.mo57485c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoFooter$f */
    public class ViewOnClickListenerC15771f implements View.OnClickListener {
        public ViewOnClickListenerC15771f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ViewGroupInfoFooter.this.m60967m();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoFooter$g */
    public interface InterfaceC15772g {
        /* renamed from: a */
        void mo57483a();

        /* renamed from: b */
        void mo57484b();

        /* renamed from: c */
        void mo57485c();
    }

    public ViewGroupInfoFooter(Context context) {
        super(context);
        m60960f(context);
    }

    /* renamed from: k */
    public void m60965k() {
        m60958d(false);
        this.f55439g.setVisibility(0);
    }

    /* renamed from: c */
    public final void m60957c(boolean enable) {
        if (!enable) {
            this.f55440h.setVisibility(8);
        } else {
            this.f55441i.setText(this.f55433a.getString(C8207R.string.something_xuexitong_disgroups));
            this.f55440h.setVisibility(0);
        }
    }

    /* renamed from: e */
    public final void m60959e(boolean enable) {
        if (!enable) {
            this.f55440h.setVisibility(8);
        } else {
            this.f55441i.setText(this.f55433a.getString(C8207R.string.something_xuexitong_quitgroups));
            this.f55440h.setVisibility(0);
        }
    }

    /* renamed from: f */
    public final void m60960f(Context context) {
        this.f55433a = context;
        this.f55434b = LayoutInflater.from(context).inflate(C8207R.layout.view_group_info_footer, (ViewGroup) null);
        addView(this.f55434b, new RelativeLayout.LayoutParams(-1, -2));
        m60962h(this.f55434b);
        setOnClickListener(new ViewOnClickListenerC15766a());
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC15767b());
    }

    /* renamed from: g */
    public void m60961g(Group group) {
        this.f55444l.setText(group.getMem_count() + "");
    }

    /* renamed from: h */
    public final void m60962h(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rlLoadMore);
        this.f55436d = relativeLayout;
        relativeLayout.setOnClickListener(new ViewOnClickListenerC15768c());
        this.f55436d.setVisibility(8);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvLoadMore);
        this.f55437e = textView;
        textView.setVisibility(8);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(C8207R.id.rlLoading);
        this.f55438f = relativeLayout2;
        relativeLayout2.setVisibility(8);
        RelativeLayout relativeLayout3 = (RelativeLayout) view.findViewById(C8207R.id.rlNoUserHint);
        this.f55439g = relativeLayout3;
        relativeLayout3.setVisibility(8);
        RelativeLayout relativeLayout4 = (RelativeLayout) view.findViewById(C8207R.id.rlQuitGroup);
        this.f55440h = relativeLayout4;
        relativeLayout4.setVisibility(8);
        Button button = (Button) view.findViewById(C8207R.id.btnQuitGroup);
        this.f55441i = button;
        button.setOnClickListener(new ViewOnClickListenerC15769d());
        m60959e(false);
        View viewFindViewById = view.findViewById(C8207R.id.rlGroupMember);
        this.f55443k = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f55444l = (TextView) view.findViewById(C8207R.id.tvGroupMemberCount);
        this.f55443k.setOnClickListener(new ViewOnClickListenerC15770e());
        this.f55445m = (TextView) view.findViewById(C8207R.id.tvNoUser);
    }

    /* renamed from: i */
    public void m60963i(boolean isShowAllMemView) {
        if (isShowAllMemView) {
            this.f55443k.setVisibility(0);
        } else {
            this.f55443k.setVisibility(8);
        }
    }

    /* renamed from: j */
    public void m60964j() {
        this.f55439g.setVisibility(8);
        this.f55438f.setVisibility(8);
        this.f55437e.setVisibility(0);
        this.f55436d.setVisibility(0);
        this.f55436d.setOnClickListener(new ViewOnClickListenerC15771f());
    }

    /* renamed from: m */
    public void m60967m() {
        this.f55439g.setVisibility(8);
        this.f55436d.setOnClickListener(null);
        this.f55437e.setVisibility(8);
        this.f55438f.setVisibility(0);
        this.f55436d.setVisibility(0);
        InterfaceC15772g interfaceC15772g = this.f55446n;
        if (interfaceC15772g != null) {
            interfaceC15772g.mo57484b();
        }
    }

    public void setGroupInfoFooterListener(InterfaceC15772g groupInfoFooterListener) {
        this.f55446n = groupInfoFooterListener;
    }

    public ViewGroupInfoFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        m60960f(context);
    }

    /* renamed from: d */
    public void m60958d(boolean enable) {
        m60964j();
        if (enable) {
            this.f55436d.setVisibility(0);
        } else {
            this.f55436d.setVisibility(8);
        }
    }

    /* renamed from: l */
    public void m60966l(String textHint) {
        m60965k();
        this.f55445m.setText(textHint);
    }

    public void setQuitGroupBtnState(Group group) {
        GroupAuth groupAuth = group.getGroupAuth();
        if (group.getStatus_join() == 1 && groupAuth != null && groupAuth.getDismiss() == 1) {
            m60957c(true);
        } else if (group.getStatus_join() == 1 && groupAuth != null && groupAuth.getQuit() == 1) {
            m60959e(true);
        } else {
            m60959e(false);
        }
    }

    public ViewGroupInfoFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m60960f(context);
    }
}
