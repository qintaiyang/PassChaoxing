package com.chaoxing.mobile.chat.p217ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.baidu.location.BDLocation;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.MyLocationData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.PoiInfo;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.geocode.GeoCodeResult;
import com.baidu.mapapi.search.geocode.GeoCoder;
import com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeResult;
import com.baidu.mapapi.search.sug.OnGetSuggestionResultListener;
import com.baidu.mapapi.search.sug.SuggestionResult;
import com.baidu.mapapi.search.sug.SuggestionSearch;
import com.baidu.mapapi.search.sug.SuggestionSearchOption;
import com.baidu.mapapi.utils.DistanceUtil;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttMapLocation;
import com.chaoxing.mobile.chat.widget.LocationMapView;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.common.TitleBarView;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.sign.util.LocationUtils;
import com.chaoxing.mobile.study.util.C22672a;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22798v;
import com.fanzhou.util.C26119y;
import com.google.android.material.snackbar.Snackbar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p1063wv.C41243d;
import p1156zg.C41939h;
import p20.C38875b;
import p20.C38876c;
import p961t9.C40262a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MyLocationMapActivity extends BaseActivity implements View.OnClickListener, AdapterView.OnItemClickListener, InterfaceC10884f {

    /* renamed from: H */
    public static final int f32705H = 16529;

    /* renamed from: I */
    public static final int f32706I = 16530;

    /* renamed from: A */
    public boolean f32707A;

    /* renamed from: B */
    public String f32708B;

    /* renamed from: C */
    public int f32709C;

    /* renamed from: D */
    public List<PoiInfo> f32710D;

    /* renamed from: G */
    public boolean f32713G;

    /* renamed from: a */
    public SearchBar f32714a;

    /* renamed from: b */
    public ImageView f32715b;

    /* renamed from: c */
    public EditText f32716c;

    /* renamed from: d */
    public Button f32717d;

    /* renamed from: e */
    public View f32718e;

    /* renamed from: f */
    public View f32719f;

    /* renamed from: g */
    public TitleBarView f32720g;

    /* renamed from: h */
    public MapView f32721h;

    /* renamed from: i */
    public BaiduMap f32722i;

    /* renamed from: j */
    public LocationMapView f32723j;

    /* renamed from: k */
    public ListView f32724k;

    /* renamed from: l */
    public ListView f32725l;

    /* renamed from: m */
    public TextView f32726m;

    /* renamed from: n */
    public ImageView f32727n;

    /* renamed from: o */
    public View f32728o;

    /* renamed from: p */
    public TextView f32729p;

    /* renamed from: q */
    public C9926m3 f32730q;

    /* renamed from: r */
    public C9931n3 f32731r;

    /* renamed from: s */
    public GeoCoder f32732s;

    /* renamed from: t */
    public SuggestionSearch f32733t;

    /* renamed from: x */
    public boolean f32737x;

    /* renamed from: y */
    public int f32738y;

    /* renamed from: z */
    public String f32739z;

    /* renamed from: u */
    public boolean f32734u = false;

    /* renamed from: v */
    public List<PoiInfo> f32735v = new ArrayList();

    /* renamed from: w */
    public List<PoiInfo> f32736w = new ArrayList();

    /* renamed from: E */
    public boolean f32711E = true;

    /* renamed from: F */
    public boolean f32712F = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$a */
    public class C9792a implements LocationUtils.InterfaceC22023a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$a$a */
        public class a implements BaiduMap.OnMapStatusChangeListener {
            @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
            public void onMapStatusChangeStart(MapStatus mapStatus) {
            }

            public a() {
            }

            @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
            public void onMapStatusChangeFinish(MapStatus mapStatus) {
                MyLocationMapActivity.this.m37784L5();
            }

            @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
            public void onMapStatusChangeStart(MapStatus mapStatus, int i11) {
            }

            @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
            public void onMapStatusChange(MapStatus mapStatus) {
            }
        }

        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: c */
        public boolean mo37168c() {
            return false;
        }

        public C9792a() {
        }

        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: a */
        public void mo37166a(BDLocation location) {
            Log.d("location:", C40262a.m163454g(location));
            if (location.getLocType() == 167) {
                MyLocationMapActivity.this.m37759Z5();
            }
        }

        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: b */
        public void mo37167b(BDLocation location) {
            if (C26119y.m106919e0(MyLocationMapActivity.this)) {
                return;
            }
            if (location.getLocType() == 62) {
                MyLocationMapActivity.this.m37759Z5();
                return;
            }
            LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
            MyLocationMapActivity.this.f32708B = location.getCity();
            MyLocationMapActivity.this.f32722i.setMyLocationData(new MyLocationData.Builder().accuracy(location.getRadius()).direction(0.0f).latitude(location.getLatitude()).longitude(location.getLongitude()).build());
            if (MyLocationMapActivity.this.f32734u) {
                return;
            }
            C41939h.m169691c().m169699k(MyLocationMapActivity.this.f32708B);
            MyLocationMapActivity.this.f32720g.f36801f.setTextColor(-16737793);
            MyLocationMapActivity.this.f32722i.setMapStatus(MapStatusUpdateFactory.newLatLngZoom(latLng, 18.0f));
            MyLocationMapActivity.this.m37784L5();
            MyLocationMapActivity.this.f32722i.setOnMapStatusChangeListener(new a());
            MyLocationMapActivity.this.f32723j.setVisibility(0);
            MyLocationMapActivity.this.f32734u = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$b */
    public class DialogInterfaceOnClickListenerC9793b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9793b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C22672a.m90860e(MyLocationMapActivity.this, 10500);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$c */
    public class DialogInterfaceOnClickListenerC9794c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9794c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (C22672a.m90858c(MyLocationMapActivity.this)) {
                C6518a.m23606k(MyLocationMapActivity.this, "未开启高精度位置信息服务").m23623s();
                LocationUtils.m87849g(MyLocationMapActivity.this.getApplicationContext()).m87856l();
            } else {
                C6518a.m23606k(MyLocationMapActivity.this, "开启位置信息服务失败").m23623s();
                MyLocationMapActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$d */
    public class DialogInterfaceOnClickListenerC9795d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9795d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MyLocationMapActivity.this.m37750R5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$e */
    public class DialogInterfaceOnClickListenerC9796e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9796e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MyLocationMapActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$f */
    public class DialogInterfaceOnDismissListenerC9797f implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC9797f() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            MyLocationMapActivity.this.f32713G = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$g */
    public class ViewOnClickListenerC9798g implements View.OnClickListener {
        public ViewOnClickListenerC9798g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            try {
                Intent intent = new Intent();
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", C6759c.m24570a().getPackageName(), null));
                MyLocationMapActivity.this.startActivityForResult(intent, 16530);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$h */
    public class ViewOnKeyListenerC9799h implements View.OnKeyListener {
        public ViewOnKeyListenerC9799h() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View v11, int keyCode, KeyEvent event) {
            if (keyCode != 66 || event.getAction() != 0) {
                return false;
            }
            String string = MyLocationMapActivity.this.f32716c.getText().toString();
            if (TextUtils.isEmpty(string)) {
                return true;
            }
            MyLocationMapActivity.this.m37785O5(string);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$i */
    public class C9800i implements TextWatcher {
        public C9800i() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String string = s11.toString();
            if (!TextUtils.isEmpty(string)) {
                MyLocationMapActivity.this.f32712F = true;
                MyLocationMapActivity.this.m37785O5(string);
                MyLocationMapActivity.this.f32729p.setVisibility(8);
            } else {
                MyLocationMapActivity.this.f32712F = false;
                MyLocationMapActivity.this.m37757X5();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$j */
    public class C9801j implements AdapterView.OnItemClickListener {
        public C9801j() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            PoiInfo poiInfo = (PoiInfo) parent.getItemAtPosition(position);
            if (poiInfo != null && poiInfo != MyLocationMapActivity.this.f32731r.m38022a()) {
                MyLocationMapActivity.this.f32731r.m38023b(poiInfo);
                MyLocationMapActivity.this.m37789b6(poiInfo.location);
                MyLocationMapActivity.this.f32731r.notifyDataSetChanged();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$k */
    public class C9802k implements OnGetSuggestionResultListener {

        /* renamed from: a */
        public final /* synthetic */ String f32751a;

        public C9802k(final String val$keyword) {
            this.f32751a = val$keyword;
        }

        @Override // com.baidu.mapapi.search.sug.OnGetSuggestionResultListener
        public void onGetSuggestionResult(SuggestionResult result) {
            if (C26119y.m106919e0(MyLocationMapActivity.this)) {
                return;
            }
            MyLocationMapActivity.this.f32728o.setVisibility(8);
            if (MyLocationMapActivity.this.f32712F) {
                if (result == null || result.error != SearchResult.ERRORNO.NO_ERROR) {
                    C6518a.m23606k(MyLocationMapActivity.this, "地址查询失败！").m23623s();
                    return;
                }
                MyLocationMapActivity.this.f32736w.clear();
                List<SuggestionResult.SuggestionInfo> allSuggestions = result.getAllSuggestions();
                ArrayList arrayList = new ArrayList();
                if (allSuggestions != null && !allSuggestions.isEmpty()) {
                    for (SuggestionResult.SuggestionInfo suggestionInfo : allSuggestions) {
                        if (suggestionInfo.f13699pt == null) {
                            break;
                        }
                        PoiInfo poiInfo = new PoiInfo();
                        poiInfo.setName(suggestionInfo.key);
                        poiInfo.setAddress(suggestionInfo.address);
                        poiInfo.setLocation(suggestionInfo.f13699pt);
                        LatLng latLng = suggestionInfo.f13699pt;
                        poiInfo.location = new LatLng(latLng.latitude, latLng.longitude);
                        arrayList.add(poiInfo);
                    }
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList, new C9806o(MyLocationMapActivity.this.f32722i.getMapStatus().target));
                    MyLocationMapActivity.this.f32736w.addAll(arrayList);
                }
                MyLocationMapActivity.this.f32739z = this.f32751a;
                MyLocationMapActivity.this.f32731r.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$l */
    public class C9803l implements OnGetGeoCoderResultListener {
        public C9803l() {
        }

        @Override // com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener
        public void onGetGeoCodeResult(GeoCodeResult result) {
            if (result != null) {
                SearchResult.ERRORNO errorno = SearchResult.ERRORNO.NO_ERROR;
            }
        }

        @Override // com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener
        public void onGetReverseGeoCodeResult(ReverseGeoCodeResult result) {
            if (C26119y.m106919e0(MyLocationMapActivity.this)) {
                return;
            }
            MyLocationMapActivity.this.f32726m.setVisibility(8);
            MyLocationMapActivity.this.f32735v.clear();
            if (result == null || result.error != SearchResult.ERRORNO.NO_ERROR) {
                C6518a.m23606k(MyLocationMapActivity.this, "地址查询失败！").m23623s();
            }
            List<PoiInfo> poiList = result.getPoiList();
            if (poiList != null) {
                Collections.sort(poiList, new C9806o(MyLocationMapActivity.this.f32722i.getMapStatus().target));
                MyLocationMapActivity.this.f32735v.addAll(poiList);
            }
            if (!MyLocationMapActivity.this.f32735v.isEmpty()) {
                MyLocationMapActivity.this.f32730q.m38006b((PoiInfo) MyLocationMapActivity.this.f32735v.get(0));
            }
            MyLocationMapActivity.this.f32730q.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$m */
    public class C9804m implements BaiduMap.SnapshotReadyCallback {

        /* renamed from: a */
        public final /* synthetic */ PoiInfo f32754a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$m$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Bitmap val$bitmap;

            public a(final Bitmap val$bitmap) {
                this.val$bitmap = val$bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Bitmap bitmapM37783K5 = MyLocationMapActivity.this.m37783K5(this.val$bitmap);
                C9804m c9804m = C9804m.this;
                Attachment attachmentM37782J5 = MyLocationMapActivity.this.m37782J5(c9804m.f32754a);
                if (MyLocationMapActivity.this.f32738y == C10883e.f36826J) {
                    MyLocationMapActivity.this.m37788U5(new ArrayList(), attachmentM37782J5);
                } else {
                    MyLocationMapActivity.this.m37790c6(bitmapM37783K5, attachmentM37782J5);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9804m(final PoiInfo val$poiInfo) {
            this.f32754a = val$poiInfo;
        }

        @Override // com.baidu.mapapi.map.BaiduMap.SnapshotReadyCallback
        public void onSnapshotReady(final Bitmap bitmap) {
            if (C26119y.m106919e0(MyLocationMapActivity.this)) {
                return;
            }
            new Thread(new a(bitmap)).start();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$n */
    public class C9805n implements C22798v.m {

        /* renamed from: a */
        public final /* synthetic */ Attachment f32756a;

        public C9805n(final Attachment val$attachment) {
            this.f32756a = val$attachment;
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: a */
        public void mo29108a(String errorMsg) {
            if (C26119y.m106919e0(MyLocationMapActivity.this)) {
                return;
            }
            C6518a.m23605j(MyLocationMapActivity.this, C8207R.string.send_failure_please).m23623s();
            MyLocationMapActivity.this.f32728o.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: b */
        public void mo29109b(List<String> listUrl) {
            if (C26119y.m106919e0(MyLocationMapActivity.this)) {
                return;
            }
            if (listUrl != null && !listUrl.isEmpty()) {
                MyLocationMapActivity.this.m37788U5(listUrl, this.f32756a);
            } else {
                C6518a.m23606k(MyLocationMapActivity.this, "发送失败！请稍后重试！").m23623s();
                MyLocationMapActivity.this.f32728o.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyLocationMapActivity$o */
    public static class C9806o implements Comparator<PoiInfo> {

        /* renamed from: a */
        public LatLng f32758a;

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(PoiInfo o12, PoiInfo o22) {
            double distance = DistanceUtil.getDistance(o12.location, this.f32758a);
            double distance2 = DistanceUtil.getDistance(o22.location, this.f32758a);
            if (distance == distance2) {
                return 0;
            }
            return distance < distance2 ? -1 : 1;
        }

        public C9806o(LatLng centerLatLng) {
            this.f32758a = centerLatLng;
        }
    }

    /* renamed from: I5 */
    public static boolean m37749I5(Context context, String... permissions) {
        if (permissions != null && permissions.length != 0) {
            for (String str : permissions) {
                if (ContextCompat.checkSelfPermission(context, str) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: W5 */
    public static boolean m37755W5(Activity activity, String... permissions) {
        if (permissions != null && permissions.length != 0) {
            for (String str : permissions) {
                if (ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: Y5 */
    private void m37758Y5() {
        this.f32713G = true;
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24883z(C8207R.string.request_permission_location);
        customerDialog.m24867L(C8207R.string.go_settings, new DialogInterfaceOnClickListenerC9795d());
        customerDialog.m24862G(R.string.cancel, new DialogInterfaceOnClickListenerC9796e());
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC9797f());
        customerDialog.show();
    }

    /* renamed from: H5 */
    public final void m37781H5() {
        this.f32707A = false;
        C8162a.m31301a(getCurrentFocus());
        this.f32716c.getText().clear();
        this.f32739z = null;
        this.f32736w.clear();
        this.f32731r.notifyDataSetChanged();
        this.f32719f.setVisibility(8);
        this.f32718e.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R5 */
    public void m37750R5() {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", getPackageName(), null));
            startActivityForResult(intent, 16529);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X5 */
    public void m37757X5() {
        this.f32736w.clear();
        if (this.f32709C == 1) {
            this.f32736w.addAll(this.f32710D);
            this.f32729p.setVisibility(0);
        } else {
            this.f32729p.setVisibility(8);
        }
        this.f32731r.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z5 */
    public void m37759Z5() {
        if (this.f32711E) {
            this.f32711E = false;
            Snackbar.make(getWindow().getDecorView(), C8207R.string.location_tips, -2).setAction(C8207R.string.camera_no_pression_open_setting, new ViewOnClickListenerC9798g()).show();
        }
    }

    /* renamed from: a6 */
    private void m37761a6() {
        if (this.f32713G) {
            return;
        }
        new C38876c(this).m158745s("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.chat.ui.x3
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                MyLocationMapActivity.m37751T4(this.f33407a, (C38875b) obj);
            }
        });
    }

    private void initData() {
        LatLng latLng;
        C9926m3 c9926m3 = new C9926m3(this.f32735v);
        this.f32730q = c9926m3;
        this.f32724k.setAdapter((ListAdapter) c9926m3);
        BaiduMap map = this.f32721h.getMap();
        this.f32722i = map;
        map.setMyLocationEnabled(true);
        String strM91367f = C22775j0.m91367f(this, LocationUtils.f81329h, "");
        if (!TextUtils.isEmpty(strM91367f) && (latLng = (LatLng) C41243d.m166798a().m107935r(strM91367f, LatLng.class)) != null) {
            this.f32722i.setMapStatus(MapStatusUpdateFactory.newLatLngZoom(latLng, 18.0f));
        }
        LocationUtils.m87849g(getApplicationContext()).m87855k(this, new C9792a());
        this.f32727n.setOnClickListener(this);
        this.f32724k.setOnItemClickListener(this);
    }

    private void initView() {
        this.f32720g = (TitleBarView) C6783l.m24760j(this, C8207R.id.viewTitleBar);
        this.f32721h = (MapView) C6783l.m24760j(this, C8207R.id.bmapView);
        this.f32723j = (LocationMapView) C6783l.m24760j(this, C8207R.id.locationView);
        this.f32724k = (ListView) C6783l.m24760j(this, C8207R.id.lvAddress);
        this.f32725l = (ListView) C6783l.m24760j(this, C8207R.id.lvSearchAddress);
        this.f32715b = (ImageView) findViewById(C8207R.id.iv_clear);
        this.f32716c = (EditText) findViewById(C8207R.id.et_keyword);
        this.f32717d = (Button) findViewById(C8207R.id.btn_right);
        this.f32714a = (SearchBar) findViewById(C8207R.id.search_bar);
        this.f32718e = findViewById(C8207R.id.ll_address);
        this.f32719f = findViewById(C8207R.id.ll_search_address);
        this.f32726m = (TextView) C6783l.m24760j(this, C8207R.id.tvLoading);
        this.f32727n = (ImageView) C6783l.m24760j(this, C8207R.id.ivStartLocated);
        this.f32728o = C6783l.m24760j(this, C8207R.id.viewLoading);
        TextView textView = (TextView) findViewById(C8207R.id.tv_history_tag);
        this.f32729p = textView;
        textView.setVisibility(8);
    }

    @Override // com.chaoxing.mobile.common.InterfaceC10884f
    /* renamed from: D5 */
    public String mo31697D5() {
        String str = this.f32739z;
        return str != null ? str : "";
    }

    /* renamed from: J5 */
    public final Attachment m37782J5(PoiInfo poiInfo) {
        AttMapLocation attMapLocation = new AttMapLocation();
        attMapLocation.setId(UUID.randomUUID().toString());
        LatLng latLng = poiInfo.location;
        if (latLng != null) {
            attMapLocation.setLatitude(latLng.latitude);
            attMapLocation.setLongitude(poiInfo.location.longitude);
        }
        attMapLocation.setName(poiInfo.name);
        attMapLocation.setAddress(poiInfo.address);
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(33);
        attachment.setAtt_map_location(attMapLocation);
        return attachment;
    }

    /* renamed from: L5 */
    public void m37784L5() {
        if (this.f32732s == null) {
            this.f32732s = GeoCoder.newInstance();
            this.f32732s.setOnGetGeoCodeResultListener(new C9803l());
        }
        this.f32726m.setVisibility(0);
        this.f32732s.reverseGeoCode(new ReverseGeoCodeOption().location(this.f32722i.getMapStatus().target).newVersion(1));
    }

    /* renamed from: O5 */
    public final void m37785O5(String keyword) {
        if (this.f32733t == null) {
            this.f32733t = SuggestionSearch.newInstance();
        }
        this.f32733t.setOnGetSuggestionResultListener(new C9802k(keyword));
        this.f32728o.setVisibility(0);
        this.f32733t.requestSuggestion(new SuggestionSearchOption().city(!TextUtils.isEmpty(this.f32708B) ? this.f32708B : "全国").keyword(keyword));
    }

    /* renamed from: P5 */
    public final void m37786P5() {
        C9931n3 c9931n3 = new C9931n3(this.f32736w);
        this.f32731r = c9931n3;
        this.f32725l.setAdapter((ListAdapter) c9931n3);
        this.f32714a.setOnClickListener(this);
        this.f32715b.setOnClickListener(this);
        this.f32717d.setOnClickListener(this);
        this.f32716c.setOnKeyListener(new ViewOnKeyListenerC9799h());
        this.f32716c.addTextChangedListener(new C9800i());
        this.f32725l.setOnItemClickListener(new C9801j());
    }

    /* renamed from: T5 */
    public void m37787T5() {
        PoiInfo poiInfoM38022a = this.f32707A ? this.f32731r.m38022a() : this.f32730q.m38005a();
        if (poiInfoM38022a == null) {
            return;
        }
        this.f32728o.setVisibility(0);
        this.f32722i.setMyLocationEnabled(false);
        this.f32722i.snapshot(new C9804m(poiInfoM38022a));
    }

    /* renamed from: U5 */
    public final void m37788U5(List<String> listUrl, Attachment attachment) {
        Intent intent = new Intent();
        if (C33960f.m137141q(listUrl)) {
            attachment.getAtt_map_location().setIconUrl(listUrl.get(0));
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(attachment);
        intent.putParcelableArrayListExtra("attachmentList", arrayList);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: b6 */
    public void m37789b6(LatLng latLng) {
        this.f32722i.setMapStatus(MapStatusUpdateFactory.newLatLngZoom(latLng, this.f32722i.getMapStatus().zoom));
    }

    /* renamed from: c6 */
    public final void m37790c6(Bitmap bitmap, final Attachment attachment) {
        C22798v.m91504u(this, bitmap, new C9805n(attachment));
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m37751T4(MyLocationMapActivity myLocationMapActivity, C38875b c38875b) {
        myLocationMapActivity.getClass();
        if (c38875b.f141759b) {
            myLocationMapActivity.f32713G = false;
            if (C22672a.m90856a(myLocationMapActivity)) {
                LocationUtils.m87849g(myLocationMapActivity.getApplicationContext()).m87856l();
                return;
            }
            if (C22672a.m90858c(myLocationMapActivity)) {
                C6518a.m23606k(myLocationMapActivity, "建议开启高精度位置信息服务").m23623s();
                LocationUtils.m87849g(myLocationMapActivity.getApplicationContext()).m87856l();
                return;
            }
            CustomerDialog customerDialog = new CustomerDialog(myLocationMapActivity);
            customerDialog.m24858C("请开启位置信息服务，开启后如果依然无法定位，请检查位置信息服务为高精度模式后重试");
            customerDialog.m24867L(R.string.ok, myLocationMapActivity.new DialogInterfaceOnClickListenerC9793b());
            customerDialog.m24862G(R.string.cancel, myLocationMapActivity.new DialogInterfaceOnClickListenerC9794c());
            customerDialog.setCanceledOnTouchOutside(false);
            customerDialog.setCancelable(false);
            customerDialog.show();
            return;
        }
        if (c38875b.f141760c) {
            myLocationMapActivity.m37758Y5();
        } else {
            myLocationMapActivity.m37758Y5();
        }
    }

    /* renamed from: V5 */
    private void m37753V5() {
        m37786P5();
        initData();
        this.f32737x = getIntent().getBooleanExtra("hasPermission", false);
        this.f32709C = getIntent().getIntExtra("showHistory", 0);
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("historyList");
        this.f32710D = parcelableArrayListExtra;
        if (parcelableArrayListExtra == null) {
            this.f32710D = new ArrayList();
        }
        this.f32738y = getIntent().getIntExtra(C10883e.f36843a, 0);
        this.f32720g.f36796a.setVisibility(0);
        this.f32720g.f36798c.setText(C8207R.string.attach_location);
        this.f32720g.f36801f.setVisibility(0);
        this.f32720g.f36801f.setText(C8207R.string.f26861ok);
        this.f32720g.f36801f.setOnClickListener(this);
        this.f32720g.f36801f.setTextColor(-6710887);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 10500) {
            if (C22672a.m90856a(this)) {
                LocationUtils.m87849g(getApplicationContext()).m87856l();
                return;
            } else if (C22672a.m90858c(this)) {
                C6518a.m23606k(this, "未开启高精度位置信息服务").m23623s();
                LocationUtils.m87849g(getApplicationContext()).m87856l();
                return;
            } else {
                C6518a.m23606k(this, "开启位置信息服务失败").m23623s();
                finish();
                return;
            }
        }
        if (requestCode != 16529) {
            if (requestCode == 10501) {
                if (C22672a.m90859d(this)) {
                    LocationUtils.m87849g(getApplicationContext()).m87856l();
                    return;
                } else {
                    C6518a.m23605j(this, C8207R.string.public_permission_get_location_failed).m23623s();
                    finish();
                    return;
                }
            }
            if (requestCode == 16530) {
                m37761a6();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (this.f32728o.getVisibility() == 0) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11 == this.f32727n) {
            BDLocation bDLocationM87852h = LocationUtils.m87849g(getApplicationContext()).m87852h();
            if (bDLocationM87852h != null) {
                m37789b6(new LatLng(bDLocationM87852h.getLatitude(), bDLocationM87852h.getLongitude()));
                m37781H5();
                m37784L5();
            }
        } else if (this.f32720g.f36801f == v11) {
            m37787T5();
        } else if (v11 == this.f32714a) {
            this.f32707A = true;
            this.f32718e.setVisibility(8);
            this.f32719f.setVisibility(0);
            C8162a.m31305e(this.f32716c);
            m37757X5();
        } else if (v11 == this.f32715b) {
            this.f32716c.getText().clear();
        } else if (v11 == this.f32717d) {
            m37781H5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_my_location_map);
        initView();
        m37753V5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f32721h.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        PoiInfo poiInfo = (PoiInfo) parent.getItemAtPosition(position);
        if (poiInfo != null && poiInfo != this.f32730q.m38005a()) {
            this.f32730q.m38006b(poiInfo);
            m37789b6(poiInfo.location);
            this.f32730q.notifyDataSetChanged();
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
        this.f32721h.onPause();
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
        this.f32721h.onResume();
        if (this.f32737x) {
            LocationUtils.m87849g(getApplicationContext()).m87856l();
            this.f32737x = false;
        } else {
            m37761a6();
        }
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

    /* renamed from: K5 */
    public final Bitmap m37783K5(Bitmap bitmap) {
        return bitmap;
    }
}
