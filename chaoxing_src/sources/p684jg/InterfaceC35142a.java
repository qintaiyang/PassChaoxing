package p684jg;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.fanya.MissionListData;
import com.chaoxing.mobile.fanya.TaskGroupResponse;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.loader.Result;
import de.C32518b;
import java.util.List;
import java.util.Map;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jg.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC35142a {
    @InterfaceC40242f
    /* renamed from: b */
    LiveData<C32518b<Result<List<ContactPersonInfo>>>> m139355b(@InterfaceC40261y String url);

    @InterfaceC40242f("ppt/taskAPI/getActiveDataV2")
    /* renamed from: c */
    LiveData<C32518b<Result>> m139356c(@InterfaceC40256t("activeId") String activeId);

    @InterfaceC40242f("ppt/taskAPI/getList")
    /* renamed from: d */
    LiveData<C32518b<Result<List<MissionListData>>>> m139357d(@InterfaceC40257u Map<String, Object> params);

    @InterfaceC40251o("ppt/taskAPI/deltp")
    @InterfaceC40241e
    /* renamed from: e */
    LiveData<C32518b<Result>> m139358e(@InterfaceC40239c("id") String id2);

    @InterfaceC40251o("ppt/taskAPI/savetp")
    @InterfaceC40241e
    /* renamed from: f */
    InterfaceC39530d<Result> m139359f(@InterfaceC40239c("name") String name, @InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("uid") String uid);

    @InterfaceC40242f
    /* renamed from: g */
    InterfaceC39530d<Result> m139360g(@InterfaceC40261y String url);

    @InterfaceC40251o("ppt/taskAPI/updatetp")
    @InterfaceC40241e
    /* renamed from: h */
    LiveData<C32518b<Result>> m139361h(@InterfaceC40239c("id") String id2, @InterfaceC40239c("name") String name);

    @InterfaceC40251o("ppt/taskAPI/savetp")
    @InterfaceC40241e
    /* renamed from: i */
    LiveData<C32518b<Result>> m139362i(@InterfaceC40239c("name") String name, @InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("uid") String uid);

    @InterfaceC40251o("ppt/taskAPI/moveActive")
    @InterfaceC40241e
    /* renamed from: j */
    LiveData<C32518b<Result>> m139363j(@InterfaceC40239c("aids") String aids, @InterfaceC40239c("planId") String planId);

    @InterfaceC40242f("ppt/taskAPI/batchsetdel")
    /* renamed from: k */
    LiveData<C32518b<Result>> m139364k(@InterfaceC40256t("aids") String aids, @InterfaceC40256t("status") int status);

    @InterfaceC40251o("ppt/taskAPI/moveActivesort")
    @InterfaceC40241e
    /* renamed from: l */
    LiveData<C32518b<Result>> m139365l(@InterfaceC40239c("data") String data);

    @InterfaceC40242f("v2/apis/active/group/list")
    /* renamed from: m */
    LiveData<C32518b<TaskGroupResponse>> m139366m(@InterfaceC40256t("courseId") String courseId);

    @InterfaceC40242f("ppt/taskAPI/setdel")
    /* renamed from: n */
    LiveData<C32518b<Result>> m139367n(@InterfaceC40256t("aid") String aid, @InterfaceC40256t("status") int status);

    @InterfaceC40242f("ppt/taskAPI/getTeacherActiveListV2")
    /* renamed from: o */
    LiveData<C32518b<Result>> m139368o(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("classId") String classId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t(C21097f.f77402m) String mcode, @InterfaceC40256t("status") String status);

    @InterfaceC40251o("apis/circle/getUserCircleTopicStats")
    @InterfaceC40241e
    /* renamed from: p */
    LiveData<C32518b<Result>> m139369p(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("circleId") String circleId, @InterfaceC40239c("bbsid") String bbsid, @InterfaceC40239c("tags") String tags);

    @InterfaceC40242f("ppt/taskAPI/getTeacherActiveListV2")
    /* renamed from: q */
    LiveData<C32518b<Result>> m139370q(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("classId") String classId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t(C21097f.f77402m) String mcode, @InterfaceC40256t("status") String status, @InterfaceC40256t("types") String types, @InterfaceC40256t("userid") String userid);

    @InterfaceC40242f
    /* renamed from: r */
    InterfaceC39530d<Result> m139371r(@InterfaceC40261y String url);

    @InterfaceC40242f("ppt/taskAPI/asyncActiveLibdata")
    /* renamed from: s */
    LiveData<C32518b<Result>> m139372s(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("classId") String classId);

    @InterfaceC40251o("ppt/taskAPI/movetp")
    @InterfaceC40241e
    /* renamed from: t */
    LiveData<C32518b<Result>> m139373t(@InterfaceC40256t("courseId") String courseId, @InterfaceC40239c("data") String data);

    @InterfaceC40251o("teachingClassPhoneManage/phone/update-clazzorder")
    @InterfaceC40241e
    /* renamed from: u */
    LiveData<C32518b<DataModel>> m139374u(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("cpi") String cpi, @InterfaceC40239c("clazzIds") String clazzOrder);

    @InterfaceC40251o("ppt/groupAPI/moveActivesort")
    @InterfaceC40241e
    /* renamed from: v */
    LiveData<C32518b<Result>> m139375v(@InterfaceC40239c("data") String data);
}
