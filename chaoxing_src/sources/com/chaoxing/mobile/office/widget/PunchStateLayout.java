package com.chaoxing.mobile.office.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.baidu.location.BDLocation;
import com.baidu.mapapi.search.core.PoiInfo;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.beacon.BluetoothDeviceEntity;
import com.chaoxing.beacon.C6526a;
import com.chaoxing.beacon.InterfaceC6534i;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.WiFiLocationMapActivity;
import com.chaoxing.mobile.office.bean.BluetoothInfoBean;
import com.chaoxing.mobile.office.bean.WiFiBean;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20107k1;
import com.chaoxing.mobile.office.utils.C20152z1;
import com.chaoxing.mobile.office.viewmodel.PunchViewModel;
import com.chaoxing.mobile.util.C22766f;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.taobao.accs.common.Constants;
import ie.C33960f;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchStateLayout extends RelativeLayout implements View.OnClickListener {

    /* renamed from: A */
    public static final int f74257A = 100;

    /* renamed from: B */
    public static final int f74258B = 101;

    /* renamed from: C */
    public static final int f74259C = 102;

    /* renamed from: D */
    public static final int f74260D = 103;

    /* renamed from: E */
    public static final int f74261E = 104;

    /* renamed from: F */
    public static final int f74262F = 1;

    /* renamed from: a */
    public int f74263a;

    /* renamed from: b */
    public PunchOperationPanel f74264b;

    /* renamed from: c */
    public PoiInfo f74265c;

    /* renamed from: d */
    public BDLocation f74266d;

    /* renamed from: e */
    public Fragment f74267e;

    /* renamed from: f */
    public RelativeLayout f74268f;

    /* renamed from: g */
    public String f74269g;

    /* renamed from: h */
    public boolean f74270h;

    /* renamed from: i */
    public boolean f74271i;

    /* renamed from: j */
    public boolean f74272j;

    /* renamed from: k */
    public int f74273k;

    /* renamed from: l */
    public PunchViewModel f74274l;

    /* renamed from: m */
    public int f74275m;

    /* renamed from: n */
    public int f74276n;

    /* renamed from: o */
    public boolean f74277o;

    /* renamed from: p */
    public WiFiBean f74278p;

    /* renamed from: q */
    public boolean f74279q;

    /* renamed from: r */
    public boolean f74280r;

    /* renamed from: s */
    public int f74281s;

    /* renamed from: t */
    public BluetoothInfoBean f74282t;

    /* renamed from: u */
    public String f74283u;

    /* renamed from: v */
    public String f74284v;

    /* renamed from: w */
    public List<String> f74285w;

    /* renamed from: x */
    public List<BluetoothInfoBean> f74286x;

    /* renamed from: y */
    public int f74287y;

    /* renamed from: z */
    public C20107k1.a f74288z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PunchNetWorkStatus {
        ATTENDANCE_WIFI,
        NON_ATTENDANCE_WIFI,
        MOBILE_PUNCH,
        NON_MOBILE_PUNCH,
        NO_NETWORK,
        NOT_OPEN_GPS,
        RANGE_RESTRICTION_CLOSE,
        NOT_OPEN_EXACT_LOCATION,
        BLUE_TOOTH_PUNCH,
        NON_BLUE_TOOTH,
        VALIDATE_API_ERROR,
        MOCK_GNSS_LOCATION
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.PunchStateLayout$a */
    public class C20173a implements InterfaceC6534i {
        public C20173a() {
        }

        @Override // com.chaoxing.beacon.InterfaceC6534i
        /* renamed from: b */
        public void mo23700b(boolean sigInSuccess, String bluetoothName, String bluetoothMac) {
            PunchStateLayout.this.f74285w = new ArrayList();
            if (!C26115u.m106829l(bluetoothMac)) {
                PunchStateLayout.this.f74285w.add(bluetoothMac);
            }
            PunchStateLayout.this.f74283u = bluetoothName;
            PunchStateLayout.this.f74284v = bluetoothMac;
            PunchStateLayout.this.m79858T(-1);
        }

        @Override // com.chaoxing.beacon.InterfaceC6534i
        /* renamed from: a */
        public void mo23699a(List<BluetoothDeviceEntity> bluetoothDeviceList) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.PunchStateLayout$b */
    public class C20174b implements C20107k1.a {
        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: c */
        public boolean mo78317c() {
            return true;
        }

        public C20174b() {
        }

        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: a */
        public void mo78315a(BDLocation location) {
            PunchStateLayout.this.m79862X(null);
            if (PunchStateLayout.this.f74279q) {
                PunchStateLayout.this.getBluetoothList();
            } else {
                PunchStateLayout.this.m79858T(location.getLocType() == 167 ? PunchNetWorkStatus.NOT_OPEN_EXACT_LOCATION.ordinal() : -1);
            }
        }

        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: b */
        public void mo78316b(BDLocation location) {
            PunchStateLayout.this.m79862X(location);
            if (location.getMockGnssProbability() > 1 && PunchStateLayout.this.f74280r) {
                PunchStateLayout.this.m79858T(PunchNetWorkStatus.MOCK_GNSS_LOCATION.ordinal());
            } else {
                if (!PunchStateLayout.this.f74279q) {
                    PunchStateLayout.this.m79858T(-1);
                    return;
                }
                PunchStateLayout punchStateLayout = PunchStateLayout.this;
                punchStateLayout.m79856R(punchStateLayout.getResources().getString(C8207R.string.get_bluetooth_ing), null, 8, C8207R.drawable.warning_icon);
                PunchStateLayout.this.getBluetoothList();
            }
        }

        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: d */
        public void mo78318d(BDLocation location, boolean closeExactLocationPermission) {
            PunchStateLayout.this.m79862X(null);
            if (PunchStateLayout.this.f74279q) {
                PunchStateLayout.this.getBluetoothList();
            } else {
                PunchStateLayout.this.m79858T(PunchNetWorkStatus.NOT_OPEN_EXACT_LOCATION.ordinal());
            }
        }
    }

    public PunchStateLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static /* synthetic */ void m79827a(PunchStateLayout punchStateLayout) {
        punchStateLayout.f74270h = false;
        if (punchStateLayout.m79886y()) {
            punchStateLayout.f74264b.m79815o();
            punchStateLayout.m79856R(punchStateLayout.getResources().getString(C8207R.string.exact_location_need_open), punchStateLayout.getResources().getString(C8207R.string.goto_open), 0, C8207R.drawable.warning_icon);
            punchStateLayout.f74274l.m79603y(false);
        }
        if (punchStateLayout.m79842D()) {
            punchStateLayout.f74264b.m79815o();
            punchStateLayout.m79856R(punchStateLayout.getResources().getString(C8207R.string.mock_gnss_location_hint), null, 8, C8207R.drawable.warning_icon);
            punchStateLayout.f74274l.m79603y(false);
            return;
        }
        if (!C20077a2.m79217E(punchStateLayout.getContext())) {
            punchStateLayout.f74278p = C20077a2.m79244q(punchStateLayout.getContext());
            punchStateLayout.f74274l.m79601w(C20077a2.m79238k(punchStateLayout.getBDLocation()), punchStateLayout.f74278p.getWifiMacAddress(), C22766f.m91330a(punchStateLayout.f74285w) ? "" : C41243d.m166798a().m107913D(punchStateLayout.f74285w), punchStateLayout.f74281s);
        } else {
            if (punchStateLayout.f74279q) {
                punchStateLayout.f74274l.m79601w(C20077a2.m79238k(punchStateLayout.getBDLocation()), "", C22766f.m91330a(punchStateLayout.f74285w) ? "" : C41243d.m166798a().m107913D(punchStateLayout.f74285w), punchStateLayout.f74281s);
                return;
            }
            if (C20077a2.m79216D(punchStateLayout.f74266d)) {
                punchStateLayout.f74274l.m79601w(C20077a2.m79238k(punchStateLayout.getBDLocation()), "", "", punchStateLayout.f74281s);
                punchStateLayout.m79856R(String.format(punchStateLayout.getResources().getString(C8207R.string.not_enter_attendance_range), C20077a2.m79232e(punchStateLayout.getBDLocation(), punchStateLayout.getContext())), null, 0, C8207R.drawable.warning_icon);
            } else {
                punchStateLayout.f74264b.m79815o();
                punchStateLayout.m79856R(punchStateLayout.getResources().getString(C8207R.string.punch_location_failed), null, 0, C8207R.drawable.warning_icon);
                punchStateLayout.f74274l.m79603y(false);
            }
        }
    }

    private void getLocation() {
        this.f74270h = true;
        m79856R(getResources().getString(C8207R.string.get_location), null, 0, C8207R.drawable.warning_icon);
        C20107k1.m79358e(getContext().getApplicationContext()).m79361h(this.f74288z, this.f74280r);
        C20107k1.m79358e(getContext().getApplicationContext()).m79362i();
    }

    /* renamed from: W */
    public void m79861W() {
        setPunchRecordListLoaded(true);
        setUpdatePunchPosition(-1);
    }

    /* renamed from: h0 */
    public void m79872h0(String text) {
        m79856R(text, null, 0, C8207R.drawable.warning_icon);
    }

    public PunchStateLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public static /* synthetic */ void m79828b(PunchStateLayout punchStateLayout, String str, int i11, String str2, int i12) throws Resources.NotFoundException {
        if (punchStateLayout.f74268f.getChildCount() > 0) {
            punchStateLayout.f74268f.removeAllViews();
        }
        float f11 = punchStateLayout.getResources().getDisplayMetrics().density;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.addRule(11);
        layoutParams.addRule(15);
        layoutParams.rightMargin = (int) (f11 * 15.0f);
        int i13 = (int) (f11 * 5.0f);
        layoutParams.leftMargin = i13;
        TextView textView = new TextView(punchStateLayout.getContext());
        if (TextUtils.isEmpty(str)) {
            str = punchStateLayout.getResources().getString(C8207R.string.refresh_location);
        }
        textView.setText(str);
        textView.setId(102);
        textView.setTextSize(15.0f);
        textView.setOnClickListener(punchStateLayout);
        textView.setTextColor(punchStateLayout.getResources().getColor(C8207R.color.chaoxing_blue));
        textView.setGravity(17);
        textView.setLayoutParams(layoutParams);
        punchStateLayout.f74268f.addView(textView);
        textView.setVisibility(i11);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        View childAt = punchStateLayout.f74268f.getChildAt(0);
        layoutParams2.addRule(13);
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.addRule(0, childAt.getId());
        TextView textView2 = new TextView(punchStateLayout.getContext());
        textView2.setText(str2);
        textView2.setId(103);
        textView2.setSingleLine();
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setTextColor(punchStateLayout.getResources().getColor(C25727R.color.color_666666));
        textView2.setGravity(17);
        textView2.setCompoundDrawablePadding(i13);
        textView2.setCompoundDrawablesWithIntrinsicBounds(punchStateLayout.getResources().getDrawable(i12), (Drawable) null, (Drawable) null, (Drawable) null);
        textView2.setTextSize(15.0f);
        textView2.setLayoutParams(layoutParams2);
        punchStateLayout.f74268f.addView(textView2);
    }

    /* renamed from: c */
    public static /* synthetic */ void m79829c(PunchStateLayout punchStateLayout, int i11) throws Resources.NotFoundException {
        punchStateLayout.f74263a = i11;
        punchStateLayout.f74264b.m79815o();
        if (punchStateLayout.m79881t() || punchStateLayout.m79841C() || punchStateLayout.m79883v()) {
            punchStateLayout.f74264b.m79817q(punchStateLayout.m79841C()).m79811k();
        } else if (punchStateLayout.m79844F() || punchStateLayout.m79846H() || punchStateLayout.m79845G()) {
            if (punchStateLayout.f74275m == 1) {
                punchStateLayout.f74263a = PunchNetWorkStatus.RANGE_RESTRICTION_CLOSE.ordinal();
                punchStateLayout.f74264b.m79815o();
            } else {
                punchStateLayout.f74264b.m79817q(punchStateLayout.m79846H()).m79821u();
            }
        }
        punchStateLayout.m79873i0((punchStateLayout.m79841C() || punchStateLayout.m79846H() || punchStateLayout.m79847I() || punchStateLayout.m79886y()) ? 0 : 8, C20077a2.m79244q(punchStateLayout.getContext()), punchStateLayout.f74265c, punchStateLayout.f74266d);
    }

    /* renamed from: A */
    public boolean m79839A() {
        return this.f74263a == PunchNetWorkStatus.MOBILE_PUNCH.ordinal() || this.f74263a == PunchNetWorkStatus.NON_MOBILE_PUNCH.ordinal();
    }

    /* renamed from: B */
    public boolean m79840B() {
        return this.f74265c != null || C20077a2.m79216D(this.f74266d);
    }

    /* renamed from: C */
    public boolean m79841C() {
        return this.f74263a == PunchNetWorkStatus.MOBILE_PUNCH.ordinal();
    }

    /* renamed from: D */
    public boolean m79842D() {
        return this.f74263a == PunchNetWorkStatus.MOCK_GNSS_LOCATION.ordinal();
    }

    /* renamed from: E */
    public boolean m79843E() {
        return this.f74263a == PunchNetWorkStatus.NO_NETWORK.ordinal();
    }

    /* renamed from: F */
    public boolean m79844F() {
        return this.f74263a == PunchNetWorkStatus.NON_ATTENDANCE_WIFI.ordinal();
    }

    /* renamed from: G */
    public boolean m79845G() {
        return this.f74263a == PunchNetWorkStatus.NON_BLUE_TOOTH.ordinal();
    }

    /* renamed from: H */
    public boolean m79846H() {
        return this.f74263a == PunchNetWorkStatus.NON_MOBILE_PUNCH.ordinal();
    }

    /* renamed from: I */
    public boolean m79847I() {
        return this.f74263a == PunchNetWorkStatus.NOT_OPEN_GPS.ordinal();
    }

    /* renamed from: J */
    public boolean m79848J() {
        return this.f74276n == 1;
    }

    /* renamed from: K */
    public boolean m79849K() {
        return this.f74271i;
    }

    /* renamed from: L */
    public boolean m79850L() {
        return this.f74263a == PunchNetWorkStatus.RANGE_RESTRICTION_CLOSE.ordinal();
    }

    /* renamed from: M */
    public boolean m79851M() {
        return this.f74272j;
    }

    /* renamed from: N */
    public boolean m79852N() {
        return this.f74263a == PunchNetWorkStatus.VALIDATE_API_ERROR.ordinal();
    }

    /* renamed from: P */
    public void m79854P(int status, BluetoothInfoBean bluetoothInfoBean, String errorMsg) {
        this.f74282t = bluetoothInfoBean;
        this.f74269g = errorMsg;
        this.f74287y = status;
        switch (status) {
            case -1:
                this.f74263a = PunchNetWorkStatus.VALIDATE_API_ERROR.ordinal();
                break;
            case 1:
                this.f74263a = PunchNetWorkStatus.ATTENDANCE_WIFI.ordinal();
                break;
            case 2:
                this.f74263a = PunchNetWorkStatus.NON_ATTENDANCE_WIFI.ordinal();
                break;
            case 3:
                this.f74263a = PunchNetWorkStatus.MOBILE_PUNCH.ordinal();
                break;
            case 4:
                this.f74263a = PunchNetWorkStatus.NON_MOBILE_PUNCH.ordinal();
                break;
            case 5:
                this.f74263a = PunchNetWorkStatus.BLUE_TOOTH_PUNCH.ordinal();
                break;
            case 6:
                this.f74263a = PunchNetWorkStatus.NON_BLUE_TOOTH.ordinal();
                if (this.f74282t == null) {
                    this.f74282t = new BluetoothInfoBean();
                }
                this.f74282t.setBluetoothName(this.f74283u);
                this.f74282t.setBluetoothMac(this.f74284v);
                break;
        }
        this.f74277o = false;
        m79857S(this.f74263a);
    }

    /* renamed from: T */
    public void m79858T(int status) {
        this.f74263a = status;
        ((Activity) getContext()).runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.office.widget.e0
            @Override // java.lang.Runnable
            public final void run() {
                PunchStateLayout.m79827a(this.f74437a);
            }
        });
    }

    /* renamed from: V */
    public void m79860V() {
        if (this.f74270h) {
            this.f74270h = false;
        }
    }

    /* renamed from: X */
    public PunchStateLayout m79862X(BDLocation bdLocation) {
        this.f74266d = bdLocation;
        return this;
    }

    /* renamed from: Y */
    public PunchStateLayout m79863Y(List<BluetoothInfoBean> list) {
        this.f74286x = list;
        return this;
    }

    /* renamed from: Z */
    public PunchStateLayout m79864Z(boolean bluetoothOpen) {
        this.f74279q = bluetoothOpen;
        return this;
    }

    /* renamed from: a0 */
    public PunchStateLayout m79865a0(boolean detectCheatOpen) {
        this.f74280r = detectCheatOpen;
        return this;
    }

    /* renamed from: b0 */
    public PunchStateLayout m79866b0(int facePunch) {
        this.f74276n = facePunch;
        return this;
    }

    /* renamed from: c0 */
    public PunchStateLayout m79867c0(int fid) {
        this.f74281s = fid;
        return this;
    }

    /* renamed from: d0 */
    public PunchStateLayout m79868d0(PoiInfo poiInfo) {
        this.f74265c = poiInfo;
        if (C20086d1.m79259b(poiInfo)) {
            m79860V();
        }
        return this;
    }

    /* renamed from: e0 */
    public PunchStateLayout m79869e0(int rangeRestriction) {
        this.f74275m = rangeRestriction;
        return this;
    }

    /* renamed from: f0 */
    public PunchStateLayout m79870f0(Fragment fragment) {
        this.f74267e = fragment;
        return this;
    }

    /* renamed from: g0 */
    public PunchStateLayout m79871g0(PunchViewModel viewModel) {
        this.f74274l = viewModel;
        return this;
    }

    public BDLocation getBDLocation() {
        return this.f74266d;
    }

    public BluetoothInfoBean getConnectBluetoothInfo() {
        return this.f74282t;
    }

    public PoiInfo getPoiInfo() {
        return this.f74265c;
    }

    public int getPunchValidType() {
        return this.f74287y;
    }

    public int getUpdatePunchPosition() {
        return this.f74273k;
    }

    public WiFiBean getWifiBean() {
        return this.f74278p;
    }

    /* renamed from: i0 */
    public PunchStateLayout m79873i0(int visible, WiFiBean wiFiBean, PoiInfo poiInfo, BDLocation bdLocation) throws Resources.NotFoundException {
        String string;
        String string2;
        int i11 = C8207R.drawable.warning_icon;
        String string3 = "";
        if (m79881t()) {
            i11 = C8207R.drawable.punch_in_wifi;
            string = String.format(getResources().getString(C8207R.string.have_entered_the_wifi_attendance_range), C20077a2.m79246s(wiFiBean));
        } else if (m79844F()) {
            string = getResources().getString(C8207R.string.non_effective_attendance_wifi);
        } else if (m79841C()) {
            i11 = C8207R.drawable.icons_wifi_location;
            string3 = getResources().getString(C8207R.string.refresh_location);
            string = poiInfo == null ? String.format(getResources().getString(C8207R.string.have_enter_attendance_range), C20077a2.m79232e(bdLocation, getContext())) : String.format(getResources().getString(C8207R.string.have_enter_attendance_range), poiInfo.name);
        } else {
            if (!m79846H()) {
                if (m79883v()) {
                    i11 = C8207R.drawable.punch_in_wifi;
                    if (C20086d1.m79259b(this.f74282t)) {
                        string = String.format(getResources().getString(C8207R.string.have_enter_blue_tooth_range), this.f74282t.getBluetoothName());
                    }
                    string2 = "";
                } else if (m79845G()) {
                    string = String.format(getResources().getString(C8207R.string.not_enter_blue_tooth_range), this.f74283u);
                } else if (m79852N()) {
                    string = !C26115u.m106829l(this.f74269g) ? this.f74269g : getResources().getString(C8207R.string.validate_api_error);
                } else if (m79843E()) {
                    string = getResources().getString(C8207R.string.no_network_connect);
                } else if (m79847I()) {
                    string3 = getResources().getString(C8207R.string.permission_open_gps);
                    string2 = getResources().getString(C8207R.string.goto_open);
                } else if (m79850L()) {
                    i11 = C8207R.drawable.icon_circle_close;
                    string = getResources().getString(C8207R.string.not_enter_attendance_range1);
                } else if (m79886y()) {
                    string3 = getResources().getString(C8207R.string.exact_location_need_open);
                    string2 = getResources().getString(C8207R.string.goto_open);
                } else {
                    if (m79842D()) {
                        string = getResources().getString(C8207R.string.mock_gnss_location_hint);
                    }
                    string2 = "";
                }
                m79856R(string3, string2, visible, i11);
                this.f74274l.m79603y(false);
                return this;
            }
            string3 = getResources().getString(C8207R.string.refresh_location);
            string = poiInfo == null ? String.format(getResources().getString(C8207R.string.not_enter_attendance_range), C20077a2.m79232e(bdLocation, getContext())) : String.format(getResources().getString(C8207R.string.not_enter_attendance_range), poiInfo.name);
        }
        String str = string3;
        string3 = string;
        string2 = str;
        m79856R(string3, string2, visible, i11);
        this.f74274l.m79603y(false);
        return this;
    }

    /* renamed from: m */
    public final String m79874m() {
        if (C22766f.m91330a(this.f74286x)) {
            return "{}";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 2);
            JSONArray jSONArray = new JSONArray();
            for (BluetoothInfoBean bluetoothInfoBean : this.f74286x) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", bluetoothInfoBean.getBluetoothName());
                jSONObject2.put(Constants.KYE_MAC_ADDRESS, bluetoothInfoBean.getBluetoothMac());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("data", jSONArray);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "{}";
        }
    }

    /* renamed from: o */
    public void m79876o() {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", C6759c.m24570a().getPackageName(), null));
            this.f74267e.startActivityForResult(intent, 104);
        } catch (Exception e11) {
            C6335d.m22917b().m22960c(e11.getLocalizedMessage());
        }
    }

    /* renamed from: p */
    public void m79877p() {
        this.f74267e.startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 101);
    }

    /* renamed from: q */
    public void m79878q() {
        this.f74267e.startActivityForResult(new Intent(getContext(), (Class<?>) WiFiLocationMapActivity.class), 100);
    }

    public void setPunchRecordListLoaded(boolean punchRecordListLoaded) {
        this.f74271i = punchRecordListLoaded;
    }

    public void setUpdatePunchPosition(int position) {
        this.f74273k = position;
        this.f74272j = position != -1;
    }

    public void setupPunchOperationPanel(PunchOperationPanel panel) {
        this.f74264b = panel;
    }

    /* renamed from: t */
    public boolean m79881t() {
        return this.f74263a == PunchNetWorkStatus.ATTENDANCE_WIFI.ordinal();
    }

    /* renamed from: u */
    public boolean m79882u() {
        return this.f74279q;
    }

    /* renamed from: v */
    public boolean m79883v() {
        return this.f74263a == PunchNetWorkStatus.BLUE_TOOTH_PUNCH.ordinal();
    }

    /* renamed from: x */
    public boolean m79885x() {
        return this.f74265c == null && !m79881t();
    }

    /* renamed from: y */
    public boolean m79886y() {
        return this.f74263a == PunchNetWorkStatus.NOT_OPEN_EXACT_LOCATION.ordinal();
    }

    /* renamed from: z */
    public boolean m79887z() {
        return this.f74270h;
    }

    public PunchStateLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f74263a = PunchNetWorkStatus.NO_NETWORK.ordinal();
        this.f74288z = new C20174b();
        m79879r();
    }

    /* renamed from: d */
    public static /* synthetic */ void m79830d(PunchStateLayout punchStateLayout) throws SocketException {
        if (C20077a2.m79219G(punchStateLayout.getContext())) {
            punchStateLayout.m79857S(PunchNetWorkStatus.NOT_OPEN_GPS.ordinal());
            return;
        }
        punchStateLayout.f74277o = true;
        if (C20077a2.m79221I(punchStateLayout.getContext())) {
            WiFiBean wiFiBeanM79244q = C20077a2.m79244q(punchStateLayout.getContext());
            if (!C26115u.m106829l(wiFiBeanM79244q.getWifiName())) {
                punchStateLayout.m79856R(String.format(punchStateLayout.getResources().getString(C8207R.string.get_wifi_start), wiFiBeanM79244q.getWifiName()), null, 8, C8207R.drawable.warning_icon);
            }
        }
        punchStateLayout.getLocation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getBluetoothList() {
        C6526a.m23665a(getContext()).m23667c(m79874m(), new C20173a());
    }

    /* renamed from: O */
    public boolean m79853O() {
        if (C20077a2.m79221I(getContext())) {
            if (this.f74263a == PunchNetWorkStatus.ATTENDANCE_WIFI.ordinal() || this.f74263a == PunchNetWorkStatus.NON_ATTENDANCE_WIFI.ordinal()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: Q */
    public void m79855Q() {
        ((Activity) getContext()).runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.office.widget.d0
            @Override // java.lang.Runnable
            public final void run() throws SocketException {
                PunchStateLayout.m79830d(this.f74435a);
            }
        });
    }

    /* renamed from: R */
    public final void m79856R(final String text, final String locationText, final int visible, final int resId) {
        ((Activity) getContext()).runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.office.widget.g0
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                PunchStateLayout.m79828b(this.f74442a, locationText, visible, text, resId);
            }
        });
    }

    /* renamed from: S */
    public void m79857S(final int status) {
        ((Activity) getContext()).runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.office.widget.f0
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                PunchStateLayout.m79829c(this.f74439a, status);
            }
        });
    }

    /* renamed from: U */
    public void m79859U() {
        C6526a.m23665a(getContext().getApplicationContext()).m23666b();
    }

    /* renamed from: n */
    public boolean m79875n() {
        if (!m79849K()) {
            C20152z1.m79534c().m79543j(getContext(), getResources().getString(C8207R.string.not_loaded));
            return false;
        }
        Boolean bool = C20077a2.f73720g.get(Integer.valueOf(C39002a2.m159036a()));
        if (bool != null && bool.booleanValue()) {
            C20152z1.m79534c().m79543j(getContext(), getResources().getString(C8207R.string.auto_punching));
            return false;
        }
        if (!C20077a2.m79229b()) {
            C20152z1.m79534c().m79543j(getContext(), getResources().getString(C8207R.string.no_repeat_punch));
            return false;
        }
        if (m79850L()) {
            C20152z1.m79534c().m79543j(getContext(), getResources().getString(C8207R.string.not_enter_attendance_range1));
            return false;
        }
        if (m79847I()) {
            C20152z1.m79534c().m79543j(getContext(), getResources().getString(C8207R.string.permission_open_gps));
            return false;
        }
        if (m79887z()) {
            C20152z1.m79534c().m79543j(getContext(), getResources().getString(C8207R.string.get_location));
            return false;
        }
        if (m79886y()) {
            C20152z1.m79534c().m79543j(getContext(), getResources().getString(C8207R.string.exact_location_need_open));
            return false;
        }
        if (m79842D()) {
            C20152z1.m79534c().m79543j(getContext(), getResources().getString(C8207R.string.mock_gnss_location_hint));
            return false;
        }
        if ((m79845G() || m79841C()) && !m79840B() && C20077a2.m79217E(getContext())) {
            C20152z1.m79534c().m79543j(getContext(), getResources().getString(C8207R.string.punch_location_failed));
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == 102) {
            if (m79847I()) {
                m79877p();
            } else if (m79886y()) {
                m79876o();
            } else {
                m79878q();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    /* renamed from: r */
    public final void m79879r() {
        View.inflate(getContext(), C8207R.layout.view_punch_state_layout, this);
        this.f74268f = (RelativeLayout) findViewById(C8207R.id.stateViewLayout);
    }

    /* renamed from: s */
    public void m79880s() {
        if (C33960f.m137136l(getContext())) {
            m79855Q();
        } else {
            m79857S(PunchNetWorkStatus.NO_NETWORK.ordinal());
        }
    }

    /* renamed from: w */
    public boolean m79884w() {
        if (!m79883v() && !m79845G()) {
            return false;
        }
        return true;
    }
}
