package ls;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.study.contacts.coursebean.ResponseResult;
import com.chaoxing.study.contacts.coursebean.TeacherListData;
import com.fanzhou.loader.Data2;
import de.C32518b;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40242f;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ls.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC37556d {

    /* renamed from: a */
    public static final String f138525a = "https://learn.chaoxing.com/";

    @InterfaceC40242f("teachingClassPhoneManage/phone/getclassperson")
    /* renamed from: a */
    LiveData<C32518b<Data2>> m154432a(@InterfaceC40256t("classId") String classId, @InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("innerGroupId") String groupId, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t(C21091c.f77346c) int order);

    @InterfaceC40242f("teachingClassPhoneManage/phone/getallteacher_stu")
    /* renamed from: b */
    LiveData<C32518b<TeacherListData>> m154433b(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("clazzId") String classId);

    @InterfaceC40242f("apis/im/getImUserinfo")
    /* renamed from: c */
    InterfaceC39530d<ResponseResult> m154434c(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("onlyid") String onlyid);
}
