package com.chaoxing.mobile.office.utils;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import com.baidu.location.BDLocation;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.C19829a0;
import com.chaoxing.mobile.office.apiresponse.AttendanceRulesBean;
import com.chaoxing.mobile.office.apiresponse.AttendanceRulesResponse;
import com.chaoxing.mobile.office.apiresponse.CommonResponse;
import com.chaoxing.mobile.office.apiresponse.PunchRecordResponse;
import com.chaoxing.mobile.office.apiresponse.PunchResponse;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.AttendanceRules;
import com.chaoxing.mobile.office.bean.AttendanceScheduleGroup;
import com.chaoxing.mobile.office.bean.PunchNameBean;
import com.chaoxing.mobile.office.bean.PunchRecord;
import com.chaoxing.mobile.office.bean.QuickPunchParams;
import com.chaoxing.mobile.office.bean.RemindInfo;
import com.chaoxing.mobile.office.bean.WiFiBean;
import com.chaoxing.mobile.office.utils.C20107k1;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26115u;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.io.IOException;
import java.net.SocketException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import p1063wv.C41243d;
import p584ft.C33154n;
import p817ok.InterfaceC38155b;
import pk.C39002a2;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import sk.C40066e;
import sk.C40072k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.s1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20131s1 {

    /* renamed from: e */
    public static Context f73911e;

    /* renamed from: f */
    public static volatile C20131s1 f73912f;

    /* renamed from: g */
    public static final Handler f73913g = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public final String[] f73914a;

    /* renamed from: b */
    public boolean f73915b;

    /* renamed from: c */
    public boolean f73916c;

    /* renamed from: d */
    public int f73917d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.s1$a */
    public class a implements InterfaceC39534f<PunchRecordResponse> {

        /* renamed from: a */
        public final /* synthetic */ AttendanceRules f73918a;

        /* renamed from: b */
        public final /* synthetic */ QuickPunchParams f73919b;

        public a(final AttendanceRules val$attendanceRules, final QuickPunchParams val$punchParams) {
            this.f73918a = val$attendanceRules;
            this.f73919b = val$punchParams;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<PunchRecordResponse> call, Throwable throwable) {
            C20131s1.this.m79441r(false);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<PunchRecordResponse> call, C39533e0<PunchRecordResponse> response) {
            if (!response.m160417g() || !C20086d1.m79259b(response.m160413a()) || !response.m160413a().isSuccess()) {
                C20131s1.this.m79441r(false);
                return;
            }
            List<PunchRecord> clockinList = response.m160413a().getData().getClockinList();
            boolean z11 = true;
            if (C20086d1.m79259b(this.f73918a)) {
                ArrayList arrayList = new ArrayList(C20104j1.m79348m(this.f73918a, new String[]{C20131s1.f73911e.getResources().getString(C8207R.string.on_duty), C20131s1.f73911e.getResources().getString(C8207R.string.off_work)}));
                C20104j1.m79339d(arrayList, clockinList);
                int[] iArrM79340e = C20104j1.m79340e(this.f73918a.getPunchTimeArray(), arrayList);
                if (C20131s1.this.m79447y(iArrM79340e, arrayList)) {
                    C20131s1.this.m79441r(false);
                    return;
                }
                int iM79344i = C20104j1.m79344i(C20131s1.f73911e, this.f73918a, iArrM79340e[1]);
                ArrayList arrayList2 = new ArrayList();
                if (!C22766f.m91330a(this.f73918a.getPunchNameList())) {
                    for (PunchNameBean punchNameBean : this.f73918a.getPunchNameList()) {
                        arrayList2.add(punchNameBean.getStartName());
                        arrayList2.add(punchNameBean.getEndName());
                    }
                }
                if (iM79344i == -1 || iArrM79340e[1] != iM79344i) {
                    C20131s1.this.m79441r(false);
                    return;
                }
                int i11 = iM79344i + 1;
                if (i11 % 2 == 0) {
                    z11 = false;
                }
                this.f73919b.setPunchCard(z11);
                if (!C22766f.m91330a(arrayList2)) {
                    this.f73919b.setPunchName((String) arrayList2.get(iM79344i));
                }
                this.f73919b.setSeq(i11);
                if (z11 && C20131s1.this.f73915b) {
                    C20131s1.this.m79435B(this.f73919b);
                    return;
                } else if (z11 || !C20131s1.this.f73916c) {
                    C20131s1.this.m79441r(false);
                    return;
                } else {
                    C20131s1.this.m79435B(this.f73919b);
                    return;
                }
            }
            if (!C20131s1.this.m79446x(clockinList, true) && this.f73919b.isPunchCard()) {
                this.f73919b.setDuty(0);
                C20131s1.this.m79435B(this.f73919b);
            } else if (C20131s1.this.m79446x(clockinList, false) || this.f73919b.isPunchCard()) {
                C20131s1.this.m79441r(false);
            } else {
                this.f73919b.setDuty(1);
                C20131s1.this.m79435B(this.f73919b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.s1$b */
    public class b implements InterfaceC39534f<AttendanceRulesResponse> {
        public b() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<AttendanceRulesResponse> call, Throwable t11) {
            C20131s1.this.m79441r(false);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo849b(InterfaceC39530d<AttendanceRulesResponse> call, C39533e0<AttendanceRulesResponse> response) throws NoSuchAlgorithmException {
            long currentTime;
            AttendanceRules attendSchedule;
            List<AttendanceScheduleGroup> attendScheduleGroup;
            int detectCheatOpen;
            int facePunch;
            if (!response.m160417g() || response.m160413a() == null || !response.m160413a().isSuccess()) {
                C20131s1.this.m79441r(false);
                return;
            }
            QuickPunchParams quickPunchParams = new QuickPunchParams();
            quickPunchParams.setFid(C20131s1.this.f73917d);
            AttendanceRulesBean data = response.m160413a().getData();
            if (C20086d1.m79259b(data)) {
                attendSchedule = data.getAttendSchedule();
                attendScheduleGroup = data.getAttendScheduleGroup();
                currentTime = data.getCurrentTime();
                quickPunchParams.setPunchNameList(data.getPunchNameList());
                if (C20086d1.m79259b(attendSchedule)) {
                    detectCheatOpen = attendSchedule.getDetectCheatOpen();
                }
                quickPunchParams.setDetectCheatOpen(detectCheatOpen);
                if (!C20143w1.m79484a(currentTime)) {
                    C20131s1.this.m79441r(false);
                    return;
                }
                if (!C22766f.m91330a(attendScheduleGroup)) {
                    facePunch = attendScheduleGroup.get(0).getFacePunch();
                } else {
                    facePunch = 0;
                }
                quickPunchParams.setHasAttendanceRules(false);
                if (!C20086d1.m79259b(attendSchedule) && C22766f.m91330a(attendScheduleGroup)) {
                    if (C20143w1.m79482E(C20131s1.f73911e) && C20131s1.this.f73915b) {
                        quickPunchParams.setPunchCard(true);
                        C20131s1.this.m79434A(null, quickPunchParams);
                        return;
                    } else if (!C20143w1.m79481D(C20131s1.f73911e) || !C20131s1.this.f73916c) {
                        C20131s1.this.m79441r(false);
                        return;
                    } else {
                        quickPunchParams.setPunchCard(false);
                        C20131s1.this.m79434A(null, quickPunchParams);
                        return;
                    }
                }
                if (facePunch != 0 || !C20086d1.m79259b(attendSchedule) || attendSchedule.getPunchCountStatus() != 1) {
                    C20131s1.this.m79441r(false);
                    return;
                } else {
                    quickPunchParams.setHasAttendanceRules(true);
                    C20131s1.this.m79434A(attendSchedule, quickPunchParams);
                    return;
                }
            }
            currentTime = 0;
            attendSchedule = null;
            attendScheduleGroup = null;
            detectCheatOpen = 0;
            quickPunchParams.setDetectCheatOpen(detectCheatOpen);
            if (!C20143w1.m79484a(currentTime)) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.s1$c */
    public class c extends AbstractC33340c<AttendanceRulesResponse> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public AttendanceRulesResponse mo879a(ResponseBody responseBody) throws IOException {
            return (AttendanceRulesResponse) C41243d.m166798a().m107935r(responseBody.string(), AttendanceRulesResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.s1$d */
    public class d implements InterfaceC39534f<CommonResponse> {

        /* renamed from: a */
        public final /* synthetic */ QuickPunchParams f73923a;

        public d(final QuickPunchParams val$params) {
            this.f73923a = val$params;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CommonResponse> call, Throwable throwable) {
            C20131s1.this.m79441r(false);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CommonResponse> call, C39533e0<CommonResponse> response) {
            boolean z11 = false;
            if (!response.m160417g() || response.m160413a() == null || !response.m160413a().isSuccess()) {
                C20131s1.this.m79441r(false);
                return;
            }
            int result = response.m160413a().getData().getResult();
            this.f73923a.setPunchValidType(result);
            if (result != 1 && result != 3) {
                C20131s1.this.m79441r(false);
                return;
            }
            QuickPunchParams quickPunchParams = this.f73923a;
            if (result == 1) {
                z11 = true;
            }
            quickPunchParams.setWifiPunch(z11);
            C20131s1.this.m79438E(this.f73923a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.s1$e */
    public class e implements InterfaceC39534f<PunchResponse> {

        /* renamed from: a */
        public final /* synthetic */ QuickPunchParams f73925a;

        public e(final QuickPunchParams val$params) {
            this.f73925a = val$params;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<PunchResponse> call, Throwable throwable) {
            C20131s1.this.m79441r(false);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<PunchResponse> call, C39533e0<PunchResponse> response) {
            if (!response.m160417g() || response.m160413a() == null || !response.m160413a().isSuccess()) {
                C20131s1.this.m79441r(false);
            } else {
                C20131s1.this.m79439F(response.m160413a(), this.f73925a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.s1$f */
    public class f implements C20107k1.a {

        /* renamed from: a */
        public final /* synthetic */ QuickPunchParams f73927a;

        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: c */
        public boolean mo78317c() {
            return true;
        }

        public f(final QuickPunchParams val$params) {
            this.f73927a = val$params;
        }

        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: a */
        public void mo78315a(BDLocation location) {
            C20131s1.this.m79441r(false);
        }

        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: d */
        public void mo78318d(BDLocation location, boolean closeExactLocationPermission) {
            C20131s1.this.m79441r(false);
        }

        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: b */
        public void mo78316b(BDLocation location) throws SocketException {
            WiFiBean wiFiBeanM79244q = C20077a2.m79244q(C20131s1.f73911e.getApplicationContext());
            this.f73927a.setWifiName(C20077a2.m79246s(wiFiBeanM79244q));
            this.f73927a.setWifiMac(C20077a2.m79245r(wiFiBeanM79244q));
            this.f73927a.setLatLng(C20077a2.m79238k(location));
            this.f73927a.setAddress(C20077a2.m79231d(location));
            this.f73927a.setFid(C20131s1.this.f73917d);
            C20131s1.this.m79436C(this.f73927a);
        }
    }

    /* renamed from: r */
    public final void m79441r(final boolean autoPunchSuccess) {
        C20077a2.f73718e = false;
        C20077a2.f73719f = false;
        C20077a2.f73720g.clear();
        this.f73915b = false;
        this.f73916c = false;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            EventBus.getDefault().post(new C19829a0(false, autoPunchSuccess, this.f73917d));
        } else {
            f73913g.post(new Runnable() { // from class: com.chaoxing.mobile.office.utils.n1
                @Override // java.lang.Runnable
                public final void run() {
                    C20131s1.m79416a(this.f73865a, autoPunchSuccess);
                }
            });
        }
    }

    /* renamed from: H */
    public static void m79415H(boolean quickPunch) {
        new C40066e().m162830g(f73911e, quickPunch);
    }

    /* renamed from: v */
    public static C20131s1 m79433v(Context context) {
        if (f73912f == null) {
            synchronized (C20131s1.class) {
                try {
                    if (f73912f == null) {
                        f73912f = new C20131s1(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f73912f;
    }

    /* renamed from: D */
    public final void m79437D() {
        int i11 = this.f73917d;
        if (i11 <= 0) {
            C6335d.m22919d().m23008u().mo22905d("QuickPunchHelper return", "mFid=" + this.f73917d);
            return;
        }
        if (C20077a2.f73718e || C20077a2.f73719f) {
            return;
        }
        C20077a2.f73719f = true;
        C20077a2.f73720g.put(Integer.valueOf(i11), Boolean.TRUE);
        C6335d.m22919d().m23008u().mo22905d("QuickPunchHelper", "mFid=" + this.f73917d);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            EventBus.getDefault().post(new C19829a0(true, false, this.f73917d));
        } else {
            f73913g.post(new Runnable() { // from class: com.chaoxing.mobile.office.utils.r1
                @Override // java.lang.Runnable
                public final void run() {
                    C20131s1.m79419d(this.f73907a);
                }
            });
        }
        m79448z();
    }

    /* renamed from: E */
    public final void m79438E(QuickPunchParams params) {
        try {
            PunchRecord punchRecord = new PunchRecord();
            String address = params.getAddress();
            String latLng = params.getLatLng();
            int i11 = params.isPunchCard() ? 1 : 2;
            String wifiName = params.getWifiName();
            String wifiMac = params.getWifiMac();
            long jM79498o = C20143w1.m79498o();
            String strM79499p = C20143w1.m79499p(jM79498o);
            punchRecord.setWifiName(wifiName);
            punchRecord.setWifiMac(wifiMac);
            punchRecord.setDuty(i11);
            punchRecord.setSeq(params.getSeq());
            punchRecord.setClockinAddress(address);
            punchRecord.setInserttime(jM79498o);
            punchRecord.setAutomatic(params.getAutomic());
            punchRecord.setUpdatetime(jM79498o);
            punchRecord.setDeptId(String.valueOf(params.getFid() <= 0 ? C39002a2.m159036a() : params.getFid()));
            punchRecord.setUid(AccountManager.m97946E().m97969F().getPuid());
            punchRecord.setClockinDate(jM79498o);
            punchRecord.setPunchValidType(params.getPunchValidType());
            punchRecord.setDatetime(strM79499p);
            punchRecord.setClockinLngLat(latLng);
            String[] strArr = this.f73914a;
            if (strArr != null && strArr.length > 0) {
                punchRecord.setDevice(this.f73914a[1] + "(" + this.f73914a[2] + ")");
                punchRecord.setMsign(this.f73914a[0]);
            }
            C6335d.m22919d().m23008u().mo22905d("QuickPunchHelper wifiPunch", "fid&seq&duty=" + punchRecord.getDeptId() + "&" + punchRecord.getSeq() + "&" + punchRecord.getDuty());
            ((InterfaceC38155b) C32535s.m132431c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157121x(Integer.parseInt(punchRecord.getDeptId()), punchRecord.getUid(), punchRecord.getDevice(), punchRecord.getMsign(), punchRecord.getDuty(), punchRecord.getSeq(), punchRecord.getPunchValidType(), punchRecord.getClockinAddress(), punchRecord.getAutomatic(), punchRecord.getClockinLngLat(), punchRecord.getWifiName(), punchRecord.getWifiMac(), punchRecord.getDatetime(), punchRecord.getSign(), C33154n.m134641f(C20077a2.m79247t(punchRecord))).mo160392i(new e(params));
        } catch (Exception unused) {
            m79441r(false);
        }
    }

    /* renamed from: F */
    public final void m79439F(final PunchResponse response, final QuickPunchParams params) {
        C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.mobile.office.utils.o1
            @Override // ie.InterfaceC33958d
            public final void run() {
                C20131s1.m79420e(this.f73876a, response, params);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m79440G() {
        String str;
        int i11;
        String str2 = "";
        C20113m1.m79366a(f73911e);
        m79443t();
        List<String> listM79275b = C20089e1.m79275b(f73911e.getApplicationContext());
        boolean z11 = false;
        if (!C22766f.m91330a(listM79275b) && listM79275b.size() <= 2) {
            try {
                str = "";
                i11 = 0;
                for (String str3 : listM79275b) {
                    try {
                        if (str3.contains(C20089e1.f73747c) && C20089e1.m79299z(f73911e.getApplicationContext(), str3)) {
                            try {
                                String strSubstring = str3.substring(str3.lastIndexOf(AccountManager.m97946E().m97969F().getPuid()) + AccountManager.m97946E().m97969F().getPuid().length());
                                if (!C26115u.m106829l(strSubstring)) {
                                    i11 = Integer.parseInt(strSubstring);
                                }
                                str2 = str3;
                                if (!str3.contains(C20089e1.f73748d)) {
                                }
                            } catch (Exception unused) {
                                str2 = str3;
                                C6335d.m22919d().m23008u().mo22905d("QuickPunchHelper fid error", C41243d.m166798a().m107913D(listM79275b));
                                this.f73917d = i11;
                                this.f73915b = C20089e1.m79299z(f73911e.getApplicationContext(), str2);
                                this.f73916c = C20089e1.m79299z(f73911e.getApplicationContext(), str);
                                if (C20077a2.m79218F(f73911e.getApplicationContext())) {
                                    z11 = true;
                                }
                                if (C20077a2.m79213A()) {
                                }
                                if (z11) {
                                }
                            }
                        } else if (!str3.contains(C20089e1.f73748d) && C20089e1.m79299z(f73911e.getApplicationContext(), str3)) {
                            try {
                                String strSubstring2 = str3.substring(str3.lastIndexOf(AccountManager.m97946E().m97969F().getPuid()) + AccountManager.m97946E().m97969F().getPuid().length());
                                if (!C26115u.m106829l(strSubstring2)) {
                                    i11 = Integer.parseInt(strSubstring2);
                                }
                                str = str3;
                            } catch (Exception unused2) {
                                str = str3;
                                C6335d.m22919d().m23008u().mo22905d("QuickPunchHelper fid error", C41243d.m166798a().m107913D(listM79275b));
                                this.f73917d = i11;
                                this.f73915b = C20089e1.m79299z(f73911e.getApplicationContext(), str2);
                                this.f73916c = C20089e1.m79299z(f73911e.getApplicationContext(), str);
                                if (C20077a2.m79218F(f73911e.getApplicationContext())) {
                                }
                                if (C20077a2.m79213A()) {
                                }
                                if (z11) {
                                }
                            }
                        }
                    } catch (Exception unused3) {
                    }
                }
            } catch (Exception unused4) {
                str = "";
                i11 = 0;
            }
            this.f73917d = i11;
            this.f73915b = C20089e1.m79299z(f73911e.getApplicationContext(), str2);
            this.f73916c = C20089e1.m79299z(f73911e.getApplicationContext(), str);
        }
        if (C20077a2.m79218F(f73911e.getApplicationContext()) && !C20077a2.f73718e && !C20077a2.f73719f && (this.f73915b || this.f73916c)) {
            z11 = true;
        }
        if (C20077a2.m79213A() || !z11) {
            if (z11) {
                m79437D();
            }
        } else if (C20077a2.m79217E(f73911e.getApplicationContext())) {
            m79437D();
        } else if (C20077a2.m79221I(f73911e.getApplicationContext()) && C20077a2.m79215C(f73911e)) {
            m79437D();
        }
    }

    /* renamed from: u */
    public final ASQueryParams m79444u() {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        if (this.f73917d <= 0) {
            this.f73917d = C39002a2.m159036a();
        }
        aSQueryParams.setDeptId(this.f73917d);
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        return aSQueryParams;
    }

    /* renamed from: w */
    public final void m79445w(final QuickPunchParams params) {
        f73913g.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.utils.p1
            @Override // java.lang.Runnable
            public final void run() {
                C20131s1.m79417b(this.f73887a, params);
            }
        }, 100L);
    }

    public C20131s1(Context context) {
        f73911e = context.getApplicationContext();
        this.f73914a = C20077a2.m79233f();
    }

    /* renamed from: a */
    public static /* synthetic */ void m79416a(C20131s1 c20131s1, boolean z11) {
        c20131s1.getClass();
        EventBus.getDefault().post(new C19829a0(false, z11, c20131s1.f73917d));
    }

    /* renamed from: b */
    public static /* synthetic */ void m79417b(C20131s1 c20131s1, QuickPunchParams quickPunchParams) {
        c20131s1.getClass();
        C20107k1 c20107k1M79358e = C20107k1.m79358e(f73911e.getApplicationContext());
        f fVar = c20131s1.new f(quickPunchParams);
        int detectCheatOpen = quickPunchParams.getDetectCheatOpen();
        boolean z11 = true;
        if (detectCheatOpen != 1) {
            z11 = false;
        }
        c20107k1M79358e.m79361h(fVar, z11);
        C20107k1.m79358e(f73911e.getApplicationContext()).m79362i();
    }

    /* renamed from: c */
    public static /* synthetic */ void m79418c(C20131s1 c20131s1, QuickPunchParams quickPunchParams) throws Resources.NotFoundException {
        String string;
        Resources resources;
        int i11;
        Resources resources2;
        int i12;
        c20131s1.getClass();
        m79415H(true);
        if (quickPunchParams != null) {
            ClockToastView clockToastView = new ClockToastView(f73911e);
            if (quickPunchParams.getSeq() > 0) {
                if (!C26115u.m106829l(quickPunchParams.getPunchName())) {
                    string = String.format(f73911e.getApplicationContext().getResources().getString(C8207R.string.auto_punch_success), quickPunchParams.getPunchName());
                } else {
                    if (quickPunchParams.getSeq() % 2 == 0) {
                        resources2 = f73911e.getApplicationContext().getResources();
                        i12 = C8207R.string.auto_punch_after_work_success;
                    } else {
                        resources2 = f73911e.getApplicationContext().getResources();
                        i12 = C8207R.string.auto_punch_card_success;
                    }
                    string = resources2.getString(i12);
                }
            } else if (!C26115u.m106829l(quickPunchParams.getPunchName())) {
                string = String.format(f73911e.getApplicationContext().getResources().getString(C8207R.string.auto_punch_success), quickPunchParams.getPunchName());
            } else if (C22766f.m91330a(quickPunchParams.getPunchNameList())) {
                if (quickPunchParams.getDuty() % 2 == 0) {
                    resources = f73911e.getApplicationContext().getResources();
                    i11 = C8207R.string.auto_punch_card_success;
                } else {
                    resources = f73911e.getApplicationContext().getResources();
                    i11 = C8207R.string.auto_punch_after_work_success;
                }
                string = resources.getString(i11);
            } else if (quickPunchParams.getDuty() % 2 == 0) {
                string = String.format(f73911e.getApplicationContext().getResources().getString(C8207R.string.auto_punch_success), quickPunchParams.getEndName());
            } else {
                string = String.format(f73911e.getApplicationContext().getResources().getString(C8207R.string.auto_punch_success), quickPunchParams.getStartName());
            }
            C6518a.m23608t(f73911e).m23622r(clockToastView).m23621q(string).m23618n(49, 0, 100).m23617m(1).m23623s();
        }
        c20131s1.m79441r(true);
    }

    /* renamed from: d */
    public static /* synthetic */ void m79419d(C20131s1 c20131s1) {
        c20131s1.getClass();
        EventBus.getDefault().post(new C19829a0(true, false, c20131s1.f73917d));
    }

    /* renamed from: e */
    public static /* synthetic */ void m79420e(final C20131s1 c20131s1, PunchResponse punchResponse, final QuickPunchParams quickPunchParams) {
        c20131s1.getClass();
        if (punchResponse.getData() != null) {
            f73913g.post(new Runnable() { // from class: com.chaoxing.mobile.office.utils.q1
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    C20131s1.m79418c(this.f73897a, quickPunchParams);
                }
            });
        } else {
            c20131s1.m79441r(false);
        }
    }

    /* renamed from: A */
    public final void m79434A(AttendanceRules attendanceRules, QuickPunchParams punchParams) throws NoSuchAlgorithmException {
        String strM79480C = C20143w1.m79480C(C20143w1.m79498o());
        String strM79499p = C20143w1.m79499p(C20143w1.m79498o());
        ((InterfaceC38155b) C32535s.m132431c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157104g(punchParams.getFid(), AccountManager.m97946E().m97969F().getPuid(), strM79480C, strM79499p, "officeApp", C33154n.m134641f("[clockinDate=" + strM79480C + "][datetime=" + strM79499p + "][deptId=" + punchParams.getFid() + "][sign=officeApp][uid=" + AccountManager.m97946E().m97969F().getPuid() + "]" + C20077a2.m79228a())).mo160392i(new a(attendanceRules, punchParams));
    }

    /* renamed from: B */
    public final void m79435B(QuickPunchParams params) {
        m79442s();
        C20077a2.f73718e = true;
        EventBus.getDefault().post(new C19829a0(true, false));
        if (C33960f.m137136l(f73911e.getApplicationContext())) {
            m79445w(params);
        } else {
            m79441r(false);
        }
    }

    /* renamed from: C */
    public final void m79436C(QuickPunchParams params) {
        int fid;
        try {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            String strM79499p = C20143w1.m79499p(C20143w1.m79498o());
            if (params.getFid() <= 0) {
                fid = C39002a2.m159036a();
            } else {
                fid = params.getFid();
            }
            int i11 = fid;
            ((InterfaceC38155b) C32535s.m132431c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157082H(i11, params.getWifiMac(), params.getLatLng(), puid, strM79499p, "officeApp", C33154n.m134641f("[datetime=" + strM79499p + "][deptId=" + i11 + "][latLng=" + params.getLatLng() + "][sign=officeApp][uid=" + puid + "][wifiMac=" + params.getWifiMac() + "]" + C20077a2.m79228a())).mo160392i(new d(params));
        } catch (Exception unused) {
            m79441r(false);
        }
    }

    /* renamed from: s */
    public final void m79442s() {
        if (System.currentTimeMillis() - C20089e1.m79294u(f73911e) > C20074a.f73705f) {
            List<RemindInfo> listM162915g = C40072k.m162909d(f73911e).m162915g(AccountManager.m97946E().m97969F().getPuid());
            if (!C22766f.m91330a(listM162915g)) {
                for (RemindInfo remindInfo : listM162915g) {
                    if (remindInfo != null && remindInfo.getOperation() == 3 && remindInfo.getRemindType() == 1) {
                        remindInfo.setOperation(0);
                        C40072k.m162909d(f73911e).m162918j(remindInfo);
                    }
                }
            }
            C20089e1.m79271L(f73911e);
        }
    }

    /* renamed from: t */
    public final void m79443t() {
        if (System.currentTimeMillis() - C20089e1.m79284k(f73911e) > C20074a.f73704e) {
            m79415H(false);
        }
    }

    /* renamed from: x */
    public final boolean m79446x(List<PunchRecord> list, boolean workCard) {
        boolean z11;
        if (!C22766f.m91330a(list)) {
            for (PunchRecord punchRecord : list) {
                if (punchRecord.getClockinDate() != 0 && punchRecord.getValid() == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (workCard && z11 && punchRecord.getDuty() == 1) {
                    return true;
                }
                if (!workCard && z11 && punchRecord.getDuty() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: y */
    public final boolean m79447y(int[] dutySeq, List<PunchRecord> list) {
        if (!C22766f.m91330a(list)) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                PunchRecord punchRecord = list.get(i11);
                if (punchRecord.getClockinDate() != 0 && punchRecord.getValid() == 1 && punchRecord.getSeq() == dutySeq[1] + 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: z */
    public final void m79448z() {
        ASQueryParams aSQueryParamsM79444u = m79444u();
        aSQueryParamsM79444u.setEnc(C33154n.m134641f("[datetime=" + aSQueryParamsM79444u.getDateTime() + "][deptId=" + aSQueryParamsM79444u.getDeptId() + "][sign=officeApp][uid=" + aSQueryParamsM79444u.getUid() + "]" + C20077a2.m79228a()));
        ((InterfaceC38155b) C32535s.m132429a().m135176k(new c()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157093S(aSQueryParamsM79444u.getDeptId(), aSQueryParamsM79444u.getUid(), aSQueryParamsM79444u.getDateTime(), "officeApp", aSQueryParamsM79444u.getEnc()).mo160392i(new b());
    }
}
