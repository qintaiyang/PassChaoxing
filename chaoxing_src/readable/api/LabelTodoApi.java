package p746lm;

import com.chaoxing.mobile.mobileoa.schedule.ScheduleServerResult;
import okhttp3.RequestBody;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lm.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC37479e {

    /* renamed from: a */
    public static final String f138371a = "https://todo.chaoxing.com/";

    @InterfaceC40242f
    /* renamed from: a */
    InterfaceC39530d<ScheduleServerResult> m154203a(@InterfaceC40261y String url);

    @InterfaceC40251o("interface/label/addlabel")
    @InterfaceC40241e
    /* renamed from: b */
    InterfaceC39530d<ScheduleServerResult> m154204b(@InterfaceC40239c("cId") String cId, @InterfaceC40239c("content") String content, @InterfaceC40239c("labelName") String labelName, @InterfaceC40239c("account") String account, @InterfaceC40239c("clientSource") String clientSource, @InterfaceC40256t("todo_enc") String todo_enc, @InterfaceC40256t("todo_time") String todo_time, @InterfaceC40256t("todo_acount") String todo_acount, @InterfaceC40256t("puid") String puid);

    @InterfaceC40251o("interface/todo/deltodo")
    /* renamed from: c */
    InterfaceC39530d<ScheduleServerResult> m154205c(@InterfaceC40237a RequestBody body, @InterfaceC40256t("todo_enc") String todo_enc, @InterfaceC40256t("todo_time") String todo_time, @InterfaceC40256t("todo_acount") String todo_acount);

    @InterfaceC40251o("interface/todo/addtodo")
    @InterfaceC40241e
    /* renamed from: d */
    InterfaceC39530d<ScheduleServerResult> m154206d(@InterfaceC40239c("cId") String cId, @InterfaceC40239c("content") String content, @InterfaceC40239c("isFinished") String isFinished, @InterfaceC40239c("account") String account, @InterfaceC40239c("clientSource") String clientSource, @InterfaceC40256t("todo_enc") String todo_enc, @InterfaceC40256t("todo_time") String todo_time, @InterfaceC40256t("todo_acount") String todo_acount, @InterfaceC40256t("puid") String puid);

    @InterfaceC40251o("interface/todo/edittodo")
    /* renamed from: e */
    InterfaceC39530d<ScheduleServerResult> m154207e(@InterfaceC40237a RequestBody body, @InterfaceC40256t("todo_enc") String todo_enc, @InterfaceC40256t("todo_time") String todo_time, @InterfaceC40256t("todo_acount") String todo_acount);

    @InterfaceC40251o("interface/synchrodata/pushlabel")
    /* renamed from: f */
    InterfaceC39530d<ScheduleServerResult> m154208f(@InterfaceC40237a RequestBody body, @InterfaceC40256t("todo_enc") String todo_enc, @InterfaceC40256t("todo_time") String todo_time, @InterfaceC40256t("todo_acount") String todo_acount);

    @InterfaceC40251o("interface/synchrodata/pushtodo")
    /* renamed from: g */
    InterfaceC39530d<ScheduleServerResult> m154209g(@InterfaceC40237a RequestBody body, @InterfaceC40256t("todo_enc") String todo_enc, @InterfaceC40256t("todo_time") String todo_time, @InterfaceC40256t("todo_acount") String todo_acount);

    @InterfaceC40251o("interface/label/dellabel")
    /* renamed from: h */
    InterfaceC39530d<ScheduleServerResult> m154210h(@InterfaceC40237a RequestBody body, @InterfaceC40256t("todo_enc") String todo_enc, @InterfaceC40256t("todo_time") String todo_time, @InterfaceC40256t("todo_acount") String todo_acount);
}
