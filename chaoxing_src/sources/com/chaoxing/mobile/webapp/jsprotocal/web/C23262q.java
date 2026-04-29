package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.webapp.C23297t;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.subject.C23218i;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer;
import com.chaoxing.mobile.webapp.p260ui.toolbar.WebActionView;
import com.chaoxing.mobile.webapp.p260ui.toolbar.WebToolbar;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = WebAppWebViewer.f86101E)
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23262q extends AbstractC22898a {

    /* renamed from: k */
    public final String f85780k;

    /* renamed from: l */
    public final String f85781l;

    /* renamed from: m */
    public WebActionView f85782m;

    /* renamed from: n */
    public WebActionView f85783n;

    /* renamed from: o */
    public TextView f85784o;

    /* renamed from: p */
    public TextView f85785p;

    /* renamed from: q */
    public ImageView f85786q;

    /* renamed from: r */
    public ImageView f85787r;

    /* renamed from: s */
    public PopupWindow f85788s;

    /* renamed from: t */
    public Handler f85789t;

    /* renamed from: u */
    public WebToolbar f85790u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.q$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C23297t f85791a;

        /* renamed from: b */
        public final /* synthetic */ View f85792b;

        public a(final C23297t val$wai, final View val$btnOper) {
            this.f85791a = val$wai;
            this.f85792b = val$btnOper;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick(v11.hashCode() + "", 500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (this.f85791a.m93336d() != null && !this.f85791a.m93336d().isEmpty()) {
                C23262q.this.m93169Q(this.f85791a, this.f85792b);
            } else {
                C23262q.this.f84533d.m106535e(this.f85791a.m93340h());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.q$b */
    public class b implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ C23297t f85794a;

        public b(final C23297t val$wai) {
            this.f85794a = val$wai;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int position, long l11) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick(view.hashCode() + "", 500L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            C23297t c23297t = this.f85794a.m93336d().get(position);
            C23262q.this.f85788s.dismiss();
            C23262q.this.f84533d.m106535e(c23297t.m93340h());
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.q$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ImageView val$ivOper;

        public c(final ImageView val$ivOper) {
            this.val$ivOper = val$ivOper;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C26119y.m106919e0(C23262q.this.f84530a)) {
                this.val$ivOper.setEnabled(true);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.q$d */
    public class d extends BaseAdapter {

        /* renamed from: a */
        public List<C23297t> f85796a;

        public /* synthetic */ d(C23262q c23262q, List list, a aVar) {
            this(list);
        }

        public d(List<C23297t> list) {
            this.f85796a = list;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f85796a.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return this.f85796a.get(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup viewGroup) {
            if (convertView == null) {
                convertView = LayoutInflater.from(C23262q.this.f84530a).inflate(C8207R.layout.group_popupwindow_item, (ViewGroup) null);
            }
            ((TextView) convertView.findViewById(C8207R.id.home_tv)).setText(this.f85796a.get(position).m93341i());
            return convertView;
        }
    }

    public C23262q(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85780k = "origin";
        this.f85781l = "chapters";
        this.f85789t = new Handler(Looper.getMainLooper());
    }

    /* renamed from: N */
    public final void m93166N(final C23297t wai, final View btnOper, TextView tvOper, ImageView ivOper) {
        btnOper.setVisibility(0);
        if (!C6782k.m24737l(wai.m93341i())) {
            tvOper.setVisibility(0);
            ivOper.setVisibility(8);
            tvOper.setText(wai.m93341i());
            tvOper.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else if (C26117w.m106867s(wai.m93338f())) {
            btnOper.setVisibility(8);
            ivOper.setImageResource(C8207R.drawable.icon_default_webapp);
        } else {
            ivOper.setVisibility(0);
            tvOper.setVisibility(8);
            m93168P(wai, ivOper);
        }
        btnOper.setOnClickListener(null);
        if (C6782k.m24737l(wai.m93340h()) && (wai.m93336d() == null || wai.m93336d().isEmpty())) {
            return;
        }
        btnOper.setOnClickListener(new a(wai, btnOper));
    }

    /* renamed from: M */
    public final void m93165M(final C23297t wai) {
        View viewInflate = LayoutInflater.from(this.f84530a).inflate(C8207R.layout.pw_custom_menu_js_protocal, (ViewGroup) null);
        this.f85788s = new PopupWindow(viewInflate, (int) C6514d.m23592a(this.f84530a, 108.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new d(this, wai.m93336d(), null));
        listView.setOnItemClickListener(new b(wai));
        this.f85788s.setBackgroundDrawable(new BitmapDrawable());
        if (wai.m93339g() == 0) {
            this.f85788s.setBackgroundDrawable(m91909j().getResources().getDrawable(C25727R.drawable.bg_pw_menu2));
        } else {
            this.f85788s.setBackgroundDrawable(m91909j().getResources().getDrawable(C25727R.drawable.bg_popup_mid));
        }
        this.f85788s.setOutsideTouchable(true);
        this.f85788s.setFocusable(true);
    }

    /* renamed from: P */
    public final void m93168P(final C23297t wai, final ImageView ivOper) {
        String str;
        try {
            if (ivOper.isEnabled()) {
                int iM93343k = wai.m93343k();
                int iM93337e = wai.m93337e();
                if (iM93343k == 0) {
                    iM93343k = 24;
                }
                if (iM93337e == 0) {
                    iM93337e = 24;
                }
                int iM23592a = (int) C6514d.m23592a(this.f84530a, iM93343k + 12);
                int iMin = (int) Math.min(C6514d.m23592a(this.f84530a, 48.0f), C6514d.m23592a(this.f84530a, iM93337e + 16));
                wai.m93349q(iM23592a);
                wai.m93345m(iMin);
                if (wai.m93338f().contains("origin")) {
                    wai.m93346n(wai.m93338f().replace("origin", iM23592a + "_" + iMin));
                } else if (!wai.m93338f().startsWith("http://") && wai.m93338f().contains("chapters")) {
                    if (C23218i.f85665p) {
                        int iIndexOf = wai.m93338f().indexOf("chapters");
                        str = "file://" + new File(C12046d.m46427b(m91909j()).getDirectory(), wai.m93338f().substring(iIndexOf > 0 ? iIndexOf + 8 : 0)).getAbsolutePath();
                    } else {
                        str = "file://" + new File(C12046d.m46429d(m91909j()).getDirectory(), wai.m93338f()).getAbsolutePath();
                    }
                    wai.m93346n(str);
                }
                ViewGroup.LayoutParams layoutParams = ivOper.getLayoutParams();
                layoutParams.width = iM23592a;
                layoutParams.height = iMin;
                ivOper.setLayoutParams(layoutParams);
                if (C26119y.m106919e0(this.f84530a)) {
                    return;
                }
                ivOper.setEnabled(false);
                C26119y.m106942q(this.f84530a, wai.m93338f(), ivOper, 0);
                this.f85789t.postDelayed(new c(ivOper), 200L);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: O */
    public void m93167O(String value) {
        C23297t c23297tM93333b = C23297t.m93333b(value);
        if (c23297tM93333b != null) {
            if (c23297tM93333b.m93339g() == 0) {
                if (c23297tM93333b.m93342j() == 0) {
                    this.f85782m.setVisibility(8);
                } else {
                    m93166N(c23297tM93333b, this.f85782m, this.f85784o, this.f85786q);
                }
            } else if (c23297tM93333b.m93339g() == 1) {
                if (c23297tM93333b.m93342j() == 0) {
                    this.f85783n.setVisibility(8);
                } else {
                    m93166N(c23297tM93333b, this.f85783n, this.f85785p, this.f85787r);
                }
            }
            WebToolbar webToolbar = this.f85790u;
            if (webToolbar != null) {
                webToolbar.m93646j();
            }
        }
    }

    /* renamed from: Q */
    public final void m93169Q(C23297t wai, View btnOper) {
        m93165M(wai);
        this.f85788s.showAsDropDown(btnOper, (int) C6514d.m23592a(this.f84530a, -4.0f), (int) C6514d.m23592a(this.f84530a, -6.0f), 53);
        C6778g.m24682d().m24684b(this.f85788s);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93167O(value);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: y */
    public void mo91920y(View rootView) {
        super.mo91920y(rootView);
        WebToolbar webToolbar = (WebToolbar) rootView.findViewById(C25727R.id.web_view_fragment_toolbar);
        this.f85790u = webToolbar;
        WebActionView rightWebAction2 = webToolbar.getRightWebAction2();
        this.f85782m = rightWebAction2;
        this.f85786q = rightWebAction2.m93634a();
        this.f85784o = this.f85782m.m93638e();
        WebActionView rightWebAction = this.f85790u.getRightWebAction();
        this.f85783n = rightWebAction;
        this.f85787r = rightWebAction.m93634a();
        this.f85785p = this.f85783n.m93638e();
    }

    public C23262q(Activity activity, View rootView, WebClient webClient, WebAppViewerFragment webAppViewerFragment) {
        super(activity, webClient);
        this.f85780k = "origin";
        this.f85781l = "chapters";
        this.f85789t = new Handler(Looper.getMainLooper());
        WebToolbar webToolbar = (WebToolbar) rootView.findViewById(C25727R.id.web_view_fragment_toolbar);
        this.f85790u = webToolbar;
        WebActionView rightWebAction2 = webToolbar.getRightWebAction2();
        this.f85782m = rightWebAction2;
        this.f85786q = rightWebAction2.m93634a();
        this.f85784o = this.f85782m.m93638e();
        WebActionView rightWebAction = this.f85790u.getRightWebAction();
        this.f85783n = rightWebAction;
        this.f85787r = rightWebAction.m93634a();
        this.f85785p = this.f85783n.m93638e();
        this.f84530a = activity;
    }
}
