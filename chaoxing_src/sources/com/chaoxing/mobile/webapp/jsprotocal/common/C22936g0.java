package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.PoiInfo;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttMapLocation;
import com.chaoxing.mobile.chat.p217ui.MyLocationMapActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.study.util.C22672a;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p011aa.C0117a;
import p20.C38875b;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CUSTOM_LOCATION")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22936g0 extends AbstractC22898a {

    /* renamed from: m */
    public static final int f84683m = 16393;

    /* renamed from: n */
    public static final int f84684n = 16400;

    /* renamed from: k */
    public int f84685k;

    /* renamed from: l */
    public ArrayList<PoiInfo> f84686l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.g0$a */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C22672a.m90860e(C22936g0.this.f84530a, 10500);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.g0$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (!C22672a.m90858c(C22936g0.this.f84530a)) {
                C6518a.m23606k(C22936g0.this.f84530a, "开启位置信息服务失败").m23623s();
            } else {
                C6518a.m23606k(C22936g0.this.f84530a, "未开启高精度位置信息服务").m23623s();
                C22936g0.this.m92103O();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.g0$c */
    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C22936g0.this.m92104P();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.g0$d */
    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C6518a.m23605j(C22936g0.this.f84530a, C8207R.string.request_permission_location_failed).m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public void m92103O() {
        Intent intent = new Intent(this.f84530a, (Class<?>) MyLocationMapActivity.class);
        intent.putExtra("hasPermission", true);
        intent.putExtra("showHistory", this.f84685k);
        intent.putParcelableArrayListExtra("historyList", this.f84686l);
        intent.putExtra(C10883e.f36843a, C10883e.f36826J);
        m91910k().startActivityForResult(intent, f84684n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public void m92104P() {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", this.f84530a.getPackageName(), null));
            m91904D(intent, f84683m);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Q */
    private void m92105Q() {
        CustomerDialog customerDialog = new CustomerDialog(this.f84530a);
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24883z(C8207R.string.request_permission_location);
        customerDialog.m24867L(C8207R.string.go_settings, new c());
        customerDialog.m24862G(R.string.cancel, new d());
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: R */
    private void m92106R() {
        new C38876c(m91910k()).m158745s("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.f0
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C22936g0.m92095G(this.f84656a, (C38875b) obj);
            }
        });
    }

    public C22936g0(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84685k = 0;
        this.f84686l = new ArrayList<>();
    }

    /* renamed from: G */
    public static /* synthetic */ void m92095G(C22936g0 c22936g0, C38875b c38875b) {
        c22936g0.getClass();
        if (c38875b.f141759b) {
            if (C22672a.m90856a(c22936g0.f84530a)) {
                c22936g0.m92103O();
                return;
            }
            if (C22672a.m90858c(c22936g0.f84530a)) {
                C6518a.m23606k(c22936g0.f84530a, "建议开启高精度位置信息服务").m23623s();
                c22936g0.m92103O();
                return;
            }
            CustomerDialog customerDialog = new CustomerDialog(c22936g0.f84530a);
            customerDialog.m24858C("请开启位置信息服务，开启后如果依然无法定位，请检查位置信息服务为高精度模式后重试");
            customerDialog.m24867L(R.string.ok, c22936g0.new a());
            customerDialog.m24862G(R.string.cancel, c22936g0.new b());
            customerDialog.setCanceledOnTouchOutside(false);
            customerDialog.setCancelable(false);
            customerDialog.show();
            return;
        }
        if (c38875b.f141760c) {
            c22936g0.m92105Q();
        } else {
            c22936g0.m92105Q();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0074 A[Catch: Exception -> 0x0072, TryCatch #0 {Exception -> 0x0072, blocks: (B:13:0x002c, B:15:0x0032, B:19:0x0080, B:18:0x0074), top: B:23:0x002c }] */
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 16393) {
            m92106R();
            return;
        }
        if (requestCode == 16400 && resultCode == -1 && data != null) {
            Attachment attachment = (Attachment) data.getParcelableArrayListExtra("attachmentList").get(0);
            JSONObject jSONObject = new JSONObject();
            if (attachment != null) {
                try {
                    if (attachment.getAtt_map_location() != null) {
                        AttMapLocation att_map_location = attachment.getAtt_map_location();
                        double latitude = att_map_location.getLatitude();
                        double longitude = att_map_location.getLongitude();
                        jSONObject.put("result", 1);
                        jSONObject.put("latitude", latitude);
                        jSONObject.put("longitude", longitude);
                        jSONObject.put("address", att_map_location.getAddress() + " " + att_map_location.getName());
                    } else {
                        jSONObject.put("result", 0);
                        jSONObject.put("errMsg", "无法获取到位置信息");
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            m91916q(jSONObject.toString());
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C0117a.m582d(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                this.f84685k = jSONObject.optInt("showHistory", 0);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("historyList");
                this.f84686l.clear();
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        PoiInfo poiInfo = new PoiInfo();
                        poiInfo.setLocation(new LatLng(jSONArrayOptJSONArray.optJSONObject(i11).optDouble("latitude"), jSONArrayOptJSONArray.optJSONObject(i11).optDouble("longitude")));
                        poiInfo.setAddress(jSONArrayOptJSONArray.optJSONObject(i11).optString("address"));
                        poiInfo.setName(jSONArrayOptJSONArray.optJSONObject(i11).optString("name"));
                        this.f84686l.add(poiInfo);
                    }
                }
            } catch (JSONException e11) {
                throw new RuntimeException(e11);
            }
        }
        m92106R();
    }
}
