package com.chaoxing.mobile.chat.p217ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.baidu.location.BDLocation;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.map.MyLocationData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.utils.OpenClientUtil;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttMapLocation;
import com.chaoxing.mobile.common.TitleBarView;
import com.chaoxing.mobile.sign.util.LocationUtils;
import com.chaoxing.mobile.study.util.C22672a;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.util.C26119y;
import com.google.android.material.snackbar.Snackbar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p20.C38875b;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ShowLocationMapActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: j */
    public static final int f32863j = 34710;

    /* renamed from: a */
    public TitleBarView f32864a;

    /* renamed from: b */
    public MapView f32865b;

    /* renamed from: c */
    public BaiduMap f32866c;

    /* renamed from: d */
    public ImageView f32867d;

    /* renamed from: e */
    public TextView f32868e;

    /* renamed from: f */
    public TextView f32869f;

    /* renamed from: g */
    public TextView f32870g;

    /* renamed from: h */
    public AttMapLocation f32871h;

    /* renamed from: i */
    public boolean f32872i = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ShowLocationMapActivity$a */
    public class C9834a implements LocationUtils.InterfaceC22023a {
        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: c */
        public boolean mo37168c() {
            return false;
        }

        public C9834a() {
        }

        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: b */
        public void mo37167b(BDLocation location) {
            if (C26119y.m106919e0(ShowLocationMapActivity.this)) {
                return;
            }
            if (location.getLocType() == 62) {
                ShowLocationMapActivity.this.m37879f5();
            } else {
                ShowLocationMapActivity.this.f32866c.setMyLocationData(new MyLocationData.Builder().accuracy(location.getRadius()).direction(0.0f).latitude(location.getLatitude()).longitude(location.getLongitude()).build());
            }
        }

        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: a */
        public void mo37166a(BDLocation location) {
            if (location.getLocType() == 167) {
                ShowLocationMapActivity.this.m37879f5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ShowLocationMapActivity$b */
    public class ViewOnClickListenerC9835b implements View.OnClickListener {
        public ViewOnClickListenerC9835b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            try {
                Intent intent = new Intent();
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", C6759c.m24570a().getPackageName(), null));
                ShowLocationMapActivity.this.startActivityForResult(intent, ShowLocationMapActivity.f32863j);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ShowLocationMapActivity$c */
    public class DialogInterfaceOnClickListenerC9836c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9836c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            C22672a.m90860e(ShowLocationMapActivity.this, 10500);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ShowLocationMapActivity$d */
    public class DialogInterfaceOnClickListenerC9837d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9837d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            ShowLocationMapActivity.this.finish();
        }
    }

    /* renamed from: b5 */
    public boolean m37882b5() {
        try {
            return getPackageManager().getPackageInfo("com.autonavi.minimap", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c5 */
    public String m37883c5() throws PackageManager.NameNotFoundException {
        PackageManager packageManager;
        ApplicationInfo applicationInfo = null;
        try {
            packageManager = getApplicationContext().getPackageManager();
            try {
                applicationInfo = packageManager.getApplicationInfo(getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            packageManager = null;
        }
        return applicationInfo == null ? "" : (String) packageManager.getApplicationLabel(applicationInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m37879f5() {
        if (this.f32872i) {
            this.f32872i = false;
            Snackbar.make(getWindow().getDecorView(), C8207R.string.location_tips, -2).setAction(C8207R.string.camera_no_pression_open_setting, new ViewOnClickListenerC9835b()).show();
        }
    }

    private void initData() {
        this.f32868e.setText(this.f32871h.getName());
        this.f32869f.setText(this.f32871h.getAddress());
        BaiduMap map = this.f32865b.getMap();
        this.f32866c = map;
        map.setMyLocationEnabled(true);
        LatLng latLng = new LatLng(this.f32871h.getLatitude(), this.f32871h.getLongitude());
        this.f32866c.setMapStatus(MapStatusUpdateFactory.newLatLngZoom(latLng, 18.0f));
        this.f32866c.addOverlay(new MarkerOptions().position(latLng).icon(BitmapDescriptorFactory.fromResource(C8207R.drawable.icon_sel_location)));
        LocationUtils.m87849g(getApplicationContext()).m87855k(this, new C9834a());
        this.f32867d.setOnClickListener(this);
    }

    private void initView() {
        this.f32864a = (TitleBarView) C6783l.m24760j(this, C8207R.id.viewTitleBar);
        this.f32865b = (MapView) C6783l.m24760j(this, C8207R.id.bmapView);
        this.f32867d = (ImageView) C6783l.m24760j(this, C8207R.id.ivStartLocated);
        this.f32868e = (TextView) C6783l.m24760j(this, C8207R.id.tvToName);
        this.f32869f = (TextView) C6783l.m24760j(this, C8207R.id.tvToAddress);
        this.f32870g = (TextView) C6783l.m24760j(this, C8207R.id.tvNavigation);
    }

    /* renamed from: e5 */
    public final StringBuilder m37884e5(String name, double latitude, double longitude) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("name:");
        sb2.append(name);
        sb2.append("|latlng:");
        sb2.append(latitude);
        sb2.append(",");
        sb2.append(longitude);
        return sb2;
    }

    /* renamed from: g5 */
    public final void m37885g5() {
        Intent intent = new Intent();
        intent.setData(Uri.parse(String.format("baidumap://map/direction?origin=&destination=%f,%f&mode=%s", Double.valueOf(this.f32871h.getLatitude()), Double.valueOf(this.f32871h.getLongitude()), "transit")));
        startActivity(intent);
    }

    /* renamed from: i5 */
    public final void m37887i5() {
        Intent intent = new Intent();
        intent.setData(Uri.parse(String.format("amapuri://route/plan/?sourceApplication=%s&sid=&slat=&slon=&sname=&did=&dlat=%f&dlon=%f&dname=%s&dev=1&t=1", m37883c5(), Double.valueOf(this.f32871h.getLatitude()), Double.valueOf(this.f32871h.getLongitude()), this.f32871h.getName())));
        intent.setPackage("com.autonavi.minimap");
        startActivity(intent);
    }

    /* renamed from: l5 */
    public void m37888l5(LatLng latLng) {
        this.f32866c.setMapStatus(MapStatusUpdateFactory.newLatLngZoom(latLng, this.f32866c.getMapStatus().zoom));
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m37875T4(ShowLocationMapActivity showLocationMapActivity, C38875b c38875b) {
        showLocationMapActivity.getClass();
        if (c38875b.f141759b) {
            LocationUtils.m87849g(showLocationMapActivity.getApplicationContext()).m87856l();
        } else if (c38875b.f141760c) {
            C6518a.m23605j(showLocationMapActivity, C8207R.string.public_permission_get_location_failed).m23623s();
            showLocationMapActivity.finish();
        } else {
            C6518a.m23605j(showLocationMapActivity, C8207R.string.public_permission_get_location_failed).m23623s();
            showLocationMapActivity.finish();
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m37876U4(ShowLocationMapActivity showLocationMapActivity, C38875b c38875b) {
        showLocationMapActivity.getClass();
        if (c38875b.f141759b) {
            LocationUtils.m87849g(showLocationMapActivity.getApplicationContext()).m87856l();
        } else if (c38875b.f141760c) {
            C6518a.m23605j(showLocationMapActivity, C8207R.string.public_permission_get_location_failed).m23623s();
            showLocationMapActivity.finish();
        } else {
            C6518a.m23605j(showLocationMapActivity, C8207R.string.public_permission_get_location_failed).m23623s();
            showLocationMapActivity.finish();
        }
    }

    /* renamed from: j5 */
    private void m37880j5() {
        if (C22672a.m90856a(this)) {
            if (C22672a.m90859d(this)) {
                LocationUtils.m87849g(getApplicationContext()).m87856l();
                return;
            } else {
                new C38876c(this).m158744r("android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.chat.ui.h4
                    @Override // r40.InterfaceC39432g
                    public final void accept(Object obj) {
                        ShowLocationMapActivity.m37875T4(this.f33106a, (C38875b) obj);
                    }
                });
                return;
            }
        }
        new AlertDialog.Builder(this).setMessage(C8207R.string.public_open_gps_tip).setNegativeButton(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC9837d()).setPositiveButton(getResources().getString(C8207R.string.positive), new DialogInterfaceOnClickListenerC9836c()).setCancelable(false).show();
    }

    /* renamed from: a5 */
    public final boolean m37881a5() {
        if (OpenClientUtil.getBaiduMapVersion(this) >= 830) {
            return true;
        }
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final boolean m37886h5() {
        BDLocation bDLocationM87852h = LocationUtils.m87849g(getApplicationContext()).m87852h();
        if (bDLocationM87852h == null) {
            return false;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl("http://api.map.baidu.com/direction?origin=" + ((CharSequence) m37884e5("我的位置", bDLocationM87852h.getLatitude(), bDLocationM87852h.getLongitude())) + "&destination=" + ((CharSequence) m37884e5(this.f32871h.getName(), this.f32871h.getLatitude(), this.f32871h.getLongitude())) + "&mode=driving&output=html&src=北京世纪超星");
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent();
        intent.putExtra("webViewerParams", webViewerParams);
        intent.setClass(getApplicationContext(), WebAppViewerActivity.class);
        startActivity(intent);
        return true;
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 10500) {
            if (C22672a.m90856a(this)) {
                if (C22672a.m90859d(this)) {
                    LocationUtils.m87849g(getApplicationContext()).m87856l();
                    return;
                } else {
                    new C38876c(this).m158744r("android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.chat.ui.g4
                        @Override // r40.InterfaceC39432g
                        public final void accept(Object obj) {
                            ShowLocationMapActivity.m37876U4(this.f33098a, (C38875b) obj);
                        }
                    });
                    return;
                }
            }
            C6518a.m23605j(this, C8207R.string.public_permission_get_location_failed).m23623s();
            finish();
            return;
        }
        if (requestCode == 10501) {
            if (C22672a.m90859d(this)) {
                LocationUtils.m87849g(getApplicationContext()).m87856l();
                return;
            } else {
                finish();
                return;
            }
        }
        if (requestCode == 34710) {
            m37880j5();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f32867d) {
            BDLocation bDLocationM87852h = LocationUtils.m87849g(getApplicationContext()).m87852h();
            if (bDLocationM87852h != null) {
                m37888l5(new LatLng(bDLocationM87852h.getLatitude(), bDLocationM87852h.getLongitude()));
            }
        } else if (this.f32870g == v11) {
            if (m37881a5()) {
                m37885g5();
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else {
                if (m37882b5()) {
                    m37887i5();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                m37886h5();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_show_location_map);
        initView();
        AttMapLocation attMapLocation = (AttMapLocation) getIntent().getParcelableExtra("mapLocation");
        this.f32871h = attMapLocation;
        if (attMapLocation == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        initData();
        this.f32864a.f36796a.setVisibility(0);
        this.f32864a.f36798c.setText(C8207R.string.location_info);
        this.f32870g.setOnClickListener(this);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f32865b.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f32865b.onPause();
        LocationUtils.m87849g(getApplicationContext()).m87857m();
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
        this.f32865b.onResume();
        m37880j5();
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
}
