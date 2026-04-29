package p603gj;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.live.LiveActivity;
import com.chaoxing.mobile.live.RequestLiveParamsActivity;
import com.chaoxing.mobile.live.bean.response.LivePwd;
import com.chaoxing.mobile.live.bean.response.PwdVerification;
import de.C32518b;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gj.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC33361a {
    @InterfaceC40242f("/liveAPI/checkNewLivePwd")
    /* renamed from: a */
    LiveData<C32518b<PwdVerification>> m135204a(@InterfaceC40256t("liveId") String liveId);

    @InterfaceC40251o("/live/checkPwd")
    @InterfaceC40241e
    /* renamed from: b */
    LiveData<C32518b<LivePwd>> m135205b(@InterfaceC40239c("liveId") String liveId, @InterfaceC40239c("pwd") String pwd);

    @InterfaceC40242f("apis/live/put/watchMoment")
    /* renamed from: c */
    LiveData<C32518b<String>> m135206c(@InterfaceC40256t("liveId") String liveId, @InterfaceC40256t(RequestLiveParamsActivity.f59278b) String streamName, @InterfaceC40256t(RequestLiveParamsActivity.f59279c) String vdoid, @InterfaceC40256t("watchMoment") long watchMoment, @InterfaceC40256t("drag") int drag);

    @InterfaceC40242f("apis/live/createLive")
    /* renamed from: d */
    LiveData<C32518b<String>> m135207d(@InterfaceC40256t("source") String source, @InterfaceC40256t(LiveActivity.f58545E) String sourceKey, @InterfaceC40256t("title") String title);

    @InterfaceC40242f("live/xxt/watch/update")
    /* renamed from: e */
    LiveData<C32518b<String>> m135208e(@InterfaceC40256t("liveId") String liveId);

    @InterfaceC40242f
    /* renamed from: f */
    LiveData<C32518b<String>> m135209f(@InterfaceC40261y String url);

    @InterfaceC40242f("liveAPI/selectLiveReplayTime")
    /* renamed from: g */
    LiveData<C32518b<String>> m135210g(@InterfaceC40256t(RequestLiveParamsActivity.f59278b) String streamName);

    @InterfaceC40242f("api/course/download/chapterList")
    /* renamed from: h */
    LiveData<C32518b<String>> m135211h(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("fid") String fid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("time") String time, @InterfaceC40256t("version") String version, @InterfaceC40256t("sn") String sn2);

    @InterfaceC40242f("/apis/live/watching/counts")
    /* renamed from: i */
    LiveData<C32518b<String>> m135212i(@InterfaceC40256t(RequestLiveParamsActivity.f59278b) String streamName, @InterfaceC40256t(RequestLiveParamsActivity.f59279c) String vdoid);

    @InterfaceC40242f("api/timestamp")
    /* renamed from: j */
    LiveData<C32518b<String>> m135213j();

    @InterfaceC40242f("apis/live/saveOrUpdateKnowledgeLiveJobStudent")
    /* renamed from: k */
    LiveData<C32518b<String>> m135214k(@InterfaceC40256t("courseId") long courseId, @InterfaceC40256t("knowledgeid") String knowledgeId, @InterfaceC40256t("jobid") String jobId, @InterfaceC40256t("liveId") String liveId, @InterfaceC40256t("uid") long uid, @InterfaceC40256t("classId") long classId);

    @InterfaceC40242f("live/yunshi/get")
    /* renamed from: l */
    LiveData<C32518b<String>> m135215l(@InterfaceC40256t("infoId") String liveId);

    @InterfaceC40242f("/apis/live/watch/end")
    /* renamed from: m */
    LiveData<C32518b<String>> m135216m(@InterfaceC40256t(RequestLiveParamsActivity.f59278b) String streamName, @InterfaceC40256t(RequestLiveParamsActivity.f59279c) String vdoid);

    @InterfaceC40242f("liveAPI/getlivestatus")
    /* renamed from: n */
    LiveData<C32518b<String>> m135217n(@InterfaceC40256t(RequestLiveParamsActivity.f59278b) String streamName, @InterfaceC40256t(RequestLiveParamsActivity.f59279c) String vdoid);

    @InterfaceC40242f("api/live/status")
    /* renamed from: o */
    LiveData<C32518b<String>> m135218o(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("roomId") String roomId, @InterfaceC40256t("liveId") String liveId, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("fid") String fid, @InterfaceC40256t("time") String time, @InterfaceC40256t("version") String version, @InterfaceC40256t("sn") String sn2);

    @InterfaceC40242f("api/course/download/resourceInfo")
    /* renamed from: p */
    LiveData<C32518b<String>> m135219p(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("chapterId") String chapterId, @InterfaceC40256t("fid") String fid, @InterfaceC40256t("time") String time, @InterfaceC40256t("version") String version, @InterfaceC40256t("sn") String sn2);

    @InterfaceC40242f("liveAPI/newLiveDetail")
    /* renamed from: q */
    LiveData<C32518b<String>> m135220q(@InterfaceC40256t(RequestLiveParamsActivity.f59278b) String streamName, @InterfaceC40256t(RequestLiveParamsActivity.f59279c) String vdoid);

    @InterfaceC40242f("live/watch/counts")
    /* renamed from: r */
    LiveData<C32518b<String>> m135221r(@InterfaceC40256t("liveId") String liveId);

    @InterfaceC40242f
    /* renamed from: s */
    InterfaceC39530d<ResponseBody> m135222s(@InterfaceC40261y String url);

    @InterfaceC40251o("liveAPI/updateLiveStatus")
    @InterfaceC40241e
    /* renamed from: t */
    InterfaceC39530d<String> m135223t(@InterfaceC40239c(RequestLiveParamsActivity.f59278b) String streamName, @InterfaceC40239c(RequestLiveParamsActivity.f59279c) String vdoid, @InterfaceC40239c("liveStatus") int liveStatus, @InterfaceC40239c("forbiddenReview") int flag);

    @InterfaceC40242f("api/live/authorize")
    /* renamed from: u */
    LiveData<C32518b<String>> m135224u(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("chapterId") String chapterId, @InterfaceC40256t("roomId") String roomId, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("fid") String fid, @InterfaceC40256t("liveId") String liveId, @InterfaceC40256t("time") String time, @InterfaceC40256t("version") String version, @InterfaceC40256t("playType") int playType, @InterfaceC40256t("sn") String sn2);

    @InterfaceC40251o("liveAPI/updateOnlineCount")
    @InterfaceC40241e
    /* renamed from: v */
    LiveData<C32518b<String>> m135225v(@InterfaceC40239c(RequestLiveParamsActivity.f59278b) String streamName, @InterfaceC40239c(RequestLiveParamsActivity.f59279c) String vdoid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("iconUrl") String iconUrl, @InterfaceC40239c(C41199a.f149530c) String userName, @InterfaceC40239c("isStart") String isStart, @InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("funConfig") String funConfig);
}
