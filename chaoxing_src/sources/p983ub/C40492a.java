package p983ub;

import android.content.Context;
import androidx.annotation.NonNull;
import com.fanzhou.util.C26117w;
import hm.C33670a;
import ie.C33960f;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import p963tb.C40267b;
import p963tb.C40268c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ub.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40492a {

    /* renamed from: c */
    public static final String f147821c = "https://www.fanya.chaoxing.com/schoolapi/stype?fid=%s";

    /* renamed from: d */
    public static final String f147822d = "?otherInfo=%s&playingTime=%s&duration=%d&akid=null&jobid=%s&clipTime=%s&clazzId=%s&objectId=%s&userid=%s&isdrag=%d&enc=%s&dtype=Video&view=json";

    /* renamed from: l */
    public static final String f147830l = "https://www2.53kf.com/webCompany.php?arg=10080899&style=1";

    /* renamed from: m */
    public static final String f147831m = "https://www15.53kf.com/webCompany.php?arg=10097821";

    /* renamed from: a */
    public static final String f147819a = C40267b.f146617g + "api/login?schoolid=%s&name=%s&pwd=%s";

    /* renamed from: b */
    public static final String f147820b = C40267b.f146611a + "gas/";

    /* renamed from: e */
    public static final String f147823e = C40267b.f146611a + "u/28/%s";

    /* renamed from: f */
    public static final String f147824f = C40267b.f146611a + "bbsapi/addDiscuss";

    /* renamed from: g */
    public static final String f147825g = C40267b.f146611a + "bbsapi/addClassDiscussReply";

    /* renamed from: h */
    public static final String f147826h = C40267b.f146611a + "bbsapi/addBBSPraise?schoolid=%s&discussid=%s&type=0&userid=%s&view=json";

    /* renamed from: i */
    public static final String f147827i = C40267b.f146617g + "org/allcity";

    /* renamed from: j */
    public static final String f147828j = C40267b.f146617g + "org/froms?cityid=%s&letter=&allowjoin=&pid=%s";

    /* renamed from: k */
    public static final String f147829k = C40267b.f146617g + "api/schoolinfo?schoolid=%s&enc=%s";

    /* renamed from: n */
    public static final String f147832n = C40267b.f146611a + "phone/course/%s.html";

    /* renamed from: o */
    public static final String f147833o = C40267b.f146614d + "phone/getphonetj?courseId=%s&classId=%s&schoolid=%s&userid=%s";

    /* renamed from: p */
    public static final String f147834p = C40267b.f146614d + "phone/getphonetj?courseId=%s&classId=%s&schoolid=%s";

    /* renamed from: H1 */
    public static String m164665H1(String activeId) {
        return String.format("https://mobilelearn.chaoxing.com/ppt/taskAPI/getActiveDataV2?activeId=%s", activeId);
    }

    /* renamed from: O2 */
    public static String m164694O2(String courseId, String dataId, String dataName, String isOpen, boolean isFolder) {
        if (isFolder) {
            return String.format(C40267b.f146614d + "phone/data/dataReNameNew?courseId=%s&dataId=%s&dataName=%s&isOpen=%s", courseId, dataId, dataName, isOpen);
        }
        return String.format(C40267b.f146614d + "phone/data/dataReNameNew?courseId=%s&dataId=%s&dataName=%s", courseId, dataId, dataName);
    }

    /* renamed from: a3 */
    public static String m164743a3(String uid, String courseId, String clazzId, String chapterId, String personId, String enc) {
        if (chapterId != null) {
            if (C26117w.m106867s(personId)) {
                return String.format(C40267b.f146619i + "log/setlog?uid=%s&courseId=%s&classId=%s&chapterId=%s&encode=%s&view=json", uid, courseId, clazzId, chapterId, enc);
            }
            return String.format(C40267b.f146619i + "log/setlog?uid=%s&courseId=%s&classId=%s&chapterId=%s&encode=%s&personid=%s&view=json", uid, courseId, clazzId, chapterId, enc, personId);
        }
        if (C26117w.m106867s(personId)) {
            return String.format(C40267b.f146619i + "log/setlog?uid=%s&courseId=%s&classId=%s&encode=%s&view=json", uid, courseId, clazzId, enc);
        }
        return String.format(C40267b.f146619i + "log/setlog?uid=%s&courseId=%s&classId=%s&encode=%s&personid=%s&view=json", uid, courseId, clazzId, enc, personId);
    }

    /* renamed from: d0 */
    public static String m164755d0(String uid, String courseId, String clazzId, String chapterId, String personId, String enc) {
        if (chapterId != null) {
            if (C26117w.m106867s(personId)) {
                return String.format(C40267b.f146619i + "log/setlog?uid=%s&courseId=%s&classId=%s&chapterId=%s&encode=%s&view=json", uid, courseId, clazzId, chapterId, enc);
            }
            return String.format(C40267b.f146619i + "log/setlog?uid=%s&courseId=%s&classId=%s&chapterId=%s&encode=%s&personid=%s&view=json", uid, courseId, clazzId, chapterId, enc, personId);
        }
        if (C26117w.m106867s(personId)) {
            return String.format(C40267b.f146619i + "log/setlog?uid=%s&courseId=%s&classId=%s&encode=%s&view=json", uid, courseId, clazzId, enc);
        }
        return String.format(C40267b.f146619i + "log/setlog?uid=%s&courseId=%s&classId=%s&encode=%s&personid=%s&view=json", uid, courseId, clazzId, enc, personId);
    }

    /* renamed from: i0 */
    public static String m164780i0(String courseId, String puid) {
        return String.format("https://x.chaoxing.com/apis/connectInviteCode/getInviteCodeStatus?courseId=%s&uid=%s", courseId, puid);
    }

    /* renamed from: j1 */
    public static String m164786j1(String mirrorCourseId, String belongschoolid, String clazzId, String personId, String courseName, String enc) {
        return String.format("https://robot-lc.chaoxing.com/v1/front/mobileLearnComp/mirrorCourse?unitId=%s&robotId=n6k13h8jo8lfjiyf4dxy9t7s6gppie30&mirrorCourseId=%s&mirrorClazzId=%s&mirrorPersonId=%s&courseName=%s&enc=%s", belongschoolid, mirrorCourseId, clazzId, personId, courseName, enc);
    }

    /* renamed from: j2 */
    public static String m164787j2(String streamName, String videoId) {
        return String.format("https://live.chaoxing.com/liveAPI/getlivestatus?streamName=%s&vdoid=%s", streamName, videoId);
    }

    /* renamed from: u2 */
    public static String m164842u2(String courseId, int status) {
        return status == -1 ? String.format("https://study-api.chaoxing.com/apis/config/courseClass/getSynActiveToOtherClassEnable?courseId=%s", courseId) : String.format("https://study-api.chaoxing.com/apis/config/courseClass/setSynActiveToOtherClassEnable?courseId=%s&enable=%s", courseId, Integer.valueOf(status));
    }

    /* renamed from: w */
    public static String m164849w(String courseId, String belongschoolid, String clazzId, String personId, String courseName, String enc) {
        return String.format("https://robot-lc.chaoxing.com/v1/front/mobileLearnComp?unitId=%s&robotId=n6k13h8jo8lfjiyf4dxy9t7s6gppie30&courseId=%s&clazzId=%s&personId=%s&courseName=%s&enc=%s", belongschoolid, courseId, clazzId, personId, courseName, enc);
    }

    /* renamed from: A */
    public static String m164629A() {
        return C40267b.f146621k + "teachingPlanAPI/savetp?uid=%s&courseId=%s&mastSort=%s&fid=%s";
    }

    /* renamed from: A1 */
    public static String m164631A1() {
        return C40267b.f146621k + "ppt/taskPlanAPI/addPlan?courseId=%s&classId=%s&puid=%s&source=%s#INNER";
    }

    /* renamed from: A2 */
    public static String m164632A2(String courseId, String rootId, String searchKey, int pageIndex, String personId, String unitId, boolean isBusiness, String lastCourseDataId) {
        String str;
        String str2 = C40267b.f146629s;
        if (C33960f.m137127c(unitId)) {
            str2 = C40267b.f146614d;
            str = "";
        } else {
            str = unitId;
        }
        if (C26117w.m106867s(personId)) {
            return String.format(str2 + "phone/data/teacher-datalist?courseId=%s&rootId=%s&require=%s&pageNum=%s&unitId=%s&business=%s", courseId, rootId, searchKey, Integer.valueOf(pageIndex), str, Boolean.valueOf(isBusiness));
        }
        return String.format(str2 + "phone/data/teacher-datalist?courseId=%s&rootId=%s&require=%s&pageNum=%s&cpi=%s&unitId=%s&business=%s&lastCourseDataId=%s", courseId, rootId, searchKey, Integer.valueOf(pageIndex), personId, str, Boolean.valueOf(isBusiness), lastCourseDataId);
    }

    /* renamed from: A3 */
    public static String m164633A3() {
        return String.format(C40267b.f146621k + "widget/apis/renwu/studentSubmitRenwu?", new Object[0]);
    }

    /* renamed from: B */
    public static String m164634B(String aid, int clone) {
        return String.format(C40267b.f146621k + "ppt/renwuAPI/getActive?aid=%s&isclone=%s", aid, Integer.valueOf(clone));
    }

    /* renamed from: B0 */
    public static String m164635B0() {
        return C40267b.f146614d + "api/task-status?classId=%s&qtype=work,exam&view=json";
    }

    /* renamed from: B1 */
    public static String m164636B1(String uid, String version) {
        return String.format(C40267b.f146618h + "api/monitor-version?uid=%s&version=%s&view=json", uid, version);
    }

    /* renamed from: B2 */
    public static String m164637B2(String courseId, String rootId, String searchKey, int pageIndex, String personId, String unitId, boolean isBusiness, String lastCourseDataId, String microTopicId) {
        String str;
        String str2 = C40267b.f146629s;
        if (C33960f.m137127c(unitId)) {
            str2 = C40267b.f146614d;
            str = "";
        } else {
            str = unitId;
        }
        if (C26117w.m106867s(personId)) {
            return String.format(str2 + "phone/data/teacher-datalist?courseId=%s&rootId=%s&require=%s&pageNum=%s&unitId=%s&business=%s&microTopicId=%s", courseId, rootId, searchKey, Integer.valueOf(pageIndex), str, Boolean.valueOf(isBusiness), microTopicId);
        }
        return String.format(str2 + "phone/data/teacher-datalist?courseId=%s&rootId=%s&require=%s&pageNum=%s&cpi=%s&unitId=%s&business=%s&lastCourseDataId=%s&microTopicId=%s", courseId, rootId, searchKey, Integer.valueOf(pageIndex), personId, str, Boolean.valueOf(isBusiness), lastCourseDataId, microTopicId);
    }

    /* renamed from: B3 */
    public static String m164638B3() {
        return C40267b.f146621k + "widget/renwu/publishSetting?";
    }

    /* renamed from: C */
    public static String m164639C() {
        return C40267b.f146611a + "erya/feedback";
    }

    /* renamed from: C0 */
    public static String m164640C0() {
        return C40267b.f146614d + "exam/test/isPassFinishStandard?examid=%s&courseid=%s&classid=%s&view=json";
    }

    /* renamed from: C1 */
    public static String m164641C1(String uid) {
        return String.format(C40267b.f146618h + "api/mobile-version?uid=%s&view=json", uid);
    }

    /* renamed from: C2 */
    public static String m164642C2() {
        return C40267b.f146614d + "phone/coursecontroller/editcourseinfo?courseId=%s";
    }

    /* renamed from: C3 */
    public static String m164643C3() {
        return C40267b.f146621k + "widget/renwu/activeLibraryPublishSetting?";
    }

    /* renamed from: D */
    public static String m164644D() {
        return C40267b.f146621k + "ppt/activeAPI/setcurrentstatus?aid=%s&oid=%s&cstatus=%s";
    }

    /* renamed from: D0 */
    public static String m164645D0() {
        return C40267b.f146621k + "ppt/beginsAPI/setStatus?bsid=%s&isbegins=%s&tpid=%s";
    }

    /* renamed from: D1 */
    public static String m164646D1() {
        return "https://passport2.chaoxing.com/api/cookie";
    }

    /* renamed from: D2 */
    public static String m164647D2(String courseId) {
        return String.format(C40267b.f146614d + "phone/data/allFolder?courseId=%s", courseId);
    }

    /* renamed from: D3 */
    public static String m164648D3() {
        return String.format(C40267b.f146621k + "task/stuSubmit?", new Object[0]);
    }

    /* renamed from: E */
    public static String m164649E() {
        return C40267b.f146621k + "ppt/taskAPI/setstatus?aid=%s&classId=%s&status=%s&uid=%s&title=%s&url=%s&courseId=%s";
    }

    /* renamed from: E0 */
    public static String m164650E0(String courseId, String clazzId, String cpi) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/jumpexpandread?courseId=%s&clazzId=%s&cpi=%s&ut=s", courseId, clazzId, cpi);
    }

    /* renamed from: E2 */
    public static String m164652E2() {
        return C40267b.f146614d + "phone/courseindex?courseid=%s";
    }

    /* renamed from: E3 */
    public static String m164653E3() {
        return C40267b.f146621k + "notice/updateNotice?uid=%s&nid=%s";
    }

    /* renamed from: F */
    public static String m164654F() {
        return C40267b.f146614d + "course/phone/node/publish-setting?courseId=%s&chapterId=%s&edit=true";
    }

    /* renamed from: F0 */
    public static String m164655F0(String courseId, String clazzId, String cpi) {
        return String.format(C40267b.f146614d + "visit/course/startface?courseId=%s&clazzId=%s&cpi=%s", courseId, clazzId, cpi);
    }

    /* renamed from: F1 */
    public static String m164656F1(String courseId, String puid) {
        return C40267b.f146614d + "courseapi/courseRole?courseId=" + courseId + "&userId=" + puid;
    }

    /* renamed from: F2 */
    public static String m164657F2() {
        return C40267b.f146621k + "login/index?type=1&app=4&courseId=%s";
    }

    /* renamed from: F3 */
    public static String m164658F3() {
        return C40267b.f146614d + "phone/uploadfile";
    }

    /* renamed from: G */
    public static String m164659G() {
        return C40267b.f146621k + "ppt/activeAPI/getActiveList?bsid=%s";
    }

    /* renamed from: G0 */
    public static String m164660G0() {
        return C40267b.f146616f + "android/mworkspecial?workid=%s&schoolid=%s&needRedirect=true&knowledgeid=%s&courseid=%s&curschoolid=%s&userid=%s";
    }

    /* renamed from: G1 */
    public static String m164661G1() {
        return C40267b.f146621k + "pptAnswer/createTaskAnswer?courseId=%s&classId=%s&source=%s&puid=%s&activePrimary=%s&showSaveBtn=%d";
    }

    /* renamed from: G2 */
    public static String m164662G2(String courseId, String dataName, String courseName, String rootId, String isOpen) {
        return String.format(C40267b.f146614d + "phone/data/mkdir?courseId=%s&dataName=%s&courseName=%s&rootId=%s&dataType=afolder&source=1&isOpen=%s", courseId, dataName, courseName, rootId, isOpen);
    }

    /* renamed from: H */
    public static String m164663H(int tag) {
        return C40267b.f146621k + "ppt/activeAPI/getActiveList?bsid=%s&sftp=%s";
    }

    /* renamed from: H0 */
    public static String m164664H0() {
        return C40267b.f146617g + "pwd/getpwdforapp?t=1&v=9";
    }

    /* renamed from: H2 */
    public static String m164666H2() {
        return C40267b.f146614d + "phone/data?courseId=%s&ut=t";
    }

    /* renamed from: I */
    public static String m164667I() {
        return C40267b.f146621k + "ppt/beginsAPI/getUsercount?bsid=%s&uid=%s";
    }

    /* renamed from: I0 */
    public static String m164668I0() {
        return C40267b.f146614d + "api/phone/jobfinishedList?courseid=%s&clazzid=%s&knowledgeid=%s&jobid=%s&page=%s&pageSize=%s&view=json";
    }

    /* renamed from: I1 */
    public static String m164669I1() {
        return C40267b.f146614d + "api/phone/updateOneMsgStatus?userid=%s&id=%s&view=json";
    }

    /* renamed from: I2 */
    public static String m164670I2(String courseId, String dataId, String unitId) {
        String str = C40267b.f146629s;
        if (C33960f.m137127c(unitId)) {
            str = C40267b.f146614d;
            unitId = "";
        }
        return String.format(str + "phone/data/delete?dataId=%s&courseId=%s&unitId=%s", dataId, courseId, unitId);
    }

    /* renamed from: J */
    public static String m164671J() {
        return C40267b.f146614d + "teachingClassManage/updateRetire?";
    }

    /* renamed from: J0 */
    public static String m164672J0() {
        return C40267b.f146621k + "pptPingFen/createTaskGrade?courseId=%s&classId=%s&source=%s&puid=%s&activePrimary=%s&showSaveBtn=%d";
    }

    /* renamed from: J1 */
    public static String m164673J1() {
        return C40267b.f146617g + "v5/login?status=bind&retainStatus=1";
    }

    /* renamed from: J2 */
    public static String m164674J2() {
        return C40267b.f146614d + "exam/phone/exam-tch?courseId=%s";
    }

    /* renamed from: K */
    public static String m164675K() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/updateGroup?";
    }

    /* renamed from: K0 */
    public static String m164676K0() {
        return C40267b.f146621k + "ppt/taskAPI/setstatus?";
    }

    /* renamed from: K1 */
    public static String m164677K1(String courseId, String classId, String kw2, long groupId, int pageNum, int pageSize, int getAllStudent) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/fetchClsDetailByHistory_client?classId=%s&courseId=%s&innerGroupId=%d&require=%s&page=%d&pageSize=%d&getAllStudent=%d", classId, courseId, Long.valueOf(groupId), kw2, Integer.valueOf(pageNum), Integer.valueOf(pageSize), Integer.valueOf(getAllStudent));
    }

    /* renamed from: K2 */
    public static String m164678K2() {
        return String.format(C40267b.f146614d + "phone/data/forwardData?", new Object[0]);
    }

    /* renamed from: L */
    public static String m164679L(String classId, int status) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/intoClassInvitecode?classId=%s&type=%d", classId, Integer.valueOf(status));
    }

    /* renamed from: L0 */
    public static String m164680L0() {
        return C40267b.f146621k + "pptPingFen/groupGrade?courseId=%s&activePrimaryId=%s&source=%s";
    }

    /* renamed from: L1 */
    public static String m164681L1(String courseId, String classId, String kw2, long groupId, int pageNum, int pageSize, int getAllStudent, String groupPlanId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/fetchClsDetailByHistory_client?classId=%s&courseId=%s&innerGroupId=%d&require=%s&page=%d&pageSize=%d&getAllStudent=%d&groupPlanId=%s", classId, courseId, Long.valueOf(groupId), kw2, Integer.valueOf(pageNum), Integer.valueOf(pageSize), Integer.valueOf(getAllStudent), groupPlanId);
    }

    /* renamed from: L2 */
    public static String m164682L2() {
        return C40267b.f146614d + "work/phone/publish-list?courseId=%s";
    }

    /* renamed from: M */
    public static String m164683M() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/updateCustomPoints?";
    }

    /* renamed from: M0 */
    public static String m164684M0() {
        return C40267b.f146621k + "ppt/groupAPI/getTaskStatus?groupId=%s&uid=%s&tuid=%s";
    }

    /* renamed from: M1 */
    public static String m164685M1() {
        return C40267b.f146621k + "selectperson/goselectperson?courseId=%s&classId=%s&source=%s&uid=%s&activePrimaryId=%s&showSaveBtn=%d";
    }

    /* renamed from: M2 */
    public static String m164686M2() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/teach-setting-tch?courseId=%s&ut=t";
    }

    /* renamed from: N */
    public static String m164687N(String classId, String fid, String tid, String uid, String score) {
        return String.format(C40267b.f146612b + "apis/active/courseintegral/changeScore?classid=%s&fid=%s&tid=%s&uid=%s&score=%s", classId, fid, tid, uid, score);
    }

    /* renamed from: N0 */
    public static String m164688N0() {
        return C40267b.f146621k + "ppt/groupAPI/setdel?aid=%s&status=%s";
    }

    /* renamed from: N1 */
    public static String m164689N1() {
        return C40267b.f146617g + "v5/toCustomer";
    }

    /* renamed from: N2 */
    public static String m164690N2(String courseId, String dataId, long rootId, String unitId) {
        String str = C40267b.f146629s;
        if (C33960f.m137127c(unitId)) {
            str = C40267b.f146614d;
            unitId = "";
        }
        if (rootId != -1) {
            return String.format(str + "phone/data/dataMove?courseId=%s&dataId=%s&rootId=%s&unitId=%s", courseId, dataId, Long.valueOf(rootId), unitId);
        }
        return String.format(str + "phone/data/dataMove?courseId=%s&dataId=%s&rootId=&unitId=%s", courseId, dataId, unitId);
    }

    /* renamed from: O */
    public static String m164691O() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/createClsInnerGroup?";
    }

    /* renamed from: O0 */
    public static String m164692O0() {
        return C40267b.f146621k + "ppt/groupAPI/getList?groupId=%s&uid=%s&status=%s&type=%s&pstart=%s&pconut=%s";
    }

    /* renamed from: O1 */
    public static String m164693O1() {
        return String.format(C40267b.f146614d + "edit/coursebulletFormat", new Object[0]);
    }

    /* renamed from: P */
    public static String m164695P() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/deleteStu?";
    }

    /* renamed from: P0 */
    public static String m164696P0() {
        return C40267b.f146621k + "pptTestPaper/preAddQuestion?circleId=%s&uid=%s&tid=%s&appType=17";
    }

    /* renamed from: P1 */
    public static String m164697P1() {
        return C40267b.f146621k + "thesisapi/exist?classId=%s";
    }

    /* renamed from: P2 */
    public static String m164698P2(String courseId, String teacherId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/courseManage-permissionSettings?courseId=%s&teacherId=%s", courseId, teacherId);
    }

    /* renamed from: Q */
    public static String m164699Q() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/disMissClsInnerGroup?";
    }

    /* renamed from: Q0 */
    public static String m164700Q0() {
        return C40267b.f146621k + "newsign/gotasksign?circleId=%s&uid=%s&tid=%s&appType=%s";
    }

    /* renamed from: Q1 */
    public static String m164701Q1() {
        return "https://live.chaoxing.com/liveTelecast";
    }

    /* renamed from: Q2 */
    public static String m164702Q2(String courseId, String dataIds, String unitId) {
        String str = C40267b.f146629s;
        if (C33960f.m137127c(unitId)) {
            str = C40267b.f146614d;
            unitId = "";
        }
        return String.format(str + "phone/data/dataSort?courseId=%s&dataId=%s&unitId=%s", courseId, dataIds, unitId);
    }

    /* renamed from: R */
    public static String m164703R() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/clsGroupSetting?";
    }

    /* renamed from: R0 */
    public static String m164704R0() {
        return "https://yz6.chaoxing.com/group/addUI?courseId=%s&classId=%s&puid=%s&source=%s";
    }

    /* renamed from: R1 */
    public static String m164705R1() {
        return "https://live.chaoxing.com/liveTelecast";
    }

    /* renamed from: R2 */
    public static String m164706R2(String courseId, String classId, String chapterId) {
        return String.format(C40267b.f146614d + "course/phone/node/publish?courseId=%s&clazzid=%s&chapterId=%s", courseId, classId, chapterId);
    }

    /* renamed from: S */
    public static String m164707S(String courseId, String clazzId, String ut2) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/fetchClsDetail_client?classId=%s&courseId=%s&ut=%s", clazzId, courseId, ut2);
    }

    /* renamed from: S0 */
    public static String m164708S0() {
        return C40267b.f146621k + "pptAnswer/groupAnswer?courseId=%s&source=%s";
    }

    /* renamed from: S1 */
    public static String m164709S1() {
        return C40267b.f146614d + "phone/moocAnalysis/analysisScoreV2?courseId=%s&classId=%s#INNER";
    }

    /* renamed from: S2 */
    public static String m164710S2() {
        return C40267b.f146621k + "thesis/history/list?courseId=%s&classId=%s&uid=%s&tid=%s";
    }

    /* renamed from: T */
    public static String m164711T(String courseId, String classId, long groupId, int pageNum, int pageSize, int getAllStudent, String lastClazzPersonId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/getclassperson?classId=%s&courseId=%s&innerGroupId=%d&page=%d&pageSize=%d&getAllStudent=%d&lastClazzPersonId=%s", classId, courseId, Long.valueOf(groupId), Integer.valueOf(pageNum), Integer.valueOf(pageSize), Integer.valueOf(getAllStudent), lastClazzPersonId);
    }

    /* renamed from: T0 */
    public static String m164712T0() {
        return C40267b.f146614d + "work/phone/toCreateWork?GroupId=%s";
    }

    /* renamed from: T1 */
    public static String m164713T1() {
        return C40267b.f146614d + "phone/moocAnalysis/tch-progress?courseId=%s&classId=%s#INNER";
    }

    /* renamed from: T2 */
    public static String m164714T2() {
        return "https://mobilelearn.chaoxing.com/pptTestPaper/preAddQuestion2quiz?courseId=%s&classId=%s&uid=%s&appType=15&source=1&showSaveBtn=0";
    }

    /* renamed from: U */
    public static String m164715U(String courseId, String classId, long groupId, int pageNum, int pageSize, int getAllStudent, String lastClazzPersonId, String groupPlanId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/getclassperson?classId=%s&courseId=%s&innerGroupId=%d&page=%d&pageSize=%d&getAllStudent=%d&lastClazzPersonId=%s&groupPlanId=%s", classId, courseId, Long.valueOf(groupId), Integer.valueOf(pageNum), Integer.valueOf(pageSize), Integer.valueOf(getAllStudent), lastClazzPersonId, groupPlanId);
    }

    /* renamed from: U0 */
    public static String m164716U0() {
        return C40267b.f146614d + "work/phone/workLib-list?courseId=%s&cpi=%s&teachPlan=%s";
    }

    /* renamed from: U1 */
    public static String m164717U1() {
        return C40267b.f146614d + "phone/moocAnalysis/analysisScore_new?courseId=%s&classId=%s#INNER";
    }

    /* renamed from: U2 */
    public static String m164718U2() {
        return C40267b.f146621k + "pptTest/workLibrary?courseId=%s&classId=%s&uid=%s&appType=15&source=%s";
    }

    /* renamed from: V */
    public static String m164719V(String courseId, String classId, long groupId, int pageNum, int pageSize, String lastClazzPersonId, int order) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/getclassperson_orderactiveScore?classId=%s&courseId=%s&innerGroupId=%d&page=%d&pageSize=%d&lastClazzPersonId=%s&order=%d", classId, courseId, Long.valueOf(groupId), Integer.valueOf(pageNum), Integer.valueOf(pageSize), lastClazzPersonId, Integer.valueOf(order));
    }

    /* renamed from: V0 */
    public static String m164720V0() {
        return C40267b.f146621k + "ppt/beginsAPI/isupCrouse?tpid=%s&chartId=%s";
    }

    /* renamed from: V1 */
    public static String m164721V1() {
        return C40267b.f146630t + "mobile/index?courseid=%s&clazzid=%s&cpi=%s&ut=t#INNER";
    }

    /* renamed from: V2 */
    public static String m164722V2() {
        return C40267b.f146621k + "taskthesis/teacher/start?courseId=%s&classId=%s&source=%s&puid=%s&activePrimaryId=%s";
    }

    /* renamed from: W */
    public static String m164723W(String courseId, String classId, long groupId, int pageNum, int pageSize, String lastClazzPersonId, int order, String groupPlanId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/getclassperson_orderactiveScore?classId=%s&courseId=%s&innerGroupId=%d&page=%d&pageSize=%d&lastClazzPersonId=%s&order=%d&groupPlanId=%s", classId, courseId, Long.valueOf(groupId), Integer.valueOf(pageNum), Integer.valueOf(pageSize), lastClazzPersonId, Integer.valueOf(order), groupPlanId);
    }

    /* renamed from: W0 */
    public static String m164724W0(String clazzid, String courseid, String knowledgeid, int num, int isPhone, String control, String personId) {
        if (C40268c.f146635b) {
            return String.format(C40267b.f146614d + "knowledge/cards?clazzid=%s&courseid=%s&knowledgeid=%s&num=%s&isPhone=%d&control=%s&cpi=%s", clazzid, courseid, knowledgeid, Integer.valueOf(num), Integer.valueOf(isPhone), control, personId);
        }
        return String.format(C40267b.f146611a + "knowledge/cards?clazzid=%s&courseid=%s&knowledgeid=%s&num=%s&isPhone=%d&control=%s&cpi=%s", clazzid, courseid, knowledgeid, Integer.valueOf(num), Integer.valueOf(isPhone), control, personId);
    }

    /* renamed from: W1 */
    public static String m164725W1() {
        return C40267b.f146614d + "phone/moocAnalysis/visitStatistic_new?courseId=%s1&classId=%s#INNER";
    }

    /* renamed from: W2 */
    public static String m164726W2() {
        return C40267b.f146614d + "api/phone/jobunfinishedList?courseid=%s&clazzid=%s&knowledgeid=%s&jobid=%s&page=%s&pageSize=%s&view=json";
    }

    /* renamed from: X */
    public static String m164727X(String clazzId) {
        return String.format(C40267b.f146614d + "gas/clazz?id=%s&fields=id,bbsid,classscore,isstart,chatid,name,state,isfiled,course.fields(id,name,imageurl,teacherfactor)&view=json", clazzId);
    }

    /* renamed from: X0 */
    public static String m164728X0(String clazzid, String courseid, String knowledgeid, int num, int isPhone, String control, String personId, int pageState) {
        return m164732Y0(clazzid, courseid, knowledgeid, num, isPhone, control, personId, pageState, "false");
    }

    /* renamed from: X1 */
    public static String m164729X1(String courseId, String classId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/fetchClassStuList?classId=%s&courseId=%s", classId, courseId);
    }

    /* renamed from: X2 */
    public static String m164730X2() {
        return C40267b.f146614d + "work/phone/publish-list?courseId=%s&unitid=%s";
    }

    /* renamed from: Y */
    public static String m164731Y() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/updateClassFiled";
    }

    /* renamed from: Y0 */
    public static String m164732Y0(String clazzid, String courseid, String knowledgeid, int num, int isPhone, String control, String personId, int pageState, String isMicroCourse) {
        if (C40268c.f146635b) {
            return String.format(C40267b.f146614d + "knowledge/cards?clazzid=%s&courseid=%s&knowledgeid=%s&num=%s&isPhone=%d&control=%s&cpi=%s&pagestate=%s&isMicroCourse=%s", clazzid, courseid, knowledgeid, Integer.valueOf(num), Integer.valueOf(isPhone), control, personId, Integer.valueOf(pageState), isMicroCourse);
        }
        return String.format(C40267b.f146611a + "knowledge/cards?clazzid=%s&courseid=%s&knowledgeid=%s&num=%s&isPhone=%d&control=%s&cpi=%s&pagestate=%s&isMicroCourse=%s", clazzid, courseid, knowledgeid, Integer.valueOf(num), Integer.valueOf(isPhone), control, personId, Integer.valueOf(pageState), isMicroCourse);
    }

    /* renamed from: Y2 */
    public static String m164734Y2(String clazzId, String nodeId, String code, String userId) {
        return String.format(C40267b.f146614d + "courseapi/selfservice?clazzid=%s&nodeid=%s&code=%s&userid=%s", clazzId, nodeId, code, userId);
    }

    /* renamed from: Z */
    public static String m164735Z() {
        return C40267b.f146621k + "ppt/activeAPI/taskactivelist?courseId=%s&classId=%s&uid=%s";
    }

    /* renamed from: Z0 */
    public static String m164736Z0() {
        return C40267b.f146614d + "wrong-collection/type?courseId=%s&classId=%s&cpi=%s&microTopicId=%s";
    }

    /* renamed from: Z1 */
    public static String m164737Z1(String courseId, String rootId, String searchKey, int pageIndex, int pageSize) {
        return String.format(C40267b.f146614d + "phone/data/courseresource/datalist?courseId=%s&rootId=%s&require=%s&pageNum=%s&pageSize=%s", courseId, rootId, searchKey, Integer.valueOf(pageIndex), Integer.valueOf(pageSize));
    }

    /* renamed from: Z2 */
    public static String m164738Z2() {
        return C40267b.f146611a + "richvideo/subtitle?mid=%s&view=json";
    }

    /* renamed from: a */
    public static String m164739a(String courseId, String puid, String classId) {
        return String.format(C40267b.f146621k + "ppt/taskAPI/asyncActivePage?courseId=%s&uid=%s&classId=%s", courseId, puid, classId);
    }

    /* renamed from: a0 */
    public static String m164740a0(String classId, String courseId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/fetchClsDetail?classId=%s&courseId=%s&ut=t", classId, courseId);
    }

    /* renamed from: a1 */
    public static String m164741a1() {
        return C40267b.f146614d + "phone/moocAnalysis/analysisJobByNode?courseId=%s&classId=%s&chapterId=%s";
    }

    /* renamed from: a2 */
    public static String m164742a2(String courseId, String classId) {
        return String.format(C40267b.f146614d + "phone/data?courseId=%s&classId=%s&&ut=s", courseId, classId);
    }

    /* renamed from: b */
    public static String m164744b(String aid, String courseId, String classId) {
        return String.format(C40267b.f146621k + "widget/renwu/newActiveLibraryPublishSetting?aid=%s&courseId=%s&classId=%s&activeLibraryOrNotBegin=1", aid, courseId, classId);
    }

    /* renamed from: b0 */
    public static String m164745b0() {
        return C40267b.f146614d + "gas/clazz?id=%s&fields=person.fields(userId,username,avatarurl).offset(%s).limit(%s)&isteachcourse=true&view=json";
    }

    /* renamed from: b1 */
    public static String m164746b1() {
        return C40267b.f146621k + "zj/goAddZjPage?courseId=%s&classId=%s&puid=%s&source=%s";
    }

    /* renamed from: b2 */
    public static String m164747b2(String courseId, String classId) {
        return String.format(C40267b.f146614d + "phone/moocAnalysis/stu/study-record-v3?courseId=%s&classId=%s", courseId, classId);
    }

    /* renamed from: b3 */
    public static String m164748b3() {
        return "https://tmc.m.5read.com/so/libarm.so";
    }

    /* renamed from: c */
    public static String m164749c(String courseId, String classId) {
        return String.format(C40267b.f146621k + "widget/whiteboard/addwb?courseId=%s&classId=%s&isTeachingCalendar=1", courseId, classId);
    }

    /* renamed from: c0 */
    public static String m164750c0() {
        return C40267b.f146614d + "teachingClassManage/updateClassState?";
    }

    /* renamed from: c1 */
    public static String m164751c1() {
        return C40267b.f146611a + "erya/savephone";
    }

    /* renamed from: c2 */
    public static String m164752c2(String courseId, String classId) {
        return String.format(C40267b.f146614d + "phone/moocAnalysis/coursedetails-std-client?courseId=%s&classId=%s", courseId, classId);
    }

    /* renamed from: c3 */
    public static String m164753c3() {
        return C40267b.f146614d + "gas/taskmsg?id=%s&userid=%s&type=%s&limit=%s&offset=%s&order=time&orderway=%s&fields=id,userid,taskrefid,classid,courseid,taskcreatetime,taskopentime,taskendtime,status,type,coursename,coursecover,title,dotaskurl,clientexam,finishstandard&view=json";
    }

    /* renamed from: d */
    public static String m164754d(String aids) {
        return String.format(C40267b.f146621k + "ppt/taskAPI/batchsetdel?aids=%s&status=-1", aids);
    }

    /* renamed from: d1 */
    public static String m164756d1(String courseid, String clazzid) {
        return String.format(C40267b.f146614d + "phone/moocAnalysis/statistics-std?courseId=%s&classId=%s", courseid, clazzid);
    }

    /* renamed from: d2 */
    public static String m164757d2() {
        return C40267b.f146614d + "third/aq?courseid=%s&isphone=true";
    }

    /* renamed from: d3 */
    public static String m164758d3() {
        return C40267b.f146614d + "gas/taskmsg?userid=%s&type=%s&view=json&unfinish=true&fields=id,taskcreatetime";
    }

    /* renamed from: e */
    public static String m164759e() {
        return String.format(C40267b.f146621k + "widget/CWareDataController/deleteCPlansById", new Object[0]);
    }

    /* renamed from: e0 */
    public static String m164760e0() {
        return C40267b.f146614d + "phone/moocAnalysis/statistics-std?courseId=%s&classId=%s";
    }

    /* renamed from: e1 */
    public static String m164761e1() {
        return C40267b.f146621k + "classroomapi/active/list?chatId=%s&uid=%s&courseId=%s&classId=%s";
    }

    /* renamed from: e2 */
    public static String m164762e2() {
        return C40267b.f146614d + "phone/moocAnalysis/examList?courseId=%s&classId=%s";
    }

    /* renamed from: e3 */
    public static String m164763e3(String courseId, String personId, String cpi) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/gototeacherpermissionset?courseId=%s&personId=%s&cpi=%s", courseId, personId, cpi);
    }

    /* renamed from: f */
    public static String m164764f() {
        return C40267b.f146614d + "teachingClassManage/assistantAuthSetting?";
    }

    /* renamed from: f0 */
    public static String m164765f0() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/courseManage?courseId=%s";
    }

    /* renamed from: f1 */
    public static String m164766f1() {
        return C40267b.f146621k + "classroomModel/allActives?classroomId=%s&tuid=%s&chatId=%s";
    }

    /* renamed from: f2 */
    public static String m164767f2() {
        return C40267b.f146614d + "phone/moocAnalysis/workList?courseId=%s&classId=%s";
    }

    /* renamed from: f3 */
    public static String m164768f3() {
        return C40267b.f146614d + "phone/data/addztchapter";
    }

    /* renamed from: g */
    public static String m164769g(String courseId, String chapterId, int isChapter) {
        return String.format(C40267b.f146614d + "course/phone/node/publish-setting?courseId=%s&chapterId=%s&edit=true&isChapter=%d", courseId, chapterId, Integer.valueOf(isChapter));
    }

    /* renamed from: g0 */
    public static String m164770g0(String courseId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/getTeacher_notice?courseId=%s", courseId);
    }

    /* renamed from: g1 */
    public static String m164771g1(String classId, String courseId, String keyWord, long groupId, int pageNum, int pageSize, int isStudent) throws UnsupportedEncodingException {
        try {
            keyWord = URLEncoder.encode(keyWord, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/fetchClsDetailByHistory_client?classId=%s&courseId=%s&innerGroupId=%d&require=%s&page=%d&pageSize=%d&isStudent=%d", classId, courseId, Long.valueOf(groupId), keyWord, Integer.valueOf(pageNum), Integer.valueOf(pageSize), Integer.valueOf(isStudent));
    }

    /* renamed from: g2 */
    public static String m164772g2() {
        return C40267b.f146614d + "gas/clazzperson?courseid=%s&clazzid=%s&userid=%s&view=json&fields=clazzid,clazzname";
    }

    /* renamed from: g3 */
    public static String m164773g3() {
        return C40267b.f146614d + "phone/data/addlibresource";
    }

    /* renamed from: h */
    public static String m164774h(String courseId) {
        return String.format(C40267b.f146614d + "courseapi/createGroup?courseId=%s", courseId);
    }

    /* renamed from: h0 */
    public static String m164775h0() {
        return C40267b.f146614d + "phone/moocAnalysis/statistics-tch?classId=%s&courseId=%s";
    }

    /* renamed from: h1 */
    public static String m164776h1(String courseId, String classId, long groupId, int pageNum, int pageSize, String lastClazzPersonId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/getclassperson?classId=%s&courseId=%s&innerGroupId=%d&page=%d&pageSize=%d&lastClazzPersonId=%s&isStudent=1&view=json", classId, courseId, Long.valueOf(groupId), Integer.valueOf(pageNum), Integer.valueOf(pageSize), lastClazzPersonId);
    }

    /* renamed from: h2 */
    public static String m164777h2(String classId, String uid) {
        return String.format(C40267b.f146621k + "integral/getIntegraldetail?classId=%s&uid=%s", classId, uid);
    }

    /* renamed from: h3 */
    public static String m164778h3() {
        return C40267b.f146614d + "phone/data/import-ztchapter-zt";
    }

    /* renamed from: i */
    public static String m164779i() {
        return C40267b.f146621k + "ppt/groupAPI/savetp?";
    }

    /* renamed from: i1 */
    public static String m164781i1(String courseId, String classId, long groupId, int pageNum, int pageSize, String lastClazzPersonId, int order) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/getclassperson_orderactiveScore?classId=%s&courseId=%s&innerGroupId=%d&page=%d&pageSize=%d&order=%d&lastClazzPersonId=%s&isStudent=1&view=json", classId, courseId, Long.valueOf(groupId), Integer.valueOf(pageNum), Integer.valueOf(pageSize), Integer.valueOf(order), lastClazzPersonId);
    }

    /* renamed from: i2 */
    public static String m164782i2(String classId, String courseId, String uid, String ut2, String personId) {
        return String.format(C40267b.f146621k + "widget/userStudyInfo/studyInfo?classId=%s&courseId=%s&uid=%s&ut=%s&cpi=%s", classId, courseId, uid, ut2, personId);
    }

    /* renamed from: i3 */
    public static String m164783i3(String courseId, String chapterId, String chapterName, String courseName) {
        return String.format(C40267b.f146614d + "course/phone/chapterrename?courseId=%s&chapterId=%s&chapterName=%s&coursename=%s", courseId, chapterId, chapterName, courseName);
    }

    /* renamed from: j */
    public static String m164784j() {
        return C40267b.f146621k + "ppt/taskAPI/savetp?";
    }

    /* renamed from: j0 */
    public static String m164785j0(String courseId) {
        return String.format(C40267b.f146625o + "apis/active/courseOffered/getCourseOffered?courseId=%s", courseId);
    }

    /* renamed from: j3 */
    public static String m164788j3() {
        return C40267b.f146621k + "ppt/groupAPI/moveActive?";
    }

    /* renamed from: k */
    public static String m164789k() {
        return C40267b.f146621k + "ppt/groupAPI/deltp?";
    }

    /* renamed from: k0 */
    public static String m164790k0(String courseId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/getTeacher?courseId=%s", courseId);
    }

    /* renamed from: k1 */
    public static String m164791k1() {
        return C40267b.f146614d + "phone/mirror_course_statistic?courseId=%s&classId=%s&cpi=%s#INNER";
    }

    /* renamed from: k2 */
    public static String m164792k2() {
        return C40267b.f146621k + "phoneactivehistory/phonetimelist?courseId=%s&classId=%s";
    }

    /* renamed from: k3 */
    public static String m164793k3() {
        return C40267b.f146621k + "ppt/taskAPI/moveActive?";
    }

    /* renamed from: l */
    public static String m164794l() {
        return C40267b.f146621k + "ppt/taskAPI/deltp?";
    }

    /* renamed from: l0 */
    public static String m164795l0() {
        return C40267b.f146614d + "phone/coursecontroller/factors";
    }

    /* renamed from: l1 */
    public static String m164796l1() {
        return C40267b.f146622l + "apis/toScreen/toScreenSwitchStatus?";
    }

    /* renamed from: l2 */
    public static String m164797l2() {
        return C40267b.f146614d + "wrong-collection/type?courseId=%s&classId=%s&cpi=%s";
    }

    /* renamed from: l3 */
    public static String m164798l3(String courseId, String knowledgeId) {
        return String.format(C40267b.f146614d + "createnewchapter?specialType=newMag&courseId=%s&layer=1&knowledgeId=%s", courseId, knowledgeId);
    }

    /* renamed from: m */
    public static String m164799m(String courseId, String nodeId) {
        return String.format(C40267b.f146614d + "edit/deletechapter?courseid=%s&nodeid=%s", courseId, nodeId);
    }

    /* renamed from: m0 */
    public static String m164800m0() {
        return C40267b.f146621k + "widget/teachingPlan/createPPT?";
    }

    /* renamed from: m1 */
    public static String m164801m1(String courseId, String classId, String uid, int role) {
        return String.format(C40267b.f146621k + "ppt/taskAPI/getTaskStatus?courseId=%s&classId=%s&uid=%s&role=%d", courseId, classId, uid, Integer.valueOf(role));
    }

    /* renamed from: m2 */
    public static String m164802m2() {
        return C40267b.f146614d + "visit/doarchive/student?clazzid=%s";
    }

    /* renamed from: m3 */
    public static String m164803m3(String courseId, String chapterId, int layer) {
        return String.format(C40267b.f146614d + "editnewcatelog2?specialType=new&courseId=%s&chapterId=%s&layer=%d", courseId, chapterId, Integer.valueOf(layer));
    }

    /* renamed from: n */
    public static String m164804n(String cardId, String courseId, String userId, String enc) {
        return String.format(C40267b.f146614d + "courseapi/deletecard?id=%s&courseId=%s&userId=%s&enc=%s", cardId, courseId, userId, enc);
    }

    /* renamed from: n0 */
    public static String m164805n0() {
        return C40267b.f146621k + "widget/teachingPlan/createChapterPPT";
    }

    /* renamed from: n1 */
    public static String m164806n1() {
        return C40267b.f146621k + "ppt/taskAPI/setdel?aid=%s&status=%s";
    }

    /* renamed from: n2 */
    public static String m164807n2(@NonNull Context context) {
        return C40267b.f146617g + "v6/login?public_mode=" + (C33670a.m136191b(context).m136192a().m136194b() ? 1 : 0);
    }

    /* renamed from: n3 */
    public static String m164808n3(String courseId, String classId) {
        return String.format(C40267b.f146621k + "widget/renwu/newPublishSetting?courseId=%s&classId=%s", courseId, classId);
    }

    /* renamed from: o */
    public static String m164809o(String studentId) {
        return String.format(C40267b.f146621k + "ppt/renwuAPI/getAttend?id=%s", studentId);
    }

    /* renamed from: o0 */
    public static String m164810o0() {
        return "https://study-api.chaoxing.com/apis/active/resource/newResourceActive";
    }

    /* renamed from: o1 */
    public static String m164811o1(String courseId, String classId, String userId, int status, int type, String mcode, int role) {
        return String.format(C40267b.f146621k + "ppt/taskAPI/getList?courseId=%s&classId=%s&uid=%s&status=%d&type=%d&mcode=%s&role=%d", courseId, classId, userId, Integer.valueOf(status), Integer.valueOf(type), mcode, Integer.valueOf(role));
    }

    /* renamed from: o2 */
    public static String m164812o2() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/stu-setting-tch?courseId=%s";
    }

    /* renamed from: p */
    public static String m164814p() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/toClsSetting?courseId=%s&classId=%s&ut=t&editClsName=true";
    }

    /* renamed from: p0 */
    public static String m164815p0() {
        return C40267b.f146614d + "phone/coursecontroller/factors?type=zt";
    }

    /* renamed from: p1 */
    public static String m164816p1() {
        return C40267b.f146621k + "pptTestPaper/preAddQuestion?courseId=%s&classId=%s&uid=%s&tid=%s&appType=15&source=%s&showSaveBtn=%d";
    }

    /* renamed from: p2 */
    public static String m164817p2() {
        return C40267b.f146617g + "v9/register?toIndex=true";
    }

    /* renamed from: p3 */
    public static String m164818p3() {
        return String.format(C40267b.f146621k + "widget/apis/renwu/studentSaveRenwu?", new Object[0]);
    }

    /* renamed from: q */
    public static String m164819q(String studentId) {
        return String.format(C40267b.f146621k + "widget/apis/renwu/groupAnswer?groupId=%s", studentId);
    }

    /* renamed from: q0 */
    public static String m164820q0() {
        return C40267b.f146621k + "ppt/activeAPI/getSimpleActive?bsid=%s&uid=%s&clazzid=%s";
    }

    /* renamed from: q1 */
    public static String m164821q1() {
        return C40267b.f146621k + "pptSign/gotasksign?courseId=%s&classId=%s&puid=%s&source=%s&showSaveBtn=%d";
    }

    /* renamed from: q2 */
    public static String m164822q2(String courseid, String clazzid, String cpi) {
        return String.format(C40267b.f146630t + "mobile/study?courseid=%s&clazzid=%s&cpi=%s", courseid, clazzid, cpi);
    }

    /* renamed from: q3 */
    public static String m164823q3(String jobId, String knowledgeid, String courseid, String clazzid, String jtoken) {
        return String.format(C40267b.f146614d + "ananas/job?jobid=%s&knowledgeid=%s&courseid=%s&clazzid=%s&jtoken=%s", jobId, knowledgeid, courseid, clazzid, jtoken);
    }

    /* renamed from: r */
    public static String m164824r() {
        return C40267b.f146621k + "ppt/groupAPI/updatetp?";
    }

    /* renamed from: r0 */
    public static String m164825r0() {
        return C40267b.f146613c + "chat?unitId=25518&robotId=1bd03287509c4817ba616adeeb7321a2&referUrl=app.mooc&courseid=%s";
    }

    /* renamed from: r1 */
    public static String m164826r1() {
        return C40267b.f146621k + "pptSign/preSign?activePrimaryId=%s&sys=1&chatId=%s&general=%s&ls=1&appType=15&classId=%s&uid=%s";
    }

    /* renamed from: r2 */
    public static String m164827r2(String courseId, String puid, String classId) {
        return String.format(C40267b.f146621k + "ppt/taskAPI/asyncActiveLibdata?courseId=%s&uid=%s&classId=%s", courseId, puid, classId);
    }

    /* renamed from: s */
    public static String m164829s() {
        return C40267b.f146621k + "ppt/taskAPI/updatetp?";
    }

    /* renamed from: s0 */
    public static String m164830s0() {
        return C40267b.f146621k + "information/createTaskData?courseId=%s&classId=%s&source=%s&puid=%s&logId=0";
    }

    /* renamed from: s1 */
    public static String m164831s1(String classId, String puid, String courseId) {
        return String.format(C40267b.f146621k + "kthd/ktlist?classId=%s&puid=%s&courseId=%s", classId, puid, courseId);
    }

    /* renamed from: s2 */
    public static String m164832s2(String courseId, String puid, String classId) {
        return String.format(C40267b.f146621k + "ppt/taskAPI/getActiveLibraryCount?courseId=%s&uid=%s&classId=%s", courseId, puid, classId);
    }

    /* renamed from: s3 */
    public static String m164833s3(String courseId, int activityTranMode) {
        return String.format(C40267b.f146625o + "apis/active/courseOffered/updateCourseOffered?courseId=%s&activityTranMode=%d", courseId, Integer.valueOf(activityTranMode));
    }

    /* renamed from: t */
    public static String m164834t(long activeId) {
        return String.format(C40267b.f146612b + "apis/active/common/endActive?activeId=%d", Long.valueOf(activeId));
    }

    /* renamed from: t0 */
    public static String m164835t0() {
        return C40267b.f146621k + "ppt/planAPI/deletetp?tpid=%s";
    }

    /* renamed from: t1 */
    public static String m164836t1() {
        return C40267b.f146621k + "widget/quickvote/goQVote?courseId=%s&classId=%s";
    }

    /* renamed from: t2 */
    public static String m164837t2(String courseId, String classId, String userId, String mcode, String status) {
        return String.format(C40267b.f146621k + "ppt/taskAPI/getTeacherActiveListV2?courseId=%s&classId=%s&uid=%s&mcode=%s&status=%s", courseId, classId, userId, mcode, status);
    }

    /* renamed from: t3 */
    public static String m164838t3(String courseId, int status) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/update-hidcoucover?courseId=%s&hiddenCourseCover=%s", courseId, Integer.valueOf(status));
    }

    /* renamed from: u */
    public static String m164839u(String courseId) {
        return String.format(C40267b.f146614d + "phone/coursecontroller/factors?type=exportZT&appCourseId=%s", courseId);
    }

    /* renamed from: u0 */
    public static String m164840u0() {
        return C40267b.f146621k + "teachingPlanAPI/deletetp?id=%s";
    }

    /* renamed from: u1 */
    public static String m164841u1() {
        return C40267b.f146611a + "knowledge/marg?clazzid=%s&courseid=%s&knowledgeid=%s&cardid=%s&userid=%s&view=json&control=%s";
    }

    /* renamed from: u3 */
    public static String m164843u3() {
        return C40267b.f146621k + "ppt/taskAPI/moveActivesort?";
    }

    /* renamed from: v */
    public static String m164844v() {
        return C40267b.f146614d + "phone/data/api/getfolderlist?";
    }

    /* renamed from: v0 */
    public static String m164845v0() {
        return C40267b.f146614d + "api/phone/deleteOneMsg?userid=%s&id=%s&view=json";
    }

    /* renamed from: v1 */
    public static String m164846v1() {
        return C40267b.f146611a + "job/submitstudy?node=%s&userid=%s&clazzid=%s&courseid=%s&personid=%s&view=json";
    }

    /* renamed from: v2 */
    public static String m164847v2() {
        return C40267b.f146613c + "chat?unitId=40080&robotId=e2eec8a470a14d07abcb0a021a8061f1&referUrl=app&courseid=%s";
    }

    /* renamed from: v3 */
    public static String m164848v3() {
        return C40267b.f146614d + "phone/edit/sortchapter";
    }

    /* renamed from: w0 */
    public static String m164850w0() {
        return C40267b.f146621k + "newdiscuss/godiscuspage?courseId=%s&classId=%s&puid=%s&type=%s&activePriId=%s&source=%s";
    }

    /* renamed from: w1 */
    public static String m164851w1() {
        return C40267b.f146621k + "ppt/taskAPI/addIosUnint?";
    }

    /* renamed from: w2 */
    public static String m164852w2() {
        return C40267b.f146621k + "ppt/planAPI/list?uid=%s&courseId=%s";
    }

    /* renamed from: w3 */
    public static String m164853w3() {
        return C40267b.f146621k + "ppt/groupAPI/moveActivesort?";
    }

    /* renamed from: x */
    public static String m164854x() {
        return C40267b.f146621k + "ppt/groupAPI/getActiveDetail?uid=%s&groupId=%s";
    }

    /* renamed from: x0 */
    public static String m164855x0() {
        return C40267b.f146614d + "clazz/editclazzname?courseid=%s&clazzid=%s&clazzname=%s&checkClazzName=%d";
    }

    /* renamed from: x1 */
    public static String m164856x1() {
        return C40267b.f146621k + "ppt/taskAPI/addIosUnintForStu?";
    }

    /* renamed from: x2 */
    public static String m164857x2() {
        return C40267b.f146621k + "teachingPlanAPI/list?uid=%s&courseId=%s";
    }

    /* renamed from: x3 */
    public static String m164858x3() {
        return C40267b.f146621k + "ppt/groupAPI/movetp?";
    }

    /* renamed from: y */
    public static String m164859y() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/gotoAddCls?courseId=%s&onlyOneCls=true&ut=t";
    }

    /* renamed from: y0 */
    public static String m164860y0() {
        return C40267b.f146614d + "tocatelog?courseId=%s";
    }

    /* renamed from: y1 */
    public static String m164861y1() {
        return C40267b.f146621k + "classroomapi/classtheme/info?chatId=%s";
    }

    /* renamed from: y2 */
    public static String m164862y2(String courseId, String teacherId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/courseManage-permissionSettings?courseId=%s&teacherId=%s&view=json", courseId, teacherId);
    }

    /* renamed from: y3 */
    public static String m164863y3(String courseId) {
        return String.format(C40267b.f146621k + "ppt/taskAPI/movetp?courseId=%s", courseId);
    }

    /* renamed from: z */
    public static String m164864z() {
        return C40267b.f146621k + "ppt/planAPI/jumptp?uid=%s&courseId=%s&tpid=%s&fid=%s";
    }

    /* renamed from: z0 */
    public static String m164865z0() {
        return C40267b.f146621k + "teachingPlanAPI/jumptp?courseId=%s&uid=%s&fid=%s&tpid=%s";
    }

    /* renamed from: z1 */
    public static String m164866z1(String courseId, String classId, String userId, int page, int pageSize, int ifPPTList) {
        return String.format(C40267b.f146621k + "widget/teachingPlan/getClassroonPlans?courseId=%s&classId=%s&puid=%s&page=%s&pageSize=%s&ifPPTList=%s", courseId, classId, userId, Integer.valueOf(page), Integer.valueOf(pageSize), Integer.valueOf(ifPPTList));
    }

    /* renamed from: z2 */
    public static String m164867z2() {
        return String.format(C40267b.f146614d + "phone/data/delete?", new Object[0]);
    }

    /* renamed from: z3 */
    public static String m164868z3() {
        return C40267b.f146621k + "widget/CWareDataController/sortCPlans";
    }

    /* renamed from: A0 */
    public static String m164630A0(int type) {
        return String.format("https://mobilelearn3.fy.chaoxing.com/ppt/renwuAPI/geteditconfig?type=%s", Integer.valueOf(type));
    }

    /* renamed from: E1 */
    public static String m164651E1(String fid) {
        if (C26117w.m106867s(fid)) {
            return "https://passport2.chaoxing.com/api/cookies";
        }
        return String.format("https://passport2.chaoxing.com/api/cookies?fid=%s", fid);
    }

    /* renamed from: Y1 */
    public static String m164733Y1(String courseId, String rootId, String searchKey, int pageIndex, String classId, String cpi, String microTopicId) {
        if (C26117w.m106867s(cpi)) {
            return String.format(C40267b.f146614d + "phone/data/student-datalist?courseId=%s&rootId=%s&require=%s&pageNum=%s&classId=%s&microTopicId=%s", courseId, rootId, searchKey, Integer.valueOf(pageIndex), classId, microTopicId);
        }
        return String.format(C40267b.f146614d + "phone/data/student-datalist?courseId=%s&rootId=%s&require=%s&pageNum=%s&classId=%s&cpi=%s&microTopicId=%s", courseId, rootId, searchKey, Integer.valueOf(pageIndex), classId, cpi, microTopicId);
    }

    /* renamed from: o3 */
    public static String m164813o3(long activeId) {
        return String.format("https://mobilelearn.chaoxing.com/widget/active/restartActive?activePrimaryId=%s&timeLong=", Long.valueOf(activeId));
    }

    /* renamed from: r3 */
    public static String m164828r3(String courseId, String puid, int status) {
        return String.format("https://x.chaoxing.com/apis/connectInviteCode/setInviteCodeStatus?courseId=%s&uid=%s&status=%d", courseId, puid, Integer.valueOf(status));
    }
}
