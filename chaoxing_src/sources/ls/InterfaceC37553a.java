package ls;

import androidx.lifecycle.LiveData;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.ListContactsDepartmentInfo;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.bean.ContactRoleInfo;
import com.chaoxing.study.contacts.bean.CreateDeptData;
import com.chaoxing.study.contacts.bean.RoleGroupInfo;
import com.chaoxing.study.contacts.bean.TRoleGroupDataList;
import com.chaoxing.study.contacts.bean.TRoleInfoDataList;
import com.chaoxing.study.contacts.bean.TRolePersonInfoDataList;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.p294to.TList;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.p294to.TMsgList2;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import de.C32518b;
import java.util.Map;
import p693js.C35197k;
import p693js.C35198l;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40255s;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ls.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC37553a {

    /* renamed from: a */
    public static final String f138520a = "https://learn.chaoxing.com/";

    /* renamed from: b */
    public static final String f138521b = "https://contactsyd.chaoxing.com/";

    /* renamed from: c */
    public static final String f138522c = "https://useryd.chaoxing.com/";

    /* renamed from: d */
    public static final String f138523d = "http://uc1-ans.chaoxing.com/";

    /* renamed from: e */
    public static final String f138524e = "https://structureyd.chaoxing.com/";

    @InterfaceC40242f("apis/user/getUser")
    /* renamed from: A */
    LiveData<C32518b<TMsg<ContactPersonInfo>>> m154378A(@InterfaceC40256t("myPuid") String myPuid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("uid") String uid);

    @InterfaceC40242f("apis/persongroup/getPersonGroup")
    /* renamed from: B */
    LiveData<C32518b<TDataList<PersonGroup>>> m154379B(@InterfaceC40256t("tid") String tid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40251o("apis/user/getUsers4C")
    @InterfaceC40241e
    /* renamed from: C */
    LiveData<C32518b<TDataListNew<ContactPersonInfo>>> m154380C(@InterfaceC40239c("puid") String myPuid, @InterfaceC40239c("tuids") String tuids, @InterfaceC40239c("puids") String puids);

    @InterfaceC40242f("apis/friend/delUserFollowV2")
    /* renamed from: D */
    LiveData<C32518b<TData<String>>> m154381D(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("followedUid") String followedUid, @InterfaceC40256t("followedPuid") String followedPuid);

    @InterfaceC40251o("apis/user/getSubDeptUserInfinite")
    @InterfaceC40241e
    /* renamed from: E */
    InterfaceC39530d<TMsgList2<TList<ContactPersonInfo>>> m154382E(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("apis/phone/roster/getuserunitlist")
    /* renamed from: F */
    InterfaceC39530d<TMsgList<MultipleUnitsInfo>> m154383F(@InterfaceC40256t("userid") String userid);

    @InterfaceC40242f("apis/dept/createDeptIncode")
    /* renamed from: G */
    InterfaceC39530d<TData<CreateDeptData.Deptconfig>> m154384G(@InterfaceC40256t(C35198l.f133005g) String deptid);

    @InterfaceC40251o("apis/dept/getDepts")
    @InterfaceC40241e
    /* renamed from: H */
    InterfaceC39530d<TMsgList2<ListContactsDepartmentInfo>> m154385H(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40251o("apis/dept/getChildDepts4Client")
    @InterfaceC40241e
    /* renamed from: I */
    InterfaceC39530d<TMsgList2<TList<ContactsDepartmentInfo>>> m154386I(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40251o("apis/roster/getUsers")
    @InterfaceC40241e
    /* renamed from: J */
    InterfaceC39530d<TMsgList<ContactPersonInfo>> m154387J(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40251o("apis/dept/{url}")
    /* renamed from: K */
    LiveData<C32518b<TData<String>>> m154388K(@InterfaceC40255s("url") String url, @InterfaceC40256t(encoded = true, value = "name") String name, @InterfaceC40257u Map<String, String> map);

    @InterfaceC40251o("apis/roster/getUsers4Client")
    @InterfaceC40241e
    /* renamed from: L */
    InterfaceC39530d<TData<TList<ContactPersonInfo>>> m154389L(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("v2apis/friend/getFollowers")
    /* renamed from: M */
    LiveData<C32518b<TDataList<ContactPersonInfo>>> m154390M(@InterfaceC40256t("isfollower") int isfollower, @InterfaceC40256t("topsign") int topsign, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("isPull") int isPull);

    @InterfaceC40251o("apis/dept/getLastUpdatetimeInUnitDept")
    /* renamed from: N */
    LiveData<C32518b<TData<String>>> m154391N(@InterfaceC40256t("fid") String fid, @InterfaceC40256t("puid") String puid);

    @InterfaceC40251o("apis/user/getUsers4C")
    @InterfaceC40241e
    /* renamed from: O */
    LiveData<C32518b<TDataListNew<ContactPersonInfo>>> m154392O(@InterfaceC40256t("__cx_event") String event, @InterfaceC40239c("puid") String myPuid, @InterfaceC40239c("tuids") String tuids, @InterfaceC40239c("puids") String puids);

    @InterfaceC40242f("apis/phone/user/getperson")
    /* renamed from: P */
    InterfaceC39530d<TDataList<String>> m154393P(@InterfaceC40256t("fid") String fid, @InterfaceC40256t("keyword") String kw2, @InterfaceC40256t("offset") String page, @InterfaceC40256t(ConfigurationName.CELLINFO_LIMIT) String pageSize);

    @InterfaceC40242f("v2apis/friend/getFollowers")
    /* renamed from: Q */
    LiveData<C32518b<TDataList<ContactPersonInfo>>> m154394Q(@InterfaceC40256t("isfollower") int isfollower, @InterfaceC40256t("topsign") int topsign, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40251o("apis/persongroup/addUser2PersonGroupV2")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C32518b<TDataList<ContactPersonInfo>>> m154395a(@InterfaceC40239c("tid") String tid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c(C35197k.f132975C) String gid, @InterfaceC40239c("puids") String puids, @InterfaceC40239c("tids") String tids);

    @InterfaceC40242f("apis/area/getRoleGroup")
    /* renamed from: b */
    LiveData<C32518b<TData<TRoleGroupDataList<RoleGroupInfo>>>> m154396b(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fid") String fid, @InterfaceC40256t("cpage") String cpage);

    @InterfaceC40251o("apis/persongroup/updatePersonGroup")
    @InterfaceC40241e
    /* renamed from: c */
    LiveData<C32518b<TData<String>>> m154397c(@InterfaceC40239c("tid") String tid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c(C35197k.f132975C) String gid, @InterfaceC40239c("name") String name);

    @InterfaceC40251o("apis/persongroup/updatePersonGroupNorder")
    @InterfaceC40241e
    /* renamed from: d */
    LiveData<C32518b<TData<String>>> m154398d(@InterfaceC40239c("tid") String tid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("gids") String gids);

    @InterfaceC40242f("apis/phone/user/getuserdepts")
    /* renamed from: e */
    LiveData<C32518b<String>> m154399e(@InterfaceC40256t("fid") String fid, @InterfaceC40256t("userid") String userid, @InterfaceC40256t("group") String group);

    @InterfaceC40242f("apis/area/getRoleByGroup")
    /* renamed from: f */
    LiveData<C32518b<TData<TRoleInfoDataList<ContactRoleInfo>>>> m154400f(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fid") String fid, @InterfaceC40256t("rolegroupid") String rolegroupid, @InterfaceC40256t("cpage") String cpage);

    @InterfaceC40251o("apis/persongroup/deletePersonGroup")
    @InterfaceC40241e
    /* renamed from: g */
    LiveData<C32518b<TData<String>>> m154401g(@InterfaceC40239c("tid") String tid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c(C35197k.f132975C) String gid, @InterfaceC40239c("gids") String gids);

    @InterfaceC40242f("apis/persongroup/getPersonUserGroup")
    /* renamed from: h */
    LiveData<C32518b<TDataList<ContactPersonInfo>>> m154402h(@InterfaceC40256t("tid") String tid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40242f("apis/area/getPersonByRole")
    /* renamed from: i */
    LiveData<C32518b<TData<TRolePersonInfoDataList<ContactPersonInfo>>>> m154403i(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fid") String fid, @InterfaceC40256t("roleIds") String roleIds, @InterfaceC40256t("cpage") String cpage);

    @InterfaceC40242f("apis/user/getperson")
    /* renamed from: j */
    InterfaceC39530d<TDataList<String>> m154404j(@InterfaceC40256t("fid") String fid, @InterfaceC40256t("keyword") String kw2, @InterfaceC40256t("group1") String group1, @InterfaceC40256t("group2") String group2, @InterfaceC40256t("group3") String group3, @InterfaceC40256t("group4") String group4, @InterfaceC40256t("group5") String group5, @InterfaceC40256t("offset") String page, @InterfaceC40256t(ConfigurationName.CELLINFO_LIMIT) String pageSize);

    @InterfaceC40242f("apis/dept/deleteDept4Server")
    /* renamed from: k */
    InterfaceC39530d<TMsg<String>> m154405k(@InterfaceC40256t(C35198l.f133005g) String deptid);

    @InterfaceC40251o("apis/persongroup/addPersonGroup")
    @InterfaceC40241e
    /* renamed from: l */
    LiveData<C32518b<TData<PersonGroup>>> m154406l(@InterfaceC40239c("tid") String tid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("name") String name);

    @InterfaceC40242f("apis/roster/getUserUnitList")
    /* renamed from: m */
    LiveData<C32518b<TDataListNew<MultipleUnitsInfo>>> m154407m(@InterfaceC40256t("puid") String puid);

    @InterfaceC40251o("apis/persongroup/changeUser2UserFriendGroup")
    @InterfaceC40241e
    /* renamed from: n */
    LiveData<C32518b<TData<String>>> m154408n(@InterfaceC40239c("tid") String tid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("ogid") String ogid, @InterfaceC40239c(C35197k.f132975C) String gid, @InterfaceC40239c("tids") String tids, @InterfaceC40239c("puids") String puids);

    @InterfaceC40251o("v2apis/roster/getUsers")
    @InterfaceC40241e
    /* renamed from: o */
    InterfaceC39530d<TMsgList<ContactPersonInfo>> m154409o(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40251o("apis/dept/updateSort")
    @InterfaceC40241e
    /* renamed from: p */
    LiveData<C32518b<TData<String>>> m154410p(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("sortStr") String sortStr);

    @InterfaceC40251o("apis/dept/deleteUserDept4Server")
    @InterfaceC40241e
    /* renamed from: q */
    InterfaceC39530d<TMsg<String>> m154411q(@InterfaceC40256t(C35198l.f133005g) String deptid, @InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("apis/phone/user/getperson")
    /* renamed from: r */
    InterfaceC39530d<TDataList<String>> m154412r(@InterfaceC40256t("fid") String fid, @InterfaceC40256t("offset") String page, @InterfaceC40256t(ConfigurationName.CELLINFO_LIMIT) String pageSize, @InterfaceC40257u Map<String, String> map);

    @InterfaceC40251o("apis/friend/addUserFollow")
    @InterfaceC40241e
    /* renamed from: s */
    LiveData<C32518b<TDataList<ContactPersonInfo>>> m154413s(@InterfaceC40239c("uid") String uid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("followedUid") String followedUid, @InterfaceC40239c("followedPuid") String followedPuid, @InterfaceC40239c("gids") String gids, @InterfaceC40239c("alias") String alias, @InterfaceC40239c("noSendMsg") String noSendMsg);

    @InterfaceC40242f("apis/dept/closeDeptIncode")
    /* renamed from: t */
    InterfaceC39530d<TData<CreateDeptData.Deptconfig>> m154414t(@InterfaceC40256t(C35198l.f133005g) String deptid);

    @InterfaceC40251o("apis/persongroup/deleteUserFromPersonGroup")
    @InterfaceC40241e
    /* renamed from: u */
    LiveData<C32518b<TDataList<String>>> m154415u(@InterfaceC40239c("tid") String tid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c(C35197k.f132975C) String gid, @InterfaceC40239c("tids") String tids, @InterfaceC40239c("puids") String puids);

    @InterfaceC40251o("apis/dept/getChildDepts4Server")
    @InterfaceC40241e
    /* renamed from: v */
    InterfaceC39530d<TMsgList<ContactsDepartmentInfo>> m154416v(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("apis/service/sendInviteMsg")
    /* renamed from: w */
    InterfaceC39530d<TMsg<String>> m154417w(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("phone") String phone, @InterfaceC40256t("email") String email);

    @InterfaceC40251o("apis/roster/searchRosterUser")
    @InterfaceC40241e
    /* renamed from: x */
    InterfaceC39530d<TMsgList2<TList<ContactPersonInfo>>> m154418x(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40251o("v2apis/user/getUser4C")
    @InterfaceC40241e
    /* renamed from: y */
    LiveData<C32518b<TMsgList<ContactPersonInfo>>> m154419y(@InterfaceC40239c("uid") String uids, @InterfaceC40239c("puid") String puids);

    @InterfaceC40242f("apis/structure/getStructures")
    /* renamed from: z */
    LiveData<C32518b<TDataListNew<MultipleUnitsInfo>>> m154420z(@InterfaceC40256t("fid") String fid, @InterfaceC40256t("puid") String puid);
}
