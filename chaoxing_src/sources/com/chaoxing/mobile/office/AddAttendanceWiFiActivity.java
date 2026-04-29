package com.chaoxing.mobile.office;

import android.content.Intent;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.WiFiListAdapter;
import com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse;
import com.chaoxing.mobile.office.apiresponse.WiFiListBeanResponse;
import com.chaoxing.mobile.office.bean.WiFiBean;
import com.chaoxing.mobile.office.bean.WiFiMacBean;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20124q0;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.viewmodel.AddAttendanceWiFiViewModel;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import io.reactivex.disposables.C34339a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1063wv.C41243d;
import p20.C38876c;
import p584ft.C33154n;
import pk.C39002a2;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AddAttendanceWiFiActivity extends NetWorkDetectionActivity {

    /* renamed from: s */
    public static final String f72737s = "AddAttendanceWiFiActivity";

    /* renamed from: t */
    public static final int f72738t = 1;

    /* renamed from: b */
    public SwipeRecyclerView f72739b;

    /* renamed from: c */
    public WiFiListAdapter f72740c;

    /* renamed from: g */
    public LinearLayout f72744g;

    /* renamed from: h */
    public View f72745h;

    /* renamed from: i */
    public TextView f72746i;

    /* renamed from: j */
    public TextView f72747j;

    /* renamed from: k */
    public SwipeRefreshLayout f72748k;

    /* renamed from: m */
    public TextView f72750m;

    /* renamed from: n */
    public AddAttendanceWiFiViewModel f72751n;

    /* renamed from: p */
    public C38876c f72753p;

    /* renamed from: d */
    public final List<WiFiBean> f72741d = new ArrayList();

    /* renamed from: e */
    public final List<WiFiMacBean> f72742e = new ArrayList();

    /* renamed from: f */
    public List<ScanResult> f72743f = new ArrayList();

    /* renamed from: l */
    public boolean f72749l = false;

    /* renamed from: o */
    public boolean f72752o = true;

    /* renamed from: q */
    public final C34339a f72754q = new C34339a();

    /* renamed from: r */
    public final C20124q0.c f72755r = new C20124q0.c() { // from class: com.chaoxing.mobile.office.r
        @Override // com.chaoxing.mobile.office.utils.C20124q0.c
        /* renamed from: a */
        public final void mo79079a(boolean z11) {
            this.f73639a.m77949I5();
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.AddAttendanceWiFiActivity$a */
    public class C19773a extends ClickableSpan {
        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setUnderlineText(false);
        }

        public C19773a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            AddAttendanceWiFiActivity.this.m77967z5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.AddAttendanceWiFiActivity$b */
    public class C19774b extends ClickableSpan {
        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setUnderlineText(false);
        }

        public C19774b() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            AddAttendanceWiFiActivity.this.m77933O5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: A5 */
    private void m77929A5() {
        this.f72744g.setVisibility(0);
        this.f72747j.setVisibility(8);
        this.f72739b.setVisibility(8);
        this.f72746i.setVisibility(8);
    }

    /* renamed from: G5 */
    private void m77931G5() {
        if (this.f72740c.getItemCount() > 0) {
            this.f72739b.setVisibility(0);
            this.f72750m.setVisibility(8);
            this.f72750m.setText(getString(C8207R.string.try_get_near_wifi));
        } else {
            this.f72739b.setVisibility(4);
            this.f72750m.setVisibility(0);
            this.f72750m.setText(getString(C8207R.string.try_get_near_wifi));
        }
        this.f72740c.notifyDataSetChanged();
        this.f72748k.setRefreshing(false);
        this.f72749l = false;
        this.f72745h.setVisibility(8);
        this.f72752o = false;
    }

    /* renamed from: H5 */
    private void m77932H5() {
        this.f72751n.m79566e().observe(this, new Observer() { // from class: com.chaoxing.mobile.office.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AddAttendanceWiFiActivity.m77937i5(this.f73628a, (C32518b) obj);
            }
        });
        this.f72751n.m79565d().observe(this, new Observer() { // from class: com.chaoxing.mobile.office.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AddAttendanceWiFiActivity.m77935g5(this.f73633a, (C32518b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O5 */
    public void m77933O5() {
        C38876c c38876c = new C38876c(this);
        this.f72753p = c38876c;
        this.f72754q.mo137940c(c38876c.m158744r("android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.office.t
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                this.f73650a.m77962Y5();
            }
        }));
    }

    /* renamed from: V5 */
    private void m77934V5() {
        this.f72744g.setVisibility(8);
        this.f72747j.setVisibility(0);
        this.f72739b.setVisibility(0);
        this.f72746i.setVisibility(0);
    }

    /* renamed from: h5 */
    public static /* synthetic */ void m77936h5(AddAttendanceWiFiActivity addAttendanceWiFiActivity, int i11) {
        WiFiBean wiFiBean = addAttendanceWiFiActivity.f72741d.get(i11);
        if (wiFiBean.getSelect()) {
            addAttendanceWiFiActivity.m77954R5(wiFiBean);
            addAttendanceWiFiActivity.f72741d.get(i11).setSelect(false);
        } else {
            WiFiMacBean wiFiMacBean = new WiFiMacBean();
            wiFiMacBean.setMac(wiFiBean.getWifiMacAddress());
            wiFiMacBean.setWifi(wiFiBean.getWifiName());
            addAttendanceWiFiActivity.m77953P5(wiFiMacBean);
            addAttendanceWiFiActivity.f72741d.get(i11).setSelect(true);
        }
        addAttendanceWiFiActivity.f72740c.notifyDataSetChanged();
    }

    private void initView() {
        this.f72751n = (AddAttendanceWiFiViewModel) new ViewModelProvider(this).get(AddAttendanceWiFiViewModel.class);
        this.f72748k = (SwipeRefreshLayout) findViewById(C8207R.id.swipeRefresh);
        this.f72750m = (TextView) findViewById(C8207R.id.messageTv);
        this.f72747j = (TextView) findViewById(C8207R.id.nearbyTv);
        this.f72746i = (TextView) findViewById(C8207R.id.saveTv);
        this.f72745h = findViewById(C8207R.id.loading_view);
        this.f72744g = (LinearLayout) findViewById(C8207R.id.noWifiLayout);
        findViewById(C8207R.id.btnLeft).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAttendanceWiFiActivity.m77943t5(this.f74617a, view);
            }
        });
        ((TextView) findViewById(C8207R.id.tvTitle)).setText(getResources().getString(C8207R.string.add_attendance_wifi));
        this.f72739b = (SwipeRecyclerView) findViewById(C8207R.id.wifiRecyclerView);
        this.f72748k.setColorSchemeColors(getResources().getColor(C23932R.color.chaoxingBlue), getResources().getColor(C8207R.color.wifi_light_red));
        this.f72739b.setLayoutManager(new LinearLayoutManager(this));
        this.f72739b.setAutoLoadMore(false);
        WiFiListAdapter wiFiListAdapter = new WiFiListAdapter(this.f72741d);
        this.f72740c = wiFiListAdapter;
        this.f72739b.setAdapter(wiFiListAdapter);
        m77957U5();
    }

    /* renamed from: l5 */
    public static /* synthetic */ void m77939l5(AddAttendanceWiFiActivity addAttendanceWiFiActivity) {
        if (addAttendanceWiFiActivity.f72749l) {
            return;
        }
        addAttendanceWiFiActivity.f72748k.setRefreshing(true);
        addAttendanceWiFiActivity.f72749l = true;
        addAttendanceWiFiActivity.m77962Y5();
    }

    /* renamed from: n5 */
    public static /* synthetic */ void m77940n5(AddAttendanceWiFiActivity addAttendanceWiFiActivity) {
        if (!addAttendanceWiFiActivity.f72752o && C22766f.m91330a(addAttendanceWiFiActivity.f72741d) && C20077a2.m79221I(addAttendanceWiFiActivity)) {
            addAttendanceWiFiActivity.m77959W5(true);
            addAttendanceWiFiActivity.m77961X5();
        } else {
            if (C20077a2.m79221I(addAttendanceWiFiActivity)) {
                return;
            }
            addAttendanceWiFiActivity.m77959W5(false);
        }
    }

    /* renamed from: F5 */
    public final void m77948F5(String wifiJson) {
        try {
            this.f72745h.setVisibility(0);
            String strM79499p = C20143w1.m79499p(System.currentTimeMillis());
            this.f72751n.m79567f(strM79499p, wifiJson, C33154n.m134641f(("[datetime=" + strM79499p + "][deptId=" + C39002a2.m159036a() + "][sign=officeApp][uid=" + AccountManager.m97946E().m97969F().getPuid() + "][wifiJson=" + wifiJson + "]") + C20077a2.m79228a()));
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f72737s, (String) null, e11);
        }
    }

    /* renamed from: I5 */
    public final void m77949I5() {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.office.x
            @Override // java.lang.Runnable
            public final void run() {
                AddAttendanceWiFiActivity.m77944u5(this.f74612a);
            }
        });
    }

    /* renamed from: J5 */
    public final void m77950J5(boolean gpsTips) {
        this.f72739b.setVisibility(4);
        this.f72750m.setVisibility(0);
        this.f72749l = false;
        this.f72748k.setRefreshing(false);
        String string = getString(gpsTips ? C8207R.string.open_gps_tips : C8207R.string.phone_location_permission);
        SpannableString spannableString = new SpannableString(string);
        if (gpsTips) {
            String string2 = getString(C8207R.string.open_gps_tips_prefix);
            spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(C8207R.color.chaoxing_blue)), string2.length(), string.length(), 17);
            spannableString.setSpan(new C19773a(), string2.length(), string.length(), 17);
            this.f72750m.setText(spannableString);
        } else {
            String string3 = getString(C8207R.string.phone_location_permission_prefix);
            spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(C8207R.color.chaoxing_blue)), string3.length(), string.length(), 17);
            spannableString.setSpan(new C19774b(), string3.length(), string.length(), 17);
            this.f72750m.setText(spannableString);
        }
        this.f72750m.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: K5 */
    public final void m77951K5(C32518b<WiFiListBeanResponse> response) {
        WiFiListBeanResponse wiFiListBeanResponse;
        this.f72741d.clear();
        if (response.m132376g() && (wiFiListBeanResponse = response.f125855c) != null) {
            this.f72741d.addAll(wiFiListBeanResponse.getData().getWifiList());
        }
        m77931G5();
    }

    /* renamed from: L5 */
    public final void m77952L5(C32518b<WiFiBaseResponse> response) {
        WiFiBaseResponse wiFiBaseResponse = response.f125855c;
        if (wiFiBaseResponse == null || !wiFiBaseResponse.isSuccess()) {
            C6518a.m23606k(this, getString(C8207R.string.wifi_add_failed)).m23623s();
        } else {
            if (!C22766f.m91330a(this.f72742e)) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < this.f72741d.size(); i11++) {
                    for (int i12 = 0; i12 < this.f72742e.size(); i12++) {
                        if (this.f72741d.get(i11).getWifiMacAddressString().equalsIgnoreCase(this.f72742e.get(i12).getWifiMacAddressString())) {
                            arrayList.add(this.f72741d.get(i11));
                        }
                    }
                }
                if (C20077a2.m79230c(this, arrayList)) {
                    m77955T5();
                }
                if (!C22766f.m91330a(arrayList)) {
                    this.f72741d.removeAll(arrayList);
                }
                this.f72742e.clear();
            }
            this.f72740c.notifyDataSetChanged();
            C6518a.m23606k(this, getString(C8207R.string.schedule_add_success)).m23623s();
        }
        this.f72745h.setVisibility(8);
    }

    /* renamed from: P5 */
    public final void m77953P5(WiFiMacBean wiFiMacBean) {
        Iterator<WiFiMacBean> it = this.f72742e.iterator();
        while (it.hasNext()) {
            if (it.next().getWifiMacAddressString().equalsIgnoreCase(wiFiMacBean.getWifiMacAddressString())) {
                return;
            }
        }
        this.f72742e.add(wiFiMacBean);
    }

    /* renamed from: R5 */
    public final void m77954R5(WiFiBean wiFiBean) {
        if (C22766f.m91330a(this.f72742e)) {
            return;
        }
        for (int i11 = 0; i11 < this.f72742e.size(); i11++) {
            if (wiFiBean.getWifiMacAddressString().equalsIgnoreCase(this.f72742e.get(i11).getWifiMacAddressString())) {
                this.f72742e.remove(i11);
                return;
            }
        }
    }

    /* renamed from: T5 */
    public final void m77955T5() {
        LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent(C20077a2.f73715b));
    }

    /* renamed from: W5 */
    public final void m77959W5(boolean show) {
        if (show) {
            m77934V5();
        } else {
            m77929A5();
        }
    }

    /* renamed from: Y5 */
    public final void m77962Y5() {
        this.f72750m.setVisibility(8);
        if (Build.VERSION.SDK_INT < 23) {
            m77961X5();
            return;
        }
        if (!C20077a2.m79215C(this)) {
            m77950J5(true);
        } else if (this.f72753p.m158736j("android.permission.ACCESS_FINE_LOCATION")) {
            m77961X5();
        } else {
            m77950J5(false);
        }
    }

    /* renamed from: y5 */
    public final String m77966y5() {
        return C22766f.m91330a(this.f72742e) ? "" : C41243d.m166798a().m107913D(this.f72742e);
    }

    /* renamed from: z5 */
    public final void m77967z5() {
        startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 1);
    }

    /* renamed from: C5 */
    private void m77930C5() {
        C20124q0.m79404d().m79405c(getLocalClassName(), this.f72755r).m79407f(this);
        m78001e5();
        m77932H5();
        this.f72748k.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.chaoxing.mobile.office.u
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                AddAttendanceWiFiActivity.m77939l5(this.f73657a);
            }
        });
        this.f72746i.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAttendanceWiFiActivity.m77942s5(this.f73980a, view);
            }
        });
        this.f72740c.m78288o(new WiFiListAdapter.InterfaceC19809b() { // from class: com.chaoxing.mobile.office.w
            @Override // com.chaoxing.mobile.office.WiFiListAdapter.InterfaceC19809b
            /* renamed from: a */
            public final void mo78289a(int i11) {
                AddAttendanceWiFiActivity.m77936h5(this.f74010a, i11);
            }
        });
    }

    /* renamed from: g5 */
    public static /* synthetic */ void m77935g5(AddAttendanceWiFiActivity addAttendanceWiFiActivity, C32518b c32518b) {
        addAttendanceWiFiActivity.getClass();
        if (C20086d1.m79259b(c32518b) && c32518b.m132376g()) {
            addAttendanceWiFiActivity.m77952L5(c32518b);
        } else if (C20086d1.m79259b(c32518b) && c32518b.m132373d()) {
            addAttendanceWiFiActivity.f72745h.setVisibility(8);
        }
    }

    /* renamed from: i5 */
    public static /* synthetic */ void m77937i5(AddAttendanceWiFiActivity addAttendanceWiFiActivity, C32518b c32518b) {
        addAttendanceWiFiActivity.getClass();
        if (C20086d1.m79259b(c32518b) && c32518b.m132376g()) {
            addAttendanceWiFiActivity.m77951K5(c32518b);
        } else if (C20086d1.m79259b(c32518b) && c32518b.m132373d()) {
            addAttendanceWiFiActivity.m77931G5();
        }
    }

    /* renamed from: s5 */
    public static /* synthetic */ void m77942s5(AddAttendanceWiFiActivity addAttendanceWiFiActivity, View view) {
        addAttendanceWiFiActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!C22766f.m91330a(addAttendanceWiFiActivity.f72742e)) {
            String strM77966y5 = addAttendanceWiFiActivity.m77966y5();
            if (!C26117w.m106867s(strM77966y5)) {
                addAttendanceWiFiActivity.m77948F5(strM77966y5);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: t5 */
    public static /* synthetic */ void m77943t5(AddAttendanceWiFiActivity addAttendanceWiFiActivity, View view) {
        addAttendanceWiFiActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        addAttendanceWiFiActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: u5 */
    public static /* synthetic */ void m77944u5(AddAttendanceWiFiActivity addAttendanceWiFiActivity) {
        addAttendanceWiFiActivity.getClass();
        if (!C26119y.m106919e0(addAttendanceWiFiActivity)) {
            addAttendanceWiFiActivity.m77962Y5();
        }
    }

    /* renamed from: E5 */
    public final void m77947E5() {
        String strM79499p = C20143w1.m79499p(System.currentTimeMillis());
        this.f72751n.m79564c(strM79499p, C33154n.m134641f(("[datetime=" + strM79499p + "][deptId=" + C39002a2.m159036a() + "][sign=officeApp]") + C20077a2.m79228a()), this.f72743f);
    }

    @Override // com.chaoxing.mobile.office.NetWorkDetectionActivity
    /* renamed from: U4 */
    public void mo77956U4() {
        super.mo77956U4();
        m77965x5();
    }

    /* renamed from: U5 */
    public final void m77957U5() {
        if (C20077a2.m79221I(this)) {
            this.f72744g.setVisibility(8);
            this.f72739b.setVisibility(0);
            this.f72747j.setVisibility(0);
            this.f72746i.setVisibility(0);
            return;
        }
        this.f72744g.setVisibility(0);
        this.f72739b.setVisibility(8);
        this.f72746i.setVisibility(8);
        this.f72747j.setVisibility(8);
    }

    @Override // com.chaoxing.mobile.office.NetWorkDetectionActivity
    /* renamed from: W4 */
    public void mo77958W4() {
        super.mo77958W4();
        m77959W5(false);
    }

    @Override // com.chaoxing.mobile.office.NetWorkDetectionActivity
    /* renamed from: X4 */
    public void mo77960X4(boolean updateScanResults) {
        super.mo77960X4(updateScanResults);
        List<ScanResult> listM79243p = C20077a2.m79243p(getApplicationContext());
        if (!C22766f.m91330a(listM79243p)) {
            this.f72743f.clear();
            this.f72743f.addAll(listM79243p);
        }
        m77947E5();
    }

    /* renamed from: X5 */
    public final void m77961X5() {
        WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi");
        try {
            if (C20077a2.m79221I(this) && !this.f72749l) {
                this.f72745h.setVisibility(0);
            }
            if (wifiManager != null) {
                if (!wifiManager.isWifiEnabled() && Build.VERSION.SDK_INT < 29) {
                    wifiManager.setWifiEnabled(true);
                }
                if (C20077a2.m79213A()) {
                    this.f72743f = wifiManager.getScanResults();
                    m77947E5();
                } else {
                    wifiManager.startScan();
                }
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f72737s, (String) null, e11);
        }
    }

    @Override // com.chaoxing.mobile.office.NetWorkDetectionActivity
    /* renamed from: a5 */
    public void mo77963a5() {
        super.mo77963a5();
        m77959W5(true);
    }

    @Override // com.chaoxing.mobile.office.NetWorkDetectionActivity
    /* renamed from: b5 */
    public void mo77964b5() {
        super.mo77964b5();
        m77959W5(false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.office.NetWorkDetectionActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_wifi_setttings);
        initView();
        m77930C5();
        m77933O5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.office.NetWorkDetectionActivity, com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C20124q0.m79404d().m79408g(getLocalClassName());
        this.f72754q.m137942e();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: x5 */
    public final void m77965x5() {
        getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.s
            @Override // java.lang.Runnable
            public final void run() {
                AddAttendanceWiFiActivity.m77940n5(this.f73643a);
            }
        }, 0L);
    }
}
