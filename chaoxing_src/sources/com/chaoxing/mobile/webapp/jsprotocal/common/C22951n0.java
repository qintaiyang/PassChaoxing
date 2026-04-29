package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import ax.C2815a;
import com.baidu.location.BDLocation;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.sign.LocationPoi;
import com.chaoxing.mobile.sign.util.LocationUtils;
import com.chaoxing.mobile.study.util.C22672a;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.google.android.material.snackbar.Snackbar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import ie.C33960f;
import java.util.List;
import org.json.JSONObject;
import p20.C38875b;
import p20.C38876c;
import p961t9.C40262a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_USER_LOCATION")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22951n0 extends AbstractC22898a {

    /* renamed from: m */
    public static final int f84777m = 16529;

    /* renamed from: n */
    public static final int f84778n = 16530;

    /* renamed from: k */
    public Handler f84779k;

    /* renamed from: l */
    public boolean f84780l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.n0$a */
    public class a implements LocationUtils.InterfaceC22023a {

        /* renamed from: a */
        public final /* synthetic */ LocationUtils f84781a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.n0$a$a, reason: collision with other inner class name */
        public class RunnableC42155a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ JSONObject val$jsonObject;

            public RunnableC42155a(final JSONObject val$jsonObject) {
                this.val$jsonObject = val$jsonObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C22951n0 c22951n0 = C22951n0.this;
                c22951n0.m91917r(c22951n0.f84532c, this.val$jsonObject.toString());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.n0$a$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ JSONObject val$jsonObject;

            public b(final JSONObject val$jsonObject) {
                this.val$jsonObject = val$jsonObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C22951n0 c22951n0 = C22951n0.this;
                c22951n0.m91917r(c22951n0.f84532c, this.val$jsonObject.toString());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: c */
        public boolean mo37168c() {
            return true;
        }

        public a(final LocationUtils val$utils) {
            this.f84781a = val$utils;
        }

        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: a */
        public void mo37166a(BDLocation location) {
            if (location.getLocType() == 62 && C22951n0.this.f84780l) {
                C22951n0.this.m92192W();
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", 0);
                jSONObject.put("errorType", location.getLocType());
                if (C33960f.m137129e(location.getLocTypeDescription())) {
                    jSONObject.put("errMsg", "无法获取到位置信息");
                } else {
                    jSONObject.put("errMsg", location.getLocTypeDescription());
                }
                C22951n0.this.f84779k.post(new b(jSONObject));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.f84781a.m87857m();
        }

        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: b */
        public void mo37167b(BDLocation location) {
            if (location.getLocType() == 62) {
                C22951n0.this.m92192W();
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Constants.KEY_STRATEGY, location.getMockGnssStrategy());
                jSONObject2.put("probability", location.getMockGnssProbability());
                BDLocation reallLocation = location.getReallLocation();
                if (location.getMockGnssStrategy() > 0 && reallLocation != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("distance", location.getDisToRealLocation());
                    jSONObject3.put("realLocType", reallLocation.getLocType());
                    jSONObject3.put("realLocTime", reallLocation.getTime());
                    jSONObject3.put("realLat", reallLocation.getLatitude());
                    jSONObject3.put("realLng", reallLocation.getLongitude());
                    jSONObject3.put("realLocCoorType", reallLocation.getCoorType());
                    jSONObject2.put("realData", jSONObject3);
                }
                jSONObject.put("result", 1);
                jSONObject.put("latitude", latitude);
                jSONObject.put("longitude", longitude);
                jSONObject.put("mockData", jSONObject2);
                if (C33960f.m137137m(location.getAddrStr())) {
                    jSONObject.put("address", location.getAddrStr());
                } else if (!C33960f.m137131g(location.getPoiList())) {
                    jSONObject.put("poiList", C22951n0.this.m92195S(location));
                    jSONObject.put("address", location.getPoiList().get(0).getAddr() + " " + location.getPoiList().get(0).getName());
                } else if (C33960f.m137137m(location.getAddrStr())) {
                    jSONObject.put("address", location.getAddrStr());
                }
                C22951n0.this.f84779k.post(new RunnableC42155a(jSONObject));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.n0$b */
    public class b extends C2815a<List<LocationPoi>> {
        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.n0$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            try {
                Intent intent = new Intent();
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", C6759c.m24570a().getPackageName(), null));
                C22951n0.this.m91904D(intent, 16530);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.n0$d */
    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C22672a.m90861f(C22951n0.this.m91910k(), 10500);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.n0$e */
    public class e implements DialogInterface.OnClickListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (!C22672a.m90858c(C22951n0.this.m91910k().getContext())) {
                C6518a.m23606k(C22951n0.this.m91910k().getContext(), "开启位置信息服务失败").m23623s();
            } else {
                C6518a.m23606k(C22951n0.this.m91910k().getContext(), "未开启高精度位置信息服务").m23623s();
                LocationUtils.m87849g(C22951n0.this.m91910k().getContext().getApplicationContext()).m87856l();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.n0$f */
    public class f implements DialogInterface.OnClickListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C22951n0.this.m92189T();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.n0$g */
    public class g implements DialogInterface.OnClickListener {
        public g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C6518a.m23605j(C22951n0.this.m91910k().getContext(), C8207R.string.request_permission_location_failed).m23623s();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", -1);
                jSONObject.put("errMsg", "取消设置位置信息权限");
                C22951n0 c22951n0 = C22951n0.this;
                c22951n0.m91917r(c22951n0.f84532c, jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: Q */
    public static boolean m92188Q(Context context, String... permissions) {
        if (permissions != null && permissions.length != 0) {
            for (String str : permissions) {
                if (ContextCompat.checkSelfPermission(context, str) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: U */
    public static boolean m92190U(Activity activity, String... permissions) {
        if (permissions != null && permissions.length != 0) {
            for (String str : permissions) {
                if (ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public void m92189T() {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", m91909j().getPackageName(), null));
            m91904D(intent, 16529);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: V */
    private void m92191V() {
        CustomerDialog customerDialog = new CustomerDialog(m91909j());
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24883z(C8207R.string.request_permission_location);
        customerDialog.m24867L(C8207R.string.go_settings, new f());
        customerDialog.m24862G(R.string.cancel, new g());
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public void m92192W() {
        if (this.f84780l) {
            this.f84780l = false;
            Snackbar.make(m91909j().getWindow().getDecorView(), C8207R.string.location_tips, -2).setAction(C8207R.string.camera_no_pression_open_setting, new c()).show();
        }
    }

    /* renamed from: X */
    private void m92193X() {
        new C38876c(m91910k()).m158745s("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.m0
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C22951n0.m92178G(this.f84774a, (C38875b) obj);
            }
        });
    }

    /* renamed from: R */
    public final void m92194R() {
        LocationUtils locationUtilsM87849g = LocationUtils.m87849g(this.f84530a);
        m92193X();
        locationUtilsM87849g.m87855k(this.f84531b, new a(locationUtilsM87849g));
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (this.f84530a.isFinishing()) {
            return;
        }
        m92194R();
    }

    public C22951n0(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84779k = new Handler(Looper.getMainLooper());
        this.f84780l = true;
    }

    /* renamed from: G */
    public static /* synthetic */ void m92178G(C22951n0 c22951n0, C38875b c38875b) {
        c22951n0.getClass();
        if (c38875b.f141759b) {
            if (C22672a.m90856a(c22951n0.m91910k().getContext())) {
                LocationUtils.m87849g(c22951n0.m91910k().getContext().getApplicationContext()).m87856l();
                return;
            }
            if (C22672a.m90858c(c22951n0.m91910k().getContext())) {
                C6518a.m23606k(c22951n0.m91910k().getContext(), "建议开启高精度位置信息服务").m23623s();
                LocationUtils.m87849g(c22951n0.m91910k().getContext().getApplicationContext()).m87856l();
                return;
            }
            CustomerDialog customerDialog = new CustomerDialog(c22951n0.m91910k().getContext());
            customerDialog.m24858C("请开启位置信息服务，开启后如果依然无法定位，请检查位置信息服务为高精度模式后重试");
            customerDialog.m24867L(R.string.ok, c22951n0.new d());
            customerDialog.m24862G(R.string.cancel, c22951n0.new e());
            customerDialog.setCanceledOnTouchOutside(false);
            customerDialog.setCancelable(false);
            customerDialog.show();
            return;
        }
        if (c38875b.f141760c) {
            c22951n0.m92191V();
        } else {
            c22951n0.m92191V();
        }
    }

    /* renamed from: S */
    public final String m92195S(BDLocation location) {
        return C40262a.m163454g((List) C40262a.m163449b(C40262a.m163454g(location.getPoiList()), new b().m2969g()));
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 10500) {
            if (C22672a.m90856a(m91910k().getContext())) {
                LocationUtils.m87849g(m91910k().getContext().getApplicationContext()).m87856l();
                return;
            } else if (C22672a.m90858c(m91910k().getContext())) {
                C6518a.m23606k(m91910k().getContext(), "未开启高精度位置信息服务").m23623s();
                LocationUtils.m87849g(this.f84530a.getApplicationContext()).m87856l();
                return;
            } else {
                C6518a.m23606k(m91910k().getContext(), "开启位置信息服务失败").m23623s();
                return;
            }
        }
        if (requestCode == 16529) {
            m92193X();
            return;
        }
        if (requestCode == 10501) {
            if (C22672a.m90859d(this.f84530a)) {
                LocationUtils.m87849g(this.f84530a.getApplicationContext()).m87856l();
                return;
            } else {
                C6518a.m23605j(this.f84530a, C8207R.string.public_permission_get_location_failed).m23623s();
                return;
            }
        }
        if (requestCode == 16530) {
            m92193X();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        LocationUtils.m87849g(m91910k().getContext()).m87857m();
        super.destory();
    }
}
