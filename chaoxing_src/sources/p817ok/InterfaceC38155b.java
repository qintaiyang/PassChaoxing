package p817ok;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.office.apiresponse.AttendanceGroupResponse;
import com.chaoxing.mobile.office.apiresponse.AttendanceRulesResponse;
import com.chaoxing.mobile.office.apiresponse.BluetoothListResponse;
import com.chaoxing.mobile.office.apiresponse.CommonResponse;
import com.chaoxing.mobile.office.apiresponse.DailyCountResponse;
import com.chaoxing.mobile.office.apiresponse.DailyDetailsResponse;
import com.chaoxing.mobile.office.apiresponse.DailyUnPunchedResponse;
import com.chaoxing.mobile.office.apiresponse.DailyWorkHoursResponse;
import com.chaoxing.mobile.office.apiresponse.DepartmentResponse;
import com.chaoxing.mobile.office.apiresponse.DeptStructureResponse;
import com.chaoxing.mobile.office.apiresponse.LateEarlyListResponse;
import com.chaoxing.mobile.office.apiresponse.LeaveTypeResponse;
import com.chaoxing.mobile.office.apiresponse.MonthlyCountResponse;
import com.chaoxing.mobile.office.apiresponse.PunchRecordResponse;
import com.chaoxing.mobile.office.apiresponse.PunchReminderResponse;
import com.chaoxing.mobile.office.apiresponse.PunchResponse;
import com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse;
import com.chaoxing.mobile.office.apiresponse.WiFiListBeanResponse;
import com.chaoxing.mobile.office.bean.AbsentParams;
import com.chaoxing.mobile.office.bean.BaseStatisticsDataParams;
import com.chaoxing.mobile.office.bean.LeaveParams;
import com.chaoxing.mobile.office.bean.LeaveTypeParams;
import com.chaoxing.mobile.office.bean.OutParams;
import com.chaoxing.mobile.office.bean.OvertimeParams;
import com.chaoxing.mobile.office.bean.UserCountParams;
import com.google.gson.internal.bind.TypeAdapters;
import com.taobao.accs.common.Constants;
import de.C32518b;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ok.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC38155b {
    @InterfaceC40242f("api/apps/punch/user/attend")
    /* renamed from: A */
    LiveData<C32518b<AttendanceRulesResponse>> m157075A(@InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/monthly/goout/user/list")
    /* renamed from: B */
    LiveData<C32518b<BaseStatisticsDataParams>> m157076B(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t(TypeAdapters.C2690526.f101421b) String month, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/apps/punch/user/month/statistics/list")
    /* renamed from: C */
    InterfaceC39530d<String> m157077C(@InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("yearMonth") String yearMonth, @InterfaceC40256t("version") int version, @InterfaceC40256t("datetime") String datetime, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("/api/apps/punch/user/validate")
    @InterfaceC40241e
    /* renamed from: D */
    LiveData<C32518b<CommonResponse>> m157078D(@InterfaceC40239c("deptId") int deptId, @InterfaceC40239c("wifiMac") String mac, @InterfaceC40239c("latLng") String lngLat, @InterfaceC40239c("uid") String uid, @InterfaceC40239c("bluetoothMacList") String bluetoothMacList, @InterfaceC40239c("datetime") String dateTime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/monthly/user/late/list")
    /* renamed from: E */
    LiveData<C32518b<LateEarlyListResponse>> m157079E(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t(TypeAdapters.C2690526.f101421b) String month, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("/api/apps/punch/user/face/verify")
    @InterfaceC40241e
    /* renamed from: F */
    LiveData<C32518b<CommonResponse>> m157080F(@InterfaceC40239c("deptId") Integer deptId, @InterfaceC40239c("uid") String uid, @InterfaceC40239c("image") String image, @InterfaceC40239c("datetime") String dateTime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/daily/punch/list")
    /* renamed from: G */
    LiveData<C32518b<DailyDetailsResponse>> m157081G(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("date") String date, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("duty") int duty, @InterfaceC40256t("seq") int seq, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("/api/apps/punch/auto/user/validate")
    @InterfaceC40241e
    /* renamed from: H */
    InterfaceC39530d<CommonResponse> m157082H(@InterfaceC40239c("deptId") int deptId, @InterfaceC40239c("wifiMac") String mac, @InterfaceC40239c("latLng") String lngLat, @InterfaceC40239c("uid") String uid, @InterfaceC40239c("datetime") String dateTime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);

    @InterfaceC40251o("/api/apps/punch/user/face/match")
    @InterfaceC40241e
    /* renamed from: I */
    LiveData<C32518b<CommonResponse>> m157083I(@InterfaceC40239c("deptId") Integer deptId, @InterfaceC40239c("uid") String uid, @InterfaceC40239c("remoteImage") String remoteImage, @InterfaceC40239c("image") String image, @InterfaceC40239c("datetime") String dateTime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);

    @InterfaceC40251o("/api/figure/attend/bluetooth/delete")
    @InterfaceC40241e
    /* renamed from: J */
    LiveData<C32518b<WiFiBaseResponse>> m157084J(@InterfaceC40239c("deptId") int deptId, @InterfaceC40239c("uid") String uid, @InterfaceC40239c("idList") String idList, @InterfaceC40239c("datetime") String dateTime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/daily/late/list")
    /* renamed from: K */
    LiveData<C32518b<LateEarlyListResponse>> m157085K(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("date") String date, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/bluetooth/list")
    /* renamed from: L */
    LiveData<C32518b<BluetoothListResponse>> m157086L(@InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/daily/unpunch/list")
    /* renamed from: M */
    LiveData<C32518b<DailyUnPunchedResponse>> m157087M(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("date") String date, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("duty") int duty, @InterfaceC40256t("seq") int seq, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/monthly/user/attend/days")
    /* renamed from: N */
    LiveData<C32518b<UserCountParams>> m157088N(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t(TypeAdapters.C2690526.f101421b) String month, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/monthly/user/early/list")
    /* renamed from: O */
    LiveData<C32518b<LateEarlyListResponse>> m157089O(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t(TypeAdapters.C2690526.f101421b) String month, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("/api/figure/attend/bluetooth/add")
    @InterfaceC40241e
    /* renamed from: P */
    LiveData<C32518b<WiFiBaseResponse>> m157090P(@InterfaceC40239c("deptId") int deptId, @InterfaceC40239c("uid") String uid, @InterfaceC40239c("bluetoothJson") String bluetoothJson, @InterfaceC40239c("datetime") String dateTime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);

    @InterfaceC40251o("/api/apps/punch/notice/config/find")
    @InterfaceC40241e
    /* renamed from: Q */
    LiveData<C32518b<PunchReminderResponse>> m157091Q(@InterfaceC40239c("fid") int fid, @InterfaceC40239c("uid") String puid, @InterfaceC40239c("datetime") String datetime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);

    @InterfaceC40242f("/api/apps/punch/getDeptStructure")
    /* renamed from: R */
    LiveData<C32518b<DeptStructureResponse>> m157092R(@InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("api/apps/punch/auto/user/attend")
    /* renamed from: S */
    InterfaceC39530d<AttendanceRulesResponse> m157093S(@InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/monthly/goout/user/count")
    /* renamed from: T */
    LiveData<C32518b<UserCountParams>> m157094T(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t(TypeAdapters.C2690526.f101421b) String month, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("/api/apps/punch/user/list")
    @InterfaceC40241e
    /* renamed from: U */
    LiveData<C32518b<PunchRecordResponse>> m157095U(@InterfaceC40239c("deptId") int deptId, @InterfaceC40239c("uid") String uid, @InterfaceC40239c("clockinDate") String clockinDate, @InterfaceC40239c("datetime") String dateTime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/monthly/overtime/user/count")
    /* renamed from: V */
    LiveData<C32518b<UserCountParams>> m157096V(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t(TypeAdapters.C2690526.f101421b) String month, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("/api/apps/punch/dept/wifi/add")
    @InterfaceC40241e
    /* renamed from: W */
    LiveData<C32518b<WiFiBaseResponse>> m157097W(@InterfaceC40239c("datetime") String datetime, @InterfaceC40239c("deptId") String deptId, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("uid") String puid, @InterfaceC40239c("wifiJson") String wifiJson, @InterfaceC40239c("enc") String enc);

    @InterfaceC40251o("/api/apps/punch/user/add")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C32518b<PunchResponse>> m157098a(@InterfaceC40239c("deptId") int deptId, @InterfaceC40239c("uid") String uid, @InterfaceC40239c("device") String device, @InterfaceC40239c("msign") String msign, @InterfaceC40239c("duty") int duty, @InterfaceC40239c("seq") int seq, @InterfaceC40239c("address") String address, @InterfaceC40239c("automatic") int automatic, @InterfaceC40239c("code") int code, @InterfaceC40239c("punchValidType") int punchValidType, @InterfaceC40239c("remark") String remark, @InterfaceC40239c("objectId") String objectId, @InterfaceC40239c("lngLat") String lngLat, @InterfaceC40239c("wifiName") String wifiName, @InterfaceC40239c("wifiMac") String mac, @InterfaceC40239c("bluetoothName") String bluetoothName, @InterfaceC40239c("bluetoothMac") String bluetoothMac, @InterfaceC40239c("facePicture") String facePicture, @InterfaceC40239c("datetime") String dateTime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/group/list/bymanager")
    /* renamed from: b */
    LiveData<C32518b<AttendanceGroupResponse>> m157099b(@InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("/api/apps/punch/user/face/verify/match")
    @InterfaceC40241e
    /* renamed from: c */
    LiveData<C32518b<CommonResponse>> m157100c(@InterfaceC40239c("deptId") Integer deptId, @InterfaceC40239c("uid") String uid, @InterfaceC40239c("remoteImage") String remoteImage, @InterfaceC40239c("image") String image, @InterfaceC40239c("datetime") String dateTime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/daily/leave/types")
    /* renamed from: d */
    LiveData<C32518b<LeaveTypeParams>> m157101d(@InterfaceC40256t("date") String date, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/daily/overtime/list")
    /* renamed from: e */
    LiveData<C32518b<OvertimeParams>> m157102e(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("date") String date, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/monthly/user/late/count")
    /* renamed from: f */
    LiveData<C32518b<LateEarlyListResponse>> m157103f(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t(TypeAdapters.C2690526.f101421b) String month, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/apps/punch/auto/user/list")
    /* renamed from: g */
    InterfaceC39530d<PunchRecordResponse> m157104g(@InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("clockinDate") String clockDate, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("/api/apps/punch/user/day/statistics/list")
    @InterfaceC40241e
    /* renamed from: h */
    LiveData<C32518b<PunchRecordResponse>> m157105h(@InterfaceC40239c("deptId") int deptId, @InterfaceC40239c("uid") String uid, @InterfaceC40239c("clockinDate") String clockinDate, @InterfaceC40239c("datetime") String dateTime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/daily/noAttend/list")
    /* renamed from: i */
    LiveData<C32518b<AbsentParams>> m157106i(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("date") String date, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/monthly/total/count")
    /* renamed from: j */
    LiveData<C32518b<MonthlyCountResponse>> m157107j(@InterfaceC40256t("deptId") int deptId, @InterfaceC40256t(TypeAdapters.C2690526.f101421b) String month, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("uid") String puid, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/monthly/overtime/user/list")
    /* renamed from: k */
    LiveData<C32518b<BaseStatisticsDataParams>> m157108k(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t(TypeAdapters.C2690526.f101421b) String month, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("api/figure/attend/daily/unpunch/counts")
    /* renamed from: l */
    LiveData<C32518b<DailyCountResponse>> m157109l(@InterfaceC40256t("date") String date, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("/api/apps/punch/notice/config/save")
    @InterfaceC40241e
    /* renamed from: m */
    LiveData<C32518b<WiFiBaseResponse>> m157110m(@InterfaceC40239c("fid") int fid, @InterfaceC40239c("uid") String puid, @InterfaceC40239c("noticeConfig") String noticeConfig, @InterfaceC40239c("datetime") String datetime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/monthly/leave/types/count")
    /* renamed from: n */
    LiveData<C32518b<LeaveTypeParams>> m157111n(@InterfaceC40256t(TypeAdapters.C2690526.f101421b) String month, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("type") int type, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/monthly/user/early/count")
    /* renamed from: o */
    LiveData<C32518b<LateEarlyListResponse>> m157112o(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t(TypeAdapters.C2690526.f101421b) String month, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/daily/counts")
    /* renamed from: p */
    LiveData<C32518b<DailyCountResponse>> m157113p(@InterfaceC40256t("date") String date, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/daily/leave/list")
    /* renamed from: q */
    LiveData<C32518b<LeaveParams>> m157114q(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("date") String date, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/daily/workinghours")
    /* renamed from: r */
    LiveData<C32518b<DailyWorkHoursResponse>> m157115r(@InterfaceC40256t("date") String date, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/daily/early/list")
    /* renamed from: s */
    LiveData<C32518b<LateEarlyListResponse>> m157116s(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("date") String date, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("apis/dept/getDeptsByManager")
    /* renamed from: t */
    LiveData<C32518b<DepartmentResponse>> m157117t(@InterfaceC40256t("fid") int fid, @InterfaceC40256t("mode") int mode, @InterfaceC40256t(Constants.KEY_SERVICE_ID) int serviceId, @InterfaceC40256t("puid") String uid, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40251o("/api/apps/punch/dept/wifi/list")
    @InterfaceC40241e
    /* renamed from: u */
    LiveData<C32518b<WiFiListBeanResponse>> m157118u(@InterfaceC40239c("deptId") int deptId, @InterfaceC40239c("datetime") String datetime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/monthly/leave/user/list")
    /* renamed from: v */
    LiveData<C32518b<BaseStatisticsDataParams>> m157119v(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t(TypeAdapters.C2690526.f101421b) String month, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/monthly/leave/user/count")
    /* renamed from: w */
    LiveData<C32518b<LeaveTypeResponse>> m157120w(@InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t(TypeAdapters.C2690526.f101421b) String month, @InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("type") int type, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("/api/apps/punch/auto/user/add")
    @InterfaceC40241e
    /* renamed from: x */
    InterfaceC39530d<PunchResponse> m157121x(@InterfaceC40239c("deptId") int deptId, @InterfaceC40239c("uid") String uid, @InterfaceC40239c("device") String device, @InterfaceC40239c("msign") String msign, @InterfaceC40239c("duty") int duty, @InterfaceC40239c("seq") int seq, @InterfaceC40239c("punchValidType") int punchValidType, @InterfaceC40239c("address") String address, @InterfaceC40239c("automatic") int automatic, @InterfaceC40239c("lngLat") String lngLat, @InterfaceC40239c("wifiName") String wifiName, @InterfaceC40239c("wifiMac") String mac, @InterfaceC40239c("datetime") String dateTime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);

    @InterfaceC40242f("/api/figure/attend/daily/goout/list")
    /* renamed from: y */
    LiveData<C32518b<OutParams>> m157122y(@InterfaceC40256t("cpage") int cPage, @InterfaceC40256t("date") String date, @InterfaceC40256t("datetime") String dateTime, @InterfaceC40256t("deptId") int deptId, @InterfaceC40256t("groupId") int groupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("/api/apps/punch/user/edit")
    @InterfaceC40241e
    /* renamed from: z */
    LiveData<C32518b<PunchResponse>> m157123z(@InterfaceC40239c("deptId") int deptId, @InterfaceC40239c("uid") String uid, @InterfaceC40239c("id") int id2, @InterfaceC40239c("device") String device, @InterfaceC40239c("msign") String msign, @InterfaceC40239c("duty") int duty, @InterfaceC40239c("seq") int seq, @InterfaceC40239c("address") String address, @InterfaceC40239c("automatic") int automatic, @InterfaceC40239c("code") int code, @InterfaceC40239c("punchValidType") int punchValidType, @InterfaceC40239c("remark") String remark, @InterfaceC40239c("objectId") String objectId, @InterfaceC40239c("lngLat") String lngLat, @InterfaceC40239c("wifiName") String wifiName, @InterfaceC40239c("wifiMac") String mac, @InterfaceC40239c("bluetoothName") String bluetoothName, @InterfaceC40239c("bluetoothMac") String bluetoothMac, @InterfaceC40239c("facePicture") String facePicture, @InterfaceC40239c("datetime") String dateTime, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("enc") String enc);
}
