package com.toofifi.mobile.p456ui.activity;

import a30.ApplicationC0064a;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import c30.C3094e;
import c30.C3098i;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.BaseActivity;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.bean.DeviceInfo;
import com.toofifi.mobile.common.AppStatusManager;
import com.toofifi.mobile.component.net.C30539l;
import com.toofifi.mobile.component.net.UdpService;
import com.toofifi.mobile.component.photo.PagerActivity;
import com.toofifi.mobile.component.view.sticky.StickyListView;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30692h;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import t20.C40137h;
import t20.C40139j;
import u20.C40423c;
import u20.C40425e;
import u20.C40428h;
import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PhotosListActivity extends BaseActivity implements C3094e.c, C3098i.a, View.OnClickListener {

    /* renamed from: P */
    public static final String f116972P = "PhotosListActivity";

    /* renamed from: Q */
    public static String[] f116973Q = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* renamed from: A */
    public C3094e f116974A;

    /* renamed from: D */
    public C3098i f116977D;

    /* renamed from: E */
    public C3098i f116978E;

    /* renamed from: F */
    public String f116979F;

    /* renamed from: G */
    public String f116980G;

    /* renamed from: H */
    public SimpleDateFormat f116981H;

    /* renamed from: I */
    public int f116982I;

    /* renamed from: N */
    public int f116987N;

    /* renamed from: O */
    public boolean f116988O;

    /* renamed from: o */
    public ImageView f116989o;

    /* renamed from: p */
    public TextView f116990p;

    /* renamed from: q */
    public ImageView f116991q;

    /* renamed from: r */
    public LinearLayout f116992r;

    /* renamed from: s */
    public TextView f116993s;

    /* renamed from: t */
    public LinearLayout f116994t;

    /* renamed from: u */
    public TextView f116995u;

    /* renamed from: v */
    public LinearLayout f116996v;

    /* renamed from: w */
    public GridView f116997w;

    /* renamed from: x */
    public StickyListView f116998x;

    /* renamed from: y */
    public List<C40139j> f116999y = new ArrayList();

    /* renamed from: z */
    public List<C40139j> f117000z = new ArrayList();

    /* renamed from: B */
    public LinkedHashMap<String, C40137h> f116975B = new LinkedHashMap<>();

    /* renamed from: C */
    public LinkedHashMap<String, String> f116976C = new LinkedHashMap<>();

    /* renamed from: J */
    public int f116983J = 0;

    /* renamed from: K */
    public Handler f116984K = null;

    /* renamed from: L */
    public long f116985L = 0;

    /* renamed from: M */
    public long f116986M = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.PhotosListActivity$a */
    public class RunnableC30624a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30624a() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            PhotosListActivity.this.f116983J = C40428h.m164320e();
            C30685a.m124438h("after f_permission=" + PhotosListActivity.this.f116983J, new Object[0]);
            PhotosListActivity photosListActivity = PhotosListActivity.this;
            if (photosListActivity.f116983J == 0) {
                photosListActivity.m124276K5(photosListActivity.f116987N);
            } else {
                C30496d.m123640d().m123646g(4110);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: G5 */
    private void m124273G5(String str) {
        List<C40137h.b> list = this.f116975B.get(str).f146292c;
        C40428h.f147604p.clear();
        for (int i11 = 0; i11 < list.size(); i11++) {
            C40428h.f147604p.add("file://" + list.get(i11).f146303b);
        }
    }

    /* renamed from: I5 */
    private boolean m124274I5() {
        if (!this.f116988O) {
            this.f116998x.setVisibility(8);
            this.f116996v.setVisibility(8);
            this.f116992r.setVisibility(0);
            this.f116993s.setVisibility(0);
            this.f116994t.setVisibility(8);
            return false;
        }
        if (this.f116975B.get(this.f116980G).f146295f != 0) {
            this.f116992r.setVisibility(8);
            return true;
        }
        this.f116998x.setVisibility(8);
        this.f116996v.setVisibility(8);
        this.f116992r.setVisibility(0);
        this.f116993s.setVisibility(8);
        this.f116994t.setVisibility(0);
        this.f116995u.setText(C30454R.string.image_nophoto);
        return false;
    }

    /* renamed from: C5 */
    public void m124277C5() {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            C30685a.m124438h("We don't have permission so prompt the user", new Object[0]);
            this.f116988O = false;
            ActivityCompat.requestPermissions(this, f116973Q, 1);
        } else {
            C30685a.m124438h("We have permission so try again", new Object[0]);
            this.f116988O = true;
            C30692h.m124489h(this, this.f116975B);
        }
    }

    /* renamed from: H5 */
    public void m124279H5(C40137h c40137h) {
        int i11;
        this.f116979F = this.f116980G;
        this.f116980G = c40137h.f146290a;
        this.f116990p.setText(c40137h.f146291b + "(" + c40137h.f146295f + ")");
        if (!this.f116980G.equals(this.f116979F)) {
            m124273G5(this.f116980G);
            int i12 = this.f116982I;
            if (i12 != C30454R.drawable.bg_video_list) {
                i11 = i12 == C30454R.drawable.bg_video_chart ? 1 : 0;
            }
            m124275J5(i11);
        }
        this.f116974A.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013d  */
    /* renamed from: J5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m124275J5(int i11) {
        String string;
        int i12;
        C40139j c40139j;
        int i13;
        if (m124274I5()) {
            if (i11 == 0) {
                this.f116996v.setVisibility(0);
                this.f116998x.setVisibility(8);
                if (this.f116977D == null || !this.f116980G.equals(this.f116979F)) {
                    this.f116999y.clear();
                    int i14 = this.f116975B.get(this.f116980G).f146295f;
                    for (int i15 = 0; i15 < i14; i15++) {
                        C40137h.b bVar = this.f116975B.get(this.f116980G).f146292c.get(i15);
                        C40139j c40139j2 = new C40139j(0, null);
                        int i16 = bVar.f146306e;
                        c40139j2.f146317c = bVar;
                        c40139j2.f146318d = 0;
                        this.f116999y.add(c40139j2);
                    }
                    C3098i c3098i = this.f116977D;
                    if (c3098i == null) {
                        C3098i c3098i2 = new C3098i(this, this.f116999y, C30454R.layout.item_photo_chart);
                        this.f116977D = c3098i2;
                        c3098i2.m5028c(0);
                        this.f116977D.m5029d(this);
                        this.f116997w.setAdapter((ListAdapter) this.f116977D);
                        m124273G5(this.f116980G);
                        return;
                    }
                    c3098i.m5030e(this.f116999y);
                    return;
                }
                return;
            }
            if (i11 == 1) {
                this.f116996v.setVisibility(8);
                this.f116998x.setVisibility(0);
                if (this.f116978E == null || !this.f116980G.equals(this.f116979F)) {
                    this.f116976C.clear();
                    this.f117000z.clear();
                    int i17 = this.f116975B.get(this.f116980G).f146295f;
                    int i18 = 0;
                    int i19 = 0;
                    while (i18 < i17) {
                        C40137h.b bVar2 = this.f116975B.get(this.f116980G).f146292c.get(i18);
                        String str = this.f116981H.format(Long.valueOf(bVar2.f146305d));
                        String str2 = this.f116981H.format(Long.valueOf(System.currentTimeMillis()));
                        String str3 = this.f116981H.format(Long.valueOf(System.currentTimeMillis() - 86400000));
                        if (str.equals(str2)) {
                            i12 = C30454R.string.data_format_today;
                        } else if (str.equals(str3)) {
                            i12 = C30454R.string.data_format_yestoday;
                        } else {
                            string = str;
                            if (!this.f116976C.containsKey(string)) {
                                this.f116976C.put(string, string);
                                this.f117000z.add(new C40139j(1, string));
                            }
                            if (i18 != i17 - 1) {
                                c40139j = new C40139j(0, null);
                            } else {
                                if (str.equals(this.f116981H.format(Long.valueOf(this.f116975B.get(this.f116980G).f146292c.get(i18 + 1).f146305d)))) {
                                    c40139j = new C40139j(0, null);
                                    i13 = 0;
                                    c40139j.f146317c = bVar2;
                                    c40139j.f146318d = i13;
                                    c40139j.f146319e = i19;
                                    this.f117000z.add(c40139j);
                                    i18++;
                                    i19++;
                                } else {
                                    c40139j = new C40139j(0, null);
                                }
                            }
                            i13 = 1;
                            c40139j.f146317c = bVar2;
                            c40139j.f146318d = i13;
                            c40139j.f146319e = i19;
                            this.f117000z.add(c40139j);
                            i18++;
                            i19++;
                        }
                        string = getText(i12).toString();
                        if (!this.f116976C.containsKey(string)) {
                        }
                        if (i18 != i17 - 1) {
                        }
                        i13 = 1;
                        c40139j.f146317c = bVar2;
                        c40139j.f146318d = i13;
                        c40139j.f146319e = i19;
                        this.f117000z.add(c40139j);
                        i18++;
                        i19++;
                    }
                    C3098i c3098i3 = this.f116978E;
                    if (c3098i3 == null) {
                        C3098i c3098i4 = new C3098i(this, this.f117000z, C30454R.layout.item_video_list);
                        this.f116978E = c3098i4;
                        c3098i4.m5028c(1);
                        this.f116978E.m5029d(this);
                        this.f116998x.setAdapter((ListAdapter) this.f116978E);
                        return;
                    }
                    c3098i3.m5030e(this.f117000z);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K5 */
    public void m124276K5(int i11) throws IOException {
        if (AppStatusManager.m123665i() || AppStatusManager.m123664h()) {
            ApplicationC0064a.m247b().f216a.m123807q1();
            ApplicationC0064a.m247b().f216a.m123801n1();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f116986M = jCurrentTimeMillis;
        long j11 = jCurrentTimeMillis - this.f116985L;
        String str = f116972P;
        Log.e(str, str + " readyToPlay() enter. diffTime=" + j11);
        long j12 = this.f116986M;
        if (j12 - this.f116985L >= 1000) {
            this.f116987N = i11;
            this.f116985L = j12;
            String strSubstring = C40428h.f147604p.get(i11).substring(7);
            boolean zM123863e = C30539l.m123859a().m123863e(strSubstring);
            boolean z11 = false;
            if (!zM123863e) {
                C30685a.m124438h("serverStartedSuccess=" + zM123863e, new Object[0]);
                return;
            }
            C30685a.m124438h("serverStartedSuccess=" + zM123863e, new Object[0]);
            if (C40428h.m164331p() > 0) {
                DeviceInfo deviceInfoM164321f = C40428h.m164321f(C40428h.f147602n);
                if (deviceInfoM164321f != null) {
                    if (C40428h.m164329n(deviceInfoM164321f)) {
                        m123587t5();
                        UdpService udpService = ApplicationC0064a.m247b().f216a;
                        String str2 = C40428h.f147602n;
                        String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(47) + 1);
                        if (C40428h.f147604p.size() == 1) {
                            z11 = true;
                        }
                        udpService.m123756K(str2, strSubstring2, z11);
                        return;
                    }
                    if (deviceInfoM164321f.isUsePinCode == 1) {
                        C30496d.m123640d().m123652m(4105, 2);
                        return;
                    }
                    return;
                }
                return;
            }
            m123591x5(C30454R.string.device_unsearched);
        }
    }

    /* renamed from: E5 */
    public void m124278E5(int i11) throws IOException {
        int iM164320e = C40428h.m164320e();
        this.f116983J = iM164320e;
        if (iM164320e == 0) {
            m124276K5(i11);
            return;
        }
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + getPackageName()));
        startActivityForResult(intent, 1001);
        Toast.makeText(this, C30454R.string.haveno_float_permission, 0).show();
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: a5 */
    public void mo123575a5(Message message, int i11) throws Resources.NotFoundException {
        super.mo123575a5(message, i11);
        if (!this.f116033e) {
            boolean z11 = false;
            if (i11 != 4098) {
                if (i11 != 4210) {
                    if (i11 != 4211) {
                        if (i11 != 4297) {
                            if (i11 != 4298) {
                                switch (i11) {
                                    case InterfaceC40426f.f147481Y /* 4397 */:
                                        m123588u5(C30454R.string.ablums_scanning);
                                        return;
                                    case InterfaceC40426f.f147483Z /* 4398 */:
                                        m123571T4();
                                        ArrayList arrayList = new ArrayList();
                                        Iterator<Map.Entry<String, C40137h>> it = this.f116975B.entrySet().iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(it.next().getValue());
                                        }
                                        C3094e c3094e = new C3094e(-1, -1, arrayList, LayoutInflater.from(this).inflate(C30454R.layout.photo_popup, (ViewGroup) null));
                                        this.f116974A = c3094e;
                                        c3094e.setOnDismissListener(new C30660n(this));
                                        this.f116974A.m5026i(this);
                                        this.f116990p.setText(this.f116975B.get(this.f116980G).f146291b + "(" + this.f116975B.get(this.f116980G).f146295f + ")");
                                        m124275J5(0);
                                        return;
                                    case InterfaceC40426f.f147486a0 /* 4399 */:
                                        m123591x5(C30454R.string.haveno_permission);
                                        m123571T4();
                                        m124274I5();
                                        return;
                                    default:
                                        return;
                                }
                            }
                            m123571T4();
                            synchronized (C40423c.m164300a()) {
                                String str = f116972P;
                                C30685a.m124438h(str, str + " handleMessages() case What.STOP_MOVIE");
                                C40423c.m164300a().m164301b(1);
                                C40423c.m164300a().notify();
                            }
                            return;
                        }
                        m123571T4();
                        Intent intent = new Intent(this, (Class<?>) PagerActivity.class);
                        intent.putExtra("photo_index", this.f116987N);
                        startActivity(intent);
                        return;
                    }
                    m123591x5(C30454R.string.pincode_input_error);
                    return;
                }
                m123587t5();
                String strSubstring = C40428h.f147604p.get(this.f116987N).substring(7);
                UdpService udpService = ApplicationC0064a.m247b().f216a;
                String str2 = C40428h.f147602n;
                String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(47) + 1);
                if (C40428h.f147604p.size() == 1) {
                    z11 = true;
                }
                udpService.m123756K(str2, strSubstring2, z11);
                return;
            }
            m123571T4();
            C30539l c30539lM123859a = C30539l.m123859a();
            StringBuilder sb2 = new StringBuilder();
            String str3 = f116972P;
            sb2.append(str3);
            sb2.append(" case What.REQUEST_TIMEOUT");
            c30539lM123859a.m123861c(sb2.toString());
            m123591x5(C30454R.string.request_timeout);
            synchronized (C40425e.m164302a()) {
                C30685a.m124438h(str3, str3 + " handleMessages() case What.REQUEST_TIMEOUT");
                C40425e.m164302a().m164303b(1);
                C40425e.m164302a().notify();
            }
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: b5 */
    public void mo123576b5() {
        this.f116984K = m123573W4();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) throws IOException {
        long j11;
        super.onActivityResult(i11, i12, intent);
        C30685a.m124434d("mRequestCode=" + i11 + ", resultCode=" + i12 + ", data=" + intent);
        if (1001 == i11) {
            this.f116983J = C40428h.m164320e();
            C30685a.m124438h("before f_permission=" + this.f116983J, new Object[0]);
            Handler handler = this.f116984K;
            if (handler != null) {
                RunnableC30624a runnableC30624a = new RunnableC30624a();
                if (this.f116983J != 0) {
                    j11 = 500;
                } else {
                    j11 = 0;
                }
                handler.postDelayed(runnableC30624a, j11);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i11;
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C30454R.id.photo_back_imageView) {
            finish();
        } else if (id2 == C30454R.id.photo_title_textView) {
            if (this.f116975B.size() > 0) {
                this.f116974A.showAsDropDown(this.f116990p, 0, 0);
            }
        } else if (id2 == C30454R.id.photo_pattern_ImageView) {
            if (this.f116982I == C30454R.drawable.bg_video_list) {
                m124275J5(1);
                i11 = C30454R.drawable.bg_video_chart;
            } else {
                m124275J5(0);
                i11 = C30454R.drawable.bg_video_list;
            }
            this.f116982I = i11;
            this.f116991q.setImageResource(i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C30454R.layout.activity_photo_list);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getText(C30454R.string.data_format_ymd).toString());
        this.f116981H = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+0"));
        this.f116989o = (ImageView) findViewById(C30454R.id.photo_back_imageView);
        this.f116990p = (TextView) findViewById(C30454R.id.photo_title_textView);
        this.f116991q = (ImageView) findViewById(C30454R.id.photo_pattern_ImageView);
        this.f116992r = (LinearLayout) findViewById(C30454R.id.document_list_empty_view);
        this.f116994t = (LinearLayout) findViewById(C30454R.id.list_empty_view);
        this.f116993s = (TextView) findViewById(C30454R.id.list_retry);
        this.f116995u = (TextView) findViewById(C30454R.id.empty_file_hint_view);
        this.f116993s.setOnClickListener(new ViewOnClickListenerC30659m(this));
        this.f116996v = (LinearLayout) findViewById(C30454R.id.ll_photo_chart);
        this.f116997w = (GridView) findViewById(C30454R.id.photo_chart_gridView);
        StickyListView stickyListView = (StickyListView) findViewById(C30454R.id.sticky_listview_photo_list);
        this.f116998x = stickyListView;
        stickyListView.setShadowVisible(false);
        this.f116998x.setFastScrollAlwaysVisible(false);
        this.f116989o.setOnClickListener(this);
        this.f116990p.setOnClickListener(this);
        this.f116991q.setOnClickListener(this);
        this.f116980G = getText(C30454R.string.pic_all).toString();
        this.f116982I = C30454R.drawable.bg_video_list;
        this.f116990p.setText(this.f116980G + "(0)");
        this.f116996v.setVisibility(0);
        this.f116998x.setVisibility(8);
        m124277C5();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) throws IOException {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        C30685a.m124434d("mRequestCode=" + i11 + ", permissions=" + strArr + ", grantResults=" + iArr);
        if (i11 != 1) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            C30685a.m124438h("获得权限，继续对应的操作", new Object[0]);
            this.f116988O = true;
            C30692h.m124489h(this, this.f116975B);
        } else {
            C30685a.m124438h("未能获得权限，取消该操作但不要让应用退出", new Object[0]);
            this.f116988O = false;
            m123580h5(InterfaceC40426f.f147486a0);
        }
    }
}
