package com.chaoxing.mobile.login.p231ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.p231ui.SwipeMenuLayoutFix;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.login.personalInfo.UnitItem;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeMenuLayout;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PersonUnitView extends LinearLayout {

    /* renamed from: a */
    public View f59901a;

    /* renamed from: b */
    public LinearLayout f59902b;

    /* renamed from: c */
    public LinearLayout f59903c;

    /* renamed from: d */
    public View f59904d;

    /* renamed from: e */
    public TextView f59905e;

    /* renamed from: f */
    public TextView f59906f;

    /* renamed from: g */
    public View f59907g;

    /* renamed from: h */
    public TextView f59908h;

    /* renamed from: i */
    public TextView f59909i;

    /* renamed from: j */
    public TextView f59910j;

    /* renamed from: k */
    public TextView f59911k;

    /* renamed from: l */
    public SwipeMenuLayout f59912l;

    /* renamed from: m */
    public View f59913m;

    /* renamed from: n */
    public View f59914n;

    /* renamed from: o */
    public TextView f59915o;

    /* renamed from: p */
    public SwipeMenuLayoutFix f59916p;

    /* renamed from: q */
    public View.OnClickListener f59917q;

    /* renamed from: r */
    public InterfaceC16845e f59918r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.ui.PersonUnitView$a */
    public class ViewOnClickListenerC16841a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UnitItem f59919a;

        /* renamed from: b */
        public final /* synthetic */ SwipeMenuLayout f59920b;

        public ViewOnClickListenerC16841a(final UnitItem val$item, final SwipeMenuLayout val$smLayout) {
            this.f59919a = val$item;
            this.f59920b = val$smLayout;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC16845e interfaceC16845e = PersonUnitView.this.f59918r;
            if (interfaceC16845e != null) {
                interfaceC16845e.m65232b(this.f59919a);
            }
            this.f59920b.mo131388o();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.PersonUnitView$b */
    public class C16842b implements SwipeMenuLayoutFix.InterfaceC16846a {

        /* renamed from: a */
        public final /* synthetic */ SwipeMenuLayoutFix f59922a;

        @Override // com.chaoxing.mobile.login.p231ui.SwipeMenuLayoutFix.InterfaceC16846a
        public void onTouch(MotionEvent ev2) {
            if (1 == ev2.getAction() || 3 == ev2.getAction()) {
                SwipeMenuLayoutFix swipeMenuLayoutFix = PersonUnitView.this.f59916p;
                SwipeMenuLayoutFix swipeMenuLayoutFix2 = this.f59922a;
                if (swipeMenuLayoutFix != swipeMenuLayoutFix2) {
                    PersonUnitView.this.f59916p = swipeMenuLayoutFix2;
                }
            }
        }

        public C16842b(final SwipeMenuLayoutFix val$smLayout) {
            this.f59922a = val$smLayout;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.ui.PersonUnitView$c */
    public class ViewOnClickListenerC16843c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UnitItem f59924a;

        /* renamed from: b */
        public final /* synthetic */ SwipeMenuLayout f59925b;

        public ViewOnClickListenerC16843c(final UnitItem val$item, final SwipeMenuLayout val$smLayout) {
            this.f59924a = val$item;
            this.f59925b = val$smLayout;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC16845e interfaceC16845e = PersonUnitView.this.f59918r;
            if (interfaceC16845e != null) {
                interfaceC16845e.m65231a(this.f59924a);
            }
            this.f59925b.mo131388o();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.ui.PersonUnitView$d */
    public class ViewOnClickListenerC16844d implements View.OnClickListener {
        public ViewOnClickListenerC16844d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            InterfaceC16845e interfaceC16845e;
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == PersonUnitView.this.f59901a) {
                InterfaceC16845e interfaceC16845e2 = PersonUnitView.this.f59918r;
                if (interfaceC16845e2 != null) {
                    interfaceC16845e2.m65233c();
                }
            } else if (v11 == PersonUnitView.this.f59912l) {
                InterfaceC16845e interfaceC16845e3 = PersonUnitView.this.f59918r;
                if (interfaceC16845e3 != null) {
                    interfaceC16845e3.m65237g();
                }
            } else if (v11 == PersonUnitView.this.f59909i) {
                InterfaceC16845e interfaceC16845e4 = PersonUnitView.this.f59918r;
                if (interfaceC16845e4 != null) {
                    interfaceC16845e4.m65236f();
                }
            } else if (v11 == PersonUnitView.this.f59906f) {
                InterfaceC16845e interfaceC16845e5 = PersonUnitView.this.f59918r;
                if (interfaceC16845e5 != null) {
                    interfaceC16845e5.m65233c();
                }
            } else if (v11 == PersonUnitView.this.f59905e) {
                InterfaceC16845e interfaceC16845e6 = PersonUnitView.this.f59918r;
                if (interfaceC16845e6 != null) {
                    interfaceC16845e6.m65235e();
                }
            } else if (v11 == PersonUnitView.this.f59915o && (interfaceC16845e = PersonUnitView.this.f59918r) != null) {
                interfaceC16845e.m65234d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.PersonUnitView$e */
    public interface InterfaceC16845e {
        /* renamed from: a */
        void m65231a(UnitItem item);

        /* renamed from: b */
        void m65232b(UnitItem item);

        /* renamed from: c */
        void m65233c();

        /* renamed from: d */
        void m65234d();

        /* renamed from: e */
        void m65235e();

        /* renamed from: f */
        void m65236f();

        /* renamed from: g */
        void m65237g();
    }

    public PersonUnitView(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        SwipeMenuLayoutFix swipeMenuLayoutFix;
        if (2 == ev2.getAction() && (swipeMenuLayoutFix = this.f59916p) != null && swipeMenuLayoutFix.mo131385l()) {
            this.f59916p.mo131378e();
        }
        return super.dispatchTouchEvent(ev2);
    }

    /* renamed from: i */
    public final void m65226i(List<UnitItem> unitList) {
        for (int i11 = 0; i11 < unitList.size(); i11++) {
            UnitItem unitItem = unitList.get(i11);
            View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.item_person_account, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvUnitName);
            TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tvAccountID);
            View viewFindViewById = viewInflate.findViewById(C8207R.id.line);
            View viewFindViewById2 = viewInflate.findViewById(C8207R.id.delete);
            View viewFindViewById3 = viewInflate.findViewById(C8207R.id.setting);
            SwipeMenuLayoutFix swipeMenuLayoutFix = (SwipeMenuLayoutFix) viewInflate.findViewById(C8207R.id.smLayout);
            if (i11 == unitList.size() - 1 && unitList.size() == 1) {
                swipeMenuLayoutFix.setSwipeEnable(false);
            }
            if (unitItem.getFid() <= 0) {
                textView2.setVisibility(0);
                textView.setText(unitItem.getUnitname());
                textView2.setText(getResources().getString(C8207R.string.persioninfo_OrganizationID_label) + unitItem.getUname());
            } else if (C26117w.m106867s(unitItem.getUname())) {
                textView2.setVisibility(8);
                textView.setText(unitItem.getUnitname());
            } else {
                textView.setText(unitItem.getUnitname());
                textView2.setText(getResources().getString(C8207R.string.persioninfo_OrganizationID_label) + unitItem.getUname());
            }
            if (i11 == 0) {
                viewFindViewById.setVisibility(8);
            } else {
                viewFindViewById.setVisibility(0);
            }
            m65227j(viewFindViewById2, unitItem, swipeMenuLayoutFix);
            if (i11 > 0) {
                viewFindViewById3.setVisibility(0);
                m65230m(viewFindViewById3, unitItem, swipeMenuLayoutFix);
            }
            if (swipeMenuLayoutFix.m131396w()) {
                setTouchListener(swipeMenuLayoutFix);
            }
            this.f59902b.addView(viewInflate);
        }
    }

    /* renamed from: k */
    public final int m65228k(View v11) {
        v11.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return v11.getMeasuredHeight();
    }

    public PersonUnitView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private void setTouchListener(SwipeMenuLayoutFix smLayout) {
        smLayout.setListener(new C16842b(smLayout));
    }

    public int getUnitViewHeight() {
        if (this.f59901a.getVisibility() == 0) {
            return m65228k(this.f59901a);
        }
        if (this.f59907g.getVisibility() == 0) {
            return m65228k(this.f59907g);
        }
        return 0;
    }

    /* renamed from: j */
    public final void m65227j(View view, UnitItem item, SwipeMenuLayout smLayout) {
        view.setOnClickListener(new ViewOnClickListenerC16841a(item, smLayout));
    }

    /* renamed from: l */
    public final void m65229l(Context context) {
        View.inflate(context, C8207R.layout.view_person_account, this);
        View viewFindViewById = findViewById(C8207R.id.llBindUnit);
        this.f59901a = viewFindViewById;
        ((TextView) viewFindViewById.findViewById(C8207R.id.tv_label)).setText(C8207R.string.persioninfo_bind_unit);
        View viewFindViewById2 = findViewById(C8207R.id.llTrustUnit);
        this.f59907g = viewFindViewById2;
        this.f59910j = (TextView) viewFindViewById2.findViewById(C8207R.id.tvUnitName);
        this.f59911k = (TextView) this.f59907g.findViewById(C8207R.id.tvAccountID);
        this.f59908h = (TextView) this.f59907g.findViewById(C8207R.id.tvAccountIDRight);
        this.f59909i = (TextView) this.f59907g.findViewById(C8207R.id.tvAuthTip);
        this.f59913m = this.f59907g.findViewById(C8207R.id.line);
        SwipeMenuLayout swipeMenuLayout = (SwipeMenuLayout) this.f59907g.findViewById(C8207R.id.smLayout);
        this.f59912l = swipeMenuLayout;
        swipeMenuLayout.setSwipeEnable(false);
        this.f59902b = (LinearLayout) findViewById(C8207R.id.llAccountList);
        this.f59906f = (TextView) findViewById(C8207R.id.tvAddUnit);
        this.f59903c = (LinearLayout) findViewById(C8207R.id.llAccountMore);
        this.f59904d = findViewById(C8207R.id.rlMore);
        this.f59905e = (TextView) findViewById(C8207R.id.tvMore);
        this.f59914n = findViewById(C8207R.id.rlDelList);
        this.f59915o = (TextView) findViewById(C8207R.id.tvDelList);
        this.f59901a.setOnClickListener(this.f59917q);
        this.f59912l.setOnClickListener(this.f59917q);
        this.f59909i.setOnClickListener(this.f59917q);
        this.f59906f.setOnClickListener(this.f59917q);
        this.f59905e.setOnClickListener(this.f59917q);
        this.f59915o.setOnClickListener(this.f59917q);
    }

    /* renamed from: m */
    public final void m65230m(View view, UnitItem item, SwipeMenuLayout smLayout) {
        view.setOnClickListener(new ViewOnClickListenerC16843c(item, smLayout));
    }

    public void setAccountClickListener(InterfaceC16845e accountClickListener) {
        this.f59918r = accountClickListener;
    }

    public void setAccountData(UnitAccountData accountData) {
        if (accountData != null) {
            this.f59901a.setVisibility(8);
            this.f59907g.setVisibility(8);
            this.f59903c.setVisibility(8);
            this.f59904d.setVisibility(8);
            this.f59909i.setVisibility(8);
            this.f59908h.setText("");
            findViewById(C8207R.id.line).setVisibility(0);
            this.f59902b.removeAllViews();
            List<UnitItem> fids = accountData.getFids();
            if (fids == null || fids.isEmpty()) {
                setNoUnitView(accountData);
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (fids.size() > 3) {
                arrayList.addAll(fids.subList(0, 3));
                this.f59904d.setVisibility(0);
            } else {
                arrayList.addAll(fids);
            }
            m65226i(arrayList);
            this.f59903c.setVisibility(0);
            findViewById(C8207R.id.line).setVisibility(8);
        }
    }

    public void setDelUnitViewVisibility(boolean show) {
        this.f59914n.setVisibility(show ? 0 : 8);
    }

    public PersonUnitView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f59917q = new ViewOnClickListenerC16844d();
        m65229l(context);
    }

    private void setNoUnitView(UnitAccountData accountData) {
        String trustuname = accountData.getTrustuname();
        String trustunitname = accountData.getTrustunitname();
        if (C26117w.m106865q(trustuname) && C26117w.m106865q(trustunitname)) {
            this.f59901a.setVisibility(0);
            return;
        }
        if (!C26117w.m106865q(trustunitname)) {
            this.f59910j.setText(trustunitname);
        }
        if (!C26117w.m106865q(trustuname)) {
            this.f59911k.setText(getResources().getString(C8207R.string.persioninfo_OrganizationID_label) + trustuname);
        }
        this.f59908h.setText(C8207R.string.auth_status_undo);
        this.f59908h.setVisibility(0);
        this.f59909i.setVisibility(0);
        this.f59907g.setVisibility(0);
        this.f59913m.setVisibility(8);
    }
}
