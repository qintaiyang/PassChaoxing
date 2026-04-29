package sk;

import ae.C0133a;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.office.apiresponse.AttendanceGroupResponse;
import com.chaoxing.mobile.office.apiresponse.DailyCountResponse;
import com.chaoxing.mobile.office.apiresponse.DailyDetailsResponse;
import com.chaoxing.mobile.office.apiresponse.DailyUnPunchedResponse;
import com.chaoxing.mobile.office.apiresponse.DailyWorkHoursResponse;
import com.chaoxing.mobile.office.apiresponse.DepartmentResponse;
import com.chaoxing.mobile.office.apiresponse.DeptStructureResponse;
import com.chaoxing.mobile.office.apiresponse.LateEarlyListResponse;
import com.chaoxing.mobile.office.apiresponse.LeaveTypeResponse;
import com.chaoxing.mobile.office.apiresponse.MonthlyCountResponse;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.AbsentParams;
import com.chaoxing.mobile.office.bean.BaseStatisticsDataParams;
import com.chaoxing.mobile.office.bean.LeaveParams;
import com.chaoxing.mobile.office.bean.LeaveTypeParams;
import com.chaoxing.mobile.office.bean.OutParams;
import com.chaoxing.mobile.office.bean.OvertimeParams;
import com.chaoxing.mobile.office.bean.UserCountParams;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p817ok.InterfaceC38155b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sk.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40071j {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$a */
    public class a extends AbstractC33340c<LeaveParams> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public LeaveParams mo879a(ResponseBody responseBody) throws IOException {
            return (LeaveParams) C40071j.this.m162867A(responseBody.string(), LeaveParams.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$b */
    public class b extends AbstractC33340c<OvertimeParams> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public OvertimeParams mo879a(ResponseBody responseBody) throws IOException {
            return (OvertimeParams) C40071j.this.m162867A(responseBody.string(), OvertimeParams.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$c */
    public class c extends AbstractC33340c<LeaveTypeParams> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public LeaveTypeParams mo879a(ResponseBody responseBody) throws IOException {
            return (LeaveTypeParams) C40071j.this.m162867A(responseBody.string(), LeaveTypeParams.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$d */
    public class d extends AbstractC33340c<LeaveParams> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public LeaveParams mo879a(ResponseBody responseBody) throws IOException {
            return (LeaveParams) C40071j.this.m162867A(responseBody.string(), LeaveParams.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$e */
    public class e extends AbstractC33340c<AbsentParams> {
        public e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public AbsentParams mo879a(ResponseBody responseBody) throws IOException {
            return (AbsentParams) C40071j.this.m162867A(responseBody.string(), AbsentParams.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$f */
    public class f extends AbstractC33340c<OvertimeParams> {
        public f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public OvertimeParams mo879a(ResponseBody responseBody) throws IOException {
            return (OvertimeParams) C40071j.this.m162867A(responseBody.string(), OvertimeParams.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$g */
    public class g extends AbstractC33340c<OutParams> {
        public g() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public OutParams mo879a(ResponseBody responseBody) throws IOException {
            return (OutParams) C40071j.this.m162867A(responseBody.string(), OutParams.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$h */
    public class h extends AbstractC33340c<DepartmentResponse> {
        public h() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public DepartmentResponse mo879a(ResponseBody responseBody) throws IOException {
            return (DepartmentResponse) C0133a.m637b(responseBody.string(), DepartmentResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$i */
    public class i extends AbstractC33340c<DailyUnPunchedResponse> {
        public i() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public DailyUnPunchedResponse mo879a(ResponseBody responseBody) throws IOException {
            return (DailyUnPunchedResponse) C0133a.m637b(responseBody.string(), DailyUnPunchedResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$j */
    public class j extends AbstractC33340c<LateEarlyListResponse> {
        public j() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public LateEarlyListResponse mo879a(ResponseBody responseBody) throws IOException {
            return (LateEarlyListResponse) C0133a.m637b(responseBody.string(), LateEarlyListResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$k */
    public class k extends AbstractC33340c<LateEarlyListResponse> {
        public k() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public LateEarlyListResponse mo879a(ResponseBody responseBody) throws IOException {
            return (LateEarlyListResponse) C0133a.m637b(responseBody.string(), LateEarlyListResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$l */
    public class l extends AbstractC33340c<UserCountParams> {
        public l() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public UserCountParams mo879a(ResponseBody responseBody) throws IOException {
            return (UserCountParams) C40071j.this.m162867A(responseBody.string(), UserCountParams.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$m */
    public class m extends AbstractC33340c<BaseStatisticsDataParams> {
        public m() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public OutParams mo879a(ResponseBody responseBody) throws IOException {
            return (OutParams) C40071j.this.m162867A(responseBody.string(), OutParams.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$n */
    public class n extends AbstractC33340c<UserCountParams> {
        public n() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public UserCountParams mo879a(ResponseBody responseBody) throws IOException {
            return (UserCountParams) C40071j.this.m162867A(responseBody.string(), UserCountParams.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$o */
    public class o extends AbstractC33340c<UserCountParams> {
        public o() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public UserCountParams mo879a(ResponseBody responseBody) throws IOException {
            return (UserCountParams) C40071j.this.m162867A(responseBody.string(), UserCountParams.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$p */
    public class p extends AbstractC33340c<LeaveTypeParams> {
        public p() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public LeaveTypeParams mo879a(ResponseBody responseBody) throws IOException {
            return (LeaveTypeParams) C40071j.this.m162867A(responseBody.string(), LeaveTypeParams.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.j$q */
    public static class q {

        /* renamed from: a */
        public static final C40071j f146065a = new C40071j(null);
    }

    public /* synthetic */ C40071j(h hVar) {
        this();
    }

    public C40071j() {
    }

    /* renamed from: c */
    public LiveData<C32518b<DailyCountResponse>> m162869c(ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132431c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157113p(params.getDate(), params.getDateTime(), params.getDeptId(), params.getOrgId(), params.getUid(), "officeApp", params.getEnc());
    }

    /* renamed from: f */
    public LiveData<C32518b<DailyDetailsResponse>> m162872f(int cPage, int pageSize, ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132431c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157081G(cPage, params.getDate(), params.getDateTime(), params.getDeptId(), params.getDuty(), params.getSeq(), params.getOrgId(), pageSize, params.getUid(), "officeApp", params.getEnc());
    }

    /* renamed from: i */
    public LiveData<C32518b<DailyCountResponse>> m162875i(ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132431c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157109l(params.getDate(), params.getDateTime(), params.getDeptId(), params.getOrgId(), params.getUid(), "officeApp", params.getEnc());
    }

    /* renamed from: m */
    public LiveData<C32518b<DeptStructureResponse>> m162879m(ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132431c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157092R(params.getDeptId(), params.getDateTime(), params.getSign(), params.getEnc());
    }

    /* renamed from: s */
    public LiveData<C32518b<MonthlyCountResponse>> m162884s(ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132431c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157107j(params.getDeptId(), params.getDate(), params.getOrgId(), params.getUid(), params.getDateTime(), params.getSign(), params.getEnc());
    }

    /* renamed from: z */
    public LiveData<C32518b<LeaveTypeResponse>> m162891z(ASQueryParams params, int type, int cPage, int pageSize) {
        return ((InterfaceC38155b) C32535s.m132431c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157120w(params.getDeptId(), params.getUid(), params.getOrgId(), params.getMonth(), cPage, pageSize, type, params.getDateTime(), params.getSign(), params.getEnc());
    }

    /* renamed from: n */
    public static C40071j m162866n() {
        return q.f146065a;
    }

    /* renamed from: A */
    public final Object m162867A(String s11, Class<?> clazz) {
        if (TextUtils.isEmpty(s11)) {
            return null;
        }
        try {
            return C0133a.m637b(new JSONObject(s11).getString("data"), clazz);
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public LiveData<C32518b<AbsentParams>> m162868b(int cPage, int pageSize, ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new e()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157106i(cPage, params.getDate(), params.getDateTime(), params.getDeptId(), params.getOrgId(), pageSize, params.getUid(), params.getSign(), params.getEnc());
    }

    /* renamed from: d */
    public LiveData<C32518b<LeaveParams>> m162870d(int cPage, int pageSize, ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new d()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157114q(cPage, params.getDate(), params.getDateTime(), params.getDeptId(), params.getOrgId(), pageSize, params.getUid(), params.getSign(), params.getEnc());
    }

    /* renamed from: e */
    public LiveData<C32518b<LeaveTypeParams>> m162871e(ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new c()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157101d(params.getDate(), params.getDateTime(), params.getDeptId(), params.getOrgId(), params.getUid(), params.getSign(), params.getEnc());
    }

    /* renamed from: g */
    public LiveData<C32518b<OutParams>> m162873g(int cPage, int pageSize, ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new g()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157122y(cPage, params.getDate(), params.getDateTime(), params.getDeptId(), params.getOrgId(), pageSize, params.getUid(), params.getSign(), params.getEnc());
    }

    /* renamed from: h */
    public LiveData<C32518b<OvertimeParams>> m162874h(int cPage, int pageSize, ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new f()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157102e(cPage, params.getDate(), params.getDateTime(), params.getDeptId(), params.getOrgId(), pageSize, params.getUid(), params.getSign(), params.getEnc());
    }

    /* renamed from: j */
    public LiveData<C32518b<DailyUnPunchedResponse>> m162876j(int cPage, int pageSize, ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new i()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157087M(cPage, params.getDate(), params.getDateTime(), params.getDeptId(), params.getDuty(), params.getSeq(), params.getOrgId(), pageSize, params.getUid(), "officeApp", params.getEnc());
    }

    /* renamed from: k */
    public LiveData<C32518b<AttendanceGroupResponse>> m162877k(ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157099b(params.getDeptId(), params.getUid(), params.getDateTime(), params.getSign(), params.getEnc());
    }

    /* renamed from: l */
    public LiveData<C32518b<DepartmentResponse>> m162878l(ASQueryParams queryParams) {
        return ((InterfaceC38155b) C32535s.m132430b().m135176k(new h()).m135168c("https://structureyd.chaoxing.com/").m160426g(InterfaceC38155b.class)).m157117t(queryParams.getDeptId(), queryParams.getMode(), queryParams.getServiceId(), queryParams.getUid(), queryParams.getPageSize());
    }

    /* renamed from: o */
    public LiveData<C32518b<LateEarlyListResponse>> m162880o(boolean late, int cPage, int pageSize, ASQueryParams params) {
        InterfaceC38155b interfaceC38155b = (InterfaceC38155b) C32535s.m132429a().m135176k(new j()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class);
        if (params.isDailyEntry()) {
            if (late) {
                return interfaceC38155b.m157085K(cPage, params.getDate(), params.getDateTime(), params.getDeptId(), params.getOrgId(), pageSize, params.getUid(), "officeApp", params.getEnc());
            }
            return interfaceC38155b.m157116s(cPage, params.getDate(), params.getDateTime(), params.getDeptId(), params.getOrgId(), pageSize, params.getUid(), "officeApp", params.getEnc());
        }
        if (late) {
            return interfaceC38155b.m157103f(cPage, params.getDateTime(), params.getDeptId(), params.getMonth(), params.getOrgId(), pageSize, params.getUid(), "officeApp", params.getEnc());
        }
        return interfaceC38155b.m157112o(cPage, params.getDateTime(), params.getDeptId(), params.getMonth(), params.getOrgId(), pageSize, params.getUid(), "officeApp", params.getEnc());
    }

    /* renamed from: p */
    public LiveData<C32518b<LateEarlyListResponse>> m162881p(boolean late, int cPage, int pageSize, ASQueryParams params) {
        InterfaceC38155b interfaceC38155b = (InterfaceC38155b) C32535s.m132429a().m135176k(new k()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class);
        if (late) {
            return interfaceC38155b.m157079E(cPage, params.getDateTime(), params.getDeptId(), params.getMonth(), params.getOrgId(), pageSize, params.getUid(), "officeApp", params.getEnc());
        }
        return interfaceC38155b.m157089O(cPage, params.getDateTime(), params.getDeptId(), params.getMonth(), params.getOrgId(), pageSize, params.getUid(), "officeApp", params.getEnc());
    }

    /* renamed from: q */
    public LiveData<C32518b<DailyWorkHoursResponse>> m162882q(ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157115r(params.getDate(), params.getDateTime(), params.getDeptId(), params.getOrgId(), params.getUid(), params.getcPage(), params.getPageSize(), params.getSign(), params.getEnc());
    }

    /* renamed from: r */
    public LiveData<C32518b<UserCountParams>> m162883r(int cPage, int pageSize, ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new n()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157088N(cPage, params.getDateTime(), params.getDeptId(), params.getMonth(), params.getOrgId(), pageSize, params.getUid(), params.getSign(), params.getEnc());
    }

    /* renamed from: t */
    public LiveData<C32518b<LeaveTypeParams>> m162885t(ASQueryParams params, int type) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new p()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157111n(params.getDate(), params.getDateTime(), params.getDeptId(), params.getOrgId(), type, params.getUid(), params.getSign(), params.getEnc());
    }

    /* renamed from: u */
    public LiveData<C32518b<BaseStatisticsDataParams>> m162886u(int cPage, int pageSize, ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new a()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157119v(cPage, params.getDateTime(), params.getDeptId(), params.getMonth(), pageSize, params.getUid(), params.getSign(), params.getEnc());
    }

    /* renamed from: v */
    public LiveData<C32518b<UserCountParams>> m162887v(int cPage, int pageSize, ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new l()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157094T(cPage, params.getDateTime(), params.getDeptId(), params.getMonth(), params.getOrgId(), pageSize, params.getUid(), params.getSign(), params.getEnc());
    }

    /* renamed from: w */
    public LiveData<C32518b<BaseStatisticsDataParams>> m162888w(int cPage, int pageSize, ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new m()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157076B(cPage, params.getDateTime(), params.getDeptId(), params.getMonth(), pageSize, params.getUid(), params.getSign(), params.getEnc());
    }

    /* renamed from: x */
    public LiveData<C32518b<UserCountParams>> m162889x(int cPage, int pageSize, ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new o()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157096V(cPage, params.getDateTime(), params.getDeptId(), params.getMonth(), params.getOrgId(), pageSize, params.getUid(), params.getSign(), params.getEnc());
    }

    /* renamed from: y */
    public LiveData<C32518b<BaseStatisticsDataParams>> m162890y(int cPage, int pageSize, ASQueryParams params) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new b()).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157108k(cPage, params.getDateTime(), params.getDeptId(), params.getMonth(), pageSize, params.getUid(), params.getSign(), params.getEnc());
    }
}
