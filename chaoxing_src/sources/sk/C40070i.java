package sk;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.office.apiresponse.AttendanceRulesResponse;
import com.chaoxing.mobile.office.apiresponse.CommonResponse;
import com.chaoxing.mobile.office.apiresponse.PunchRecordResponse;
import com.chaoxing.mobile.office.apiresponse.PunchResponse;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.PunchRecord;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.ResponseBody;
import p1063wv.C41243d;
import p817ok.InterfaceC38155b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sk.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40070i {

    /* renamed from: a */
    public static volatile C40070i f146040a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.i$a */
    public class a extends AbstractC33340c<PunchRecordResponse> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public PunchRecordResponse mo879a(ResponseBody responseBody) throws IOException {
            return (PunchRecordResponse) C41243d.m166798a().m107935r(responseBody.string(), PunchRecordResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.i$b */
    public class b extends AbstractC33340c<PunchRecordResponse> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public PunchRecordResponse mo879a(ResponseBody responseBody) throws IOException {
            return (PunchRecordResponse) C41243d.m166798a().m107935r(responseBody.string(), PunchRecordResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.i$c */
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
    /* renamed from: sk.i$d */
    public class d extends AbstractC33340c<CommonResponse> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CommonResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CommonResponse) C41243d.m166798a().m107935r(responseBody.string(), CommonResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.i$e */
    public class e extends AbstractC33340c<CommonResponse> {
        public e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CommonResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CommonResponse) C41243d.m166798a().m107935r(responseBody.string(), CommonResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.i$f */
    public class f extends AbstractC33340c<CommonResponse> {
        public f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CommonResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CommonResponse) C41243d.m166798a().m107935r(responseBody.string(), CommonResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.i$g */
    public class g extends AbstractC33340c<PunchResponse> {
        public g() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public PunchResponse mo879a(ResponseBody responseBody) throws IOException {
            return (PunchResponse) C41243d.m166798a().m107935r(responseBody.string(), PunchResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.i$h */
    public class h extends AbstractC33340c<PunchResponse> {
        public h() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public PunchResponse mo879a(ResponseBody responseBody) throws IOException {
            return (PunchResponse) C41243d.m166798a().m107935r(responseBody.string(), PunchResponse.class);
        }
    }

    /* renamed from: d */
    public static C40070i m162848d() {
        if (f146040a == null) {
            synchronized (C40070i.class) {
                try {
                    if (f146040a == null) {
                        f146040a = new C40070i();
                    }
                } finally {
                }
            }
        }
        return f146040a;
    }

    /* renamed from: a */
    public LiveData<C32518b<CommonResponse>> m162849a(ASQueryParams params, String remoteImage, String image) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new d()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157083I(Integer.valueOf(params.getDeptId()), params.getUid(), remoteImage, image, params.getDateTime(), params.getSign(), params.getEnc());
    }

    /* renamed from: b */
    public LiveData<C32518b<CommonResponse>> m162850b(ASQueryParams params, String image) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new f()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157080F(Integer.valueOf(params.getDeptId()), params.getUid(), image, params.getDateTime(), params.getSign(), params.getEnc());
    }

    /* renamed from: c */
    public LiveData<C32518b<CommonResponse>> m162851c(ASQueryParams params, String remoteImage, String image) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new e()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157100c(Integer.valueOf(params.getDeptId()), params.getUid(), remoteImage, image, params.getDateTime(), params.getSign(), params.getEnc());
    }

    /* renamed from: e */
    public LiveData<C32518b<PunchRecordResponse>> m162852e(ASQueryParams params) {
        if (params.getShare() == 1) {
            return ((InterfaceC38155b) C32535s.m132429a().m135176k(new a()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157105h(params.getDeptId(), params.getUid(), params.getDate(), params.getDateTime(), params.getSign(), params.getEnc());
        }
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new b()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157095U(params.getDeptId(), params.getUid(), params.getDate(), params.getDateTime(), params.getSign(), params.getEnc());
    }

    /* renamed from: f */
    public LiveData<C32518b<AttendanceRulesResponse>> m162853f(ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new c()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157075A(params.getDeptId(), params.getUid(), params.getDateTime(), params.getSign(), params.getEnc());
    }

    /* renamed from: g */
    public LiveData<C32518b<CommonResponse>> m162854g(ASQueryParams params, String mac, String lntLat, String bluetoothMacListStr) {
        return ((InterfaceC38155b) C32535s.m132429a().m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157078D(params.getDeptId(), mac, lntLat, params.getUid(), bluetoothMacListStr, params.getDateTime(), params.getSign(), params.getEnc());
    }

    /* renamed from: h */
    public LiveData<C32518b<PunchResponse>> m162855h(PunchRecord p11) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new h()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157123z(Integer.parseInt(p11.getDeptId()), p11.getUid(), p11.getId(), p11.getDevice(), p11.getMsign(), p11.getDuty(), p11.getSeq(), p11.getClockinAddress(), p11.getAutomatic(), p11.getCode(), p11.getPunchValidType(), p11.getRemark(), p11.getObjectId(), p11.getClockinLngLat(), p11.getWifiName(), p11.getWifiMac(), p11.getBluetoothName(), p11.getBluetoothMac(), p11.getFacePicture(), p11.getDatetime(), p11.getSign(), p11.getEnc());
    }

    /* renamed from: i */
    public LiveData<C32518b<PunchResponse>> m162856i(PunchRecord p11) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new g()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157098a(Integer.parseInt(p11.getDeptId()), p11.getUid(), p11.getDevice(), p11.getMsign(), p11.getDuty(), p11.getSeq(), p11.getClockinAddress(), p11.getAutomatic(), p11.getCode(), p11.getPunchValidType(), p11.getRemark(), p11.getObjectId(), p11.getClockinLngLat(), p11.getWifiName(), p11.getWifiMac(), p11.getBluetoothName(), p11.getBluetoothMac(), p11.getFacePicture(), p11.getDatetime(), p11.getSign(), p11.getEnc());
    }
}
