package v20;

import a30.ApplicationC0064a;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.bean.DeviceInfo;
import com.toofifi.mobile.common.AppStatusManager;
import com.toofifi.mobile.p456ui.activity.ActivityC30642a;
import com.toofifi.mobile.p456ui.activity.MainActivityNew;
import com.toofifi.mobile.p456ui.adapter.utils.AbstractC30682b;
import com.toofifi.mobile.p456ui.adapter.utils.C30683c;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import u20.C40427g;
import u20.C40428h;
import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: v20.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DialogC40622f extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    public Activity f148168a;

    /* renamed from: b */
    public View f148169b;

    /* renamed from: c */
    public TextView f148170c;

    /* renamed from: d */
    public TextView f148171d;

    /* renamed from: e */
    public TextView f148172e;

    /* renamed from: f */
    public TextView f148173f;

    /* renamed from: g */
    public ListView f148174g;

    /* renamed from: h */
    public TextView f148175h;

    /* renamed from: i */
    public TextView f148176i;

    /* renamed from: j */
    public TextView f148177j;

    /* renamed from: k */
    public List<DeviceInfo> f148178k;

    /* renamed from: l */
    public AbstractC30682b<DeviceInfo> f148179l;

    /* renamed from: m */
    public String f148180m;

    /* renamed from: n */
    public DeviceInfo f148181n;

    /* renamed from: o */
    public ViewGroup f148182o;

    /* renamed from: p */
    public int f148183p;

    /* renamed from: q */
    public int f148184q;

    /* renamed from: r */
    public View f148185r;

    /* renamed from: s */
    public View f148186s;

    /* renamed from: t */
    public int f148187t;

    /* renamed from: u */
    public boolean f148188u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: v20.f$a */
    public class a implements AbsListView.OnScrollListener {
        public a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
            if (i11 == 0) {
                DialogC40622f dialogC40622f = DialogC40622f.this;
                dialogC40622f.f148184q = dialogC40622f.f148174g.getFirstVisiblePosition();
                View childAt = DialogC40622f.this.f148174g.getChildAt(0);
                DialogC40622f.this.f148183p = childAt != null ? childAt.getTop() : 0;
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: v20.f$b */
    public class b extends AbstractC30682b<DeviceInfo> {
        public b(Context context, List list, int i11) {
            super(context, list, i11);
        }

        @Override // com.toofifi.mobile.p456ui.adapter.utils.AbstractC30682b
        /* renamed from: a */
        public void mo5010a(C30683c c30683c, DeviceInfo deviceInfo) {
            View viewM124414c;
            int i11;
            DeviceInfo deviceInfo2 = deviceInfo;
            ((TextView) c30683c.m124414c(C30454R.id.tvIP)).setSingleLine();
            int i12 = C30454R.id.tvIP;
            String str = deviceInfo2.f116086ip;
            DeviceInfo deviceInfoM164321f = C40428h.m164321f(str);
            if (deviceInfoM164321f != null && deviceInfoM164321f.devname != null) {
                str = deviceInfoM164321f.devname + "(" + str + ")";
            }
            c30683c.m124418h(i12, str);
            if (deviceInfo2.f116086ip.equals(DialogC40622f.this.f148180m)) {
                DialogC40622f.this.f148187t = 1;
                viewM124414c = c30683c.m124414c(C30454R.id.img_ip_select);
                i11 = 0;
            } else {
                viewM124414c = c30683c.m124414c(C30454R.id.img_ip_select);
                i11 = 8;
            }
            viewM124414c.setVisibility(i11);
            c30683c.m124413b().setOnClickListener(new ViewOnClickListenerC40623g(this, deviceInfo2));
        }
    }

    public DialogC40622f(Context context) {
        this(context, C30454R.style.dialogTheme);
        this.f148168a = (Activity) context;
    }

    /* renamed from: o */
    public void m165292o() {
        String strM124451u = C30685a.m124451u(3);
        this.f148188u = false;
        C30685a.m124438h("SelectDeviceDialog", "hideWaitingView -- isNeedShowWaitingView = " + this.f148188u + " ---- " + strM124451u);
        if (this.f148182o != null) {
            this.f148170c.setText(this.f148168a.getText(C30454R.string.window_dialog_title));
            this.f148182o.setVisibility(8);
            this.f148176i.setTextColor(this.f148168a.getResources().getColor(C30454R.color.color_connecting_tips));
            this.f148177j.setTextColor(this.f148168a.getResources().getColor(C30454R.color.color_connecting_tips));
            this.f148175h.setTextColor(this.f148168a.getResources().getColor(C30454R.color.color_selectdevice_selector));
            this.f148172e.setTextColor(this.f148168a.getResources().getColor(C30454R.color.color_selectdevice_selector));
            this.f148176i.setEnabled(true);
            this.f148177j.setEnabled(true);
            this.f148175h.setEnabled(true);
            this.f148172e.setEnabled(true);
            setCancelable(true);
        }
    }

    public DialogC40622f(Context context, int i11) throws IOException {
        super(context, i11);
        this.f148178k = new ArrayList();
        this.f148183p = 0;
        this.f148184q = 0;
        this.f148185r = null;
        this.f148186s = null;
        this.f148188u = false;
        this.f148168a = (MainActivityNew) context;
        View viewInflate = View.inflate(context, C30454R.layout.dialog_select_device, null);
        this.f148169b = viewInflate;
        m165287h(viewInflate);
        setCanceledOnTouchOutside(false);
    }

    /* renamed from: f */
    public void m165285f() {
        this.f148172e.setTextColor(-16711936);
    }

    /* renamed from: g */
    public void m165286g(int i11) {
        TextView textView;
        Resources resources;
        int i12;
        List<DeviceInfo> list;
        if (this.f148179l != null && (list = this.f148178k) != null) {
            list.clear();
            this.f148179l.notifyDataSetChanged();
        }
        if (i11 == 1) {
            textView = this.f148171d;
            resources = this.f148168a.getResources();
            i12 = C30454R.string.tip_network_connecting;
        } else if (i11 == 2) {
            m165292o();
            return;
        } else {
            if (i11 != 3) {
                return;
            }
            textView = this.f148171d;
            resources = this.f148168a.getResources();
            i12 = C30454R.string.tip_disconnect_device;
        }
        textView.setText(resources.getText(i12));
    }

    /* renamed from: h */
    public final void m165287h(View view) throws IOException {
        this.f148170c = (TextView) view.findViewById(C30454R.id.dialog_title);
        this.f148171d = (TextView) view.findViewById(C30454R.id.tv_device_tip);
        this.f148172e = (TextView) view.findViewById(C30454R.id.tv_tip_click);
        this.f148173f = (TextView) view.findViewById(C30454R.id.across_ip_connect);
        this.f148174g = (ListView) view.findViewById(C30454R.id.lv_devices);
        this.f148176i = (TextView) view.findViewById(C30454R.id.dialog_cancel);
        this.f148177j = (TextView) view.findViewById(C30454R.id.dialog_ok);
        this.f148175h = (TextView) view.findViewById(C30454R.id.scan_qr_to_connect);
        this.f148182o = (ViewGroup) view.findViewById(C30454R.id.layout_waiting);
        this.f148185r = view.findViewById(C30454R.id.view_v_1);
        this.f148186s = view.findViewById(C30454R.id.view_v_2);
        if (TextUtils.isEmpty(C40428h.f147602n)) {
            this.f148180m = "";
        } else {
            this.f148180m = C40428h.f147602n;
            ApplicationC0064a.m247b().f216a.m123790g1();
        }
        int iM164311h = C40427g.m164311h();
        C30685a.m124438h("acrossip_debug", "SelectDeviceDialog findView() m_tag_mobile_dev_connect_type=" + iM164311h);
        if (iM164311h == 0) {
            this.f148185r.setVisibility(0);
            this.f148186s.setVisibility(8);
            this.f148175h.setVisibility(0);
            this.f148172e.setVisibility(0);
            this.f148173f.setVisibility(8);
        } else if (1 == iM164311h) {
            this.f148185r.setVisibility(8);
            this.f148186s.setVisibility(8);
            this.f148175h.setVisibility(8);
            this.f148172e.setVisibility(8);
            this.f148173f.setVisibility(0);
        }
        this.f148172e.setOnClickListener(this);
        this.f148173f.setOnClickListener(this);
        this.f148176i.setOnClickListener(this);
        this.f148177j.setOnClickListener(this);
        this.f148175h.setOnClickListener(this);
        this.f148175h.setVisibility(8);
        this.f148174g.setOnScrollListener(new a());
    }

    /* renamed from: i */
    public void m165288i(String str) {
        this.f148171d.setText(str);
    }

    /* renamed from: j */
    public void m165289j(List<DeviceInfo> list, String str, int i11) {
        TextView textView;
        CharSequence text;
        this.f148178k = list;
        if (list == null || list.size() < 0 || this.f148188u) {
            return;
        }
        if (!this.f148182o.isShown()) {
            if (this.f148178k.size() > 3) {
                textView = this.f148170c;
                text = ((Object) this.f148168a.getText(C30454R.string.window_dialog_title)) + "(" + this.f148178k.size() + ")";
            } else {
                textView = this.f148170c;
                text = this.f148168a.getText(C30454R.string.window_dialog_title);
            }
            textView.setText(text);
        }
        if (1 == i11) {
            this.f148180m = str;
        }
        b bVar = new b(this.f148168a, this.f148178k, C30454R.layout.item_device_list);
        this.f148179l = bVar;
        this.f148174g.setAdapter((ListAdapter) bVar);
        this.f148174g.setSelectionFromTop(this.f148184q, this.f148183p);
    }

    /* renamed from: k */
    public void m165290k(boolean z11) {
        if (!z11) {
            this.f148171d.setText(this.f148168a.getResources().getText(C30454R.string.tip_disconnect_device));
            return;
        }
        if (ApplicationC0064a.m247b().f216a != null) {
            this.f148171d.setText(this.f148168a.getResources().getText(C30454R.string.tip_network_searching));
        }
        m165292o();
    }

    /* renamed from: m */
    public void m165291m() {
        this.f148172e.setTextColor(this.f148168a.getResources().getColor(C30454R.color.color_selectdevice_selector));
    }

    /* renamed from: p */
    public void m165293p() {
        C30685a.m124438h("SelectDeviceDialog", "showWaitingView -- isNeedShowWaitingView = " + this.f148188u);
        this.f148188u = true;
        if (this.f148182o != null) {
            this.f148170c.setText(this.f148168a.getText(C30454R.string.auto_connect_title));
            this.f148182o.setVisibility(0);
            this.f148176i.setTextColor(-3355444);
            this.f148177j.setTextColor(-3355444);
            this.f148175h.setTextColor(-3355444);
            this.f148172e.setTextColor(-3355444);
            this.f148176i.setEnabled(false);
            this.f148177j.setEnabled(false);
            this.f148175h.setEnabled(false);
            this.f148172e.setEnabled(false);
            setCancelable(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i11;
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 != C30454R.id.tv_tip_click) {
            if (id2 == C30454R.id.across_ip_connect) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 4112;
                messageObtain.arg1 = 0;
                C30496d.m123640d().m123653n(messageObtain);
            } else if (id2 != C30454R.id.dialog_cancel) {
                if (id2 == C30454R.id.dialog_ok) {
                    List<DeviceInfo> list = this.f148178k;
                    if (list != null && list.size() > 0 && this.f148181n != null) {
                        ApplicationC0064a.m247b().f216a.m123790g1();
                        C30496d.m123640d().m123650k(MainActivityNew.class.hashCode(), InterfaceC40426f.f147443F, this.f148181n);
                    }
                    dismiss();
                } else if (id2 == C30454R.id.scan_qr_to_connect) {
                    if (!AppStatusManager.m123665i() && !AppStatusManager.m123664h()) {
                        if (!AppStatusManager.m123677u() && !AppStatusManager.m123676t()) {
                            if (!AppStatusManager.m123670n() && !AppStatusManager.m123669m()) {
                                if (!AppStatusManager.m123672p() && !AppStatusManager.m123671o()) {
                                    i11 = 0;
                                } else {
                                    i11 = 4;
                                }
                            } else {
                                i11 = 3;
                            }
                        } else {
                            i11 = 2;
                        }
                    } else {
                        i11 = 1;
                    }
                    if (i11 != 0) {
                        Message messageObtain2 = Message.obtain();
                        messageObtain2.what = 4100;
                        messageObtain2.arg1 = 8;
                        messageObtain2.arg2 = i11;
                        C30496d.m123640d().m123653n(messageObtain2);
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                    ApplicationC0064a.m247b().f216a.m123784d0();
                    Intent intent = new Intent();
                    intent.setClass(this.f148168a, ActivityC30642a.class);
                    intent.putExtra("autoEnlarged", true);
                    this.f148168a.startActivityForResult(intent, 0);
                }
            } else {
                dismiss();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f148169b, new LinearLayout.LayoutParams(-2, -2));
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        m165287h(this.f148169b);
    }
}
