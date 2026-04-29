package p1157zh;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.course.bean.TData;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.bean.CreatedGroupFolder;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.fanzhou.loader.Data1;
import com.fanzhou.loader.Data2;
import com.fanzhou.loader.SimpleData;
import de.C32518b;
import java.util.Map;
import okhttp3.MultipartBody;
import p693js.C35198l;
import t80.InterfaceC40237a;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zh.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC41940a {
    @InterfaceC40242f("apis/cmem/quitCircle")
    /* renamed from: A */
    LiveData<C32518b<SimpleData>> m169704A(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("circleId") String groupId);

    @InterfaceC40242f("apis/circle/getCircleList")
    /* renamed from: B */
    LiveData<C32518b<Data2<Group>>> m169705B(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("fid") String fid, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t(C21091c.f77346c) int order, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40242f("apis/cmem/quitCircle2Creater")
    /* renamed from: C */
    LiveData<C32518b<SimpleData>> m169706C(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("circleId") String groupId);

    @InterfaceC40251o("apis/circle_folder/addToFolder")
    @InterfaceC40241e
    /* renamed from: D */
    LiveData<C32518b<SimpleData>> m169707D(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("circleIds") String groupIds, @InterfaceC40239c("folderIds") String folderIds, @InterfaceC40239c("folderId") String folderId);

    @InterfaceC40251o("apis/circle/updateMyCircleSort")
    @InterfaceC40241e
    /* renamed from: E */
    LiveData<C32518b<SimpleData>> m169708E(@InterfaceC40239c("uid") String uid, @InterfaceC40239c("circle_sort") String ids);

    @InterfaceC40251o("apis/circle/getRandomLogo")
    @InterfaceC40241e
    /* renamed from: F */
    LiveData<C32518b<TData<Group>>> m169709F(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40251o("apis/circle/updateMyCircleSort")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C32518b<SimpleData>> m169710a(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("circle_sort") String ids);

    @InterfaceC40242f("apis/circle/topCancel")
    /* renamed from: b */
    LiveData<C32518b<SimpleData>> m169711b(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("circleId") String groupId);

    @InterfaceC40242f("apis/circle/topSet")
    /* renamed from: c */
    LiveData<C32518b<SimpleData>> m169712c(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid);

    @InterfaceC40242f("apis/praise/cancelPraise")
    /* renamed from: d */
    LiveData<C32518b<SimpleData>> m169713d(@InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("apis/circle_folder/addCircleFolder")
    /* renamed from: e */
    LiveData<C32518b<Data1<CreatedGroupFolder>>> m169714e(@InterfaceC40256t("puid") String uid, @InterfaceC40256t("name") String folderName);

    @InterfaceC40242f("apis/cmem/attentionCircle")
    /* renamed from: f */
    LiveData<C32518b<SimpleData>> m169715f(@InterfaceC40256t("circleId") String groupId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("attention") int attention);

    @InterfaceC40242f
    /* renamed from: g */
    LiveData<C32518b<Data2<DynamicDataInfo>>> m169716g(@InterfaceC40261y String url);

    @InterfaceC40242f("apis/cmem/joinCircle")
    /* renamed from: h */
    LiveData<C32518b<SimpleData>> m169717h(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("circleId") String groupId, @InterfaceC40256t("type") String type);

    @InterfaceC40242f("apis/cmem/quitCircle")
    /* renamed from: i */
    LiveData<C32518b<SimpleData>> m169718i(@InterfaceC40256t("puid") String uid, @InterfaceC40256t("circleId") String groupId);

    @InterfaceC40242f("apis/cmem/quitCircle")
    /* renamed from: j */
    LiveData<C32518b<SimpleData>> m169719j(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("bbsid") String groupId);

    @InterfaceC40251o
    /* renamed from: k */
    LiveData<C32518b<String>> m169720k(@InterfaceC40261y String url, @InterfaceC40237a MultipartBody body);

    @InterfaceC40242f("apis/circle/topCancel")
    /* renamed from: l */
    LiveData<C32518b<SimpleData>> m169721l(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid);

    @InterfaceC40242f("apis/cmem/quitCircle")
    /* renamed from: m */
    LiveData<C32518b<SimpleData>> m169722m(@InterfaceC40256t("puid") String uid, @InterfaceC40256t("bbsid") String groupId);

    @InterfaceC40242f("apis/circle_folder/topCircleFolder")
    /* renamed from: n */
    LiveData<C32518b<SimpleData>> m169723n(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("folderId") String folderId, @InterfaceC40256t("isTop") int isTop);

    @InterfaceC40242f("apis/circle_folder/addCircleFolder")
    /* renamed from: o */
    LiveData<C32518b<Data1<CreatedGroupFolder>>> m169724o(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("name") String folderName);

    @InterfaceC40242f("apis/cmem/joinCircle")
    /* renamed from: p */
    LiveData<C32518b<SimpleData>> m169725p(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String groupId, @InterfaceC40256t("type") String type);

    @InterfaceC40251o("apis/circle/addCircleForChat")
    @InterfaceC40241e
    /* renamed from: q */
    LiveData<C32518b<TData<Group>>> m169726q(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("apis/dept/bindDeptCircleid")
    /* renamed from: r */
    LiveData<C32518b<Data1<ContactsDepartmentInfo>>> m169727r(@InterfaceC40256t(C35198l.f133005g) String deptid, @InterfaceC40256t("circleid") String groupId);

    @InterfaceC40242f("apis/circle_folder/deleteCircleFolder")
    /* renamed from: s */
    LiveData<C32518b<SimpleData>> m169728s(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("id") String id2);

    @InterfaceC40242f("apis/circle/topSet")
    /* renamed from: t */
    LiveData<C32518b<SimpleData>> m169729t(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("circleId") String groupId);

    @InterfaceC40242f("apis/circle_folder/addCircleFolder")
    /* renamed from: u */
    LiveData<C32518b<Data1<CreatedGroupFolder>>> m169730u(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("name") String folderName, @InterfaceC40256t("pid") String pid);

    @InterfaceC40242f("apis/cmem/showCircleActivity")
    /* renamed from: v */
    LiveData<C32518b<SimpleData>> m169731v(@InterfaceC40256t("circleId") String circleId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("showActivity") int showActivity);

    @InterfaceC40242f("apis/circle_folder/addCircleFolder")
    /* renamed from: w */
    LiveData<C32518b<Data1<CreatedGroupFolder>>> m169732w(@InterfaceC40256t("puid") String uid, @InterfaceC40256t("name") String folderName, @InterfaceC40256t("pid") String pid);

    @InterfaceC40242f("apis/circle/getCircleList")
    /* renamed from: x */
    LiveData<C32518b<Data2<Group>>> m169733x(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("categoryId") String categoryId, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40242f("apis/praise/addPraise")
    /* renamed from: y */
    LiveData<C32518b<SimpleData>> m169734y(@InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("apis/circle_folder/updateCircleFolder")
    /* renamed from: z */
    LiveData<C32518b<SimpleData>> m169735z(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("id") String folderId, @InterfaceC40256t("name") String name);
}
