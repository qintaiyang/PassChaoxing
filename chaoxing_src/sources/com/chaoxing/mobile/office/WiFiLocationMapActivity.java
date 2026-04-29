package com.chaoxing.mobile.office;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.location.BDLocation;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.map.MyLocationData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.PoiInfo;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.geocode.GeoCodeResult;
import com.baidu.mapapi.search.geocode.GeoCoder;
import com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeResult;
import com.baidu.mapapi.utils.DistanceUtil;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20107k1;
import com.chaoxing.mobile.office.utils.C20124q0;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.widget.roundedimageview.RoundedImageView;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41857j;
import p770mj.C37762k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WiFiLocationMapActivity extends NetWorkDetectionActivity implements View.OnClickListener, OnGetGeoCoderResultListener, AdapterView.OnItemClickListener {

    /* renamed from: s */
    public static final int f72991s = 1;

    /* renamed from: t */
    public static final int f72992t = 2;

    /* renamed from: u */
    public static final int f72993u = 100;

    /* renamed from: b */
    public MapView f72994b;

    /* renamed from: c */
    public BaiduMap f72995c;

    /* renamed from: d */
    public ListView f72996d;

    /* renamed from: e */
    public TextView f72997e;

    /* renamed from: f */
    public ImageView f72998f;

    /* renamed from: g */
    public View f72999g;

    /* renamed from: h */
    public C20023j0 f73000h;

    /* renamed from: j */
    public TextView f73002j;

    /* renamed from: k */
    public LatLng f73003k;

    /* renamed from: l */
    public BDLocation f73004l;

    /* renamed from: m */
    public Button f73005m;

    /* renamed from: n */
    public View f73006n;

    /* renamed from: o */
    public BitmapDescriptor f73007o;

    /* renamed from: p */
    public boolean f73008p;

    /* renamed from: i */
    public final List<PoiInfo> f73001i = new ArrayList();

    /* renamed from: q */
    public final BaiduMap.OnMarkerClickListener f73009q = new C19811a();

    /* renamed from: r */
    public final C20124q0.c f73010r = new C20124q0.c() { // from class: com.chaoxing.mobile.office.n2
        @Override // com.chaoxing.mobile.office.utils.C20124q0.c
        /* renamed from: a */
        public final void mo79079a(boolean z11) {
            WiFiLocationMapActivity.m78294g5(this.f73623a, z11);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WiFiLocationMapActivity$a */
    public class C19811a implements BaiduMap.OnMarkerClickListener {
        public C19811a() {
        }

        @Override // com.baidu.mapapi.map.BaiduMap.OnMarkerClickListener
        public boolean onMarkerClick(Marker marker) {
            if (WiFiLocationMapActivity.this.f73003k != null && marker.getPosition() == WiFiLocationMapActivity.this.f73003k) {
                WiFiLocationMapActivity wiFiLocationMapActivity = WiFiLocationMapActivity.this;
                wiFiLocationMapActivity.m78307E5(wiFiLocationMapActivity, AccountManager.m97946E().m97969F().getPuid());
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WiFiLocationMapActivity$b */
    public class C19812b implements C20107k1.a {
        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: c */
        public boolean mo78317c() {
            return true;
        }

        public C19812b() {
        }

        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: b */
        public void mo78316b(BDLocation location) {
            if (C26119y.m106919e0(WiFiLocationMapActivity.this)) {
                return;
            }
            WiFiLocationMapActivity.this.f73004l = location;
            WiFiLocationMapActivity.this.f73003k = new LatLng(location.getLatitude(), location.getLongitude());
            WiFiLocationMapActivity.this.f72995c.setMyLocationData(new MyLocationData.Builder().accuracy(100.0f).direction(0.0f).latitude(location.getLatitude()).longitude(location.getLongitude()).build());
            WiFiLocationMapActivity.this.f73005m.setTextColor(-16737793);
            WiFiLocationMapActivity.this.f72995c.setMapStatus(MapStatusUpdateFactory.newLatLngZoom(WiFiLocationMapActivity.this.f73003k, 18.0f));
            WiFiLocationMapActivity.this.m78312x5();
            WiFiLocationMapActivity.this.f72995c.clear();
            WiFiLocationMapActivity.this.f72995c.addOverlay(new MarkerOptions().position(WiFiLocationMapActivity.this.f73003k).icon(BitmapDescriptorFactory.fromView(WiFiLocationMapActivity.this.f73006n)).zIndex(9).draggable(false));
        }

        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: a */
        public void mo78315a(BDLocation location) {
        }

        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: d */
        public void mo78318d(BDLocation location, boolean closeExactLocationPermission) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WiFiLocationMapActivity$c */
    public class C19813c extends AbstractC41857j<Drawable> {

        /* renamed from: k */
        public final /* synthetic */ RoundedImageView f73013k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19813c(ImageView view, final RoundedImageView val$headerIv) {
            super(view);
            this.f73013k = val$headerIv;
        }

        @Override // p1144z3.AbstractC41857j, p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            super.mo5114o(errorDrawable);
            this.f73013k.setImageDrawable(errorDrawable);
            WiFiLocationMapActivity wiFiLocationMapActivity = WiFiLocationMapActivity.this;
            wiFiLocationMapActivity.f73007o = BitmapDescriptorFactory.fromView(wiFiLocationMapActivity.f73006n);
        }

        @Override // p1144z3.AbstractC41857j, p1144z3.InterfaceC41863p
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull Drawable resource, @Nullable InterfaceC0070f<? super Drawable> transition) {
            super.mo5112b(resource, transition);
            this.f73013k.setImageDrawable(resource);
            WiFiLocationMapActivity wiFiLocationMapActivity = WiFiLocationMapActivity.this;
            wiFiLocationMapActivity.f73007o = BitmapDescriptorFactory.fromView(wiFiLocationMapActivity.f73006n);
        }

        @Override // p1144z3.AbstractC41857j
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public void mo53587u(@Nullable Drawable resource) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WiFiLocationMapActivity$d */
    public static class C19814d implements Comparator<PoiInfo> {

        /* renamed from: a */
        public final LatLng f73015a;

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(PoiInfo o12, PoiInfo o22) {
            double distance = DistanceUtil.getDistance(o12.location, this.f73015a);
            double distance2 = DistanceUtil.getDistance(o22.location, this.f73015a);
            if (distance == distance2) {
                return 0;
            }
            return distance < distance2 ? -1 : 1;
        }

        public C19814d(LatLng centerLatLng) {
            this.f73015a = centerLatLng;
        }
    }

    /* renamed from: G5 */
    public final void m78309G5() {
        this.f73008p = true;
        C20107k1.m79358e(getApplicationContext()).m79360g(new C19812b());
        C20107k1.m79358e(getApplicationContext()).m79362i();
    }

    private void initData() {
        ((TextView) findViewById(C8207R.id.tvTitle)).setText(getResources().getString(C8207R.string.refresh_location));
        this.f73005m.setText(C8207R.string.f26861ok);
        this.f73005m.setOnClickListener(this);
        this.f73005m.setTextColor(-6710887);
        C20023j0 c20023j0 = new C20023j0(this.f73001i);
        this.f73000h = c20023j0;
        this.f72996d.setAdapter((ListAdapter) c20023j0);
        BaiduMap map = this.f72994b.getMap();
        this.f72995c = map;
        map.setMyLocationEnabled(true);
        m78308F5();
        m78309G5();
        this.f72998f.setOnClickListener(this);
        this.f72996d.setOnItemClickListener(this);
        this.f73002j.setOnClickListener(this);
        C20124q0.m79404d().m79405c(getLocalClassName(), this.f73010r).m79407f(this);
        this.f72995c.setOnMarkerClickListener(this.f73009q);
    }

    private void initView() {
        findViewById(C8207R.id.btnLeft).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.o2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiLocationMapActivity.m78296i5(this.f73627a, view);
            }
        });
        this.f73005m = (Button) findViewById(C8207R.id.btnRight);
        this.f73002j = (TextView) findViewById(C8207R.id.locationTipsTv);
        this.f72994b = (MapView) findViewById(C8207R.id.mapView);
        this.f72996d = (ListView) findViewById(C8207R.id.locationLv);
        this.f72997e = (TextView) findViewById(C8207R.id.tvLoading);
        this.f72998f = (ImageView) findViewById(C8207R.id.refreshLocationIv);
        this.f72999g = findViewById(C8207R.id.viewLoading);
        m78314z5();
        m78001e5();
    }

    /* renamed from: A5 */
    public final void m78305A5() {
        startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 2);
    }

    /* renamed from: C5 */
    public final void m78306C5() {
        startActivityForResult(new Intent("android.settings.WIFI_SETTINGS"), 1);
    }

    /* renamed from: H5 */
    public void m78310H5(LatLng latLng) {
        this.f72995c.setMapStatus(MapStatusUpdateFactory.newLatLngZoom(latLng, this.f72995c.getMapStatus().zoom));
        this.f72995c.clear();
        this.f73003k = latLng;
        this.f72995c.addOverlay(new MarkerOptions().position(latLng).icon(BitmapDescriptorFactory.fromView(this.f73006n)).zIndex(9).draggable(false));
    }

    /* renamed from: w5 */
    public void m78311w5() {
        PoiInfo poiInfoM79080a = this.f73000h.m79080a();
        if (poiInfoM79080a == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("poiInfo", poiInfoM79080a);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: z5 */
    public final void m78314z5() {
        View viewInflate = View.inflate(this, C8207R.layout.item_map_marker_view, null);
        this.f73006n = viewInflate;
        RoundedImageView roundedImageView = (RoundedImageView) viewInflate.findViewById(C8207R.id.userHeaderIv);
        ComponentCallbacks2C5403c.m17357H(this).mo17582U(new C5576h().mo18336x0(C25727R.drawable.icon_user_head_portrait).mo18337y(C25727R.drawable.icon_user_head_portrait)).load(AccountManager.m97946E().m97969F().getPic()).m17544j1(new C19813c(roundedImageView, roundedImageView));
    }

    /* renamed from: g5 */
    public static /* synthetic */ void m78294g5(WiFiLocationMapActivity wiFiLocationMapActivity, boolean z11) {
        wiFiLocationMapActivity.getClass();
        if (!C26119y.m106919e0(wiFiLocationMapActivity)) {
            wiFiLocationMapActivity.m78313y5();
        }
    }

    /* renamed from: h5 */
    public static /* synthetic */ void m78295h5(WiFiLocationMapActivity wiFiLocationMapActivity) {
        wiFiLocationMapActivity.m78308F5();
        if (C20077a2.m79215C(wiFiLocationMapActivity) && C20077a2.m79220H(wiFiLocationMapActivity)) {
            wiFiLocationMapActivity.f73002j.setVisibility(8);
        } else {
            wiFiLocationMapActivity.f73002j.setVisibility(0);
        }
        if (!C20077a2.m79215C(wiFiLocationMapActivity) && !C20077a2.m79220H(wiFiLocationMapActivity)) {
            return;
        }
        wiFiLocationMapActivity.m78309G5();
    }

    /* renamed from: i5 */
    public static /* synthetic */ void m78296i5(WiFiLocationMapActivity wiFiLocationMapActivity, View view) {
        wiFiLocationMapActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        wiFiLocationMapActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: j5 */
    public static /* synthetic */ void m78297j5(final WiFiLocationMapActivity wiFiLocationMapActivity) {
        wiFiLocationMapActivity.getClass();
        wiFiLocationMapActivity.runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.office.m2
            @Override // java.lang.Runnable
            public final void run() {
                WiFiLocationMapActivity.m78295h5(this.f73619a);
            }
        });
    }

    /* renamed from: E5 */
    public void m78307E5(Context context, String puid) {
        if (!AccountManager.m97946E().m98012c0()) {
            C37762k.m155291a(context, null, puid);
        }
    }

    /* renamed from: F5 */
    public final void m78308F5() {
        if (!C20077a2.m79215C(this)) {
            this.f73002j.setVisibility(0);
            this.f73002j.setText(getResources().getString(C8207R.string.open_gps_button_tips));
        } else if (!C20077a2.m79220H(this)) {
            this.f73002j.setVisibility(0);
            this.f73002j.setText(getResources().getString(C8207R.string.open_wifi_button_tips));
        }
    }

    @Override // com.chaoxing.mobile.office.NetWorkDetectionActivity
    /* renamed from: U4 */
    public void mo77956U4() {
        super.mo77956U4();
        m78313y5();
    }

    @Override // com.chaoxing.mobile.office.NetWorkDetectionActivity
    /* renamed from: a5 */
    public void mo77963a5() {
        super.mo77963a5();
        this.f72998f.performClick();
        m78313y5();
    }

    @Override // com.chaoxing.mobile.office.NetWorkDetectionActivity
    /* renamed from: b5 */
    public void mo77964b5() {
        super.mo77964b5();
        this.f73002j.setVisibility(0);
    }

    @Override // com.chaoxing.mobile.office.NetWorkDetectionActivity
    /* renamed from: c5 */
    public void mo78000c5() {
        super.mo78000c5();
        m78313y5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            m78313y5();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (this.f72999g.getVisibility() == 0) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11 == this.f72998f) {
            m78309G5();
        } else if (this.f73005m == v11) {
            m78311w5();
        } else if (v11 == this.f73002j) {
            if (!C20077a2.m79215C(this)) {
                m78305A5();
            } else {
                m78306C5();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.office.NetWorkDetectionActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_wifi_location_map);
        initView();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.office.NetWorkDetectionActivity, com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f72994b.onDestroy();
        C20107k1.m79358e(this).m79363j();
        C20124q0.m79404d().m79408g(getLocalClassName());
    }

    @Override // com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener
    public void onGetReverseGeoCodeResult(ReverseGeoCodeResult result) {
        LatLng latLng;
        if (!C26119y.m106919e0(this)) {
            this.f72997e.setVisibility(8);
            this.f73001i.clear();
            if (result != null && !C22766f.m91330a(result.getPoiList()) && result.error == SearchResult.ERRORNO.NO_ERROR) {
                List<PoiInfo> poiList = result.getPoiList();
                if (!C22766f.m91330a(poiList)) {
                    Collections.sort(poiList, new C19814d(this.f72995c.getMapStatus().target));
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = 0; i11 < poiList.size(); i11++) {
                        PoiInfo poiInfo = poiList.get(i11);
                        if (poiInfo != null && (latLng = this.f73003k) != null && DistanceUtil.getDistance(poiInfo.location, latLng) <= 100.0d) {
                            arrayList.add(poiInfo);
                        }
                    }
                    this.f73001i.addAll(arrayList);
                    if (C20077a2.m79216D(this.f73004l)) {
                        PoiInfo poiInfo2 = new PoiInfo();
                        if (!C22766f.m91330a(this.f73004l.getPoiList())) {
                            poiInfo2.name = this.f73004l.getPoiList().get(0).getName();
                        } else {
                            poiInfo2.name = this.f73004l.getAddrStr();
                        }
                        poiInfo2.address = this.f73004l.getAddrStr();
                        poiInfo2.location = new LatLng(this.f73004l.getLatitude(), this.f73004l.getLongitude());
                        poiInfo2.city = this.f73004l.getCity();
                        this.f73001i.add(0, poiInfo2);
                    }
                }
                if (!C22766f.m91330a(this.f73001i)) {
                    this.f73000h.m79081b(this.f73001i.get(0));
                }
                this.f73000h.notifyDataSetChanged();
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(@NonNull AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        PoiInfo poiInfo = (PoiInfo) parent.getItemAtPosition(position);
        if (poiInfo != null && poiInfo != this.f73000h.m79080a()) {
            this.f73000h.m79081b(poiInfo);
            m78310H5(poiInfo.location);
            this.f73000h.notifyDataSetChanged();
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f72994b.onPause();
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
        this.f72994b.onResume();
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
    public void m78312x5() {
        GeoCoder geoCoderNewInstance = GeoCoder.newInstance();
        geoCoderNewInstance.setOnGetGeoCodeResultListener(this);
        this.f72997e.setVisibility(0);
        geoCoderNewInstance.reverseGeoCode(new ReverseGeoCodeOption().location(this.f72995c.getMapStatus().target).newVersion(1));
    }

    /* renamed from: y5 */
    public final void m78313y5() {
        getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.l2
            @Override // java.lang.Runnable
            public final void run() {
                WiFiLocationMapActivity.m78297j5(this.f73615a);
            }
        }, 50L);
    }

    @Override // com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener
    public void onGetGeoCodeResult(GeoCodeResult geoCodeResult) {
    }
}
