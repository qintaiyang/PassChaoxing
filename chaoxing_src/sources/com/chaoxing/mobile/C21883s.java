package com.chaoxing.mobile;

import am.C0164d;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import bf.C2964q;
import bf.C2965r;
import bf.C2970w;
import com.alipay.sdk.widget.C4504d;
import com.chaoxing.bookshelf.RenameBookActivity;
import com.chaoxing.mobile.activity.EpubSharedNoteActivity;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.secrets.Keys;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24071h;
import com.fanzhou.document.C25821c;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26108n;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ksyun.media.player.p329d.C28264d;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import com.tencent.open.SocialConstants;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import gw.C33418b;
import hk.C33654c;
import hk.C33668q;
import ht.C33688c;
import i90.C33936a;
import ie.C33960f;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;
import nl.C37969b;
import org.android.agoo.message.MessageService;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p047bk.C2986a;
import p047bk.C2989d;
import p1161zl.C41948a;
import p693js.C35197k;
import p693js.C35198l;
import p745ll.InterfaceC37474b;
import p860pj.InterfaceC38997a;
import p921rh.C39569b;
import p951t.C40111a;
import p963tb.C40267b;
import p994uo.C40550a;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C21883s {

    /* renamed from: A */
    public static final String f80759A = "https://contactsyd.chaoxing.com/";

    /* renamed from: B */
    public static final String f80760B = "https://structureyd.chaoxing.com/";

    /* renamed from: C */
    public static final String f80761C = "https://money.chaoxing.com";

    /* renamed from: D */
    public static final String f80762D = "https://specie.chaoxing.com/";

    /* renamed from: a */
    public static final String f80763a = "20220629";

    /* renamed from: b */
    public static final String f80764b = "https://passport2.chaoxing.com/";

    /* renamed from: c */
    public static final String f80765c = "https://passport2-api.chaoxing.com/";

    /* renamed from: d */
    public static final String f80766d = "https://mobilelearn.chaoxing.com/";

    /* renamed from: e */
    public static final String f80767e = "https://resource.chaoxing.com/";

    /* renamed from: f */
    public static final String f80768f = "https://live.chaoxing.com/";

    /* renamed from: g */
    public static final String f80769g = "https://groupweb.chaoxing.com/";

    /* renamed from: h */
    public static final String f80770h = "https://yz4.chaoxing.com/";

    /* renamed from: i */
    public static final String f80771i = "https://fystat-ans.chaoxing.com/";

    /* renamed from: j */
    public static final String f80772j = "https://zhibo.chaoxing.com/";

    /* renamed from: k */
    public static final String f80773k = "https://xuexitong.chaoxing.com/";

    /* renamed from: l */
    public static final String f80774l = "https://x.chaoxing.com/";

    /* renamed from: m */
    public static final String f80775m = "https://ke.chaoxing.com/";

    /* renamed from: n */
    public static final String f80776n = "https://learn.chaoxing.com/";

    /* renamed from: o */
    public static final String f80777o = "https://learn.chaoxing.com/";

    /* renamed from: p */
    public static final String f80778p = "https://study-api.chaoxing.com/";

    /* renamed from: q */
    public static final String f80779q = "https://im.chaoxing.com/";

    /* renamed from: r */
    public static final String f80780r = "https://special.rhky.com/";

    /* renamed from: s */
    public static final String f80781s = "https://useryd.chaoxing.com/";

    /* renamed from: t */
    public static final String f80782t = "https://fanya.zyk2.chaoxing.com/";

    /* renamed from: u */
    public static final String f80783u = "https://v1.chaoxing.com/";

    /* renamed from: v */
    public static String f80784v = "https://mooc1-api.chaoxing.com/";

    /* renamed from: w */
    public static final String f80785w = "274";

    /* renamed from: x */
    public static final String f80786x = "https://img1.16q.cn/";

    /* renamed from: y */
    public static final String f80787y = "https://lcyd.chaoxing.com/";

    /* renamed from: z */
    public static final String f80788z = "https://learn.chaoxing.com/";

    /* renamed from: A2 */
    public static String m86598A2(String chatid) {
        return String.format("https://live.chaoxing.com/liveAPI/allLivingByChatId?chatId=%s", chatid);
    }

    /* renamed from: A5 */
    public static String m86601A5(String id2) {
        return String.format("https://x.chaoxing.com/course/begin?classId=%s", id2);
    }

    /* renamed from: B5 */
    public static String m86616B5(String id2) {
        return String.format("https://x.chaoxing.com/scannerPage?classId=%s", id2);
    }

    /* renamed from: B6 */
    public static String m86617B6(Context context, String type, int mMaxW, String kw2, String tag, int contSize, String msg_show, int page, int pageSize, String lastGetId, String read, String notice_type, int from, int folderId) {
        return m86604A8(C2986a.f3180f + "apis/notice/myNotices_v2?", new String[]{"type", "mMaxW", "kw", "tag", "contSize", "msg_show", "page", "pageSize", "puid", "lastGetId", "read", "notice_type", "from", "folderId"}, new String[]{type, mMaxW + "", kw2, tag, contSize + "", msg_show, page + "", pageSize + "", AccountManager.m97946E().m97969F().getPuid(), lastGetId, read, notice_type, from + "", folderId + ""});
    }

    /* renamed from: B7 */
    public static String m86618B7(String name, String fid) {
        return String.format("https://yz4.chaoxing.com/circlemarket/index?channelId=1000000616&name=%s&fid=%s", name, fid);
    }

    /* renamed from: C5 */
    public static String m86631C5(String id2) {
        return String.format("https://x.chaoxing.com/scannerPage?courseId=%s", id2);
    }

    /* renamed from: Ca */
    public static String m86636Ca(String courseId, String knowledgeId, int opt, int scrollToNext) {
        return scrollToNext != -1 ? String.format("https://x.chaoxing.com/apis/toScreen/courseChapterToScreen?courseId=%s&chapterId=%s&opt=%d&openInCurrent=%d", courseId, knowledgeId, Integer.valueOf(opt), 1) : String.format("https://x.chaoxing.com/apis/toScreen/courseChapterToScreen?courseId=%s&chapterId=%s&opt=%d", courseId, knowledgeId, Integer.valueOf(opt));
    }

    /* renamed from: Da */
    public static String m86651Da(String courseId, String knowledgeId, int num, int opt, int openInCurrent) {
        return openInCurrent != -1 ? String.format("https://x.chaoxing.com/apis/toScreen/courseChapterToScreen?courseId=%s&chapterId=%s&num=%d&opt=%d&openInCurrent=%d", courseId, knowledgeId, Integer.valueOf(num), Integer.valueOf(opt), 1) : String.format("https://x.chaoxing.com/apis/toScreen/courseChapterToScreen?courseId=%s&chapterId=%s&num=%d&opt=%d", courseId, knowledgeId, Integer.valueOf(num), Integer.valueOf(opt));
    }

    /* renamed from: Dc */
    public static String m86653Dc(String bbsid, String puId, String kw2, int maxW, String lastValue, int pageSize, String folderId, String tags, String folder_uuid, int order, int searchType) {
        String str;
        if (TextUtils.isEmpty(folder_uuid)) {
            str = folder_uuid;
        } else {
            str = folder_uuid;
            if (str.equals("0")) {
                return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getTopicListWithPoff?", new String[]{"bbsid", "folder_uuid", "puid", "kw", "maxW", "lastValue", "pageSize", "tags", C21091c.f77346c}, new String[]{bbsid, "", puId, kw2, String.valueOf(maxW), lastValue, String.valueOf(pageSize), tags, order + ""});
            }
        }
        if (TextUtils.isEmpty(str)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getTopicListWithPoff?", new String[]{"bbsid", "folderId", "puid", "kw", "maxW", "lastValue", "pageSize", "tags", C21091c.f77346c, C0164d.f693a}, new String[]{bbsid, folderId, puId, kw2, String.valueOf(maxW), lastValue, String.valueOf(pageSize), tags, order + "", searchType + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getTopicListWithPoff?", new String[]{"bbsid", "folder_uuid", "puid", "kw", "maxW", "lastValue", "pageSize", "tags", C21091c.f77346c, C0164d.f693a}, new String[]{bbsid, folder_uuid, puId, kw2, String.valueOf(maxW), lastValue, String.valueOf(pageSize), tags, order + "", searchType + ""});
    }

    /* renamed from: E2 */
    public static String m86658E2(String name, String id2) {
        return String.format("https://fanya.zyk2.chaoxing.com/mobile/prep/searchMoocName?title=%s&type=8&courseid=%s#INNER", name, id2);
    }

    /* renamed from: E5 */
    public static String m86661E5(String clazzId, String courseId) {
        return String.format("https://mobilelearn.chaoxing.com/task/getStuWorkAndExamSkipUrl?courseId=%s&classId=%s#INNER", courseId, clazzId);
    }

    /* renamed from: Ed */
    public static String m86669Ed(Context context, String id2, String name, String pcid, int openedState, int top2, double sort, boolean delete, String friendsGroupIds, String circleGroupIds, int version, String introduce, String usersGroupId, String deptIds, String tag, String logo, String authorname, int category) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m86604A8(C2986a.f3177c + "apis/note_notebook/uploadNotebook?", new String[]{"puid", "cid", "name", "pcid", "openedState", "top", "sort", "delete", "friendsGroupIds", "circleGroupIds", "version", "introduce", C17342n.f61941v, C17342n.f61942w, "tag", "logo", C17342n.f61919C, "category"}, new String[]{puid, id2 + "", name, pcid, openedState + "", top2 + "", sort + "", delete ? "1" : "0", friendsGroupIds, circleGroupIds, version + "", introduce, usersGroupId, deptIds, tag, logo, authorname, category + ""});
    }

    /* renamed from: G */
    public static String m86685G(String fid) {
        return String.format("https://passport2-api.chaoxing.com/v5/login?fid=%S&status=openid4&type=2", fid);
    }

    /* renamed from: H */
    public static String m86700H(String fid) {
        return String.format("https://passport2-api.chaoxing.com/v5/login?fid=%s&status=bind&type=1", fid);
    }

    /* renamed from: I7 */
    public static String m86723I7(String rcode, String uid) {
        return String.format("https://mobilelearn.chaoxing.com/newsign/studentSign?rcode=%s&uid=%s", rcode, uid);
    }

    /* renamed from: I9 */
    public static String m86725I9(int sourceType, String sourceId, long pid) {
        return m86740J9(sourceType, sourceId, pid, 0);
    }

    /* renamed from: J8 */
    public static String m86739J8(String uuid) {
        return String.format("https://groupweb.chaoxing.com/screen/discuss/inv_detail?uuid=%s", uuid);
    }

    /* renamed from: K2 */
    public static String m86748K2(String courseId, String classId, String puid) {
        return String.format("https://mobilelearn.chaoxing.com/widget/CWareDataController/createStuFeedback?classId=%s&courseId=%s&uid=%s", classId, courseId, puid);
    }

    /* renamed from: L2 */
    public static String m86763L2(String courseId, String classId) {
        return String.format("https://mobilelearn.chaoxing.com/widget/renwu/newCg?classId=%s&courseId=%s", classId, courseId);
    }

    /* renamed from: M2 */
    public static String m86777M2(String groupId) {
        return String.format("https://mobilelearn.chaoxing.com/classroomapi/classtheme/info?chatId=%s", groupId);
    }

    /* renamed from: N1 */
    public static String m86790N1(String puid, String uid) {
        return String.format("https://learn.chaoxing.com/html/activityGraph/count.html?puid=%s&tid=%s", puid, uid);
    }

    /* renamed from: O0 */
    public static String m86803O0(boolean classChat, String groupid, String members) {
        return classChat ? m87055f9("https://learn.chaoxing.com/apis/im/delUsersToGroupBatchFor104?", new String[]{"groupid", C2964q.f3067f}, new String[]{groupid, members}, true) : m87055f9("https://learn.chaoxing.com/apis/im/delUsersToGroupBatch?", new String[]{"groupid", C2964q.f3067f}, new String[]{groupid, members}, true);
    }

    /* renamed from: O2 */
    public static String m86805O2(String classId, String fid) {
        return String.format("https://x.chaoxing.com/course/getClassInvitecode?classId=%s&fid=%s", classId, fid);
    }

    /* renamed from: O7 */
    public static String m86810O7(Context context) {
        return m86824P7(context, -1);
    }

    /* renamed from: R1 */
    public static String m86846R1(Context context, int resType, String uuid, String cataId) {
        return (resType == 2 || resType == 3 || resType == 4) ? m86604A8("https://learn.chaoxing.com/apis/scribe/addScribe?", new String[]{"uid", "st", C41948a.c.f152355i, "cataid"}, new String[]{AccountManager.m97946E().m97969F().getUid(), C25821c.m105405b(resType), uuid, cataId}) : m86604A8("https://learn.chaoxing.com/apis/scribe/addScribe?", new String[]{"uid", "st", "uuid", "cataid"}, new String[]{AccountManager.m97946E().m97969F().getUid(), C25821c.m105405b(resType), uuid, cataId});
    }

    /* renamed from: S5 */
    public static String m86864S5(Context context) {
        return m87206pa(context, 100, null, 0, 0);
    }

    /* renamed from: T8 */
    public static String m86881T8(String cityId, String pid) {
        return m86762L1("https://passport2.chaoxing.com/org/froms?cityid=%s&pid=%s", cityId, pid);
    }

    /* renamed from: U5 */
    public static String m86892U5(String creatorId) {
        return String.format("https://yz4.chaoxing.com/selfBuiltProject/indexList?creatorId=%s", creatorId);
    }

    /* renamed from: X */
    public static String m86928X(String kw2) {
        return String.format("https://m.chaoxing.com/msearch.jsp?sw=%s", kw2);
    }

    /* renamed from: Y */
    public static String m86942Y(String id2) {
        return String.format(InterfaceC37474b.f138359d, id2);
    }

    /* renamed from: Y1 */
    public static String m86944Y1(int isfollower, int topsign) {
        return m86958Z1(isfollower, topsign, 1, 9000);
    }

    /* renamed from: Y3 */
    public static String m86946Y3(Context context, String department, String pname, String mcode) {
        return m86932X3(context, department, pname, 1, 9999, mcode);
    }

    /* renamed from: b0 */
    public static String m86986b0(String enc, String uid) {
        return String.format("https://passport2-api.chaoxing.com/api/verifybindstatus?enc=%s&uid=%s", enc, uid);
    }

    /* renamed from: e9 */
    public static String m87040e9(String url, String[] names, String[] values) {
        return m87055f9(url, names, values, true);
    }

    /* renamed from: f5 */
    public static String m87051f5(String puid, String vdoid, String streamName) {
        return String.format("https://live.chaoxing.com/liveAPI/getOnlineCount?puid=%s&vdoid=%s&streamName=%s", puid, vdoid, streamName);
    }

    /* renamed from: g5 */
    public static String m87066g5(String streamName, String vdoid) {
        return String.format("https://live.chaoxing.com/liveAPI/getLivePariseCount?streamName=%s&vdoid=%s", streamName, vdoid);
    }

    /* renamed from: h5 */
    public static String m87081h5(String streamName, String vdoid, String puid) {
        return String.format("https://live.chaoxing.com/liveAPI/setLivePariseCount?streamName=%s&vdoid=%s&puid=%s", streamName, vdoid, puid);
    }

    /* renamed from: hb */
    public static String m87087hb(String puid, int cpage, int pageSize) {
        return m86604A8(String.format("https://rec.chaoxing.com/api/subject/recommend2/%s?", puid), new String[]{"cpage", "size"}, new String[]{cpage + "", pageSize + ""});
    }

    /* renamed from: i0 */
    public static String m87091i0(String puid) {
        return String.format("https://mobilelearn.chaoxing.com/ppt/groupAPI/getActiveCount?uid=%s", puid);
    }

    /* renamed from: i5 */
    public static String m87096i5(String streamName) {
        return String.format("https://live.chaoxing.com/zhibo/liveReview?streamName=%s", streamName);
    }

    /* renamed from: i8 */
    public static String m87099i8(String liveId) {
        return String.format("https://zhibo.chaoxing.com/%s", liveId);
    }

    /* renamed from: j0 */
    public static String m87106j0(String puid) {
        return String.format("https://mobilelearn.chaoxing.com/ppt/activeAPI/classTaskCount?puid=%s", puid);
    }

    /* renamed from: j2 */
    public static String m87108j2(Context context, int resType, String uuid, String cataId) {
        return (resType == 2 || resType == 3 || resType == 4) ? m86604A8("https://learn.chaoxing.com/apis/scribe/cancelScribe?", new String[]{"uid", "st", C41948a.c.f152355i, "cataid"}, new String[]{AccountManager.m97946E().m97969F().getUid(), C25821c.m105405b(resType), uuid, cataId}) : m86604A8("https://learn.chaoxing.com/apis/scribe/cancelScribe?", new String[]{"uid", "st", "uuid", "cataid"}, new String[]{AccountManager.m97946E().m97969F().getUid(), C25821c.m105405b(resType), uuid, cataId});
    }

    /* renamed from: j5 */
    public static String m87111j5(String streamName, String vdoid) {
        return String.format("https://zhibo.chaoxing.com/live/mobileSharePageLive?streamName=%s&vdoid=%s", streamName, vdoid);
    }

    /* renamed from: jc */
    public static String m87118jc(String id2) {
        return String.format("https://special.rhky.com/mobile/mooc/toinfo/%s", id2);
    }

    /* renamed from: k0 */
    public static String m87121k0(String puid) {
        return String.format("https://mobilelearn.chaoxing.com/ppt/activeAPI/courseactivecount?puid=%s&source=15", puid);
    }

    /* renamed from: k3 */
    public static String m87124k3() {
        return String.format("https://x.chaoxing.com/apis/toScreen/courseCatalogToScreen", new Object[0]);
    }

    /* renamed from: kc */
    public static String m87133kc(String id2) {
        return String.format("https://mooc1-api.chaoxing.com/chapterlist?courseId=%s", id2);
    }

    /* renamed from: o */
    public static String m87180o(boolean classChat, String groupid) {
        return classChat ? m87055f9("https://learn.chaoxing.com/apis/im/addUsersToGroupBatchFor104?", new String[]{"groupid", "vs"}, new String[]{groupid, "1"}, true) : m87055f9("https://learn.chaoxing.com/apis/im/addUsersToGroupBatch?", new String[]{"groupid", "vs"}, new String[]{groupid, "1"}, true);
    }

    /* renamed from: o2 */
    public static String m87183o2(String classId, String courseId) {
        return String.format("https://x.chaoxing.com/apis/choiceClass/choice?courseId=%s&classId=%s", courseId, classId);
    }

    /* renamed from: o5 */
    public static String m87186o5(String access_token, String unionid, String fid, String refer, String enc) {
        return m86762L1("https://passport2-api.chaoxing.com/oauth2/weixin/user_info?token=%s&unionid=%s&fid=%s&refer=%s&enc=%s&version=1", access_token, unionid, fid, refer, enc);
    }

    /* renamed from: o8 */
    public static String m87189o8(String puid, String realName, String content, String liveId) {
        return String.format("https://live.chaoxing.com/liveAPI/sendMessageM?puid=%s&realName=%s&content=%s&liveId=%s", puid, realName, content, liveId);
    }

    /* renamed from: p1 */
    public static String m87197p1(String key) {
        return String.format("https://yz4.chaoxing.com/selfBuiltProject/deleteFolderOrSubject?id=%s", key);
    }

    /* renamed from: p3 */
    public static String m87199p3(String puid, String status, String page, String sumPage) {
        return String.format("https://mobilelearn.chaoxing.com/ppt/activeAPI/courseactivelist?puid=%s&status=%s&page=%s&pageSize=%s", puid, status, page, sumPage);
    }

    /* renamed from: r7 */
    public static String m87233r7(String courseId, String name) {
        return String.format("https://fanya.zyk2.chaoxing.com/mobile/prep/searchMoocName?title=%s&type=3&courseid=%s#INNER", name, courseId);
    }

    /* renamed from: s7 */
    public static String m87248s7(String courseId, String name) {
        return String.format("https://fanya.zyk2.chaoxing.com/mobile/prep/searchMoocName?title=%s&type=2&courseid=%s#INNER", name, courseId);
    }

    /* renamed from: t7 */
    public static String m87263t7(String mcode, boolean isHadRmSelfSubject) {
        String str = C26117w.m106865q(mcode) ? "" : mcode;
        return isHadRmSelfSubject ? m87354z8("https://apps.chaoxing.com/apis/subscribe/getSubscribe.jspx?", new String[]{"cataid", C4504d.f9769w, "splitData", C21097f.f77402m, "version"}, new Object[]{-1, 1, 1, str, C26108n.f100229c}) : m87354z8("https://apps.chaoxing.com/apis/subscribe/getSubscribe.jspx?", new String[]{"cataid", C4504d.f9769w, "splitData", C21097f.f77402m, "version", "rmSelfZT"}, new Object[]{-1, 1, 1, str, C26108n.f100229c, 1});
    }

    /* renamed from: t8 */
    public static String m87264t8(String clazzId, String courseId) {
        return String.format("https://mobilelearn.chaoxing.com/task/getTeaWorkAndExamSkipUrl?courseId=%s&classId=%s#INNER", courseId, clazzId);
    }

    /* renamed from: v5 */
    public static String m87291v5(String dxid) {
        return m86762L1(C8510b0.f27897T0, dxid);
    }

    /* renamed from: ya */
    public static String m87341ya(String id2) {
        return String.format("https://mooc1-api.chaoxing.com/editnewcatalelog?specialType=BOOK&courseId=%s&siblingNodeId=undefined", id2);
    }

    /* renamed from: z7 */
    public static String m87353z7() {
        return String.format("https://x.chaoxing.com/apis/resControl/scroll", new Object[0]);
    }

    /* renamed from: z9 */
    public static String m87355z9(String uId, String unitId, int maxW, int folderId, String keyword) {
        return m86605A9(uId, unitId, maxW, folderId, keyword, 0);
    }

    /* renamed from: A */
    public static String m86595A(String deptid) {
        return m87055f9("https://contactsyd.chaoxing.com/apis/dept/addUserDept4Server?", new String[]{C35198l.f133005g}, new String[]{deptid}, true);
    }

    /* renamed from: A1 */
    public static String m86597A1(String name, String deptid) {
        return m87055f9("https://learn.chaoxing.com/apis/dept/updateDept?", new String[]{"name", C35198l.f133005g}, new String[]{name, deptid}, true);
    }

    /* renamed from: A3 */
    public static String m86599A3() {
        return m87324x8(C2986a.f3179e + "apis/circle/addCircle2?");
    }

    /* renamed from: A7 */
    public static String m86603A7() {
        return "https://mooc1.chaoxing.com/ananas/ueditor/dialogs/insertziliao/ziliao/teachingResourceLibrary.html#";
    }

    /* renamed from: A8 */
    public static String m86604A8(String url, String[] names, String[] values) {
        return url + C26119y.m106906W(names, values);
    }

    /* renamed from: A9 */
    public static String m86605A9(String uId, String unitId, int maxW, int folderId, String keyword, int mems_magnitude) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (TextUtils.isEmpty(puid)) {
            return m86604A8(C2986a.f3179e + "apis/circle/myJoinCircles4?", new String[]{"uid", "fid", "maxW", "folderId", "fields", "mems_magnitude", C21091c.f77346c}, new String[]{uId, unitId, maxW + "", folderId + "", keyword, mems_magnitude + "", "4"});
        }
        return m86604A8(C2986a.f3179e + "apis/circle/myJoinCircles4?", new String[]{"puid", "fid", "maxW", "folderId", "fields", "mems_magnitude", C21091c.f77346c}, new String[]{puid, unitId, maxW + "", folderId + "", keyword, mems_magnitude + "", "4"});
    }

    /* renamed from: Ab */
    public static String m86607Ab() {
        return m87324x8("https://mobilelearn.chaoxing.com/newdiscuss/saveDiscussForCli?");
    }

    /* renamed from: Ad */
    public static String m86609Ad(List<NameValuePair> params) {
        return m87339y8("https://passport2-api.chaoxing.com/api/xxtforset?", params);
    }

    /* renamed from: B */
    public static String m86610B() {
        return m87324x8(C2986a.f3178d + "apis/usersgroup/addUsersGroup?");
    }

    /* renamed from: B2 */
    public static String m86613B2(String key, String cataId) {
        return m86604A8("https://apps.chaoxing.com/apis/right/checkResdataRights.jspx?", new String[]{"key", "cataid"}, new String[]{key, cataId});
    }

    /* renamed from: B8 */
    public static String m86619B8(String puid, String uuid, int maxW, int checkStatus, String bbsid) {
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getTopicCheck?", new String[]{"uuid", "puid", "maxW", "checkStatus"}, new Object[]{uuid, puid, Integer.valueOf(maxW), Integer.valueOf(checkStatus)});
    }

    /* renamed from: B9 */
    public static String m86620B9(String puid, String unitId, int maxW, String sign) {
        if (sign == null) {
            sign = "";
        }
        return m86604A8(C2986a.f3179e + "apis/circle/myJoinCircles5?", new String[]{"puid", "fid", C21091c.f77346c, "maxW", "sign"}, new String[]{puid, unitId, "4", maxW + "", sign});
    }

    /* renamed from: Ba */
    public static String m86621Ba() {
        return "https://mobilelearn.chaoxing.com/widget/teachingPlan/cloudPptBeginClass";
    }

    /* renamed from: Bb */
    public static String m86622Bb() {
        return m87324x8("https://mobilelearn.chaoxing.com/widget/apis/renwu/setRenWuTitleAndContent?");
    }

    /* renamed from: Bc */
    public static String m86623Bc(String topicId, String puid, int maxW, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getTopic?", new String[]{"topicId", "puid", "maxW", "version"}, new String[]{topicId, puid, String.valueOf(maxW), "20180323"});
    }

    /* renamed from: C */
    public static String m86625C(int sourceType, String sourceId) {
        return m87055f9("https://resource.chaoxing.com/apis/cloud/getFolderHierarchy.jspx?", new String[]{"ownertype", "ownerId"}, new String[]{sourceType + "", sourceId}, true);
    }

    /* renamed from: C0 */
    public static String m86626C0() {
        return m87324x8("https://apps.chaoxing.com/apis/subscribe/addCustomFolder.jspx?");
    }

    /* renamed from: C1 */
    public static String m86627C1() {
        return m87324x8("https://resource.chaoxing.com/apis/cloud/editFolder.jspx?");
    }

    /* renamed from: C2 */
    public static String m86628C2(String puid, String crc, String token) {
        return String.format(C2986a.f3175a + "api/crcStorageStatus?puid=%s&crc=%s&_token=%s", puid, crc, token);
    }

    /* renamed from: C3 */
    public static String m86629C3(String puid, String uuid) {
        return m86604A8(C2986a.f3180f + "apis/notice/sendNotice?", new String[]{"puid", "uuid"}, new String[]{puid, uuid});
    }

    /* renamed from: C7 */
    public static String m86633C7() {
        return m87324x8("https://mc.m.5read.com/apis/rss/rssCataList.jspx");
    }

    /* renamed from: C8 */
    public static String m86634C8(String bbsid, String puid, int maxW, String tags, String kw2, int pageSize, String lastValue) {
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getTopicCheckListWithPoff?", new String[]{"bbsid", "puid", "maxW", "tags", "kw", "pageSize", "lastValue"}, new Object[]{bbsid, puid, Integer.valueOf(maxW), tags, kw2, Integer.valueOf(pageSize), lastValue});
    }

    /* renamed from: C9 */
    public static String m86635C9(String uid, String fid, int page, int pageSize, String kw2, int order, String categoryId) {
        return m86604A8(C2986a.f3179e + "apis/circle/getCircleList?", new String[]{"uid", "fid", "page", "pageSize", "kw", C21091c.f77346c, "categoryId"}, new String[]{uid, fid, String.valueOf(page), String.valueOf(pageSize), kw2, String.valueOf(order), categoryId});
    }

    /* renamed from: Cb */
    public static String m86637Cb(int type, String courseId, String puid, long planId) {
        if (type != 0) {
            return m86604A8("https://mobilelearn.chaoxing.com/ppt/taskAPI/saveAndFindPlantId?", new String[]{"type", "courseId", "uid"}, new String[]{type + "", courseId, puid});
        }
        return m86604A8("https://mobilelearn.chaoxing.com/ppt/taskAPI/saveAndFindPlantId?", new String[]{"type", "courseId", "uid", "planId"}, new String[]{type + "", courseId, puid, planId + ""});
    }

    /* renamed from: Cc */
    public static String m86638Cc(String puid, String label, String bbsid, int maxW, int order, String lastValue, int pageSize, String kw2, String tags) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/label/getLabelTopicByPoff?", new String[]{"puid", "label", "bbsid", "maxW", C21091c.f77346c, "lastValue", "pageSize", "kw", "tags"}, new String[]{puid, label, bbsid, String.valueOf(maxW), order + "", lastValue, String.valueOf(pageSize), kw2, tags});
    }

    /* renamed from: D */
    public static String m86640D(String uId) {
        return m86604A8(C2986a.f3179e + "apis/user/atToMes?", new String[]{"uid"}, new String[]{uId});
    }

    /* renamed from: D1 */
    public static String m86642D1() {
        return "https://mobilelearn.chaoxing.com/widget/coursewareActive/changeActiveName?";
    }

    /* renamed from: D2 */
    public static String m86643D2(String domain, String puid, String crc, String token) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        return String.format(domain + "api/crcStorageStatus?puid=%s&crc=%s&_token=%s", puid, crc, token);
    }

    /* renamed from: D3 */
    public static String m86644D3() {
        return "https://homewh.chaoxing.com/home/tools/more?type=chuangzuo";
    }

    /* renamed from: D4 */
    public static String m86645D4(List<NameValuePair> params, String bbsid) {
        return m87339y8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/getCircle?", params);
    }

    /* renamed from: D7 */
    public static String m86648D7() {
        return m87324x8("https://learn.chaoxing.com/apis/scribe/getScribeRssRecomm");
    }

    /* renamed from: D8 */
    public static String m86649D8(String bbsid, String puid, int maxW, String tags, String kw2, int pageSize, String lastValue) {
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getTopicCheckListWithPoff2?", new String[]{"bbsid", "puid", "maxW", "tags", "kw", "pageSize", "lastValue"}, new Object[]{bbsid, puid, Integer.valueOf(maxW), tags, kw2, Integer.valueOf(pageSize), lastValue});
    }

    /* renamed from: D9 */
    public static String m86650D9(String uid, String fid, int page, int pageSize, int order, String categoryId) {
        return m86635C9(uid, fid, page, pageSize, "", order, categoryId);
    }

    /* renamed from: Db */
    public static String m86652Db() {
        return "https://mobilelearn.chaoxing.com/ppt/activeAPI/copyActive?";
    }

    /* renamed from: E1 */
    public static String m86657E1() {
        return "https://yz4.chaoxing.com/selfBuiltProject/addOrUpdateFolder";
    }

    /* renamed from: E4 */
    public static String m86660E4(String info, String uId, int maxW, int resourceType, String resourceEntry, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/getCircle2?", new String[]{C39569b.a.f143600m, "uid", "maxW", CommonNetImpl.STYPE, "sinfo"}, new String[]{info, uId, maxW + "", resourceType + "", resourceEntry});
    }

    /* renamed from: E6 */
    public static String m86662E6() {
        return m87324x8("https://learn.chaoxing.com/apis/scribe/getScribeNpRecs");
    }

    /* renamed from: E8 */
    public static String m86664E8(String id2, String ftag, String puid) {
        return m86604A8(C2989d.m4505b().m4506a(id2) + "apis/topic_folder/getTopicFolderTree?", new String[]{"circleId", "ftags", "puid"}, new String[]{id2, ftag, puid});
    }

    /* renamed from: E9 */
    public static String m86665E9(String circleId, String bbsid, String uId, int order, int page, int pageSize) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/circleMems?", new String[]{"circleId", "bbsid", "uid", C21091c.f77346c, "page", "pageSize"}, new String[]{circleId, bbsid, uId, order + "", String.valueOf(page), String.valueOf(pageSize)});
    }

    /* renamed from: Ea */
    public static String m86666Ea() {
        return "https://x.chaoxing.com/apis/toScreen/sendCmdToClient";
    }

    /* renamed from: Eb */
    public static String m86667Eb(String circleId, String bbsid, String uId, String name, int order, int page, int pageSize) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/circleMems?", new String[]{"circleId", "bbsid", "uid", "name", C21091c.f77346c, "page", "pageSize"}, new String[]{circleId, bbsid, uId, name, order + "", String.valueOf(page), String.valueOf(pageSize)});
    }

    /* renamed from: Ec */
    public static String m86668Ec(int circleId, String uId, String kw2, int maxW, int order, int page, int pageSize, String folderId, String tags) {
        return m86604A8(C2986a.f3179e + "apis/topic/getTopicList?", new String[]{"circleId", "folderId", "uid", "kw", "maxW", C21091c.f77346c, "page", "pageSize", "tags"}, new String[]{String.valueOf(circleId), folderId, uId, kw2, String.valueOf(maxW), String.valueOf(order), String.valueOf(page), String.valueOf(pageSize), tags});
    }

    /* renamed from: F */
    public static String m86670F(String deptid, String circleid) {
        return m87055f9("https://learn.chaoxing.com/apis/dept/bindDeptCircleid?", new String[]{C35198l.f133005g, "circleid"}, new String[]{deptid, circleid}, true);
    }

    /* renamed from: F1 */
    public static String m86672F1(String deptid) {
        return m87055f9("https://learn.chaoxing.com/apis/dept/closeDeptIncode?", new String[]{C35198l.f133005g}, new String[]{deptid}, true);
    }

    /* renamed from: F2 */
    public static String m86673F2() {
        return C40267b.f146614d + "mycourse/getsemesterlist";
    }

    /* renamed from: F4 */
    public static String m86675F4(String circleId, String puid, int maxW) {
        return m86604A8(C2989d.m4505b().m4506a(circleId) + "apis/circle/getCircle?", new String[]{"circleId", "puid", "maxW"}, new String[]{circleId, puid, maxW + ""});
    }

    /* renamed from: F6 */
    public static String m86677F6() {
        return m87324x8("https://learn.chaoxing.com/apis/im/creatChatGroups?");
    }

    /* renamed from: F7 */
    public static String m86678F7() {
        return m87324x8(C40267b.f146614d + "edit/phone/save?");
    }

    /* renamed from: F8 */
    public static String m86679F8(String bbsid, String puId, String kw2, int maxW, String lastValue, int pageSize, String folderId, String tags, String chapterId, int topicType) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/pp/topic_getTopicListWithPoff?", new String[]{"bbsid", "folderId", "puid", "kw", "maxW", "lastValue", "pageSize", "tags", "chapterId", "topicType"}, new String[]{bbsid, folderId, puId, kw2, String.valueOf(maxW), lastValue, String.valueOf(pageSize), tags, chapterId, String.valueOf(topicType)});
    }

    /* renamed from: Fa */
    public static String m86681Fa(String deptid) {
        return m87055f9("https://learn.chaoxing.com/apis/dept/createDeptIncode?", new String[]{C35198l.f133005g}, new String[]{deptid}, true);
    }

    /* renamed from: Fc */
    public static String m86683Fc(String uId, String groupId, long topicId, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/user/userAuth?", new String[]{"uid", "circleId", "topicId"}, new String[]{uId, groupId, topicId + ""});
    }

    /* renamed from: G1 */
    public static String m86687G1() {
        return "https://special.rhky.com/mobile/mooc/tocourse/101723775";
    }

    /* renamed from: G3 */
    public static String m86689G3(List<NameValuePair> pairParams, String bbsid) {
        return m87339y8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/addTopic?", pairParams);
    }

    /* renamed from: G5 */
    public static String m86691G5() {
        return C40267b.f146614d + "phone/moocAnalysis/tch/stuTrack";
    }

    /* renamed from: G6 */
    public static String m86692G6(int signType, String activeId) {
        return m87354z8("https://mobilelearn.chaoxing.com/widget/sign/api/findPuidsByActiveId?", new String[]{DispatchConstants.SIGNTYPE, "activeId"}, new Object[]{Integer.valueOf(signType), activeId});
    }

    /* renamed from: G7 */
    public static String m86693G7(String cardid, String courseid, String knowledgeid, String title, String content, String[] attachments) {
        return m86604A8(C40267b.f146614d + "edit/phone/save?", new String[]{"cardid", "courseid", "knowledgeid", "title", "content"}, new String[]{cardid + "", courseid + "", knowledgeid + "", title, content});
    }

    /* renamed from: G9 */
    public static String m86695G9(String uId, int page, int pageSize) {
        return m86604A8(C2986a.f3179e + "apis/check/joinCheck?", new String[]{"uid", "page", "pageSize"}, new String[]{uId, page + "", pageSize + ""});
    }

    /* renamed from: Ga */
    public static String m86696Ga(String dxfid) {
        return "https://learn.chaoxing.com/mobilelib/app/index?dxfid=" + dxfid;
    }

    /* renamed from: Gc */
    public static String m86698Gc(String uuid, String puId, int maxW, int order, String tags, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/invitation/getTopicReplys?", new String[]{"uuid", "puid", "maxW", C21091c.f77346c, "tags"}, new String[]{uuid, puId, String.valueOf(maxW), String.valueOf(order), tags});
    }

    /* renamed from: Gd */
    public static String m86699Gd() {
        return "https://passport2-api.chaoxing.com/v11/register";
    }

    /* renamed from: H0 */
    public static String m86701H0(String operation) {
        return String.format(C40267b.f146614d + "phone/coursecontroller/create?opertaion=%s", operation);
    }

    /* renamed from: H1 */
    public static String m86702H1() {
        return "https://m.chaoxing.com/pages/discover/index/searchbox.jsp";
    }

    /* renamed from: H3 */
    public static String m86704H3(String puid) {
        return m86604A8("https://useryd.chaoxing.com/apis/user/getUser?", new String[]{"puid"}, new String[]{puid});
    }

    /* renamed from: H5 */
    public static String m86706H5() {
        return "https://fystat-ans.chaoxing.com/scoreApi/findScoreList";
    }

    /* renamed from: H6 */
    public static String m86707H6() {
        return m87324x8("https://learn.chaoxing.com/apis/im/addUsers2Chatgroup?");
    }

    /* renamed from: H7 */
    public static String m86708H7(List<NameValuePair> pairParams) {
        return m87339y8(C40267b.f146614d + "edit/phone/save?", pairParams);
    }

    /* renamed from: Ha */
    public static String m86711Ha() {
        return "https://oa.chaoxing.com/";
    }

    /* renamed from: Hb */
    public static String m86712Hb(String kw2, int page, int pageSize) {
        return m86604A8("https://learn.chaoxing.com/apis/user/searchUser?", new String[]{"kw", "page", "pageSize"}, new String[]{kw2, page + "", pageSize + ""});
    }

    /* renamed from: Hd */
    public static String m86714Hd() {
        return m87324x8("https://money.chaoxing.com/apis/pay/alipayNotify_client?");
    }

    /* renamed from: I */
    public static String m86715I() {
        return "https://passport2-api.chaoxing.com/v5/login?status=bind&retainStatus=1";
    }

    /* renamed from: I1 */
    public static String m86717I1() {
        return C2986a.f3179e + "help.jsp";
    }

    /* renamed from: I2 */
    public static String m86718I2() {
        return "https://passport2.chaoxing.com/org/allcity";
    }

    /* renamed from: I3 */
    public static String m86719I3(String uid, String puid, String myPuid) {
        return m86604A8("https://useryd.chaoxing.com/apis/user/getUser?", new String[]{"uid", "puid", "myPuid"}, new String[]{uid, puid, myPuid});
    }

    /* renamed from: I4 */
    public static String m86720I4(String puid, String groupId, String bbsid, String tags) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/getUserCircleTopicStats?", new String[]{"puid", "circleId", "bbsid", "tags"}, new String[]{puid, groupId, bbsid, tags});
    }

    /* renamed from: I5 */
    public static String m86721I5(String clazzId, String courseId, String cpi) {
        return String.format(C40267b.f146614d + "work/task-list?courseId=%s&classId=%s&cpi=%s#INNER", courseId, clazzId, cpi);
    }

    /* renamed from: I8 */
    public static String m86724I8(String puid, String bbsid, int replyNeedCheck) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "replyNeedCheck"}, new String[]{puid, bbsid, replyNeedCheck + ""});
    }

    /* renamed from: Ia */
    public static String m86726Ia() {
        return "https://learn.chaoxing.com/apis/user/currentUser?backurl=https%3A%2F%2Flive.superlib.com%2FrecommendList";
    }

    /* renamed from: Ib */
    public static String m86727Ib(String kw2, int page, int pageSize) {
        return m86604A8("https://learn.chaoxing.com/apis/user/searchUserWithCnt?", new String[]{"kw", "page", "pageSize"}, new String[]{kw2, page + "", pageSize + ""});
    }

    /* renamed from: Ic */
    public static String m86728Ic() {
        return m87324x8("https://apps.chaoxing.com/apis/subscribe/cancelSubscribe.jspx?");
    }

    /* renamed from: J */
    public static String m86730J(String uId, int page, int pageSize) {
        return m86604A8("https://special.chaoxing.com/apis/special/getChapterBookmarksList?", new String[]{"uid", "page", "pageSize"}, new String[]{uId, page + "", pageSize + ""});
    }

    /* renamed from: J1 */
    public static String m86732J1(String uid, String unitId, String keyword, int order, int page, int pageSize) {
        return m86604A8(C2986a.f3179e + "apis/circle/getCircleList?", new String[]{"uid", "fid", "kw", C21091c.f77346c, "page", "pageSize"}, new String[]{uid, unitId, keyword, order + "", page + "", pageSize + ""});
    }

    /* renamed from: J2 */
    public static String m86733J2(String id2) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/toParticipateCls?inviteCode=%s", id2);
    }

    /* renamed from: J3 */
    public static String m86734J3(String puid, int cpage, int pageSize) {
        return m86749K3(puid, "", cpage, pageSize);
    }

    /* renamed from: J4 */
    public static String m86735J4(String key) {
        return m86604A8("https://mobilelearn.chaoxing.com/widget/apis/renwu/getRenWuTitleAndContent?", new String[]{"key"}, new String[]{key});
    }

    /* renamed from: J5 */
    public static String m86736J5() {
        return "https://homewh.chaoxing.com/home/tools/more";
    }

    /* renamed from: J6 */
    public static String m86737J6(Context context, String fpuid, String notebookCid, String friendsGroupId, String kw2, int contSize, int maxW, int page, int pageSize) {
        String str;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String str2 = C2986a.f3178d + "apis/activity/noteActivity?";
        String[] strArr = {"puid", "fpuid", "notebookCid", "friendsGroupId", "kw", "contSize", "maxW", "page", "pageSize"};
        if (contSize == 0) {
            str = "";
        } else {
            str = contSize + "";
        }
        return m87055f9(str2, strArr, new String[]{puid, fpuid, notebookCid, friendsGroupId, kw2, str, maxW + "", page + "", pageSize + ""}, true);
    }

    /* renamed from: J7 */
    public static String m86738J7(String objectId) {
        return String.format(C2986a.f3175a + "screen/file_%s", objectId);
    }

    /* renamed from: J9 */
    public static String m86740J9(int sourceType, String sourceId, long pid, int resourceType) {
        return m87055f9("https://resource.chaoxing.com/apis/cloud/getRecs.jspx?", new String[]{"ownertype", "ownerId", "pid", "recType"}, new String[]{sourceType + "", sourceId, pid + "", resourceType + ""}, true);
    }

    /* renamed from: Ja */
    public static String m86741Ja(String bbsid, String puid, int maxW, int order, String folder_uuid, String tags) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getOpenedTopTopicList?", new String[]{"bbsid", "puid", "maxW", C21091c.f77346c, "folder_uuid", "tags"}, new String[]{bbsid, puid, String.valueOf(maxW), String.valueOf(order), folder_uuid, tags});
    }

    /* renamed from: Jb */
    public static String m86742Jb(String kw2, int page, int pageSize, String fid) {
        return m86604A8("http://uc1-ans.chaoxing.com/apis/phone/user/getperson?", new String[]{"keyword", "fid", "offset", ConfigurationName.CELLINFO_LIMIT}, new String[]{kw2, fid, page + "", pageSize + ""});
    }

    /* renamed from: K */
    public static String m86745K(String uid, String puid, String cfid, String source) {
        return m86604A8("https://yz4.chaoxing.com/selfBuiltProject/buildSelfSubject?", new String[]{"uid", "puid", "cfid", C10256w.f34819A, "source", "version"}, new String[]{uid, puid, cfid, C26108n.f100227a + "", source, C26108n.f100229c});
    }

    /* renamed from: K3 */
    public static String m86749K3(String puid, String mcode, int cpage, int pageSize) {
        return m86918W3("-1", puid, "custom", "", "", mcode, cpage, pageSize);
    }

    /* renamed from: K4 */
    public static String m86750K4(String inviteCode, String params) {
        return C2986a.f3179e + "app/circle/checkCircle?inviteCode=" + inviteCode + "&params=" + params;
    }

    /* renamed from: K5 */
    public static String m86751K5() {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/moveFolderUserSubs.jspx?", new String[]{"version"}, new String[]{C26108n.f100229c});
    }

    /* renamed from: K6 */
    public static String m86752K6(Context context, String fpuid, String notebookCid, String noteCids, int getDetail, String kw2, int contSize, int maxW, int page, int pageSize) {
        String str;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String str2 = C2986a.f3177c + "apis/note_note/getOpenedNoteList?";
        String[] strArr = {"puid", "fpuid", "notebookCid", EpubSharedNoteActivity.f26865a, "getDetail", "kw", "contSize", "maxW", "page", "pageSize"};
        String str3 = getDetail + "";
        if (contSize == 0) {
            str = "";
        } else {
            str = contSize + "";
        }
        return m87055f9(str2, strArr, new String[]{puid, fpuid, notebookCid, noteCids, str3, kw2, str, maxW + "", page + "", pageSize + ""}, true);
    }

    /* renamed from: K7 */
    public static String m86753K7(int resType) {
        return m86604A8("https://learn.chaoxing.com/apis/scribe/getScribeCatas?", new String[]{"st"}, new String[]{C25821c.m105405b(resType)});
    }

    /* renamed from: K8 */
    public static String m86754K8() {
        return m87324x8(C2986a.f3179e + "apis/report/addReportNew?");
    }

    /* renamed from: K9 */
    public static String m86755K9(int sourceType, String sourceId, long pid, int resourceType) {
        return m87055f9("https://resource.chaoxing.com/apis/cloud/getRecsV2.jspx?", new String[]{"ownertype", "ownerId", "pid", "recType"}, new String[]{sourceType + "", sourceId, pid + "", resourceType + ""}, true);
    }

    /* renamed from: Ka */
    public static String m86756Ka(String bbsid, String puId, String kw2, int maxW, String lastValue, int pageSize, String folder_uuid, String tags) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getOpenedTopicListWithPoff?", new String[]{"bbsid", "folder_uuid", "puid", "kw", "maxW", "lastValue", "pageSize", "tags"}, new String[]{bbsid, folder_uuid, puId, kw2, String.valueOf(maxW), lastValue, String.valueOf(pageSize), tags});
    }

    /* renamed from: Kb */
    public static String m86757Kb() {
        return m87324x8("https://money.chaoxing.com/purse/api/ds/selectMoney?");
    }

    /* renamed from: Kd */
    public static String m86759Kd() {
        return "https://zhibo.chaoxing.com/apis/live/whetherExistNoClassRoomLiving";
    }

    /* renamed from: L0 */
    public static String m86761L0(String folderId, String msgId, int type) {
        return m87040e9("https://specie.chaoxing.com/apis/folder/delFromFolder?", new String[]{"folderId", RemoteMessageConst.MSGID, "type"}, new String[]{folderId, msgId, type + ""});
    }

    /* renamed from: L3 */
    public static String m86764L3(String puid, String myUid) {
        return m86604A8("https://useryd.chaoxing.com/apis/user/getUser?", new String[]{"puid", "myPuid", "fields"}, new String[]{puid, myUid, "topicCount,replyCount"});
    }

    /* renamed from: L5 */
    public static String m86766L5(Context context, long folderId, String key, String cataId) {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/moveFolderUserSubs.jspx?", new String[]{"cfid", "key", "cataid", "uid", "version"}, new String[]{folderId + "", key, cataId, AccountManager.m97946E().m97969F().getUid(), C26108n.f100229c});
    }

    /* renamed from: L6 */
    public static String m86767L6(String puid, String noteCids, int contSize, int maxW) {
        return m87055f9(C2986a.f3177c + "apis/note_note/getOpenedNoteList2?", new String[]{"puid", EpubSharedNoteActivity.f26865a, "contSize", "maxW"}, new String[]{puid, noteCids, contSize + "", maxW + ""}, true);
    }

    /* renamed from: L7 */
    public static String m86768L7(String keywords, int page) {
        return m87354z8("https://learn.chaoxing.com/apis/scribe/getScribeNpSearch?", new String[]{C28264d.f106600ap, "cpage", "pagesize"}, new Object[]{keywords, Integer.valueOf(page), 24});
    }

    /* renamed from: L9 */
    public static String m86770L9(String groupId, String kw2) {
        return m87055f9("https://resource.chaoxing.com/apis/cloud/searchRecs.jspx?", new String[]{"ownertype", "ownerId", "kw"}, new String[]{"1", groupId, kw2}, true);
    }

    /* renamed from: M */
    public static String m86774M(int circleId, String uId, int showActivity) {
        return m86604A8(C2986a.f3179e + "apis/cmem/showCircleActivity?", new String[]{"circleId", "uid", "showActivity"}, new String[]{String.valueOf(circleId), uId, String.valueOf(showActivity)});
    }

    /* renamed from: M0 */
    public static String m86775M0(String circleId, String uid, String uids) {
        return m86604A8(C2989d.m4505b().m4506a(circleId) + "apis/cmem/delCmems?", new String[]{"circleId", "uid", "uids"}, new String[]{circleId, uid, uids});
    }

    /* renamed from: M1 */
    public static String m86776M1(String uid, int action) {
        return m86604A8(C2986a.f3179e + "apis/share/addShare?", new String[]{"uid", "action"}, new String[]{uid, action + ""});
    }

    /* renamed from: M4 */
    public static String m86779M4() {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/getGuestSubscirbe.jspx?", new String[]{C10256w.f34819A, "version", "clientType"}, new String[]{C26108n.f100227a + "", C26108n.f100229c, C26108n.f100228b + ""});
    }

    /* renamed from: M5 */
    public static String m86780M5(String folder_uuid, int pid, String name, String uid, String bbsid) {
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/topic_folder/updateTopicFolder?", new String[]{"folder_uuid", "pid", "name", "puid", "bbsid"}, new Object[]{folder_uuid, Integer.valueOf(pid), name, uid, bbsid});
    }

    /* renamed from: M6 */
    public static String m86781M6(int isfollower, int topsign, String puid, String uid, int page, int pageSize) {
        return m87055f9("https://learn.chaoxing.com/v2apis/friend/getFollowers?", new String[]{"isfollower", "topsign", "puid", "uid", "page", "pageSize"}, new String[]{isfollower + "", topsign + "", puid, uid, page + "", pageSize + ""}, true);
    }

    /* renamed from: M7 */
    public static String m86782M7(String cataId, int resType) {
        return m87354z8("https://learn.chaoxing.com/apis/scribe/getScribeCataRes?", new String[]{"cataid", "st", "cpage", "pagesize", "type"}, new Object[]{cataId, C25821c.m105405b(resType), "p_a_g_e", 20, "android"});
    }

    /* renamed from: M8 */
    public static String m86783M8(String puid, String page, int pageSize) {
        return m87354z8("https://specie.chaoxing.com/apis/message/getPraiseListWithPoff?", new String[]{"puid", "lastValue", "pageSize"}, new Object[]{puid, page, Integer.valueOf(pageSize)});
    }

    /* renamed from: Ma */
    public static String m86785Ma() {
        return m87324x8("https://passport2-api.chaoxing.com/v11/loginregister?");
    }

    /* renamed from: Mb */
    public static String m86786Mb(String puid, String tocircles, String uuid) {
        return m86604A8(C2986a.f3180f + "apis/notice/sendNoticeAttachment?", new String[]{"puid", "tocircles", "uuid"}, new String[]{puid, tocircles, uuid});
    }

    /* renamed from: Mc */
    public static String m86787Mc(String chat_id) {
        return m86604A8("https://im.chaoxing.com/apis/message/updateChatAttachment?", new String[]{"chat_id"}, new String[]{chat_id});
    }

    /* renamed from: N3 */
    public static String m86792N3() {
        return "https://home-yd.chaoxing.com/home/getcxHomePage?incode=public2&v=1";
    }

    /* renamed from: N4 */
    public static String m86793N4(Context context) {
        return f80786x + new DecimalFormat("img00000000000000000000000000000").format(Integer.valueOf(AccountManager.m97946E().m97969F().getUid()));
    }

    /* renamed from: N5 */
    public static String m86794N5() {
        return m87324x8("https://learn.chaoxing.com/v2apis/roster/getUserUnitList?");
    }

    /* renamed from: N7 */
    public static String m86796N7(String cataId, int resType, int page) {
        return m87354z8("https://learn.chaoxing.com/apis/scribe/getScribeCataRes?", new String[]{"cataid", "st", "cpage", "pagesize", "type"}, new Object[]{cataId, C25821c.m105405b(resType), Integer.valueOf(page), 20, "android"});
    }

    /* renamed from: N8 */
    public static String m86797N8(Context context, String cataId, String aid) {
        if (cataId == null) {
            cataId = "";
        }
        return m86604A8("https://apps.chaoxing.com/apis/app/unbindApp.jspx?", new String[]{"uid", "aid", "cataid", C10256w.f34819A}, new String[]{AccountManager.m97946E().m97969F().getUid(), aid, cataId, C26108n.f100227a + ""});
    }

    /* renamed from: N9 */
    public static String m86798N9(String courseid) {
        return C40267b.f146614d + "work/phone/workLib?courseId=" + courseid;
    }

    /* renamed from: Na */
    public static String m86799Na(String username, String password, int loginType, String roleSelect) {
        return m86604A8("https://passport2.chaoxing.com/xxt/loginregisternew?", new String[]{C13436b.f46171h, "code", C40550a.f147934l, "roleSelect"}, new String[]{username, password, loginType + "", roleSelect});
    }

    /* renamed from: Nc */
    public static String m86801Nc(String groupid, String groupname, String description, int maxusers) {
        return m87055f9("https://learn.chaoxing.com/apis/im/updatetChatGroupsInfo?", new String[]{"groupid", "groupname", SocialConstants.PARAM_APP_DESC, "maxusers"}, new String[]{groupid, groupname, description, maxusers + ""}, true);
    }

    /* renamed from: O */
    public static String m86802O(int replyId, String puid) {
        return m86604A8(C2986a.f3180f + "apis/notice/replyCancelTop?", new String[]{C33668q.f128739i, "puid"}, new String[]{String.valueOf(replyId), puid});
    }

    /* renamed from: O4 */
    public static String m86807O4() {
        return "https://special.rhky.com/mobile/mooc/tocourse/96637676";
    }

    /* renamed from: O5 */
    public static String m86808O5(String puid, String from) {
        return m87055f9("https://contactsyd.chaoxing.com/apis/roster/getUserUnitList?", new String[]{"puid", "from"}, new String[]{puid, from}, true);
    }

    /* renamed from: O6 */
    public static String m86809O6(String id2) {
        return m86604A8("https://money.chaoxing.com/apis/packet/packetPayStatus?", new String[]{"id"}, new String[]{id2});
    }

    /* renamed from: O8 */
    public static String m86811O8(String uid) {
        return String.format("https://passport2-api.chaoxing.com/api/extenduserinfo?uid=%s&enc=%s&last=1", uid, C26104j.m106658d(uid + Keys.KEY_22));
    }

    /* renamed from: O9 */
    public static String m86812O9() {
        return "https://mooc1-api.chaoxing.com/phone/data/addnoteresource";
    }

    /* renamed from: Ob */
    public static String m86814Ob(String uId, String puid, int msgId) {
        return m86604A8("https://specie.chaoxing.com/apis/message/updateMessageReadStatus?", new String[]{"puid", "id", "status"}, new String[]{puid, msgId + "", "1"});
    }

    /* renamed from: P0 */
    public static String m86817P0(String groupid) {
        return m86604A8("https://learn.chaoxing.com/apis/im/delUnFidUsersFromGroup?", new String[]{"groupid"}, new String[]{groupid});
    }

    /* renamed from: P1 */
    public static String m86818P1(String uid, long cfid, int source) {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/addExternalSubscribe.jspx?", new String[]{"uid", "cfid", "source", "version"}, new String[]{uid, cfid + "", source + "", C26108n.f100229c});
    }

    /* renamed from: P3 */
    public static String m86820P3(String invitecode) {
        return m86604A8("https://apps.chaoxing.com/apis/right/quitIncode.jspx?", new String[]{C40304w.f146843w}, new String[]{invitecode});
    }

    /* renamed from: P4 */
    public static String m86821P4(String uid, String puid) {
        return m87354z8("https://apps.chaoxing.com/apis/subscribe/getSubscribeByUid.jspx?", new String[]{"uid", "puid", "version", "splitData"}, new Object[]{uid, puid, C26108n.f100229c, 1});
    }

    /* renamed from: P7 */
    public static String m86824P7(Context context, int resType) {
        return m87354z8("https://learn.chaoxing.com/apis/scribe/getUserScribes?", new String[]{"uid", "st", "cpage", "pageSize"}, new Object[]{AccountManager.m97946E().m97969F().getUid(), C25821c.m105405b(resType), 1, 20000});
    }

    /* renamed from: P8 */
    public static String m86825P8(String puid, String type, String fid, long cpage, int pageSize, String mcode) {
        return m87055f9("https://contactsyd.chaoxing.com/apis/dept/getDepts?", new String[]{"puid", "type", "fid", "pid", "level", "cpage", "pageSize", "open", C21097f.f77402m, "addHideUserTag"}, new String[]{puid, type, fid + "", "", "", "" + cpage, "" + pageSize, "2", mcode, "1"}, true);
    }

    /* renamed from: P9 */
    public static String m86826P9() {
        return "https://mooc1-api.chaoxing.com/phone/data/addnoteresource";
    }

    /* renamed from: Pb */
    public static String m86828Pb(String uid, String friendUid, String friendPuid, String msg) {
        return m86604A8("https://learn.chaoxing.com/apis/friend/sendValidate?", new String[]{"uid", "friendid", "friendPuid", "msg"}, new String[]{uid, friendUid, friendPuid, msg});
    }

    /* renamed from: Q1 */
    public static String m86832Q1() {
        return "https://fystat-ans.chaoxing.com/scoreApi/addScore";
    }

    /* renamed from: Q3 */
    public static String m86834Q3(long folderId, Context context) {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/delCustomFolder.jspx?", new String[]{"cfid", "type", "uid", "version"}, new String[]{folderId + "", "2", AccountManager.m97946E().m97969F().getUid(), C26108n.f100229c});
    }

    /* renamed from: Q4 */
    public static String m86835Q4(String targetid, int utype) {
        return m86604A8("https://learn.chaoxing.com/apis/praise/cancelUserPraise?", new String[]{"type", "targetid", "utype"}, new String[]{"1", targetid, String.valueOf(utype)});
    }

    /* renamed from: Q8 */
    public static String m86839Q8(String puid, String type, String fid, long offsetValue, int pageSize, String mcode) {
        return m87055f9("https://structureyd.chaoxing.com/apis/dept/getDepts4Client?", new String[]{"puid", "type", "fid", "pid", "level", "offsetValue", "pageSize", "open", C21097f.f77402m, "addHideUserTag"}, new String[]{puid, type, fid, "", "", "" + offsetValue, "" + pageSize, "2", mcode, "1"}, true);
    }

    /* renamed from: Q9 */
    public static String m86840Q9() {
        return String.format(C40267b.f146614d + "edit/phone/insertnewchapter?", new Object[0]);
    }

    /* renamed from: Qa */
    public static String m86841Qa(String relationId, int page, int pageSize) {
        return m86604A8(C2986a.f3177c + "apis/praise/getNotePraises?", new String[]{C13436b.f46169f, "page", "pageSize"}, new String[]{relationId, page + "", pageSize + ""});
    }

    /* renamed from: Qb */
    public static String m86842Qb(List<NameValuePair> params) {
        return m87339y8("https://learn.chaoxing.com/apis/friend/updateAlias?", params);
    }

    /* renamed from: R */
    public static String m86844R(String puid, String reply_uuid, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/praise/cancelReplyPraise?", new String[]{"puid", "uuid", "bbsid"}, new String[]{puid, reply_uuid + "", bbsid});
    }

    /* renamed from: R0 */
    public static String m86845R0() {
        return m87324x8("https://learn.chaoxing.com/apis/friend/delUserFriendGroup?");
    }

    /* renamed from: R2 */
    public static String m86847R2(String objectId) {
        return "https://mooc1-api.chaoxing.com/ananas/audiostatus/" + objectId;
    }

    /* renamed from: R3 */
    public static String m86848R3(String key, String cataId) {
        return m86604A8("https://apps.chaoxing.com/apis/facade/deleteResources.jspx?", new String[]{"key", "cataid"}, new String[]{key, cataId});
    }

    /* renamed from: R4 */
    public static String m86849R4(String targetid, int utype) {
        return m86604A8("https://learn.chaoxing.com/apis/praise/addUserPraise?", new String[]{"type", "targetid", "utype"}, new String[]{"1", targetid, String.valueOf(utype)});
    }

    /* renamed from: R5 */
    public static String m86850R5(String clazzid, int offset, int limit) {
        return String.format(C40267b.f146614d + "gas/clazz?id=%s&fields=name,person.fields(userId,username,avatarurl).offset(%d).limit(%d)&isteachcourse=true&view=json", clazzid, Integer.valueOf(offset), Integer.valueOf(limit));
    }

    /* renamed from: R7 */
    public static String m86852R7(String myPuid, String uid, String puid, String types, int page, int pageSize) {
        return m86604A8(C2986a.f3178d + "apis/activity/getActivity?", new String[]{"myPuid", "uid", "puid", "types", "page", "pageSize"}, new String[]{myPuid, uid, puid, types, String.valueOf(page), String.valueOf(pageSize)});
    }

    /* renamed from: R8 */
    public static String m86853R8(String puid, String fid, int pageSize, long offsetValue, String offsetAuxValue) {
        return m87055f9("https://contactsyd.chaoxing.com/apis/log/getUnitDeptUserLogs?", new String[]{"puid", "fid", "pageSize", "offsetValue", "offsetAuxValue"}, new String[]{puid, fid, pageSize + "", offsetValue + "", offsetAuxValue}, true);
    }

    /* renamed from: R9 */
    public static String m86854R9(String puid, int orderby, int pageSize) {
        return m86604A8("https://learn.chaoxing.com/apis/market/getInviteUser?", new String[]{"reference", "orderby", "pageSize"}, new String[]{puid, orderby + "", pageSize + ""});
    }

    /* renamed from: Ra */
    public static String m86855Ra(String groupId, String uId, int isPraise, int type, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/praise/addOrCancelCirclePraise?", new String[]{"circleId", "uid", C33668q.f128740j, "type"}, new String[]{groupId, uId, String.valueOf(isPraise), String.valueOf(type)});
    }

    /* renamed from: S */
    public static String m86858S(String uuid, String puid, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/praise/cancelPraise?", new String[]{"uuid", "puid"}, new String[]{uuid, puid});
    }

    /* renamed from: S0 */
    public static String m86859S0() {
        return m87324x8("https://learn.chaoxing.com/apis/persongroup/deleteUserFromPersonGroup?");
    }

    /* renamed from: S1 */
    public static String m86860S1(String uid, String myUid) {
        return m86604A8(C2986a.f3179e + "apis/circle/getUserJoinCircles?", new String[]{"uid", "myUid"}, new String[]{uid, myUid});
    }

    /* renamed from: S2 */
    public static String m86861S2() {
        return C2986a.f3175a + "api/newfle?";
    }

    /* renamed from: S3 */
    public static String m86862S3(String puid, String uuid, String bbsid) {
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/deleteTopicWithCheck?", new String[]{"puid", "uuid"}, new Object[]{puid, uuid});
    }

    /* renamed from: S4 */
    public static String m86863S4(String targetid, int utype) {
        return m86604A8("https://learn.chaoxing.com/apis/praise/getUserPraiseCntAndStatus?", new String[]{"type", "targetid", "utype"}, new String[]{"1", targetid, String.valueOf(utype)});
    }

    /* renamed from: S6 */
    public static String m86865S6(String uid, String puid, String rights) {
        return m86604A8("https://learn.chaoxing.com/apis/user/getUserRights?", new String[]{"uid", "puid", "rights"}, new String[]{uid, puid, rights});
    }

    /* renamed from: S7 */
    public static String m86866S7(String puid, int noticeId) {
        return m86604A8(C2986a.f3180f + "apis/notice/getSendNoticeParams?", new String[]{"puid", C33668q.f128738h}, new String[]{puid, noticeId + ""});
    }

    /* renamed from: S8 */
    public static String m86867S8(String puid, String fid, int pageSize, long offsetValue, String offsetAuxValue) {
        return m87055f9("https://structureyd.chaoxing.com/apis/log/getUnitDeptUserLogs?", new String[]{"puid", "fid", "pageSize", "offsetValue", "offsetAuxValue"}, new String[]{puid, fid, pageSize + "", offsetValue + "", offsetAuxValue}, true);
    }

    /* renamed from: S9 */
    public static String m86868S9(String uid, String puid) {
        return m87040e9("https://learn.chaoxing.com/v2apis/friend/isFollower?", new String[]{"followedUid", "followedPuid"}, new String[]{uid, puid});
    }

    /* renamed from: Sa */
    public static String m86869Sa(String puid, String reply_uuid, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/praise/addReplyPraise?", new String[]{"puid", "uuid", "bbsid"}, new String[]{puid, reply_uuid + "", bbsid});
    }

    /* renamed from: Sb */
    public static String m86870Sb(String circleId, String uid, String uids, int set) {
        return m86604A8(C2989d.m4505b().m4506a(circleId) + "apis/cmem/setManager?", new String[]{"circleId", "uid", "uids", "manager"}, new String[]{circleId, uid, uids, set + ""});
    }

    /* renamed from: Sc */
    public static String m86871Sc() {
        return C40267b.f146614d + "teachingClassManage/updateClassFiled";
    }

    /* renamed from: T */
    public static String m86872T() {
        return "https://yz4.chaoxing.com/selfBuiltProject/cancleTopsign";
    }

    /* renamed from: T1 */
    public static String m86874T1(String myPuid, String hisPuid, int type, int page, int pagesize) {
        return m86604A8(C2986a.f3179e + "apis/circle/getUserJoinCircles?", new String[]{"myPuid", "puid", "type", "page", "pageSize"}, new String[]{myPuid + "", hisPuid + "", type + "", page + "", pagesize + ""});
    }

    /* renamed from: T2 */
    public static String m86875T2(String objectid) {
        return C2986a.f3175a + "belonger/" + objectid;
    }

    /* renamed from: T4 */
    public static String m86877T4() {
        return "https://x.chaoxing.com/apis/resControl/imageMove";
    }

    /* renamed from: T5 */
    public static String m86878T5(int puid, int maxW, int mems_magnitude, String kw2, int page, int pageSize) {
        return m86604A8(C2986a.f3179e + "apis/circle/myManageCircle?", new String[]{"puid", "maxW", "mems_magnitude", "kw", "page", "pageSize"}, new String[]{puid + "", maxW + "", mems_magnitude + "", kw2, page + "", pageSize + ""});
    }

    /* renamed from: T6 */
    public static String m86879T6() {
        return "https://learn.chaoxing.com/v2apis/user/getUser4C?" + C26119y.m106907X();
    }

    /* renamed from: T9 */
    public static String m86882T9(String friendUid, String friendPuid) {
        return m86604A8("https://learn.chaoxing.com/apis/friend/isFriend2C?", new String[]{"friendid", "friendPuid"}, new String[]{friendUid, friendPuid});
    }

    /* renamed from: Ta */
    public static String m86883Ta(String uuid, String puid, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/praise/addPraise?", new String[]{"uuid", "puid"}, new String[]{uuid, puid});
    }

    /* renamed from: Tb */
    public static String m86884Tb(String name, String newPwd, String oldPwd, int modify, String deviceUniqueCode, String fid) throws UnsupportedEncodingException {
        String str = Keys.KEY_21;
        String strM106886C = C26119y.m106886C(str, newPwd);
        if (modify == 0) {
            return String.format("https://passport2.chaoxing.com/api/renew-pwd?name=%s&newPwd=%s", name, strM106886C);
        }
        String strM106886C2 = C26119y.m106886C(str, oldPwd);
        try {
            deviceUniqueCode = URLEncoder.encode(deviceUniqueCode, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        String str2 = String.format(InterfaceC38997a.f142004e, name, strM106886C2, strM106886C, deviceUniqueCode);
        if (C26117w.m106865q(fid)) {
            return str2;
        }
        return str2 + "&schoolid=" + fid;
    }

    /* renamed from: U */
    public static String m86886U(String uid) {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/cancelSubscribe.jspx?", new String[]{"uid", "version"}, new String[]{uid, C26108n.f100229c});
    }

    /* renamed from: U0 */
    public static String m86887U0(String puid) {
        return m86604A8("https://special.chaoxing.com/apis/special/deleteChapterBookmarks?", new String[]{"uid", "op"}, new String[]{puid, "1"});
    }

    /* renamed from: U1 */
    public static String m86888U1(String puid, String type, String enc) {
        return "https://data-xxt.aichaoxing.com/analysis/tab?u=" + puid + "&m=" + type + "&enc=" + enc;
    }

    /* renamed from: U2 */
    public static String m86889U2(String uid, String tid, String dpath) {
        return "https://mobilelearn.chaoxing.com/cloudApi/fileList?uid=" + uid + "&tid=" + tid + "&dpath=" + dpath;
    }

    /* renamed from: U4 */
    public static String m86891U4() {
        return "https://x.chaoxing.com/apis/resControl/imageControlByGes";
    }

    /* renamed from: U6 */
    public static String m86893U6(String puid, String fid, int pageSize, long offsetValue, String offsetAuxValue) {
        return m87055f9("https://contactsyd.chaoxing.com/apis/dept/getUsersDepts?", new String[]{"puid", "fid", "pageSize", "offsetValue", "offsetAuxValue"}, new String[]{puid, fid, pageSize + "", offsetValue + "", offsetAuxValue}, true);
    }

    /* renamed from: U7 */
    public static String m86894U7(String puid, String circleId) {
        return m86604A8(C2986a.f3179e + "apis/circle/circleGroupChat3?", new String[]{"puid", "circleId", "autoJoin"}, new String[]{puid, circleId, "0"});
    }

    /* renamed from: Ua */
    public static String m86897Ua(long topicId, String lastValue, int pageSize, int order, int page, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/praise/getPraises2?", new String[]{"topicId", "lastValue", "pageSize", C21091c.f77346c, "page"}, new String[]{String.valueOf(topicId), lastValue, String.valueOf(pageSize), String.valueOf(order), "" + page});
    }

    /* renamed from: Ub */
    public static String m86898Ub(String puid, int limitTime) {
        return m86604A8(C2986a.f3178d + "apis/userprivacy/setActivityTimeLimit?", new String[]{"puid", "time"}, new String[]{puid, limitTime + ""});
    }

    /* renamed from: Uc */
    public static String m86899Uc(List<NameValuePair> params) {
        return m87339y8("https://lcyd.chaoxing.com/apis/comment/updateComment?", params);
    }

    /* renamed from: V0 */
    public static String m86901V0(String uId, int bookmarkId) {
        return m86604A8("https://special.chaoxing.com/apis/special/deleteChapterBookmarks?", new String[]{"uid", "mid"}, new String[]{uId, bookmarkId + ""});
    }

    /* renamed from: V1 */
    public static String m86902V1() {
        return "https://app.chaoxing.com/t";
    }

    /* renamed from: V2 */
    public static String m86903V2(String puid, String resId, String objectId, String token) {
        return String.format(C2986a.f3175a + "api/media/info?puid=%s&fleid=%s&objectid=%s&_token=%s", puid, resId, objectId, token);
    }

    /* renamed from: V4 */
    public static String m86905V4() {
        return "https://x.chaoxing.com/apis/resControl/imageRotate";
    }

    /* renamed from: V5 */
    public static String m86906V5(Context context, int type, String uids, String puids, int order, int pageSize, String kw2, String friendsGroupId, String circleFolderId, int maxW, String index_updateTime, String index_Id) {
        String str;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String str2 = C2986a.f3178d + "apis/activity/getNewestNote3?";
        String[] strArr = {"puid", "type", "uids", "puids", C21091c.f77346c, "pageSize", "kw", "friendsGroupId", "circleFolderId", "maxW", "index_updateTime", "index_Id"};
        String str3 = type + "";
        if (order == 0) {
            str = null;
        } else {
            str = order + "";
        }
        return m87055f9(str2, strArr, new String[]{puid, str3, uids, puids, str, pageSize + "", kw2, friendsGroupId, circleFolderId, maxW + "", index_updateTime, index_Id}, true);
    }

    /* renamed from: V6 */
    public static String m86907V6(String puid, String fid, int pageSize, long offsetValue, String offsetAuxValue) {
        return m87055f9("https://structureyd.chaoxing.com/apis/dept/getUsersDepts4Client?", new String[]{"puid", "fid", "pageSize", "offsetValue", "offsetAuxValue"}, new String[]{puid, fid, pageSize + "", offsetValue + "", offsetAuxValue}, true);
    }

    /* renamed from: V7 */
    public static String m86908V7(String uid, String friendId, int topSign) {
        return m86604A8("https://learn.chaoxing.com/apis/friend/updateFriendTopsign?", new String[]{"uid", "friend", "topsign"}, new String[]{uid, friendId, topSign + ""});
    }

    /* renamed from: Va */
    public static String m86911Va() {
        return "https://mobilelearn.chaoxing.com/active/publishActiveNotice?";
    }

    /* renamed from: Vb */
    public static String m86912Vb(int replyId, String puid) {
        return m86604A8(C2986a.f3180f + "apis/notice/replySetTop?", new String[]{C33668q.f128739i, "puid"}, new String[]{String.valueOf(replyId), puid});
    }

    /* renamed from: Vc */
    public static String m86913Vc(String puid, String replyUuid, String replyId, int maxW, String relationId) {
        String str = C2986a.f3177c + "apis/invitation/updateCommonReply?";
        String[] strArr = {"puid", "replyUuid", C33668q.f128739i, "maxW", C13436b.f46169f};
        String str2 = "";
        if (maxW != 0) {
            str2 = maxW + "";
        }
        return m87055f9(str, strArr, new String[]{puid, replyUuid, replyId, str2, relationId}, true);
    }

    /* renamed from: W0 */
    public static String m86915W0(String userId, String filePath) {
        return "https://mobilelearn.chaoxing.com/cloudApi/delFile?userId=" + userId + "&filePath=" + filePath;
    }

    /* renamed from: W1 */
    public static String m86916W1() {
        return "https://app.chaoxing.com";
    }

    /* renamed from: W3 */
    public static String m86918W3(String fid, String puid, String type, String pDepartment, String level, String mcode, int cpage, int pageSize) {
        return m87055f9("https://contactsyd.chaoxing.com/apis/dept/getDepts?", new String[]{"puid", "type", "fid", "pid", "level", "cpage", "pageSize", "open", C21097f.f77402m, "addHideUserTag"}, new String[]{puid, type, fid, pDepartment, level, "" + cpage, "" + pageSize, "2", mcode, "1"}, true);
    }

    /* renamed from: W4 */
    public static String m86919W4() {
        return "https://x.chaoxing.com/apis/resControl/imageZoom";
    }

    /* renamed from: W6 */
    public static String m86921W6() {
        return "https://mobilelearn.chaoxing.com/widget/teachingPlan/openScreenPpt";
    }

    /* renamed from: W7 */
    public static String m86922W7(String puid, String uid, String followedPuid, String followedUid, int topSign) {
        return m86604A8("https://learn.chaoxing.com/apis/friend/updateFollowTopsign?", new String[]{"puid", "uid", "followedPuid", "followedUid", "topsign"}, new String[]{puid, uid, followedPuid, followedUid, topSign + ""});
    }

    /* renamed from: W9 */
    public static String m86924W9() {
        return "https://home-yd.chaoxing.com/home/getcxHomePage?incode=resourcecenter";
    }

    /* renamed from: Wa */
    public static String m86925Wa(long folderId) {
        return m86604A8("https://apps.chaoxing.com/apis/circle/createCircle.jspx?", new String[]{"sourceFolderId"}, new String[]{folderId + ""});
    }

    /* renamed from: Wc */
    public static String m86927Wc(String puid, String replyUuid, String sid1, String productName, String extend, String notePartContent) {
        return m87055f9(C2986a.f3177c + "comm/apis/reply/updateCommonReply?", new String[]{"puid", "replyUuid", "sid1", "productName", "enc", "extend", "notePartContent"}, new String[]{puid, replyUuid, sid1, productName, C26104j.m106656b(sid1 + "A*1~Gq0L):_&8^e!@s"), extend, notePartContent}, true);
    }

    /* renamed from: X1 */
    public static String m86930X1(String circleId, String uid, int attention) {
        return m86604A8(C2989d.m4505b().m4506a(circleId) + "apis/cmem/attentionCircle?", new String[]{"circleId", "uid", "attention"}, new String[]{circleId, uid, attention + ""});
    }

    /* renamed from: X2 */
    public static String m86931X2() {
        return C2986a.f3175a + "upload/uploadfile?";
    }

    /* renamed from: X4 */
    public static String m86933X4() {
        return "https://passport2.chaoxing.com/v11/importcourse";
    }

    /* renamed from: X6 */
    public static String m86935X6(String uid, String puid, String schoolId, String productId, String token) {
        String upperCase = Build.MANUFACTURER;
        if (!C26117w.m106867s(upperCase)) {
            upperCase = upperCase.toUpperCase();
        }
        String str = upperCase;
        String str2 = C0112b.m561b() ? "BETA" : "RELEASE";
        return m87055f9("https://message.chaoxing.com/apis/pmsg/register?", new String[]{"uid", "puid", C33418b.c.f128060i, C10256w.f34819A, "m_token", "clientType", "mfrs", "editions"}, new String[]{uid, puid, schoolId, productId, token, "3", str, str2}, true);
    }

    /* renamed from: X7 */
    public static String m86936X7(String liveId) {
        return String.format("https://zhibo.chaoxing.com/" + liveId, new Object[0]);
    }

    /* renamed from: X8 */
    public static String m86937X8() {
        return m87324x8(C2986a.f3179e + "apis/topic_folder/updateTopicFolderSort?");
    }

    /* renamed from: X9 */
    public static String m86938X9() {
        return "https://live.chaoxing.com/liveTelecast";
    }

    /* renamed from: Xa */
    public static String m86939Xa() {
        return C40267b.f146614d + "work/phone/publishWorkAndCheck";
    }

    /* renamed from: Xb */
    public static String m86940Xb() {
        return m87324x8("https://learn.chaoxing.com/apis/friend/updateUserFollowAlias?");
    }

    /* renamed from: Xc */
    public static String m86941Xc(String id2, String name, int ignored) {
        return m87040e9("https://specie.chaoxing.com/apis/folder/updateFolder?", new String[]{"id", "name", C2965r.f3078k}, new String[]{id2, name, ignored + ""});
    }

    /* renamed from: Y2 */
    public static String m86945Y2() {
        return String.format(C2986a.f3175a + "api/token/uservalid", new Object[0]);
    }

    /* renamed from: Y4 */
    public static String m86947Y4() {
        return "https://homewh.chaoxing.com/home/tools/more?type=hudong";
    }

    /* renamed from: Y6 */
    public static String m86949Y6(String puid, String schoolId, String productId, String token) {
        String upperCase = Build.MANUFACTURER;
        if (!C26117w.m106867s(upperCase)) {
            upperCase = upperCase.toUpperCase();
        }
        String str = upperCase;
        String str2 = C0112b.m561b() ? "BETA" : "RELEASE";
        return m87055f9("https://message.chaoxing.com/apis/pmsg/registerUmeng?", new String[]{"puid", C33418b.c.f128060i, C10256w.f34819A, "m_token", "clientType", "mfrs", "editions"}, new String[]{puid, schoolId, productId, token, "3", str, str2}, true);
    }

    /* renamed from: Y7 */
    public static String m86950Y7(String cfid) {
        return m86604A8("https://yz4.chaoxing.com/selfBuiltProject/shareFolder?", new String[]{"cfid"}, new String[]{cfid});
    }

    /* renamed from: Y8 */
    public static String m86951Y8(List<NameValuePair> params) {
        return m87339y8("https://learn.chaoxing.com/apis/user/updateUser?", params);
    }

    /* renamed from: Y9 */
    public static String m86952Y9(String streamName) {
        return "https://zhibo.chaoxing.com/live/getCourseware?streamName=" + streamName;
    }

    /* renamed from: Yb */
    public static String m86954Yb(String uid, long code) {
        return m86604A8("https://learn.chaoxing.com/apis/user/updateUserRights?", new String[]{"uid", "code"}, new String[]{uid, code + ""});
    }

    /* renamed from: Yc */
    public static String m86955Yc() {
        return C40267b.f146614d + "mycourse/batchReOrder";
    }

    /* renamed from: Z */
    public static String m86956Z() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/checkClazzNameExists";
    }

    /* renamed from: Z1 */
    public static String m86958Z1(int isfollower, int topsign, int page, int pageSize) {
        return m87055f9("https://learn.chaoxing.com/v2apis/friend/getFollowers?", new String[]{"isfollower", "topsign", "page", "pageSize"}, new String[]{isfollower + "", topsign + "", page + "", pageSize + ""}, true);
    }

    /* renamed from: Z4 */
    public static String m86961Z4(String uid) {
        return m86604A8("https://apps.chaoxing.com/apis/right/getHomeConfigByUid.jspx?", new String[]{"uid"}, new String[]{uid});
    }

    /* renamed from: Z6 */
    public static String m86963Z6(String uid, String puid, String schoolId, String productId, String token) {
        return m87055f9("https://message.chaoxing.com/apis/pmsg/logoff?", new String[]{"uid", "puid", C33418b.c.f128060i, C10256w.f34819A, "m_token", "clientType"}, new String[]{uid, puid, schoolId, productId, token, "3"}, true);
    }

    /* renamed from: Z7 */
    public static String m86964Z7(String uid, String puid, int page, int pageSize) {
        return m86604A8(C2986a.f3178d + "apis/activity/dataActivity?", new String[]{"uid", "puid", "page", "pageSize"}, new String[]{uid, puid, String.valueOf(page), String.valueOf(pageSize)});
    }

    /* renamed from: Z8 */
    public static String m86965Z8(String appId, String puid) {
        return m86604A8("https://apps.chaoxing.com/apis/apk/apkInfos.jspx?", new String[]{"apkid", "puid"}, new String[]{appId, puid});
    }

    /* renamed from: Z9 */
    public static String m86966Z9(String puid) {
        return "https://apps.chaoxing.com/apis/mright/createRandomIncode.jspx?codeType=LIVE&srcVal=" + puid;
    }

    /* renamed from: Za */
    public static String m86967Za(String puid, String circleId) {
        return m86604A8(C2989d.m4505b().m4506a(circleId) + "apis/cmem/quitCircle2Creater?", new String[]{"puid", "circleId"}, new String[]{puid, circleId});
    }

    /* renamed from: Zb */
    public static String m86968Zb(String uid, long replyId, int top2, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/invitation/replySetTop?", new String[]{"uid", C33668q.f128739i, "top", "bbsid"}, new String[]{uid, String.valueOf(replyId), String.valueOf(top2), bbsid});
    }

    /* renamed from: a */
    public static String m86970a(List<NameValuePair> params) {
        return m87339y8("https://lcyd.chaoxing.com/apis/comment/addComment?", params);
    }

    /* renamed from: a1 */
    public static String m86972a1(String courseId, String teacherId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/deleteAssistantOrTeacher2?courseId=%s&teacherId=%s", courseId, teacherId);
    }

    /* renamed from: a3 */
    public static String m86974a3(String url, int pageSize, int page, String mark, String name, String title) {
        return m87055f9(url, new String[]{"pageSize", "page", "mark", "name", "title"}, new String[]{pageSize + "", page + "", mark, name, title}, true);
    }

    /* renamed from: a4 */
    public static String m86975a4(String puId, String type, String department, String pname, String mcode, String fid, String cpage, String pageSize, String offsetValue, String offsetAuxValue) {
        return m87055f9("https://contactsyd.chaoxing.com/apis/roster/getUsers?", new String[]{"type", "fid", C35198l.f133005g, "name", "puid", "cpage", "pageSize", C21097f.f77402m, "offsetValue", "offsetAuxValue"}, new String[]{type, fid + "", department, pname, puId, cpage, pageSize, mcode, offsetValue, offsetAuxValue}, true);
    }

    /* renamed from: a5 */
    public static String m86976a5(String id2, String courseid) {
        return m86604A8(C40267b.f146614d + "gas/knowledge?", new String[]{"id", "courseid", "fields"}, new String[]{id2 + "", courseid + "", "id,name,card.fields(id,description,title,cardorder)"});
    }

    /* renamed from: a7 */
    public static String m86978a7(String puid, String schoolId, String productId, String token) {
        return m87055f9("https://message.chaoxing.com/apis/pmsg/logoffUmeng?", new String[]{"puid", C33418b.c.f128060i, C10256w.f34819A, "m_token"}, new String[]{puid, schoolId, productId, token}, true);
    }

    /* renamed from: a8 */
    public static String m86979a8(String puid, String psuids, int status) {
        return m86604A8(C2986a.f3178d + "apis/user/updateShieldingUser?", new String[]{"puid", "psuids", "status"}, new String[]{puid, psuids, status + ""});
    }

    /* renamed from: a9 */
    public static String m86980a9(String uid) {
        return m86604A8("https://learn.chaoxing.com/apis/user/uploadhead?", new String[]{"uid"}, new String[]{uid});
    }

    /* renamed from: aa */
    public static String m86981aa() {
        return "https://live.chaoxing.com/front/mobile/zhibo/images/logo.png";
    }

    /* renamed from: ac */
    public static String m86983ac(String circleId, String uId, int showActivity) {
        return m86604A8(C2986a.f3179e + "apis/cmem/showCircleActivity?", new String[]{"circleId", "uid", "showActivity"}, new String[]{circleId, uId, showActivity + ""});
    }

    /* renamed from: b */
    public static String m86985b() {
        return m87324x8("https://commendyd.chaoxing.com/apis/commend/addCommend?");
    }

    /* renamed from: b1 */
    public static String m86987b1() {
        return C40267b.f146614d + "mycourse/batchDelete";
    }

    /* renamed from: b4 */
    public static String m86990b4(String puId, String type, String department, String pname, String mcode, String fid, String cpage, String pageSize, String offsetValue, String offsetAuxValue) {
        return m87055f9("https://structureyd.chaoxing.com/apis/roster/getUsers4Client?", new String[]{"type", "fid", C35198l.f133005g, "name", "puid", "cpage", "pageSize", C21097f.f77402m, "offsetValue", "offsetAuxValue"}, new String[]{type, fid + "", department, pname, puId, cpage, pageSize, mcode, offsetValue, offsetAuxValue}, true);
    }

    /* renamed from: b5 */
    public static String m86991b5(String clazzid, int offset) {
        return m87055f9(C40267b.f146614d + "courseapi/msg-list?", new String[]{"clazzid", ConfigurationName.CELLINFO_LIMIT, "offset"}, new String[]{clazzid, "20", offset + ""}, false);
    }

    /* renamed from: b7 */
    public static String m86993b7(String uid) {
        return m86604A8("https://learn.chaoxing.com/apis/service/quitGridCode?", new String[]{"uid"}, new String[]{uid});
    }

    /* renamed from: b9 */
    public static String m86995b9(String cid) {
        return m87040e9(C2986a.f3177c + "apis/note_note/uploadNote?", new String[]{"cid"}, new String[]{cid});
    }

    /* renamed from: ba */
    public static String m86996ba() {
        return "https://live.chaoxing.com/liveAPI/getOneOrMoreLiveStatusNew";
    }

    /* renamed from: bc */
    public static String m86998bc() {
        return m87324x8("https://resource.chaoxing.com/apis/cloud/updateNorder.jspx?");
    }

    /* renamed from: c2 */
    public static String m87003c2() {
        return InterfaceC24071h.f90660e;
    }

    /* renamed from: c3 */
    public static String m87004c3() {
        return "https://homewh.chaoxing.com/home/tools/more/v2";
    }

    /* renamed from: c5 */
    public static String m87006c5() {
        return "https://app-1.chaoxing.com/app1/index";
    }

    /* renamed from: c6 */
    public static String m87007c6(String keyword, int pageSize, int page, String relationId, int maxW, String type, String puid, String cpuid, String tags) {
        return m87055f9("https://commendyd.chaoxing.com/apis/commend/queryCommend?", new String[]{"keyword", "pageSize", "page", C13436b.f46169f, "maxW", "type", "puid", C13436b.f46174k, "tags"}, new String[]{keyword, pageSize + "", page + "", relationId, maxW + "", type, puid, cpuid, tags}, true);
    }

    /* renamed from: c9 */
    public static String m87010c9() {
        return C2986a.f3177c + "apis/note_note/uploadNote?";
    }

    /* renamed from: ca */
    public static String m87011ca() {
        return "https://live.chaoxing.com/liveAPI/getNewLiveStatusList";
    }

    /* renamed from: d2 */
    public static String m87018d2(String puid, String uuids, String score, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/score/addReplyScoreBatch?", new String[]{"puid", "uuids", C33688c.d.f128924q, "bbsid"}, new String[]{puid, uuids, score, bbsid});
    }

    /* renamed from: d3 */
    public static String m87019d3(String codeId, int page, int pageSize) {
        return m86604A8("https://learn.chaoxing.com/apis/contact/getContactMembers?", new String[]{"id", "cpage", "pageSize"}, new String[]{codeId, page + "", pageSize + ""});
    }

    /* renamed from: d4 */
    public static String m87020d4(String activeId) {
        return m86604A8("https://mobilelearn.chaoxing.com/widget/active/getActiveInfo?", new String[]{"id"}, new String[]{activeId + ""});
    }

    /* renamed from: d7 */
    public static String m87023d7() {
        return "https://rec.chaoxing.com/static/readreport";
    }

    /* renamed from: d8 */
    public static String m87024d8() {
        return C40267b.f146614d + "phone/api/haveElectiveCourse?view=json";
    }

    /* renamed from: d9 */
    public static String m87025d9(String weixinUrl) throws UnsupportedEncodingException {
        try {
            weixinUrl = URLEncoder.encode(weixinUrl, "UTF-8");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return String.format("https://mobilewx.chaoxing.com/widget/weixin/formatWeixinQrcode?wxQrcodeValue=%s", weixinUrl);
    }

    /* renamed from: da */
    public static String m87026da(long cfid) {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/getSourcesByUid.jspx?", new String[]{"cfid", "version"}, new String[]{cfid + "", C26108n.f100229c});
    }

    /* renamed from: dc */
    public static String m87028dc() {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/moveSubscribeOrder.jspx?", new String[]{"version"}, new String[]{C26108n.f100229c});
    }

    /* renamed from: e0 */
    public static String m87031e0(String mcode) {
        if (mcode == null) {
            mcode = "";
        }
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/getAppCataInfo.jspx?", new String[]{C21097f.f77402m}, new String[]{mcode});
    }

    /* renamed from: e2 */
    public static String m87033e2(Context context, String aid) {
        return m87354z8("https://apps.chaoxing.com/apis/app/bindApp.jspx?", new String[]{C10256w.f34819A, "aid", "uid"}, new Object[]{Integer.valueOf(C26108n.f100227a), aid, AccountManager.m97946E().m97969F().getUid()});
    }

    /* renamed from: e4 */
    public static String m87035e4(long folderId, String folderName, int shareType, Context context) {
        return m87065g4(new String[]{"cfid", "cfname", "uid", "shareType", "version"}, new String[]{folderId + "", folderName, AccountManager.m97946E().m97969F().getUid(), shareType + "", C26108n.f100229c});
    }

    /* renamed from: e7 */
    public static String m87038e7(String uid, String key, String cataid) {
        return m86604A8("https://apps.chaoxing.com/apis/log/getUserOperLogSection.jspx?", new String[]{"uid", "key", "cataid"}, new String[]{uid, key, cataid});
    }

    /* renamed from: e8 */
    public static String m87039e8(String uid, String friendPuid) {
        return m87055f9("https://learn.chaoxing.com/apis/friend/isFriend2C?", new String[]{"friendid", "friendPuid", "vs"}, new String[]{uid, friendPuid, "1"}, true);
    }

    /* renamed from: ec */
    public static String m87043ec() {
        return "https://yz4.chaoxing.com/selfBuiltProject/backSort";
    }

    /* renamed from: f */
    public static String m87045f() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/addClsMultiMember";
    }

    /* renamed from: f0 */
    public static String m87046f0(String updateTime) {
        if (updateTime == null) {
            updateTime = "";
        }
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/getSubscribeIncrement.jspx?", new String[]{"updateTime"}, new String[]{updateTime});
    }

    /* renamed from: f1 */
    public static String m87047f1() {
        return m87324x8("https://resource.chaoxing.com/apis/cloud/deleteRecs.jspx?");
    }

    /* renamed from: f4 */
    public static String m87050f4(long folderId, String folderName, Context context) {
        return m87065g4(new String[]{"cfid", "cfname", "uid", "version"}, new String[]{folderId + "", folderName, AccountManager.m97946E().m97969F().getUid(), C26108n.f100229c});
    }

    /* renamed from: f8 */
    public static String m87054f8() {
        return m87324x8("https://learn.chaoxing.com/apis/service/appConfig?");
    }

    /* renamed from: f9 */
    public static String m87055f9(String url, String[] names, String[] values, boolean useToken) {
        if (useToken) {
            return m86604A8(url, names, values);
        }
        if (names == null || names.length == 0) {
            return url;
        }
        StringBuilder sb2 = new StringBuilder(url);
        for (int i11 = 0; i11 < names.length; i11++) {
            String str = values[i11];
            if (str == null) {
                str = "";
            }
            sb2.append(names[i11]);
            sb2.append("=");
            sb2.append(str);
            if (i11 < names.length - 1) {
                sb2.append("&");
            }
        }
        return sb2.toString();
    }

    /* renamed from: fa */
    public static String m87056fa() {
        return C40267b.f146614d + "mycourse/batchMove";
    }

    /* renamed from: fb */
    public static String m87057fb(String puid) {
        return m86604A8(C2986a.f3179e + "apis/circle/getCircleList?", new String[]{"puid", "categoryId", "page", "pageSize"}, new String[]{puid, "1", "1", MessageService.MSG_DB_COMPLETE});
    }

    /* renamed from: fc */
    public static String m87058fc() {
        return m87324x8("https://mobilelearn.chaoxing.com/newdiscuss/savebegindiscussForCli?");
    }

    /* renamed from: fd */
    public static String m87059fd() {
        return m87324x8(C2986a.f3179e + "apis/circle/updateCircle?");
    }

    /* renamed from: g */
    public static String m87060g() {
        return "https://fystat1.fy.chaoxing.com/teachClass/addClsMultiMember";
    }

    /* renamed from: g1 */
    public static String m87062g1(int sourceType, String sourceId, String resourceIds, int deleteMode) {
        return m87055f9("https://resource.chaoxing.com/apis/cloud/deleteRecs.jspx?", new String[]{"ownertype", "ownerId", "recIds", "type"}, new String[]{sourceType + "", sourceId, resourceIds, deleteMode + ""}, true);
    }

    /* renamed from: g2 */
    public static String m87063g2(String uid) {
        return String.format("https://passport2.chaoxing.com/api/boolean-modified?name=%s&enc=%s", uid, C26104j.m106658d(uid + Keys.KEY_20));
    }

    /* renamed from: g4 */
    public static String m87065g4(String[] paramName, String[] paramVal) {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/updateCustomFolder.jspx?", paramName, paramVal);
    }

    @Deprecated
    /* renamed from: g7 */
    public static String m87068g7(String puid, int pageSize) {
        return m86604A8(C2986a.f3179e + "/apis/circle/recomCircleList2?", new String[]{"puid"}, new String[]{puid});
    }

    /* renamed from: g8 */
    public static String m87069g8() {
        return "https://live.chaoxing.com/taskpagelive/newliveForCli";
    }

    /* renamed from: g9 */
    public static String m87070g9() {
        return "https://learn.chaoxing.com/apis/user/getUser4CByEmailOrPhone?";
    }

    /* renamed from: ga */
    public static String m87071ga(String uid, String groupId, long folderId) {
        return m86604A8(C2986a.f3179e + "apis/circle_folder/addCircleToFolder?", new String[]{"uid", "circleId", "folderId"}, new String[]{uid, groupId, String.valueOf(folderId)});
    }

    /* renamed from: gb */
    public static String m87072gb(String uId, int maxW, int page, int pageSize) {
        return m86604A8(C2986a.f3179e + "apis/circle/recomCircleList?", new String[]{"uid", "maxW", "page", "pageSize"}, new String[]{uId, maxW + "", page + "", pageSize + ""});
    }

    /* renamed from: gc */
    public static String m87073gc() {
        return "https://yz4.chaoxing.com/selfBuiltProject/topsign";
    }

    /* renamed from: h */
    public static String m87075h() {
        return m87324x8(C2986a.f3179e + "apis/cmem/addCmems2?");
    }

    /* renamed from: h0 */
    public static String m87076h0(String uId, int page, int pageSize) {
        return m86604A8("https://apps.chaoxing.com/apis/log/getUserOperLogs.jspx?", new String[]{"uid", "page", "pageSize"}, new String[]{uId, page + "", pageSize + ""});
    }

    /* renamed from: h1 */
    public static String m87077h1(int sourceType, String sourceId, String folderIds, int deleteMode) {
        return m87055f9("https://resource.chaoxing.com/apis/cloud/deleteRecs.jspx?", new String[]{"ownertype", "ownerId", "folderIds", "type"}, new String[]{sourceType + "", sourceId, folderIds, deleteMode + ""}, true);
    }

    /* renamed from: h3 */
    public static String m87079h3() {
        return C2986a.f3175a + "api/crc2fle";
    }

    /* renamed from: h4 */
    public static String m87080h4(List<NameValuePair> pairParams, String bbsid) {
        return m87339y8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/updateTopic?", pairParams);
    }

    /* renamed from: h6 */
    public static String m87082h6() {
        return m87324x8("https://mobilelearn.chaoxing.com/ppt/jx/gettext?");
    }

    /* renamed from: h7 */
    public static String m87083h7(int page, int pageSize, int refresh, int cpid, long lastTime) {
        return m87354z8("https://apps.chaoxing.com/apis/app/recommendRes.jspx?", new String[]{"cpid", "page", "pageSize", C4504d.f9769w, "lastRequestTime", "version"}, new Object[]{Integer.valueOf(cpid), Integer.valueOf(page), Integer.valueOf(pageSize), Integer.valueOf(refresh), Long.valueOf(lastTime), C26108n.f100229c});
    }

    /* renamed from: h8 */
    public static String m87084h8(String uid, String key, String cataId, long cfid) {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/stickSubscribe.jspx?", new String[]{"uid", "key", "cataid", "cfid"}, new String[]{uid, key, cataId, cfid + ""});
    }

    /* renamed from: h9 */
    public static String m87085h9(String classId, String courseId, String contact) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/fetchStuDetail?ut=t&classId=%s&courseId=%s&loginName=%s", classId, courseId, contact);
    }

    /* renamed from: ha */
    public static String m87086ha() {
        return m87324x8("https://resource.chaoxing.com/apis/cloud/moveRecs.jspx?");
    }

    /* renamed from: hd */
    public static String m87089hd(String uid, String foldersId) {
        return m86604A8(C2986a.f3179e + "apis/circle_folder/updateCircleFolderOrder?", new String[]{"uid", "folderId"}, new String[]{uid, foldersId});
    }

    /* renamed from: i2 */
    public static String m87093i2(String uid, String puid) {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/isExistsSharedSubscribe.jspx?", new String[]{"uid", "puid"}, new String[]{uid, puid});
    }

    /* renamed from: i3 */
    public static String m87094i3(String domain) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        return domain + "api/crc2fle";
    }

    /* renamed from: i4 */
    public static String m87095i4(int currentShowMode) {
        return String.format(C40267b.f146614d + "mycourse/getmyfiledcourse?rss=1&partCoruse=%d", Integer.valueOf(currentShowMode));
    }

    /* renamed from: i6 */
    public static String m87097i6(String url) {
        return m87040e9("https://sharewh.chaoxing.com/apis/parse/parsePage?", new String[]{"url"}, new String[]{url + ""});
    }

    /* renamed from: ia */
    public static String m87101ia() {
        return "https://yz4.chaoxing.com/selfBuiltProject/batchMove";
    }

    /* renamed from: ib */
    public static String m87102ib(String courseId) {
        return m86604A8("https://special.chaoxing.com/apis/special/getSpecial?", new String[]{"courseId", "fields", "version"}, new String[]{courseId, "mooc_courseId,subCount", "1"});
    }

    /* renamed from: id */
    public static String m87104id(List<NameValuePair> params, String bbsid) {
        return m87339y8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircle?", params);
    }

    /* renamed from: j4 */
    public static String m87110j4(int type, String courseId, int handle, long catalogId) {
        return String.format(C40267b.f146614d + "mycourse/reLeftSlip?type=%d&courseId=%s&handle=%s&catalogId=%d", Integer.valueOf(type), courseId, Integer.valueOf(handle), Long.valueOf(catalogId));
    }

    /* renamed from: j8 */
    public static String m87114j8(String owner, String cataid, String key, long cfid, int source) {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/addSubscribe.jspx?", new String[]{"uid", "cataid", "key", "cfid", "source", "version"}, new String[]{owner, cataid, key, cfid + "", source + "", C26108n.f100229c});
    }

    /* renamed from: jb */
    public static String m87117jb(int page, int size) {
        return String.format("https://home-yd.chaoxing.com/apis/data/getIdxSourceVoByPoolId?poolId=tuijian&incode=000000&page=%s&pageSize=%s", page + "", size + "");
    }

    /* renamed from: k2 */
    public static String m87123k2(String uid, String key, String cataId, long cfid) {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/cancelStickSubscribe.jspx?", new String[]{"uid", "key", "cataid", "cfid"}, new String[]{uid, key, cataId, cfid + ""});
    }

    /* renamed from: k4 */
    public static String m87125k4() {
        return "https://ke.chaoxing.com/api/xxt/iCourseList";
    }

    /* renamed from: k5 */
    public static String m87126k5(String access_token, String expires_in, String refresh_token, String fid, String openid1, String refer, String enc, String unionid) {
        return m86762L1("https://passport2-api.chaoxing.com/oauth2/qq/openid?access_token=%s&expires_in=%s&refresh_token=%s&fid=%s&openid1=%s&refer=%s&enc=%s&version=1&unionid=%s", access_token, expires_in, refresh_token, fid, openid1, refer, enc, unionid);
    }

    /* renamed from: k7 */
    public static String m87128k7(String puid, String uuid, String bbsid) {
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/addTopicWithCheck?", new String[]{"puid", "uuid", "bbsid"}, new Object[]{puid, uuid, bbsid});
    }

    /* renamed from: k9 */
    public static String m87130k9(String puid) {
        return m86604A8("https://statisticyd.chaoxing.com/apis/statistic/getUserStatistic?", new String[]{"puid"}, new String[]{puid});
    }

    /* renamed from: ka */
    public static String m87131ka(String uid, String uuid, String folderId, String bbsid) {
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/topic_folder/addTopicToFolder?", new String[]{"puid", "uuid", "folderId"}, new Object[]{uid, uuid, folderId});
    }

    /* renamed from: kb */
    public static String m87132kb(String id2, int flag) {
        return m86604A8("https://money.chaoxing.com/redpacket/split?", new String[]{"id", "flag"}, new String[]{id2, flag + ""});
    }

    /* renamed from: l0 */
    public static String m87136l0(String owner, String groupName, String deptid, String invite, String chatLogo, String desc) {
        return m87055f9("https://learn.chaoxing.com/apis/dept/creatCustomDeptChatGroups?", new String[]{"owner", "groupname", "public", "maxusers", "approval", C35198l.f133005g, C10256w.f34845x, "chatLogo", SocialConstants.PARAM_APP_DESC}, new String[]{owner, groupName, C40111a.f146200j, "2000", "false", deptid, invite, chatLogo, desc}, true);
    }

    /* renamed from: l1 */
    public static String m87137l1(int noticeId, int replyId, String puid) {
        return m86604A8(C2986a.f3180f + "apis/notice/replyDelete?", new String[]{C33668q.f128738h, C33668q.f128739i, "puid"}, new String[]{String.valueOf(noticeId), String.valueOf(replyId), puid});
    }

    /* renamed from: l2 */
    public static String m87138l2(String uid, String key, String cataId) {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/cancelSubscribe.jspx?", new String[]{"uid", "key", "cataid", "version"}, new String[]{uid, key, cataId, C26108n.f100229c});
    }

    /* renamed from: l3 */
    public static String m87139l3() {
        return "https://passport2-api.chaoxing.com/v11/importcourse?trust=true";
    }

    /* renamed from: l4 */
    public static String m87140l4() {
        return C40267b.f146614d + "visit/phone/isOpenFace";
    }

    /* renamed from: l8 */
    public static String m87144l8() {
        return m86604A8("https://apps.chaoxing.com/apis/app/getSubscribeApp.jspx?", new String[]{"version"}, new String[]{C26108n.f100229c});
    }

    /* renamed from: l9 */
    public static String m87145l9(int type) {
        return m87040e9("https://learn.chaoxing.com/apis/user/getUserStatus?", new String[]{"us"}, new String[]{type + ""});
    }

    /* renamed from: la */
    public static String m87146la() {
        return "https://mobile3.chaoxing.com/newmobile/getCourses";
    }

    /* renamed from: lb */
    public static String m87147lb() {
        return m87324x8("https://money.chaoxing.com/apis/packet/packetSend?");
    }

    /* renamed from: lc */
    public static String m87148lc() {
        return m87324x8("https://resource.chaoxing.com/apis/cloud/insertRecs.jspx?");
    }

    /* renamed from: m0 */
    public static String m87151m0(String deptid, String name) {
        return m87055f9("https://learn.chaoxing.com/apis/dept/creatDeptCircle?", new String[]{C35198l.f133005g, "name"}, new String[]{deptid, name}, true);
    }

    /* renamed from: m1 */
    public static String m87152m1(String puid, String msgid) {
        return m86604A8("https://specie.chaoxing.com/apis/message/delMessageNews?", new String[]{"puid", "id"}, new String[]{puid, msgid});
    }

    /* renamed from: m2 */
    public static String m87153m2() {
        return C2986a.f3175a + "upload?";
    }

    /* renamed from: m4 */
    public static String m87155m4() {
        return "https://mobilelearn.chaoxing.com/notice/sendNotice";
    }

    /* renamed from: m5 */
    public static String m87156m5(String username, String password, int ptype) throws UnsupportedEncodingException {
        try {
            username = URLEncoder.encode(username, "utf-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        String strM106929j0 = C26119y.m106929j0(password);
        if (C26117w.m106865q(strM106929j0)) {
            strM106929j0 = "";
        }
        return m86762L1("https://sso.chaoxing.com/apis/login/userLogin.do?username=%s&password=%s&encrypted=0&ptype=%s", username, strM106929j0, Integer.valueOf(ptype));
    }

    /* renamed from: m7 */
    public static String m87158m7(String puid, String bbsid, String lastValue, int pageSize) {
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/invitation/getReplyCheckListWithPoff?", new String[]{"puid", "bbsid", "lastValue", "pageSize"}, new Object[]{puid, bbsid, lastValue, Integer.valueOf(pageSize)});
    }

    /* renamed from: ma */
    public static String m87161ma() {
        return "https://creditbank.chaoxing.com/mobile/course/kecheng";
    }

    /* renamed from: mb */
    public static String m87162mb(String id2) {
        return m86604A8("https://money.chaoxing.com/apis/packet/packetStatus?", new String[]{"id"}, new String[]{id2});
    }

    /* renamed from: mc */
    public static String m87163mc(String classIds) {
        return m86604A8("https://apps.chaoxing.com/apis/facade/subsStuCourseBatch.jspx?", new String[]{"keys"}, new String[]{classIds});
    }

    /* renamed from: n */
    public static String m87165n() {
        return m87324x8("https://learn.chaoxing.com/apis/persongroup/addUser2PersonGroupV2?");
    }

    /* renamed from: n0 */
    public static String m87166n0(String owner, String groupName, String deptid, String invite, String chatLogo) {
        return m87055f9("https://learn.chaoxing.com/apis/dept/creatUnitDeptChatGroups?", new String[]{"owner", "groupname", "public", "maxusers", "approval", C35198l.f133005g, C10256w.f34845x, "chatLogo", SocialConstants.PARAM_APP_DESC}, new String[]{owner, groupName, C40111a.f146200j, "2000", "false", deptid, invite, chatLogo, ""}, true);
    }

    /* renamed from: n1 */
    public static String m87167n1(long topicId, long replyId, String uid, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/invitation/deleteReply?", new String[]{"topicId", C33668q.f128739i, "uid"}, new String[]{String.valueOf(topicId), String.valueOf(replyId), uid});
    }

    /* renamed from: n2 */
    public static String m87168n2(String domain) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        return domain + "upload?";
    }

    /* renamed from: n4 */
    public static String m87170n4(String token, String path) {
        return "http://cloud.ananas.chaoxing.com/status?token=" + token + "&d=" + path;
    }

    /* renamed from: n6 */
    public static String m87172n6(String puid) {
        return m86604A8(C2986a.f3178d + "apis/userprivacy/getActivityTimeLimit?", new String[]{"puid"}, new String[]{puid});
    }

    /* renamed from: n7 */
    public static String m87173n7(String puid, String bbsid, String lastValue, String kw2, int pageSize) {
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/invitation/getReplyCheckListWithPoff2?", new String[]{"puid", "bbsid", "lastValue", "kw", "pageSize"}, new Object[]{puid, bbsid, lastValue, kw2, Integer.valueOf(pageSize)});
    }

    /* renamed from: n9 */
    public static String m87175n9(String account, int accountstyle, String countryCode) throws NoSuchAlgorithmException {
        String strM106658d = C26104j.m106658d(account + Keys.KEY_23);
        if (C26117w.m106865q(countryCode)) {
            return m86604A8("https://learn.chaoxing.com/apis/user/sendRandomPwd4Update?", new String[]{"account", "enc", "accountstyle"}, new String[]{account, strM106658d, accountstyle + ""});
        }
        return m86604A8("https://learn.chaoxing.com/apis/user/sendRandomPwd4Update?", new String[]{"account", "enc", "accountstyle", "countrycode"}, new String[]{account, strM106658d, accountstyle + "", countryCode});
    }

    /* renamed from: na */
    public static String m87176na(String mCode) {
        return String.format(C40267b.f146614d + "mycourse/backclazzdata?view=json&getTchClazzType=1&mcode=%s", "");
    }

    /* renamed from: nb */
    public static String m87177nb(String uuid, String puId, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/choiceCancel?", new String[]{"uuid", "puid"}, new String[]{uuid + "", puId + ""});
    }

    /* renamed from: nc */
    public static String m87178nc() {
        return m87324x8("https://apps.chaoxing.com/apis/subscribe/addSpecialSubscribe.jspx?");
    }

    /* renamed from: nd */
    public static String m87179nd(List<NameValuePair> params) {
        return m87339y8(C2986a.f3179e + "apis/circle/updateCircle?", params);
    }

    /* renamed from: o0 */
    public static String m87181o0(String owner, String vs2) {
        return m87055f9("https://learn.chaoxing.com/apis/im/creatChatGroups?", new String[]{"owner", "groupname", SocialConstants.PARAM_APP_DESC, "public", "maxusers", "approval", "vs"}, new String[]{owner, null, "", C40111a.f146200j, "2000", "false", vs2}, true);
    }

    /* renamed from: o1 */
    public static String m87182o1(String puid, String uuid, String bbsid) {
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/invitation/deleteReplyWithCheck?", new String[]{"puid", "uuid", "bbsid"}, new Object[]{puid, uuid, bbsid});
    }

    /* renamed from: o3 */
    public static String m87184o3() {
        return String.format(C40267b.f146614d + "phone/courses", new Object[0]);
    }

    /* renamed from: o4 */
    public static String m87185o4() {
        return "https://mobilelearn.chaoxing.com/ppt/activeAPI/personalActiveLibraryV2?";
    }

    /* renamed from: o7 */
    public static String m87188o7(String puid) {
        return m86604A8("https://specie.chaoxing.com/apis/message/getUnreadPraiseCount?", new String[]{"puid"}, new String[]{puid});
    }

    /* renamed from: o9 */
    public static String m87190o9(List<NameValuePair> params) {
        return m87339y8("https://apps.chaoxing.com/apis/right/verifyIncode.jspx?", params);
    }

    /* renamed from: oa */
    public static String m87191oa(String puid, int maxW) {
        return m86604A8(C2986a.f3179e + "apis/circle/myJoinCircles?", new String[]{"puid", "maxW"}, new String[]{puid, maxW + ""});
    }

    /* renamed from: ob */
    public static String m87192ob(String puid, String relationId, String beRepliedUuid, int maxW, String uuid) {
        String str = C2986a.f3177c + "apis/invitation/addCommonReply?";
        String[] strArr = {"puid", C13436b.f46169f, "beRepliedUuid", "maxW", "uuid"};
        String str2 = "";
        if (maxW != 0) {
            str2 = maxW + "";
        }
        return m87055f9(str, strArr, new String[]{puid, relationId, beRepliedUuid, str2, uuid}, true);
    }

    /* renamed from: oc */
    public static String m87193oc() {
        return m87324x8("https://apps.chaoxing.com/apis/subscribe/addSubscribe.jspx?");
    }

    /* renamed from: p5 */
    public static String m87201p5(String puid, String resId, String score, String bbsid) {
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/score/topicReplyScoreIn?", new String[]{"puid", C33668q.f128739i, C33688c.d.f128924q, "bbsid"}, new Object[]{puid, resId, score, bbsid});
    }

    /* renamed from: p7 */
    public static String m87203p7(String puid, String noticeId, int replyId, String from) {
        return m86604A8(C2986a.f3180f + "apis/notice/getReplyPageNumber?", new String[]{"puid", C33668q.f128738h, C33668q.f128739i, "from"}, new String[]{puid, noticeId, replyId + "", from});
    }

    /* renamed from: p8 */
    public static String m87204p8(int page, int pageSize, int praiseStatus) {
        return m86604A8("https://learn.chaoxing.com/apis/user/getUserTalents?", new String[]{"page", "pageSize", "praiseStatus"}, new String[]{String.valueOf(page), String.valueOf(pageSize), String.valueOf(praiseStatus)});
    }

    /* renamed from: p9 */
    public static String m87205p9(List<NameValuePair> params) {
        return "https://learn.chaoxing.com/apis/user/userLogin4Third?" + C26119y.m106903T(Keys.INF_ENC_TOKEN_74f68bad, Keys.INF_ENC_KEY_74f68bad, params);
    }

    /* renamed from: pb */
    public static String m87207pb(String puid, String sid1, String sid2, String beRepliedUuid, String uuid, String productName, String extend, String notePartContent) {
        return m87055f9(C2986a.f3177c + "comm/apis/reply/addCommonReply?", new String[]{"puid", "sid1", "sid2", "beRepliedUuid", "uuid", "productName", "enc", "extend", "notePartContent"}, new String[]{puid, sid1, sid2, beRepliedUuid, uuid, productName, C26104j.m106656b(sid1 + "A*1~Gq0L):_&8^e!@s"), extend, notePartContent}, true);
    }

    /* renamed from: pc */
    public static String m87208pc() {
        return m87324x8("https://apps.chaoxing.com/apis/subscribe/addExternalSubscribe.jspx?");
    }

    /* renamed from: q */
    public static String m87210q() {
        return m87324x8(C2986a.f3177c + "apis/note_note/addReadNote?");
    }

    /* renamed from: q0 */
    public static String m87211q0(String operation) {
        return String.format(C40267b.f146614d + "phone/coursecontroller/create?opertaion=%s", operation);
    }

    /* renamed from: q1 */
    public static String m87212q1() {
        return "https://yz4.chaoxing.com/selfBuiltProject/batchDelete";
    }

    /* renamed from: q2 */
    public static String m87213q2(String chapterId) {
        return m86604A8("https://special.chaoxing.com/apis/special/getSpecialChapters?", new String[]{"courseId"}, new String[]{chapterId});
    }

    /* renamed from: q3 */
    public static String m87214q3() {
        return "https://special.rhky.com/mobile/mooc/tocourse/91687483";
    }

    /* renamed from: q4 */
    public static String m87215q4(String cataId) {
        return m86604A8("https://apps.chaoxing.com/apis/app/getRecDatasCnts.jspx?", new String[]{"cataid"}, new String[]{cataId});
    }

    /* renamed from: q5 */
    public static String m87216q5(String puid, String resId, String score, String bbsid) {
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/score/topicReplyScoreIn?", new String[]{"puid", "topicId", C33688c.d.f128924q, "bbsid"}, new Object[]{puid, resId, score, bbsid});
    }

    /* renamed from: q7 */
    public static String m87218q7() {
        return "https://home-yd.chaoxing.com/html/resCenter/index.html";
    }

    /* renamed from: q8 */
    public static String m87219q8(String puids) {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/getCntForPubSub.jspx?", new String[]{"puids"}, new String[]{puids});
    }

    /* renamed from: q9 */
    public static String m87220q9(String tid) {
        return m86604A8("https://learn.chaoxing.com/v2apis/friend/getFollowStatus?", new String[]{"tid"}, new String[]{tid});
    }

    /* renamed from: qc */
    public static String m87223qc() {
        return m87324x8("https://apps.chaoxing.com/apis/subscribe/addSubscribeBatch.jspx?");
    }

    /* renamed from: r */
    public static String m87225r() {
        return m87324x8("https://apps.chaoxing.com/apis/recommend/addRecommend.jspx?");
    }

    /* renamed from: r0 */
    public static String m87226r0() {
        return C40267b.f146614d + "mycourse/createCataLog";
    }

    /* renamed from: r3 */
    public static String m87229r3() {
        return "https://passport2-api.chaoxing.com/v11/importcourse";
    }

    /* renamed from: r4 */
    public static String m87230r4(String puid) {
        return m86604A8("https://floweryd.chaoxing.com/apis/flower/getUserTong?", new String[]{"puid"}, new String[]{puid});
    }

    /* renamed from: r5 */
    public static String m87231r5(String objectId) {
        return m87040e9(C2986a.f3179e + "apis/other/getMediaUrl?", new String[]{"crc"}, new String[]{objectId});
    }

    /* renamed from: r9 */
    public static String m87235r9(String puids, String tid) {
        return m86604A8("https://learn.chaoxing.com/v2apis/friend/getFollowStatus?", new String[]{"puids", "tid"}, new String[]{puids, tid});
    }

    /* renamed from: rb */
    public static String m87237rb(String puid, long replyId, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/curDataRecord?", new String[]{"puid", C33668q.f128739i, "version", "bbsid"}, new String[]{puid, replyId + "", "20171130", bbsid});
    }

    /* renamed from: rc */
    public static String m87238rc() {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/getGuestSubscirbe.jspx?", new String[]{C10256w.f34819A, "version", "clientType"}, new String[]{C26108n.f100227a + "", C26108n.f100229c, C26108n.f100228b + ""});
    }

    /* renamed from: s */
    public static String m87240s(String puid, String uuid, String bbsid) {
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/invitation/addReplyWithCheck?", new String[]{"puid", "uuid", "bbsid"}, new Object[]{puid, uuid, bbsid});
    }

    /* renamed from: s0 */
    public static String m87241s0(String name, String pid) {
        return m87055f9("https://learn.chaoxing.com/apis/dept/createDept?", new String[]{"name", "pid", "needCode"}, new String[]{name, pid, "1"}, true);
    }

    /* renamed from: s2 */
    public static String m87243s2(String chat_id, String kw2, String lastTime, int pageSize) {
        return m86604A8("https://im.chaoxing.com/apis/message/getChatAttachmentList?", new String[]{"chat_id", "kw", "lastTime", "pageSize", C21091c.f77346c}, new String[]{chat_id, kw2, lastTime, pageSize + "", "2"});
    }

    /* renamed from: s3 */
    public static String m87244s3(String cgid, String incode, long validTime) {
        return m86604A8("https://learn.chaoxing.com/apis/im/updateChatGroupIncode?", new String[]{"cgid", "incode", "expireTime"}, new String[]{cgid, incode, validTime + ""});
    }

    /* renamed from: s4 */
    public static String m87245s4(int ftype, int version, int vs2) {
        return m86604A8("https://learn.chaoxing.com/apis/user/getSuperFlowerConfigs?", new String[]{C37969b.f140342h, "version", "vs"}, new String[]{ftype + "", version + "", vs2 + ""});
    }

    /* renamed from: s8 */
    public static String m87249s8() {
        return "https://home-yd.chaoxing.com/jsp/home/tools.jsp";
    }

    /* renamed from: s9 */
    public static String m87250s9() {
        return "https://authen.chaoxing.com/apis/meet/toMeet";
    }

    /* renamed from: sb */
    public static String m87252sb(String puid, long replyId, String noteId, String noteCid) {
        return m86604A8(C2986a.f3177c + "apis/note_note/curNoteReply?", new String[]{"puid", C33668q.f128739i, "noteId", "noteCid", "version"}, new String[]{puid, replyId + "", noteId, noteCid, "20171130"});
    }

    /* renamed from: sc */
    public static String m87253sc() {
        return C40267b.f146614d + "edit/coursebulletFormat?";
    }

    /* renamed from: t */
    public static String m87255t() {
        return m87324x8("https://appswh.chaoxing.com/apis/teach/addTeachPlan?");
    }

    /* renamed from: t0 */
    public static String m87256t0(String codeId, String dataType, String dataKey) {
        return m86604A8("https://learn.chaoxing.com/apis/contact/createContact?", new String[]{"id", "dataType", "dataKey"}, new String[]{codeId, dataType, dataKey});
    }

    /* renamed from: t1 */
    public static String m87257t1(String circleId, String puid, String topicId) {
        return m86604A8(C2989d.m4505b().m4506a(circleId) + "apis/topic/deleteTopic?", new String[]{"circleId", "puid", "topicId"}, new String[]{circleId, puid, topicId});
    }

    /* renamed from: t2 */
    public static String m87258t2() {
        return "https://x.chaoxing.com/apis/toScreen/imMessageToScreen";
    }

    /* renamed from: t3 */
    public static String m87259t3() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/createTeachingClass";
    }

    /* renamed from: t9 */
    public static String m87265t9() {
        return "https://mobilelearn.chaoxing.com/widget/coursewareChileActive/toVideoControlPage";
    }

    /* renamed from: tb */
    public static String m87267tb(String puid, String noticeId, int replyId) {
        return m86604A8(C2986a.f3180f + "apis/notice/curDataRecord?", new String[]{"puid", C33668q.f128738h, C33668q.f128739i}, new String[]{puid, noticeId, replyId + ""});
    }

    /* renamed from: tc */
    public static String m87268tc(String courseId, String classId, int top2, String cpi) {
        return String.format(C40267b.f146614d + "mycourse/moveTop?courseId=%s&classId=%s&top=%d&cpi=%s", courseId, classId, Integer.valueOf(top2), cpi);
    }

    /* renamed from: td */
    public static String m87269td(List<NameValuePair> params) {
        return m87339y8(C2986a.f3180f + "apis/notice/replyUpdate?", params);
    }

    /* renamed from: u1 */
    public static String m87272u1(String uId, String groupId) {
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/disCircle?", new String[]{"uid", "circleId"}, new String[]{uId, groupId});
    }

    /* renamed from: u2 */
    public static String m87273u2(String chatid) {
        return m87055f9(C40267b.f146614d + "courseapi/helloinfo?", new String[]{ChatTableChatsProperty.CHAT_ID}, new String[]{chatid}, false);
    }

    /* renamed from: u7 */
    public static String m87278u7(long pid, long requestTime, int page, int pageSize) {
        return m87354z8("https://apps.chaoxing.com/apis/app/recommendResByPid.jspx?", new String[]{"pid", "lastRequestTime", "page", "pageSize"}, new Object[]{Long.valueOf(pid), Long.valueOf(requestTime), Integer.valueOf(page), Integer.valueOf(pageSize)});
    }

    /* renamed from: u8 */
    public static String m87279u8() {
        return "https://oss.iclass.cn/formFile?";
    }

    /* renamed from: ub */
    public static String m87282ub(List<NameValuePair> params, String bbsid) {
        return m87339y8(C2989d.m4505b().m4506a(bbsid) + "apis/invitation/addReply?", params);
    }

    /* renamed from: ud */
    public static String m87284ud() {
        return m87324x8("https://money.chaoxing.com/apis/packet/updateAttachs?");
    }

    /* renamed from: v */
    public static String m87285v(String uuid, String puid, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/choiceSet?", new String[]{"uuid", "puid"}, new String[]{uuid + "", puid + ""});
    }

    /* renamed from: v1 */
    public static String m87287v1(String uId, String circleId) {
        return m86604A8(C2986a.f3179e + "apis/circle/disCircle?", new String[]{"uid", "circleId"}, new String[]{uId, circleId});
    }

    /* renamed from: v2 */
    public static String m87288v2(String groupId, String groupname, List<String> logos, int op2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", groupId);
        jSONObject.put("name", groupname);
        if (logos != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = logos.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("logo", jSONArray);
        }
        return m87055f9("https://learn.chaoxing.com/apis/im/createChatGroupIncode?", new String[]{"cg", "op"}, new String[]{jSONObject.toString(), op2 + ""}, true);
    }

    /* renamed from: v4 */
    public static String m87290v4() {
        return "https://learn.chaoxing.com/friend/readrank/rankList?pageSize=50";
    }

    /* renamed from: v8 */
    public static ArrayList<NameValuePair> m87294v8(String[] names, Object[] values) {
        ArrayList<NameValuePair> arrayList = new ArrayList<>();
        if (names != null && values != null && names.length == values.length) {
            for (int i11 = 0; i11 < names.length; i11++) {
                Object obj = values[i11];
                if (obj == null) {
                    arrayList.add(new BasicNameValuePair(names[i11], ""));
                } else {
                    arrayList.add(new BasicNameValuePair(names[i11], obj.toString()));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: va */
    public static String m87296va(String uid, String friendUid, String friendPuid) {
        return m86604A8("https://learn.chaoxing.com/apis/friend/needValidate?", new String[]{"uid", "friendid", "friendPuid"}, new String[]{uid, friendUid, friendPuid});
    }

    /* renamed from: vc */
    public static String m87298vc(String uId, String folderId, int top2) {
        return m86604A8(C2986a.f3179e + "apis/circle_folder/topCircleFolder?", new String[]{"uid", "folderId", "isTop"}, new String[]{uId, folderId, top2 + ""});
    }

    /* renamed from: w */
    public static String m87300w(String groupid) {
        return m87055f9("https://learn.chaoxing.com/apis/im/addUser2Chatgroup4C?", new String[]{"groupid"}, new String[]{groupid}, true);
    }

    /* renamed from: w0 */
    public static String m87301w0() {
        return m87324x8("https://resource.chaoxing.com/apis/cloud/createFolder.jspx?");
    }

    /* renamed from: w1 */
    public static String m87302w1() {
        return C40267b.f146614d + "teachingClassPhoneManage/phone/clsSetting";
    }

    /* renamed from: w2 */
    public static String m87303w2(String groupid) {
        return m86604A8("https://learn.chaoxing.com/apis/im/getChartGroup?", new String[]{"chatgroupid", "vs"}, new String[]{groupid, "2"});
    }

    /* renamed from: w3 */
    public static String m87304w3(String[] paramName, String[] paramVal) {
        return m86604A8("https://apps.chaoxing.com/apis/subscribe/addCustomFolder.jspx?", paramName, paramVal);
    }

    /* renamed from: w4 */
    public static String m87305w4(List<NameValuePair> params) {
        return m87339y8(C2986a.f3179e + "apis/circle/getBarCircle?", params);
    }

    /* renamed from: w7 */
    public static String m87308w7() {
        return "https://x.chaoxing.com/apis/toScreen/resourceToScreen";
    }

    /* renamed from: w8 */
    public static Map<String, String> m87309w8(String[] names, Object[] values) {
        HashMap map = new HashMap();
        if (names != null && values != null && names.length == values.length) {
            for (int i11 = 0; i11 < names.length; i11++) {
                Object obj = values[i11];
                if (obj == null) {
                    map.put(names[i11], "");
                } else {
                    map.put(names[i11], obj.toString());
                }
            }
        }
        return map;
    }

    /* renamed from: wa */
    public static String m87311wa(String uId) {
        return m86604A8(C2986a.f3179e + "apis/check/msgCheck?", new String[]{"uid"}, new String[]{uId});
    }

    /* renamed from: wb */
    public static String m87312wb(String uId, int messageId, int response) {
        return m86604A8(C2986a.f3179e + "apis/check/checkState?", new String[]{"uid", "checkId", "isCheck"}, new String[]{uId, "" + messageId, "" + response});
    }

    /* renamed from: wc */
    public static String m87313wc(String puid, String label, String bbsid, int maxW, int order, String tags) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/label/getTopLabelTopicByPoff?", new String[]{"puid", "label", "bbsid", "maxW", C21091c.f77346c, "tags"}, new String[]{puid, label, bbsid, String.valueOf(maxW), String.valueOf(order), tags});
    }

    /* renamed from: wd */
    public static String m87314wd() {
        return m87324x8("https://apps.chaoxing.com/apis/subscribe/updateCustomFolder.jspx?");
    }

    /* renamed from: x1 */
    public static String m87317x1() {
        return C40267b.f146614d + "phone/coursecontroller/updateCourseCover_client?";
    }

    /* renamed from: x2 */
    public static String m87318x2(String cgid, String cgname, List<String> logos) throws UnsupportedEncodingException {
        String strEncode;
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = logos.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            cgname = URLEncoder.encode(cgname, "UTF-8");
            strEncode = URLEncoder.encode(jSONArray.toString().toString(), "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            strEncode = "";
        }
        return String.format("https://learn.chaoxing.com/im/addcg?cgid=%s&cgname=%s&logo=%s", cgid, cgname, strEncode);
    }

    /* renamed from: x4 */
    public static String m87320x4(String uid, int page, int pageSize) {
        return m86604A8(C2986a.f3179e + "apis/activity/circleActivity?", new String[]{"uid", "page", "pageSize"}, new String[]{uid, String.valueOf(page), String.valueOf(pageSize)});
    }

    /* renamed from: x7 */
    public static String m87323x7(Context context) {
        return m87354z8("https://apps.chaoxing.com/apis/app/resourceCatas.jspx?", new String[]{C10256w.f34819A, "unitId", "fid", "uid", "rights", "version", "clientType", "resType", "page", "pageSize"}, new Object[]{Integer.valueOf(C26108n.f100227a), AccountManager.m97946E().m97969F().getDxfid(), AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid(), Integer.valueOf(AccountManager.m97946E().m97969F().getRights()), C26108n.f100229c, Integer.valueOf(C26108n.f100228b), "all", "p_a_g_e", 20});
    }

    /* renamed from: x8 */
    public static String m87324x8(String url) {
        return url + C26119y.m106907X();
    }

    /* renamed from: x9 */
    public static String m87325x9(String keyword, String type, String relationId, String puid, String cpuid, String tags, String tagnumber, int maxW, int page, int pageSize) {
        return m87055f9("https://commendyd.chaoxing.com/apis/commend/queryCommend2Part?", new String[]{"keyword", "type", C13436b.f46169f, "puid", C13436b.f46174k, "tags", "tagnumber", "maxW", "page", "pageSize"}, new String[]{keyword, type, relationId, puid, cpuid, tags, tagnumber, maxW + "", page + "", pageSize + ""}, true);
    }

    /* renamed from: xc */
    public static String m87328xc(int sourceType, String sourceId, String resourceIds, String folderIds, int topsign) {
        return m87055f9("https://resource.chaoxing.com/apis/cloud/updateTopsign.jspx?", new String[]{"ownertype", "ownerId", "recIds", "folderIds", "topsign"}, new String[]{sourceType + "", sourceId, resourceIds, folderIds, topsign + ""}, true);
    }

    /* renamed from: y */
    public static String m87330y() {
        return m87324x8("https://learn.chaoxing.com/apis/friend/addUserFriendGroup?");
    }

    /* renamed from: y1 */
    public static String m87332y1() {
        return C40267b.f146614d + "mycourse/cataLogReName";
    }

    /* renamed from: y3 */
    public static String m87334y3(String puid, String groupId) {
        return m86604A8(C2986a.f3179e + "apis/circle/createCircleAnnouncement?", new String[]{"puid", "circleId"}, new String[]{puid, groupId});
    }

    /* renamed from: y4 */
    public static String m87335y4(String circleId, String uid, int page, int pageSize) {
        return m86604A8(C2989d.m4505b().m4506a(circleId) + "apis/cmem/managers?", new String[]{"circleId", "uid", C21091c.f77346c, "page", "pageSize"}, new String[]{circleId, uid, "0", page + "", pageSize + ""});
    }

    /* renamed from: y7 */
    public static String m87338y7() {
        return "https://learn.chaoxing.com/mobilelib/app/index?stuff=3";
    }

    /* renamed from: y8 */
    public static String m87339y8(String url, List<NameValuePair> pairs) {
        return url + C26119y.m106904U(pairs);
    }

    /* renamed from: y9 */
    public static String m87340y9(String uid, String pid, String order) {
        return m86604A8(C2986a.f3179e + "apis/circle_category/getCircleCategoryList?", new String[]{"uid", "pid", C21091c.f77346c}, new String[]{uid, pid, order});
    }

    /* renamed from: yd */
    public static String m87344yd(List<NameValuePair> params, String bbsid) {
        return m87339y8(C2989d.m4505b().m4506a(bbsid) + "apis/invitation/updateReply?", params);
    }

    /* renamed from: z1 */
    public static String m87347z1() {
        return C40267b.f146614d + "teachingClassManage/updateCourseInfoContent?";
    }

    /* renamed from: z4 */
    public static String m87350z4(String puid, String circleId) {
        return m86604A8(C2986a.f3179e + "apis/circle/circleGroupChat3?", new String[]{"puid", "circleId", "autoJoin"}, new String[]{puid, circleId, "0"});
    }

    /* renamed from: z8 */
    public static String m87354z8(String url, String[] names, Object[] values) {
        return url + C26119y.m106905V(names, values);
    }

    /* renamed from: za */
    public static String m87356za(List<NameValuePair> params) {
        return m87339y8(C2986a.f3180f + "apis/notice/replyAdd?", params);
    }

    /* renamed from: zb */
    public static String m87357zb(String uId, int maxW, String s_circleId) {
        return m87055f9(C2989d.m4505b().m4506a(s_circleId) + "apis/circle/getCircle?", new String[]{"uid", "maxW", "s_circleId"}, new String[]{uId, maxW + "", s_circleId}, true);
    }

    /* renamed from: zc */
    public static String m87358zc(String puid, int maxW, String sTopicId, String bbsid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getTopic?", new String[]{"puid", "maxW", "version", "s_topicId"}, new String[]{puid, String.valueOf(maxW), "20180323", sTopicId});
    }

    /* renamed from: A0 */
    public static String m86596A0(Context context, int appType) {
        return m87055f9("https://mobilelearn.chaoxing.com/testPaper/preAddQuestion?", new String[]{"tid", "uid", "appType"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), appType + ""}, false);
    }

    /* renamed from: A4 */
    public static String m86600A4(String puid, String groupId, String bbsid, int showChatRoom) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "showChatRoom"}, new String[]{puid, bbsid, showChatRoom + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircleExtend?", new String[]{"puid", "circleId", "showChatRoom"}, new String[]{puid, groupId, showChatRoom + ""});
    }

    /* renamed from: A6 */
    public static String m86602A6(Context context, int noticeId, String sid, boolean isread, String kw2, int page, int pageSize) {
        String str;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String str2 = C2986a.f3180f + "apis/notice/getReaders?";
        String[] strArr = {C33668q.f128738h, "sid", "isread", "kw", "page", "pageSize", "puid"};
        String str3 = noticeId + "";
        if (isread) {
            str = "1";
        } else {
            str = "0";
        }
        return m86604A8(str2, strArr, new String[]{str3, sid, str, kw2, page + "", pageSize + "", puid});
    }

    /* renamed from: Aa */
    public static String m86606Aa(int noticeId, String sid, String puid, int page, int pageSize, int order, int maxW, String from) {
        if (C26117w.m106867s(from)) {
            return m86604A8(C2986a.f3180f + "apis/notice/getReplys?", new String[]{C33668q.f128738h, "sid", "puid", "page", "pageSize", C21091c.f77346c, "maxW"}, new String[]{String.valueOf(noticeId), sid, puid, String.valueOf(page), String.valueOf(pageSize), String.valueOf(order), String.valueOf(maxW)});
        }
        return m86604A8(C2986a.f3180f + "apis/notice/getReplys?", new String[]{C33668q.f128738h, "sid", "puid", "page", "pageSize", C21091c.f77346c, "maxW", "from"}, new String[]{String.valueOf(noticeId), sid, puid, String.valueOf(page), String.valueOf(pageSize), String.valueOf(order), String.valueOf(maxW), from});
    }

    /* renamed from: Ac */
    public static String m86608Ac(String topicId, String uuid, String puid, int maxW, String bbsid) {
        if (C26117w.m106867s(uuid)) {
            return m86623Bc(topicId, puid, maxW, bbsid);
        }
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getTopic?", new String[]{"uuid", "puid", "maxW", "version"}, new String[]{uuid, puid, String.valueOf(maxW), "20180323"});
    }

    /* renamed from: B0 */
    public static String m86611B0(Context context, int appType) {
        return m87055f9("https://mobilelearn.chaoxing.com/testPaper/preAddQuestion?", new String[]{"tid", "uid", "appType"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), appType + ""}, false);
    }

    /* renamed from: B1 */
    public static String m86612B1(long folderId, String folderName) {
        return m86604A8(C2986a.f3179e + "apis/circle_folder/updateCircleFolder?", new String[]{"uid", "id", "name"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), String.valueOf(folderId), folderName});
    }

    /* renamed from: B3 */
    public static String m86614B3(String name, int check, String folderid, String groupIntroduct, int isShow, int isShowCircleCloud, int isShowCircleChat, int showQrcode) {
        return m86604A8(C2986a.f3179e + "apis/circle/addCircle?", new String[]{"puid", "name", "check", "folderId", "introduce", "isShow", "isShowCircleCloud", "isShowCircleChat", "showQrcode"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), name, check + "", folderid, groupIntroduct, isShow + "", isShowCircleCloud + "", isShowCircleChat + "", showQrcode + ""});
    }

    /* renamed from: B4 */
    public static String m86615B4(String puid, String groupId, String bbsid, int groupChatState) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "showGroupChat"}, new String[]{puid, bbsid, groupChatState + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircleExtend?", new String[]{"puid", "circleId", "showGroupChat"}, new String[]{puid, groupId, groupChatState + ""});
    }

    /* renamed from: Bd */
    public static String m86624Bd(String bbsid, String groupId, int isShowCompanyValue) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "isShowCompanyValue"}, new String[]{puid, bbsid, isShowCompanyValue + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircleExtend?", new String[]{"puid", "circleId", "isShowCompanyValue"}, new String[]{puid, groupId, isShowCompanyValue + ""});
    }

    /* renamed from: C4 */
    public static String m86630C4(String circleId, String bbsid, String puid, int maxW) {
        if (C26117w.m106867s(bbsid)) {
            return m86675F4(circleId, puid, maxW);
        }
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/getCircle?", new String[]{"bbsid", "puid", "maxW"}, new String[]{bbsid, puid, maxW + ""});
    }

    /* renamed from: C6 */
    public static String m86632C6(Context context, String sourceType, String noticeId) {
        return m86604A8(C2986a.f3180f + "apis/notice/getNoticeSendAuth?", new String[]{"puid", "sourceType", C33668q.f128738h}, new String[]{AccountManager.m97946E().m97969F().getPuid(), sourceType, noticeId});
    }

    /* renamed from: Cd */
    public static String m86639Cd(Context context) {
        return m87040e9(C2986a.f3179e + "apis/other/uploadFile?", new String[]{"puid"}, new String[]{AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: D0 */
    public static String m86641D0(Context context, int appType) {
        return m87055f9("https://mobilelearn.chaoxing.com/selection/preAddSelect?", new String[]{"tid", "uid", "appType"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), appType + ""}, false);
    }

    /* renamed from: D5 */
    public static String m86646D5(Context context, int appType, String courseId) {
        return m87055f9("https://mobilelearn.chaoxing.com/pptTestPaper/preAddQuestion?", new String[]{"tid", "uid", "appType", "courseId"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), appType + "", courseId}, false);
    }

    /* renamed from: D6 */
    public static String m86647D6(String idCode, int opt) {
        return String.format("https://x.chaoxing.com/apis/toScreen/noticeToScreen?idCode=%s&opt=%s", idCode, Integer.valueOf(opt));
    }

    /* renamed from: Dd */
    public static String m86654Dd(Context context) {
        return m87040e9(C2986a.f3179e + "apis/other/uploadMedia?", new String[]{"puid"}, new String[]{AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: E */
    public static String m86655E(String puid, String followedPuid, String followedUid, String from) {
        if (C26117w.m106865q(followedPuid)) {
            return m86604A8("https://learn.chaoxing.com/apis/friend/addUserFollowEachOther?", new String[]{"puid", "followedUid", "from", "noSendMsg"}, new String[]{puid, followedUid, from, "1"});
        }
        return m86604A8("https://learn.chaoxing.com/apis/friend/addUserFollowEachOther?", new String[]{"puid", "followedPuid", "from", "noSendMsg"}, new String[]{puid, followedPuid, from, "1"});
    }

    /* renamed from: E0 */
    public static String m86656E0(Context context, int appType) {
        return m87055f9("https://mobilelearn.chaoxing.com/noticeselection/produceview?", new String[]{"tid", "uid", "appType"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), appType + ""}, false);
    }

    /* renamed from: E3 */
    public static String m86659E3(String circleId, String bbsid, String name, int pid, String ftag) {
        if (C26117w.m106867s(bbsid)) {
            return m86674F3(circleId, name, pid, ftag);
        }
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/topic_folder/addTopicFolder?", new String[]{"puid", "bbsid", "name", "pid", "ftag"}, new Object[]{AccountManager.m97946E().m97969F().getPuid(), bbsid, name, Integer.valueOf(pid), ftag});
    }

    /* renamed from: E7 */
    public static String m86663E7(Context context, String s_noteId, int enterMarkType, int maxW) {
        return m86604A8(C2986a.f3177c + "apis/note_note/getOpenedNote?", new String[]{"puid", "s_noteId", "from", "maxW"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), s_noteId, enterMarkType + "", maxW + ""});
    }

    /* renamed from: F0 */
    public static String m86671F0(Context context, int appType) {
        return m87055f9("https://mobilelearn.chaoxing.com/sign/produceSignView?", new String[]{"tid", "uid", "appType"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), appType + ""}, false);
    }

    /* renamed from: F3 */
    public static String m86674F3(String circleId, String name, int pid, String ftag) {
        return m87354z8(C2989d.m4505b().m4506a(circleId) + "apis/topic_folder/addTopicFolder?", new String[]{"puid", "circleId", "name", "pid", "ftag"}, new Object[]{AccountManager.m97946E().m97969F().getPuid(), circleId, name, Integer.valueOf(pid), ftag});
    }

    /* renamed from: F5 */
    public static String m86676F5(int type) {
        return String.format("https://fystat-ans.chaoxing.com/flowerApi/findFlowerScoreStatus?type=%d", Integer.valueOf(type));
    }

    /* renamed from: F9 */
    public static String m86680F9(String circleId, String bbsid, String puid, String lastJoinTime, String lastId, int page, int pageSize) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/circleMems2?", new String[]{"bbsid", "puid", "lastJoinTime", "lastId", "page", "pageSize"}, new String[]{bbsid, puid, lastJoinTime, lastId, String.valueOf(page), String.valueOf(pageSize)});
        }
        return m86604A8(C2989d.m4505b().m4506a(circleId) + "apis/circle/circleMems2?", new String[]{"circleId", "puid", "lastJoinTime", "lastId", "page", "pageSize"}, new String[]{circleId, puid, lastJoinTime, lastId, String.valueOf(page), String.valueOf(pageSize)});
    }

    /* renamed from: Fb */
    public static String m86682Fb(String circleId, String bbsid, String puid, String name, String lastJoinTime, String lastId, int page, int pageSize) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/circleMems2?", new String[]{"bbsid", "puid", "name", "lastJoinTime", "lastId", "page", "pageSize"}, new String[]{bbsid, puid, name, lastJoinTime, String.valueOf(lastId), String.valueOf(page), String.valueOf(pageSize)});
        }
        return m86604A8(C2989d.m4505b().m4506a(circleId) + "apis/circle/circleMems2?", new String[]{"circleId", "puid", "name", "lastJoinTime", "lastId", "page", "pageSize"}, new String[]{circleId, puid, name, lastJoinTime, String.valueOf(lastId), String.valueOf(page), String.valueOf(pageSize)});
    }

    /* renamed from: Fd */
    public static String m86684Fd(String uId, String myPuid, String puid) {
        if (!C26117w.m106867s(puid)) {
            return m86604A8("https://useryd.chaoxing.com/apis/user/getUser?", new String[]{"myPuid", "puid"}, new String[]{myPuid, puid});
        }
        return m86604A8("https://useryd.chaoxing.com/apis/user/getUser?", new String[]{"myPuid", "uid"}, new String[]{myPuid, uId});
    }

    /* renamed from: G0 */
    public static String m86686G0(Context context, int appType, String bbsId, String groupId) {
        return m87055f9("https://mobilelearn.chaoxing.com/sign/produceSignView?", new String[]{"tid", "uid", "appType", "bbsid", "groupId"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), appType + "", bbsId, groupId}, false);
    }

    /* renamed from: G2 */
    public static String m86688G2(Context context) {
        return m86604A8(C2986a.f3179e + "apis/circle/getCirclesByGroupChat?", new String[]{"puid"}, new String[]{AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: G4 */
    public static String m86690G4(Context context) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(puid)) {
            return m86604A8(C2986a.f3179e + "apis/circle/updateMyCircleSort?", new String[]{"puid"}, new String[]{puid});
        }
        return m86604A8(C2986a.f3179e + "apis/circle/updateMyCircleSort?", new String[]{"uid"}, new String[]{uid});
    }

    /* renamed from: G8 */
    public static String m86694G8(String puid, String groupId, String bbsid, int topicNeedCheck) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "topicNeedCheck"}, new String[]{puid, bbsid, topicNeedCheck + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircleExtend?", new String[]{"puid", "circleId", "topicNeedCheck"}, new String[]{puid, groupId, topicNeedCheck + ""});
    }

    /* renamed from: Gb */
    public static String m86697Gb(Context context, String fids, String keyword) {
        return m87040e9("https://structureyd.chaoxing.com/apis/roster/searchRosterUser4Client?", new String[]{"fids", "puid", "keyword", "page", "searchMode"}, new String[]{fids, AccountManager.m97946E().m97969F().getPuid(), keyword, "1", "1"});
    }

    /* renamed from: H2 */
    public static String m86703H2(Context context) {
        return m86604A8(C2986a.f3179e + "apis/circle/getCirclesGroupChat?", new String[]{"puid"}, new String[]{AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: H4 */
    public static String m86705H4(String puid, String uid, String groupId, int appType) {
        return String.format("https://live.chaoxing.com/zhibo/noteLive?uid=%s&tid=%s&circleId=%s&appType=17", puid, uid, groupId, Integer.valueOf(appType));
    }

    /* renamed from: H8 */
    public static String m86709H8(String topicId, String uuid, String lastValue, int pageSize, int page, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106867s(uuid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getTopicReadPerson2?", new String[]{"puid", "topicId", "lastValue", "pageSize", "page"}, new String[]{puid, topicId, lastValue, pageSize + "", page + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getTopicReadPerson2?", new String[]{"puid", "uuid", "lastValue", "pageSize", "page"}, new String[]{puid, uuid, lastValue, pageSize + "", page + ""});
    }

    /* renamed from: H9 */
    public static String m86710H9(Context pContext, String circleIds) {
        return m86604A8(C2986a.f3179e + "apis/topic/getUpdateTopicCount?", new String[]{"puid", "circleIds"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), circleIds});
    }

    /* renamed from: Hc */
    public static String m86713Hc(String uuid, long topicId) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106867s(uuid)) {
            return m86604A8(C2986a.f3179e + "apis/topic/topCancel?", new String[]{"topicId", "puid"}, new String[]{topicId + "", puid + ""});
        }
        return m86604A8(C2986a.f3179e + "apis/topic/topCancel?", new String[]{"uuid", "puid"}, new String[]{uuid + "", puid + ""});
    }

    /* renamed from: I0 */
    public static String m86716I0(Context context, int appType) {
        return String.format("https://mobilelearn.chaoxing.com/thesis/teacher/start?tid=%s&uid=%s&appType=%d", AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), Integer.valueOf(appType));
    }

    /* renamed from: I6 */
    public static String m86722I6(Context context, String noteId, int enterMarkType, int anonymous, int version, int maxW) {
        return m86604A8(C2986a.f3177c + "apis/note_note/getOpenedNote?", new String[]{"puid", "cid", "from", "anonymous", "version", "maxW"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), noteId, enterMarkType + "", anonymous + "", version + "", maxW + ""});
    }

    /* renamed from: Id */
    public static String m86729Id(String streamName, String vdoid) {
        return String.format("https://live.chaoxing.com/liveAPI/getOnlineCount?streamName=%s&vdoid=%s", m86784M9(streamName), m86784M9(vdoid));
    }

    /* renamed from: J0 */
    public static String m86731J0(Context context, int appType) {
        return m87055f9("https://mobilelearn.chaoxing.com/votePhone/preAddVote?", new String[]{"tid", "uid", "appType"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), appType + ""}, false);
    }

    /* renamed from: Jc */
    public static String m86743Jc(String bbsid, String groupId, int onlyManagerReply) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "onlyManagerReply"}, new String[]{puid, bbsid, onlyManagerReply + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircleExtend?", new String[]{"puid", "circleId", "onlyManagerReply"}, new String[]{puid, groupId, onlyManagerReply + ""});
    }

    /* renamed from: Jd */
    public static String m86744Jd(String liveId, String puid, String vdoid) {
        return String.format("https://live.chaoxing.com/chatRoomApi/goChatroom?liveId=%s&puid=%s&vdoid=%s", m86784M9(liveId), m86784M9(puid), m86784M9(vdoid));
    }

    /* renamed from: K0 */
    public static String m86746K0(Context context, String id2) {
        return m87040e9("https://specie.chaoxing.com/apis/folder/delFolder?", new String[]{"puid", "id"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), id2});
    }

    /* renamed from: K1 */
    public static String m86747K1(Context context, String folderOrders) {
        return m86604A8(C2986a.f3180f + "apis/notice/folderOrder?", new String[]{"puid", "folderOrders"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), folderOrders});
    }

    /* renamed from: Kc */
    public static String m86758Kc(String bbsid, String groupId, int lock_add) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircle?", new String[]{"puid", "bbsid", "lock_add"}, new String[]{puid, bbsid, lock_add + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircle?", new String[]{"puid", "circleId", "lock_add"}, new String[]{puid, groupId, lock_add + ""});
    }

    /* renamed from: L */
    public static String m86760L(String replyUuid, String sid1) {
        return m86604A8(C2986a.f3177c + "comm/apis/praise/cancelReplyPraise?", new String[]{"replyUuid", "puid", "sid1"}, new String[]{replyUuid, AccountManager.m97946E().m97969F().getPuid(), sid1});
    }

    /* renamed from: L1 */
    public static String m86762L1(String format, Object... args) {
        return String.format(format, args);
    }

    /* renamed from: L4 */
    public static String m86765L4(Context context, String usersGroupId, int page, int pageSize) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m86604A8(C2986a.f3178d + "apis/usersgroup/getGroupUsers?", new String[]{"puid", C17342n.f61941v, "page", "pageSize"}, new String[]{puid, usersGroupId, page + "", pageSize + ""});
    }

    /* renamed from: L8 */
    public static String m86769L8(String uuid, String topicId, int opt) {
        return String.format("https://x.chaoxing.com/apis/toScreen/topicToScreen?uuid=%s&topicId=%s&opt=%s", uuid, topicId, Integer.valueOf(opt));
    }

    /* renamed from: La */
    public static String m86771La(String uId, String myUid, int maxW, int order, int page, int pageSize, String kw2) {
        String str;
        if (C26117w.m106865q(kw2)) {
            str = "";
        } else {
            str = kw2;
        }
        return m86604A8(C2986a.f3179e + "apis/topic/getUidTopicList?", new String[]{"uid", "myUid", "maxW", C21091c.f77346c, "page", "pageSize", "kw"}, new String[]{uId, myUid, String.valueOf(maxW), String.valueOf(order), String.valueOf(page), String.valueOf(pageSize), str});
    }

    /* renamed from: Lb */
    public static String m86772Lb(String uid, String mGroupId, int type, String folderId, String bbsid) {
        if (TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(mGroupId) + "apis/cmem/joinCircle?", new String[]{"uid", "circleId", "type"}, new String[]{uid, mGroupId, type + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/cmem/joinCircle?", new String[]{"uid", "bbsid", "type"}, new String[]{uid, bbsid, type + ""});
    }

    /* renamed from: Lc */
    public static String m86773Lc(String puid, String groupId, String bbsid, int onlyMgrScore, long stime) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "sign_ban", "sign_ban_startTime"}, new String[]{puid, bbsid, onlyMgrScore + "", stime + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircleExtend?", new String[]{"puid", "circleId", "sign_ban", "sign_ban_startTime"}, new String[]{puid, groupId, onlyMgrScore + "", stime + ""});
    }

    /* renamed from: M3 */
    public static String m86778M3(Context context) {
        return m87055f9(C2986a.f3179e + "apis/circle/getSchoolCircle?", new String[]{"uid"}, new String[]{AccountManager.m97946E().m97969F().getUid()}, true);
    }

    /* renamed from: M9 */
    public static String m86784M9(String param) {
        if (C26117w.m106865q(param)) {
            return "";
        }
        return param;
    }

    /* renamed from: N */
    public static String m86788N(String replyUuid, String relationId) {
        return m86604A8(C2986a.f3177c + "apis/praise/cancelNoteReplyPraise?", new String[]{"replyUuid", "puid", C13436b.f46169f}, new String[]{replyUuid, AccountManager.m97946E().m97969F().getPuid(), relationId});
    }

    /* renamed from: N0 */
    public static String m86789N0(Context context, String noteId) {
        return m86604A8(C2986a.f3177c + "apis/note_note/deleteNote?", new String[]{"puid", "cid"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), noteId});
    }

    /* renamed from: N2 */
    public static String m86791N2(Context context, String clazzId) {
        return String.format(C40267b.f146614d + "gas/clazz?userid=%s&id=%s&fields=isteacher,id,bbsid,chatid,name,course.fields(id,name,teacherfactor,imageurl)&view=json", AccountManager.m97946E().m97969F().getPuid(), clazzId);
    }

    /* renamed from: N6 */
    public static String m86795N6(long aid, int isPreview) {
        return String.format("https://mobilelearn.chaoxing.com/widget/pptSource/previewPPT?parentId=%s&isPreview=%s", Long.valueOf(aid), Integer.valueOf(isPreview));
    }

    /* renamed from: Nb */
    public static String m86800Nb(Context context, int sourceType, String sourceId, String sourceName, String sendRemindType) {
        return m86604A8(C2986a.f3180f + "apis/remind/sendRemind?", new String[]{"puid", "sourceType", "sourceId", "sourceName", "sendRemindType"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), sourceType + "", sourceId, sourceName, sendRemindType});
    }

    /* renamed from: O1 */
    public static String m86804O1(Context context, String chatid) {
        return String.format("https://mobilelearn.chaoxing.com/teachingPlanAPI/noFinishActiveCount?chatId=%s&tuid=%s", chatid, AccountManager.m97946E().m97969F().getUid());
    }

    /* renamed from: O3 */
    public static String m86806O3(Context context) {
        return m86604A8(C2986a.f3177c + "apis/note_notebook/getDefaultNotebooks?", new String[]{"puid"}, new String[]{AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: Oa */
    public static String m86813Oa(int status, String userid, String url, String time, String enc) {
        return String.format("https://data-xxt.aichaoxing.com/analysis/ac_event?state=%s&userId=%s&request_path=%s&time=%s&enc=%s", Integer.valueOf(status), userid, url, time, enc);
    }

    /* renamed from: Oc */
    public static String m86815Oc(Context context, int type, String msgId, int status) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m87040e9("https://specie.chaoxing.com/apis/folder/updateChatStatus?", new String[]{"puid", "type", RemoteMessageConst.MSGID, "status"}, new String[]{puid, type + "", msgId, status + ""});
    }

    /* renamed from: P */
    public static String m86816P(Context context, int noticeId, String sid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m86604A8(C2986a.f3180f + "apis/notice/cancelNoticeTop?", new String[]{"puid", C33668q.f128738h, "sid"}, new String[]{puid, noticeId + "", sid});
    }

    /* renamed from: P2 */
    public static String m86819P2(Context context, String clazzId) {
        return String.format(C40267b.f146614d + "gas/clazz?userid=%s&id=%s&fields=isteacher", AccountManager.m97946E().m97969F().getPuid(), clazzId);
    }

    /* renamed from: P5 */
    public static String m86822P5(String puid, String hisPuid, String hisUid, int pageNo, int pageSize) {
        if (C26117w.m106865q(hisPuid)) {
            hisPuid = "";
        }
        if (C26117w.m106865q(hisUid)) {
            hisUid = "";
        }
        return m86604A8("https://special.chaoxing.com/apis/special/getHisSpecialList?", new String[]{"puid", "hisUid", "hisPuid", "pageNo", "pageSize"}, new String[]{puid, hisUid, hisPuid, pageNo + "", pageSize + ""});
    }

    /* renamed from: P6 */
    public static String m86823P6() {
        if (C0112b.m561b()) {
            return m86604A8("https://money.chaoxing.com/apis/pay/signature?", new String[]{"versionType"}, new String[]{"2"});
        }
        return m87324x8("https://money.chaoxing.com/apis/pay/signature?");
    }

    /* renamed from: Pa */
    public static String m86827Pa(Context context, String relationId) {
        return m86604A8(C2986a.f3177c + "apis/praise/addNotePraise?", new String[]{C13436b.f46169f, "puid"}, new String[]{relationId, AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: Pc */
    public static String m86829Pc(String puid, String groupId, String bbsid, int onlyMgrScore) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "onlyMgrScore"}, new String[]{puid, bbsid, onlyMgrScore + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircleExtend?", new String[]{"puid", "circleId", "onlyMgrScore"}, new String[]{puid, groupId, onlyMgrScore + ""});
    }

    /* renamed from: Q */
    public static String m86830Q(Context context, String relationId) {
        return m86604A8(C2986a.f3177c + "apis/praise/cancelNotePraise?", new String[]{C13436b.f46169f, "puid"}, new String[]{relationId, AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: Q0 */
    public static String m86831Q0(Context context, String fuid, String fpuid) {
        return m87055f9("https://learn.chaoxing.com/apis/friend/delUserFollowV2?", new String[]{"uid", "puid", "followedUid", "followedPuid"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), fuid, fpuid}, true);
    }

    /* renamed from: Q2 */
    public static String m86833Q2(Context context, String cataids) {
        return m87354z8("https://learn.chaoxing.com/apis/user/delUserValidateMsgV2?", new String[]{"receive", "op", "cataids"}, new Object[]{AccountManager.m97946E().m97969F().getPuid(), "1", cataids});
    }

    /* renamed from: Q5 */
    public static String m86836Q5(Context context, String lastId, int pageSize, String kw2) {
        return m86604A8("https://appswh.chaoxing.com/apis/vclass/myClassList?", new String[]{"puid", "lastId", "pageSize", "kw"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), lastId, pageSize + "", kw2});
    }

    /* renamed from: Q6 */
    public static String m86837Q6(Context context, String gid, int page, int pageSize) {
        String str;
        String uid = AccountManager.m97946E().m97969F().getUid();
        String[] strArr = {"uid", C35197k.f132975C, "cpage", "pageSize"};
        String str2 = "";
        if (page == 0) {
            str = "";
        } else {
            str = page + "";
        }
        if (pageSize != 0) {
            str2 = pageSize + "";
        }
        return m87055f9("https://learn.chaoxing.com/apis/friend/getUserFriendGroup?", strArr, new String[]{uid, gid, str, str2}, true);
    }

    /* renamed from: Q7 */
    public static String m86838Q7(String puid, String hisPuid, String hisUid, int pageNo, int pageSize, String kw2) {
        if (C26117w.m106865q(hisPuid)) {
            hisPuid = "";
        }
        if (C26117w.m106865q(hisUid)) {
            hisUid = "";
        }
        return m86604A8("https://special.chaoxing.com/apis/special/getHisSpecialList?", new String[]{"puid", "hisUid", "hisPuid", "pageNo", "pageSize", "kw"}, new String[]{puid, hisUid, hisPuid, pageNo + "", pageSize + "", kw2});
    }

    /* renamed from: Qc */
    public static String m86843Qc(String puid, String groupId, String bbsid, int memberShowRank) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "memberShowRank"}, new String[]{puid, bbsid, memberShowRank + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircleExtend?", new String[]{"puid", "circleId", "memberShowRank"}, new String[]{puid, groupId, memberShowRank + ""});
    }

    /* renamed from: R6 */
    public static String m86851R6(String puid, int pageSize, int page, String classId, String courseId, String courseIds) {
        return String.format("https://mobilelearn.chaoxing.com/ppt/activeAPI/personalActiveLibraryV2?uid=%s&pageSize=%s&page=%s&classId=%s&courseid=%s&courseId=%s", puid, Integer.valueOf(pageSize), Integer.valueOf(page), classId, courseId, courseIds);
    }

    /* renamed from: Rb */
    public static String m86856Rb(String bbsid, String newCreaterPuid) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/cmem/setCreaterWithAuth?", new String[]{"bbsid", "puid", "newCreaterPuid"}, new String[]{bbsid, AccountManager.m97946E().m97969F().getPuid(), newCreaterPuid});
    }

    /* renamed from: Rc */
    public static String m86857Rc(String puid, String groupId, String bbsid, int showManager) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "showManager"}, new String[]{puid, bbsid, showManager + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircleExtend?", new String[]{"puid", "circleId", "showManager"}, new String[]{puid, groupId, showManager + ""});
    }

    /* renamed from: T0 */
    public static String m86873T0(Context context, String gid, String gids) {
        return m87055f9("https://learn.chaoxing.com/apis/persongroup/deletePersonGroup?", new String[]{"tid", "puid", C35197k.f132975C, "gids"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), gid, gids}, true);
    }

    /* renamed from: T3 */
    public static String m86876T3(String circleId, String bbsid, String folderId, String folder_uuid, int delAll) {
        if (!C26117w.m106867s(bbsid) && !C26117w.m106867s(folder_uuid)) {
            return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/topic_folder/deleteTopicFolder?", new String[]{"puid", "bbsid", "folder_uuid", "delAll"}, new Object[]{AccountManager.m97946E().m97969F().getPuid(), bbsid, folder_uuid, Integer.valueOf(delAll)});
        }
        return m86890U3(circleId, folderId, delAll);
    }

    /* renamed from: T7 */
    public static String m86880T7(Context context, int noticeId, int send_msg_email, int send_msg_sms, int send_msg_voice, int send_msg_app, int send_msg_wx, String puids, String un_puids) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m86604A8(C2986a.f3180f + "apis/notice/sendNoticeRemind?", new String[]{"puid", C33668q.f128738h, "send_msg_email", "send_msg_sms", "send_msg_voice", "send_msg_app", "send_msg_wx", "puids", "un_puids"}, new String[]{puid, noticeId + "", send_msg_email + "", send_msg_sms + "", send_msg_voice + "", send_msg_app + "", send_msg_wx + "", puids, un_puids});
    }

    /* renamed from: Tc */
    public static String m86885Tc(Context context, String groupId, int type, String clazzId) {
        return String.format("https://mobilelearn.chaoxing.com/classroomapi/classtheme/update?chatId=%s&uid=%s&type=%d&classId=%s", groupId, AccountManager.m97946E().m97969F().getPuid(), Integer.valueOf(type), clazzId);
    }

    /* renamed from: U3 */
    public static String m86890U3(String circleId, String folderId, int delAll) {
        return m87354z8(C2989d.m4505b().m4506a(circleId) + "apis/topic_folder/deleteTopicFolder?", new String[]{"puid", "circleId", "folderId", "delAll"}, new Object[]{AccountManager.m97946E().m97969F().getPuid(), circleId, folderId, Integer.valueOf(delAll)});
    }

    /* renamed from: U8 */
    public static String m86895U8(Context context, String folder_uuid, String name, String bbsid, String pid) {
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/topic_folder/updateTopicFolder?", new String[]{"folder_uuid", "name", "puid", "bbsid", "pid"}, new Object[]{folder_uuid, name, AccountManager.m97946E().m97969F().getPuid(), bbsid, pid});
    }

    /* renamed from: U9 */
    public static String m86896U9(String puid, String circleId, String bbsid) {
        if (TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(circleId) + "apis/cmem/joinCircle?", new String[]{"puid", "circleId", "type"}, new String[]{puid, circleId, "1"});
        }
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/cmem/joinCircle?", new String[]{"puid", "bbsid", "type"}, new String[]{puid, bbsid, "1"});
    }

    /* renamed from: V */
    public static String m86900V(String groupId, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/topCancel?", new String[]{"bbsid", "puid"}, new String[]{bbsid, puid});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/topCancel?", new String[]{"circleId", "puid"}, new String[]{groupId, puid});
    }

    /* renamed from: V3 */
    public static String m86904V3(Context context, String mid, String cataids) {
        return m87354z8("https://learn.chaoxing.com/apis/user/delUserValidateMsgV2?", new String[]{"receive", "mid", "cataids"}, new Object[]{AccountManager.m97946E().m97969F().getPuid(), mid, cataids});
    }

    /* renamed from: V8 */
    public static String m86909V8(Context context, String resId, int type, int maxW) {
        return m86604A8(C2986a.f3177c + "apis/note_note/getUpdateNote?", new String[]{"puid", "resId", "type", "maxW"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), resId, type + "", maxW + ""});
    }

    /* renamed from: V9 */
    public static String m86910V9(String puid, String circleId, String folderId, String bbsid) {
        if (TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(circleId) + "apis/cmem/joinCircle?", new String[]{"puid", "circleId", "type", "folderId"}, new String[]{puid, circleId, "1", folderId});
        }
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/cmem/joinCircle?", new String[]{"puid", "bbsid", "type", "folderId"}, new String[]{puid, bbsid, "1", folderId});
    }

    /* renamed from: W */
    public static String m86914W(Context context, String ogid, String gid, String tids, String puids) {
        return m87055f9("https://learn.chaoxing.com/apis/persongroup/changeUser2UserFriendGroup?", new String[]{"tid", "puid", "ogid", C35197k.f132975C, "tids", "puids"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), ogid, gid, tids, puids}, true);
    }

    /* renamed from: W2 */
    public static String m86917W2(String resids, String token) {
        return String.format(C2986a.f3175a + "api/extfilesInfo?resids=%s&puid=%s&_token=%s", resids, AccountManager.m97946E().m97969F().getPuid(), token);
    }

    /* renamed from: W5 */
    public static String m86920W5(Context context, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id) {
        return m87055f9(C2986a.f3178d + "apis/activity/getActivitys_all?", new String[]{"puid", "pageSize", "kw", "maxW", "index_updateTime", "index_Id"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), pageSize + "", kw2, maxW + "", index_updateTime, index_Id}, true);
    }

    /* renamed from: W8 */
    public static String m86923W8(String uuid, String topicId, int maxW, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106867s(uuid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getUpdateTopic?", new String[]{"puid", "topicId", "maxW"}, new String[]{puid, topicId, maxW + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getUpdateTopic?", new String[]{"puid", "uuid", "maxW"}, new String[]{puid, uuid, maxW + ""});
    }

    /* renamed from: Wb */
    public static String m86926Wb(Context context, int noticeId, String sid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m86604A8(C2986a.f3180f + "apis/notice/setNoticeTop?", new String[]{"puid", C33668q.f128738h, "sid"}, new String[]{puid, noticeId + "", sid});
    }

    /* renamed from: X0 */
    public static String m86929X0(String replyUuid, String noteCid) {
        return m86604A8(C2986a.f3177c + "apis/invitation/deleteCommonReply?", new String[]{"replyUuid", "puid", "noteCid", C13436b.f46169f}, new String[]{replyUuid, AccountManager.m97946E().m97969F().getPuid(), noteCid, noteCid});
    }

    /* renamed from: X3 */
    public static String m86932X3(Context context, String department, String pname, int page, int pageSize, String mcode) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        return m87055f9("https://learn.chaoxing.com/v2apis/roster/getUsers?", new String[]{"type", "fid", C35198l.f133005g, "name", "uid", "cpage", "pageSize", C21097f.f77402m}, new String[]{"bycata", AccountManager.m97946E().m97969F().getFid(), department, pname, uid, page + "", pageSize + "", mcode}, true);
    }

    /* renamed from: X5 */
    public static String m86934X5(Context context, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id, int queryPrivate) {
        return m87055f9(C2986a.f3178d + "apis/activity/getActivitys_attention?", new String[]{"puid", "pageSize", "kw", "maxW", "index_updateTime", "index_Id", "version", "unitPrivate", "queryPrivate"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), pageSize + "", kw2, maxW + "", index_updateTime, index_Id, "20171103", AccountManager.m97946E().m97969F().getUnitConfigInfo().getUnitPrivate() + "", queryPrivate + ""}, true);
    }

    /* renamed from: Y0 */
    public static String m86943Y0(String replyUuid, String sid1, String productName) {
        return m86604A8(C2986a.f3177c + "comm/apis/reply/deleteCommonReply?", new String[]{"replyUuid", "puid", "sid1", "productName"}, new String[]{replyUuid, AccountManager.m97946E().m97969F().getPuid(), sid1, productName});
    }

    /* renamed from: Y5 */
    public static String m86948Y5(Context context, String friendsGroupId, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id) {
        return m87055f9(C2986a.f3178d + "apis/activity/getActivitys_friendsGroup?", new String[]{"puid", "friendsGroupId", "pageSize", "kw", "maxW", "index_updateTime", "index_Id"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), friendsGroupId, pageSize + "", kw2, maxW + "", index_updateTime, index_Id}, true);
    }

    /* renamed from: Ya */
    public static String m86953Ya(String uId, String groupId, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            if (!TextUtils.isEmpty(puid)) {
                return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/cmem/quitCircle?", new String[]{"puid", "bbsid"}, new String[]{puid, bbsid});
            }
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/cmem/quitCircle?", new String[]{"uid", "bbsid"}, new String[]{uId, bbsid});
        }
        if (!TextUtils.isEmpty(puid)) {
            return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/cmem/quitCircle?", new String[]{"puid", "circleId"}, new String[]{puid, groupId});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/cmem/quitCircle?", new String[]{"uid", "circleId"}, new String[]{uId, groupId});
    }

    /* renamed from: Z0 */
    public static String m86957Z0(String courseId, String classId, long folderId, int type, String cpi) {
        String strM86784M9 = m86784M9(courseId);
        String strM86784M92 = m86784M9(classId);
        if (C26117w.m106867s(cpi)) {
            String str = C40267b.f146614d + "mycourse/leftSlip?courseId=%s&classId=%s&catalogId=%d&type=%d";
            if (strM86784M92 == null) {
                strM86784M92 = "";
            }
            return String.format(str, strM86784M9, strM86784M92, Long.valueOf(folderId), Integer.valueOf(type));
        }
        String str2 = C40267b.f146614d + "mycourse/leftSlip?courseId=%s&classId=%s&catalogId=%d&type=%d&cpi=%s";
        if (strM86784M92 == null) {
            strM86784M92 = "";
        }
        return String.format(str2, strM86784M9, strM86784M92, Long.valueOf(folderId), Integer.valueOf(type), cpi);
    }

    /* renamed from: Z2 */
    public static String m86959Z2(Context context, int cpage, int pageSize, String cataids, String clearMsgByCataid) {
        return m87354z8("https://learn.chaoxing.com/apis/user/getUserValidateMsgs?", new String[]{"puid", "cpage", "pageSize", "status", "cataids", "clearMsgByCataid"}, new Object[]{AccountManager.m97946E().m97969F().getPuid(), Integer.valueOf(cpage), Integer.valueOf(pageSize), "0,1,-1,2,-2,3,4", cataids, clearMsgByCataid});
    }

    /* renamed from: Z3 */
    public static String m86960Z3(Context context, String department, String pname, String mcode, String fid) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        return m87055f9("https://learn.chaoxing.com/v2apis/roster/getUsers?", new String[]{"type", "fid", C35198l.f133005g, "name", "uid", "cpage", "pageSize", C21097f.f77402m}, new String[]{"bycata", fid + "", department, pname, uid, "1", "9999", mcode}, true);
    }

    /* renamed from: Z5 */
    public static String m86962Z5(Context context, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id) {
        return m87055f9(C2986a.f3178d + "apis/activity/getActivitys_me?", new String[]{"puid", "pageSize", "kw", "maxW", "index_updateTime", "index_Id"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), pageSize + "", kw2, maxW + "", index_updateTime, index_Id}, true);
    }

    /* renamed from: Zc */
    public static String m86969Zc(String puid, String groupId, String bbsid, int autoClearStatus) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "autoClearStatus"}, new String[]{puid, bbsid, autoClearStatus + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircleExtend?", new String[]{"puid", "circleId", "autoClearStatus"}, new String[]{puid, groupId, autoClearStatus + ""});
    }

    /* renamed from: a0 */
    public static String m86971a0(Context context) {
        return m87055f9(C2986a.f3177c + "apis/note_notebook/checkOrCreateNotebook?", new String[]{"puid"}, new String[]{AccountManager.m97946E().m97969F().getPuid()}, true);
    }

    /* renamed from: a2 */
    public static String m86973a2(String key, int page) throws UnsupportedEncodingException {
        if (!C26117w.m106867s(key)) {
            try {
                key = URLDecoder.decode(key, "UTF-8");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return m86604A8("https://learn.chaoxing.com/apis/scribe/getScribeAudioSearch?", new String[]{C28264d.f106600ap, "cpage", "type"}, new String[]{key, page + "", "android"});
    }

    /* renamed from: a6 */
    public static String m86977a6(Context context, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id) {
        return m87055f9(C2986a.f3178d + "apis/activity/getActivitysMeRead?", new String[]{"puid", "pageSize", "kw", "maxW", "index_updateTime", "index_Id"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), pageSize + "", kw2, maxW + "", index_updateTime, index_Id}, true);
    }

    /* renamed from: ab */
    public static String m86982ab(String uId, String circleId, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            if (!TextUtils.isEmpty(puid)) {
                return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/cmem/quitCircle?", new String[]{"puid", "bbsid"}, new String[]{puid, bbsid});
            }
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/cmem/quitCircle?", new String[]{"uid", "bbsid"}, new String[]{uId, bbsid});
        }
        if (!TextUtils.isEmpty(puid)) {
            return m86604A8(C2989d.m4505b().m4506a(circleId) + "apis/cmem/quitCircle?", new String[]{"puid", "circleId"}, new String[]{puid, circleId});
        }
        return m86604A8(C2989d.m4505b().m4506a(circleId) + "apis/cmem/quitCircle?", new String[]{"uid", "circleId"}, new String[]{uId, circleId});
    }

    /* renamed from: ad */
    public static String m86984ad(Context context, String folder_uuid, String folder_name) {
        return m86604A8(C2986a.f3180f + "apis/notice/updateFolder?", new String[]{"puid", "folder_uuid", C33936a.f129381c}, new String[]{AccountManager.m97946E().m97969F().getPuid(), folder_uuid, folder_name});
    }

    /* renamed from: b2 */
    public static String m86988b2(int type) {
        return String.format("https://authen.chaoxing.com/authsign/show?certifyType=%d", Integer.valueOf(type));
    }

    /* renamed from: b3 */
    public static String m86989b3(Context context, String noteCids, int contSize, int maxW) {
        String str;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String str2 = C2986a.f3177c + "apis/note_note/getOpenedNoteList2?";
        String[] strArr = {"puid", EpubSharedNoteActivity.f26865a, "contSize", "maxW"};
        if (contSize == 0) {
            str = "";
        } else {
            str = contSize + "";
        }
        return m87055f9(str2, strArr, new String[]{puid, noteCids, str, maxW + ""}, true);
    }

    /* renamed from: b6 */
    public static String m86992b6(Context context, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id) {
        return m87055f9(C2986a.f3178d + "apis/activity/getActivitys_unit?", new String[]{"puid", "fid", "pageSize", "kw", "maxW", "index_updateTime", "index_Id"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getFid(), pageSize + "", kw2, maxW + "", index_updateTime, index_Id}, true);
    }

    /* renamed from: b8 */
    public static String m86994b8(Context context, int page, int pageSize, int maxW) {
        return m86604A8(C2986a.f3179e + "/apis/circle/hideActivityCircles?", new String[]{"puid", "page", "pageSize", "maxW"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), page + "", pageSize + "", maxW + ""});
    }

    /* renamed from: bb */
    public static String m86997bb(Context context, String gid, String name) {
        return m87055f9("https://learn.chaoxing.com/apis/persongroup/updatePersonGroup?", new String[]{"tid", "puid", C35197k.f132975C, "name"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), gid, name}, true);
    }

    /* renamed from: bd */
    public static String m86999bd(Context context, String folder_uuid, String folder_name, int top2) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m86604A8(C2986a.f3180f + "apis/notice/updateFolder?", new String[]{"puid", "folder_uuid", C33936a.f129381c, "top"}, new String[]{puid, folder_uuid, folder_name, top2 + ""});
    }

    /* renamed from: c */
    public static String m87000c(Context context, String name, String pid, int ignored) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m87040e9("https://specie.chaoxing.com/apis/folder/addFolder?", new String[]{"puid", "name", "pid", C2965r.f3078k}, new String[]{puid, name, pid, ignored + ""});
    }

    /* renamed from: c0 */
    public static String m87001c0(Context context, String specieIds) {
        return m87055f9("https://specie.chaoxing.com/apis/message/clearNoRead?", new String[]{"puid", "specieIds"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), specieIds}, true);
    }

    /* renamed from: c1 */
    public static String m87002c1(Context context, String folder_uuids, String noticeIds) {
        return m86604A8(C2986a.f3180f + "apis/notice/deleteFolder?", new String[]{"puid", "folder_uuids", "noticeIds"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), folder_uuids, noticeIds});
    }

    /* renamed from: c4 */
    public static String m87005c4(Context context, String department, String pname) {
        return m87055f9("https://learn.chaoxing.com/v2apis/roster/getUsers?", new String[]{"type", C35198l.f133005g, "name", "uid", "cpage", "pageSize"}, new String[]{"byuid", department, pname, AccountManager.m97946E().m97969F().getUid(), "1", "9999"}, true);
    }

    /* renamed from: c7 */
    public static String m87008c7(Context context, String type, String duration, String number, String tags, String tagnumber, int client, int maxW) {
        int unitPrivate = AccountManager.m97946E().m97969F().getUnitConfigInfo().getUnitPrivate();
        return m87055f9("https://commendyd.chaoxing.com/apis/commend/randCommend?", new String[]{"type", "duration", OPPOHomeBader.f139275e, "tags", "tagnumber", "client", "maxW", "unitPrivate"}, new String[]{type, duration, number, tags, tagnumber, client + "", maxW + "", unitPrivate + ""}, true);
    }

    /* renamed from: c8 */
    public static String m87009c8(Context context, int page, int pageSize) {
        return m86604A8(C2986a.f3179e + "/apis/user/getShieldingUsers?", new String[]{"puid", "page", "pageSize"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), page + "", pageSize + ""});
    }

    /* renamed from: cb */
    public static String m87012cb(Context context, int noticeId, String sid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m86604A8(C2986a.f3180f + "apis/notice/readNotice?", new String[]{C33668q.f128738h, "sid", "puid"}, new String[]{noticeId + "", sid, puid});
    }

    /* renamed from: cc */
    public static String m87013cc(Context context, String gids) {
        return m87055f9("https://learn.chaoxing.com/apis/persongroup/updatePersonGroupNorder?", new String[]{"tid", "puid", "gids"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), gids}, true);
    }

    /* renamed from: cd */
    public static String m87014cd(String bbsid, String groupId) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/uploadCircleLogo?", new String[]{"puid", "bbsid"}, new String[]{puid, bbsid});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/uploadCircleLogo?", new String[]{"puid", "circleId"}, new String[]{puid, groupId});
    }

    /* renamed from: d */
    public static String m87015d(String replyUuid, String sid1) {
        return m86604A8(C2986a.f3177c + "comm/apis/praise/addReplyPraise?", new String[]{"replyUuid", "puid", "sid1"}, new String[]{replyUuid, AccountManager.m97946E().m97969F().getPuid(), sid1});
    }

    /* renamed from: d0 */
    public static String m87016d0(Context context, String noticeId, String idCodes) {
        return m87055f9(C2986a.f3180f + "apis/notice/clearNoticeRedDot?", new String[]{"puid", C33668q.f128738h, "idCodes"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), noticeId, idCodes}, true);
    }

    /* renamed from: d1 */
    public static String m87017d1(Context context, String id2) {
        return m87055f9("https://learn.chaoxing.com/apis/friend/delUserFriendGroup?", new String[]{"uid", C35197k.f132975C}, new String[]{AccountManager.m97946E().m97969F().getUid(), id2}, true);
    }

    /* renamed from: d5 */
    public static String m87021d5(int aid) {
        return String.format("https://mobilelearn.chaoxing.com/widget/active/getLiveActiveInfo?id=%s", Integer.valueOf(aid));
    }

    /* renamed from: d6 */
    public static String m87022d6(Context context, String lastUpdateTime, String page, String pageSize) {
        return m86604A8(C2986a.f3177c + "apis/note_notebook/getNotebookList2?", new String[]{"puid", "lastUpdateTime", "page", "pageSize"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), lastUpdateTime, page, pageSize});
    }

    /* renamed from: db */
    public static String m87027db(Context context, int noticeId, String sid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m86604A8(C2986a.f3180f + "apis/notice/recallNotice?", new String[]{C33668q.f128738h, "sid", "puid"}, new String[]{noticeId + "", sid, puid});
    }

    /* renamed from: dd */
    public static String m87029dd(String bbsid, String groupId, int isShowCircleChat) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "isShowCircleChat"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), bbsid, isShowCircleChat + ""});
    }

    /* renamed from: e */
    public static String m87030e(Context context, String folder_name) {
        return m86604A8(C2986a.f3180f + "apis/notice/addFolder?", new String[]{"puid", C33936a.f129381c}, new String[]{AccountManager.m97946E().m97969F().getPuid(), folder_name});
    }

    /* renamed from: e1 */
    public static String m87032e1(String folderId) {
        return m86604A8(C2986a.f3179e + "apis/circle_folder/deleteCircleFolder?", new String[]{"puid", "id"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), folderId});
    }

    /* renamed from: e3 */
    public static String m87034e3(Context context) {
        return m87040e9("https://specie.chaoxing.com/apis/folder/getFolders?", new String[]{"puid"}, new String[]{AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: e5 */
    public static String m87036e5(String courseId, String classId, String puid, int source) {
        return String.format("https://live.chaoxing.com/taskpagelive/gonewlive?courseId=%s&classId=%s&puid=%s&source=%s", courseId, classId, puid, Integer.valueOf(source));
    }

    /* renamed from: e6 */
    public static String m87037e6(Context context, String notebookCid, String kw2, int page, int pageSize, int maxW) {
        return m86604A8(C2986a.f3177c + "apis/note_rtfnote/getNoteList?", new String[]{"puid", "notebookCid", "kw", "page", "pageSize", "maxW"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), notebookCid, kw2, page + "", pageSize + "", maxW + ""});
    }

    /* renamed from: ea */
    public static String m87041ea(String bbsid, String groupId, int check) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircle?", new String[]{"puid", "bbsid", "check"}, new String[]{puid, bbsid, check + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircle?", new String[]{"puid", "circleId", "check"}, new String[]{puid, groupId, check + ""});
    }

    /* renamed from: eb */
    public static String m87042eb(int page, int size) {
        return String.format("https://home-yd.chaoxing.com/apis/data/getIdxSourceVoByPoolId?poolId=tushu&incode=000000&page=%s&pageSize=%s", Integer.valueOf(page), Integer.valueOf(size));
    }

    /* renamed from: ed */
    public static String m87044ed(String bbsid, String groupId, int isShowCircleCloud) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "isShowCircleCloud"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), bbsid, isShowCircleCloud + ""});
    }

    /* renamed from: f2 */
    public static String m87048f2(String bookId, String noteBookName, String noteBookIntro, int openState, String tag) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m86604A8("https://bookyd.chaoxing.com/apis/notebook/getBookNoteBook?", new String[]{"puid", RenameBookActivity.f20441j, "noteBookName", "noteBookIntro", "openState", "tag"}, new String[]{puid, bookId, noteBookName, noteBookIntro, openState + "", tag});
    }

    /* renamed from: f3 */
    public static String m87049f3(Context context, String noteId, int enterMarkType, int anonymous, int version, int maxW, int needCoopResource, int checkCooperate) {
        return m86604A8(C2986a.f3177c + "apis/note_note/getOpenedNote?", new String[]{"puid", "cid", "from", "anonymous", "version", "maxW", "needCoopResource", "checkCooperate"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), noteId, enterMarkType + "", anonymous + "", version + "", maxW + "", needCoopResource + "", checkCooperate + ""});
    }

    /* renamed from: f6 */
    public static String m87052f6(String noteId, int needCoopResource) {
        return m86604A8(C2986a.f3177c + "pc/note_note/getNoteDetail?", new String[]{"puid", "cid", "needCoopResource"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), noteId, needCoopResource + ""});
    }

    /* renamed from: f7 */
    public static String m87053f7(Context context, String file_url, String fileId, int rate, String format) {
        return m87055f9("https://appswh.chaoxing.com/apis/speech/getRecognizedSpeech?", new String[]{"puid", "file_url", "fileId", "rate", "format"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), file_url, fileId, rate + "", format}, true);
    }

    /* renamed from: g0 */
    public static String m87061g0(Context context, String id2, int page, int pageSize, int order, int maxW) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m86604A8(C2986a.f3177c + "apis/invitation/getCommonReplys?", new String[]{C13436b.f46169f, "puid", "page", "pageSize", C21091c.f77346c, "maxW"}, new String[]{id2, puid, page + "", pageSize + "", order + "", maxW + ""});
    }

    /* renamed from: g3 */
    public static String m87064g3(String noteIds) {
        return m86604A8(C2986a.f3177c + "apis/cooperate/getCooperateContent?", new String[]{"puid", "cids"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), noteIds});
    }

    /* renamed from: g6 */
    public static String m87067g6(Context context, String notebookCid, String kw2, int page, int pageSize, int maxW) {
        return m86604A8(C2986a.f3177c + "apis/note_note/getNoteList?", new String[]{"puid", "notebookCid", "kw", "page", "pageSize", "maxW"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), notebookCid, kw2, page + "", pageSize + "", maxW + ""});
    }

    /* renamed from: gd */
    public static String m87074gd(String bbsid, int showDelReason) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "showDelReason"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), bbsid, showDelReason + ""});
    }

    /* renamed from: h2 */
    public static String m87078h2(Context context, String cataId) {
        int i11 = context.getResources().getDisplayMetrics().densityDpi;
        return m87354z8("https://apps.chaoxing.com/apis/app/boundApps.jspx?", new String[]{C10256w.f34819A, "unitId", "fid", "page", "pageSize", "cataid", "version", "clientType", "uid", "rights", "dpi"}, new Object[]{Integer.valueOf(C26108n.f100227a), AccountManager.m97946E().m97969F().getDxfid(), AccountManager.m97946E().m97969F().getFid(), 1, 20000, cataId, C26108n.f100229c, Integer.valueOf(C26108n.f100228b), AccountManager.m97946E().m97969F().getUid(), Integer.valueOf(AccountManager.m97946E().m97969F().getRights()), Integer.valueOf(i11)});
    }

    /* renamed from: hc */
    public static String m87088hc(String uuid, long topicId) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106867s(uuid)) {
            return m86604A8(C2986a.f3179e + "apis/topic/topSet?", new String[]{"topicId", "puid"}, new String[]{topicId + "", puid + ""});
        }
        return m86604A8(C2986a.f3179e + "apis/topic/topSet?", new String[]{"uuid", "puid"}, new String[]{uuid, puid + ""});
    }

    /* renamed from: i */
    public static String m87090i(int isGroup, String chatManId, String hxMsgId, String groupType) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        return m87040e9("https://im.chaoxing.com/apis/message/addMessage?", new String[]{"isGroup", "hxMsgId", C2970w.f3128i, "chatManId", "groupType"}, new String[]{isGroup + "", hxMsgId, uid, chatManId, groupType});
    }

    /* renamed from: i1 */
    public static String m87092i1(Context context, int isGroup, String chatManId, String hxMsgId) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        return m87040e9("https://im.chaoxing.com/apis/message/revokeMessage?", new String[]{"isGroup", "hxMsgId", C2970w.f3128i, "chatManId"}, new String[]{isGroup + "", hxMsgId, uid, chatManId});
    }

    /* renamed from: i7 */
    public static String m87098i7(Context context) {
        return m86604A8("https://money.chaoxing.com/apis/packet/getRedPacketBless?", new String[]{"puid"}, new String[]{AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: i9 */
    public static String m87100i9(Context context, String page, String pageSize) {
        return m87055f9("https://learn.chaoxing.com/apis/persongroup/getPersonGroup?", new String[]{"tid", "puid", "page", "pageSize"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), page, pageSize}, true);
    }

    /* renamed from: ic */
    public static String m87103ic(String streamName, String vdoid) {
        return String.format("https://live.chaoxing.com/liveAPI/getlivestatus?streamName=%s&vdoid=%s", m86784M9(streamName), m86784M9(vdoid));
    }

    /* renamed from: j */
    public static String m87105j(String chat_id, int chat_type) {
        return m86604A8("https://im.chaoxing.com/apis/message/addMessageTransInfo?", new String[]{"puid", "chat_id", "chat_type"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), chat_id, chat_type + ""});
    }

    /* renamed from: j1 */
    public static String m87107j1(String puid, String groupId, String bbsid) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "/apis/cmem/clearNonCXCmems?", new String[]{"puid", "bbsid"}, new String[]{puid, bbsid});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "/apis/cmem/clearNonCXCmems?", new String[]{"puid", "circleId"}, new String[]{puid, groupId});
    }

    /* renamed from: j3 */
    public static String m87109j3(String courseId, String classId, int from) {
        return String.format("https://mobilelearn.chaoxing.com/phoneactivehistory/phonetimelist?courseId=%s&classId=%s&from=%d", courseId, classId, Integer.valueOf(from));
    }

    /* renamed from: j6 */
    public static String m87112j6(Context context, String noteBookCid) {
        return m87040e9(C2986a.f3177c + "apis/note_note/getNoteList2?", new String[]{"puid", "notebookCid"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), noteBookCid});
    }

    /* renamed from: j7 */
    public static String m87113j7(Context context) {
        return m86604A8("https://money.chaoxing.com/apis/packet/getVipRedPacketCfg?", new String[]{"uid", "puid"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: j9 */
    public static String m87115j9(Context context, String page, String pageSize) {
        return m87055f9("https://learn.chaoxing.com/apis/persongroup/getPersonUserGroup?", new String[]{"tid", "puid", "page", "pagesize"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), page, pageSize}, true);
    }

    /* renamed from: ja */
    public static String m87116ja(String uid, String uuid, String folderId, String folder_uuid, String bbsid) {
        if (C26117w.m106867s(folder_uuid)) {
            return m87131ka(uid, uuid, folderId, bbsid);
        }
        return m87354z8(C2989d.m4505b().m4506a(bbsid) + "apis/topic_folder/addTopicToFolder?", new String[]{"puid", "uuid", "folder_uuid"}, new Object[]{uid, uuid, folder_uuid});
    }

    /* renamed from: jd */
    public static String m87119jd(String bbsid, String groupId, int groupPublic) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircle?", new String[]{"puid", "bbsid", "isShow"}, new String[]{puid, bbsid, groupPublic + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircle?", new String[]{"puid", "circleId", "isShow"}, new String[]{puid, groupId, groupPublic + ""});
    }

    /* renamed from: k */
    public static String m87120k(String replyUuid, String relationId) {
        return m86604A8(C2986a.f3177c + "apis/praise/addNoteReplyPraise?", new String[]{"replyUuid", "puid", C13436b.f46169f}, new String[]{replyUuid, AccountManager.m97946E().m97969F().getPuid(), relationId});
    }

    /* renamed from: k1 */
    public static String m87122k1(Context context, int noticeId) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m86604A8(C2986a.f3180f + "apis/notice/deleteNotice?", new String[]{C33668q.f128738h, "puid"}, new String[]{noticeId + "", puid});
    }

    /* renamed from: k6 */
    public static String m87127k6(String noteCid, String lastValue, int pageSize, int page) {
        return m86604A8(C2986a.f3177c + "apis/praise/getNotePraisesWithPoff?", new String[]{"noteCid", "puid", "lastValue", "pageSize", "page"}, new String[]{noteCid, AccountManager.m97946E().m97969F().getPuid(), lastValue, pageSize + "", page + ""});
    }

    /* renamed from: k8 */
    public static String m87129k8(Context context, long id2) {
        return m87354z8("https://apps.chaoxing.com/apis/app/getRecMarkets.jspx?", new String[]{"pid", "uid", "fid", C10256w.f34819A, "version", "clientType"}, new Object[]{Long.valueOf(id2), AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getFid(), Integer.valueOf(C26108n.f100227a), C26108n.f100229c, Integer.valueOf(C26108n.f100228b)});
    }

    /* renamed from: kd */
    public static String m87134kd(String bbsid, String groupId, int showQRCode) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircle?", new String[]{"puid", "bbsid", "showQrcode"}, new String[]{puid, bbsid, showQRCode + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircle?", new String[]{"puid", "circleId", "showQrcode"}, new String[]{puid, groupId, showQRCode + ""});
    }

    /* renamed from: l */
    public static String m87135l(Context context, String folder_uuid, String noticeIds) {
        return m86604A8(C2986a.f3180f + "apis/notice/addNoticeToFolder?", new String[]{"puid", "folder_uuid", "noticeIds"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), folder_uuid, noticeIds});
    }

    /* renamed from: l5 */
    public static String m87141l5(String time) {
        return m86762L1("https://sso.chaoxing.com/apis/login/userLogin4Try.do?enc=%s", C26119y.m106929j0(time));
    }

    /* renamed from: l6 */
    public static String m87142l6(String noteId, String lastValue, int pageSize, int page) {
        return m86604A8(C2986a.f3177c + "apis/read/getNoteReadPersonsWithPoff?", new String[]{"puid", "noteCid", "lastValue", "pageSize", "page"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), noteId, lastValue, pageSize + "", page + ""});
    }

    /* renamed from: l7 */
    public static String m87143l7(Context context, int sourceType) {
        return m86604A8(C2986a.f3180f + "apis/remind/getRemindAuth?", new String[]{"puid", "sourceType"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), sourceType + ""});
    }

    /* renamed from: ld */
    public static String m87149ld(String bbsid, String groupId, int visible) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircle?", new String[]{"puid", "bbsid", "memberVisible"}, new String[]{bbsid, groupId, visible + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircle?", new String[]{"puid", "circleId", "memberVisible"}, new String[]{puid, groupId, visible + ""});
    }

    /* renamed from: m */
    public static String m87150m(Context context, int type, String relationId, int isPraise) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m86604A8(C2986a.f3180f + "apis/notice/addOrCancelPraise?", new String[]{"type", C13436b.f46169f, C33668q.f128740j, "puid"}, new String[]{type + "", relationId, isPraise + "", puid});
    }

    /* renamed from: m3 */
    public static String m87154m3(Context context, String type, int mMaxW, String kw2, String tag, int page, int pageSize) {
        return m86604A8(C2986a.f3180f + "apis/notice/myNotices?", new String[]{"type", "mMaxW", "kw", "tag", "page", "pageSize", "puid"}, new String[]{type, mMaxW + "", kw2, tag, page + "", pageSize + "", AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: m6 */
    public static String m87157m6(Context context, String noteId, int page, int pageSize) {
        return m86604A8(C2986a.f3177c + "apis/note_note/getNoteReadPersons?", new String[]{"puid", "noteCid", "page", "pageSize"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), noteId, page + "", pageSize + ""});
    }

    /* renamed from: m8 */
    public static String m87159m8(String puid, String groupId, String bbsid, int showPid) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "showPic"}, new String[]{puid, bbsid, showPid + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircleExtend?", new String[]{"puid", "circleId", "showPic"}, new String[]{puid, groupId, showPid + ""});
    }

    /* renamed from: m9 */
    public static String m87160m9(Context context, String puids) {
        return m87055f9("https://learn.chaoxing.com/apis/user/getUsersDepts?", new String[]{"puid"}, new String[]{AccountManager.m97946E().m97969F().getPuid()}, true);
    }

    /* renamed from: md */
    public static String m87164md(String bbsid, String groupId, int isShowPrice) {
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "isShowPrice"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), bbsid, isShowPrice + ""});
    }

    /* renamed from: n3 */
    public static String m87169n3(Context context, String type, int mMaxW, String kw2, String tag, int contSize, String msg_show, int page, int pageSize, String lastGetId) {
        return m86604A8(C2986a.f3180f + "apis/notice/myNotices_v2?", new String[]{"type", "mMaxW", "kw", "tag", "contSize", "msg_show", "page", "pageSize", "puid", "lastGetId"}, new String[]{type, mMaxW + "", kw2, tag, contSize + "", msg_show, page + "", pageSize + "", AccountManager.m97946E().m97969F().getPuid(), lastGetId});
    }

    /* renamed from: n5 */
    public static String m87171n5(String sid, String fid, String username, String password, int loginId, int loginType) {
        return m86762L1("https://auth.chaoxing.com/apis/passport/login4DX?sid=%s&fid=%s&uname=%s&pwd=%s&loginId=%d&loginType=%d", sid, fid, C26107m.m106669b(username), C26107m.m106669b(password), Integer.valueOf(loginId), Integer.valueOf(loginType));
    }

    /* renamed from: n8 */
    public static String m87174n8(Context context, String classId, String courseId) {
        return m87055f9("https://mobilelearn.chaoxing.com/pptactive/qlfileList?", new String[]{"uid", "classId", "courseId"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), classId, courseId}, false);
    }

    /* renamed from: o6 */
    public static String m87187o6(String uuid, int opt) {
        return String.format("https://x.chaoxing.com/apis/toScreen/noteToScreen?uuid=%s&opt=%s", uuid, Integer.valueOf(opt));
    }

    /* renamed from: od */
    public static String m87194od(String bbsid, String groupId, long validTime) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircle?", new String[]{"puid", "bbsid", "expireTime"}, new String[]{puid, bbsid, validTime + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircle?", new String[]{"puid", "circleId", "expireTime"}, new String[]{puid, groupId, validTime + ""});
    }

    /* renamed from: p */
    public static String m87195p(Context context, String id2, String addPersonIds, String delPersonIds) {
        return m87055f9("https://learn.chaoxing.com/apis/friend/addUserFriendGroup?", new String[]{"uid", C35197k.f132975C, "fids", "dfids"}, new String[]{AccountManager.m97946E().m97969F().getUid(), id2, addPersonIds, delPersonIds}, true);
    }

    /* renamed from: p0 */
    public static String m87196p0(Context context, String code, double latitude, double longitude) {
        return m86604A8("https://learn.chaoxing.com/apis/contact/createContactCode?", new String[]{"code", "puid", "latitude", "longitude"}, new String[]{code, AccountManager.m97946E().m97969F().getPuid(), latitude + "", longitude + ""});
    }

    /* renamed from: p2 */
    public static String m87198p2(Context context, String mid, String status) {
        return m87354z8("https://learn.chaoxing.com/apis/user/updateValidateMsgStatus?", new String[]{"puid", "mid", "status", "vs"}, new Object[]{AccountManager.m97946E().m97969F().getPuid(), mid, status, "1"});
    }

    /* renamed from: p4 */
    public static String m87200p4(String noteBookType, String tag) {
        return m86604A8(C2986a.f3177c + "apis/note_notebook/getFixedNotebook?", new String[]{"puid", "noteBookType", "tag"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), noteBookType + "", tag});
    }

    /* renamed from: p6 */
    public static String m87202p6(String notebookCid, String lastValue, int pageSize, int page) {
        return m86604A8(C2986a.f3177c + "apis/praise/getNotebookPraises?", new String[]{"notebookCid", "puid", "lastValue", "pageSize", "page"}, new String[]{notebookCid, AccountManager.m97946E().m97969F().getPuid(), lastValue, pageSize + "", page + ""});
    }

    /* renamed from: pa */
    public static String m87206pa(Context context, int maxW, String fields, int folderId, int mems_magnitude) {
        return m86605A9(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getFid(), maxW, folderId, fields, mems_magnitude);
    }

    /* renamed from: pd */
    public static String m87209pd(String bbsid, String groupId, int validate) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircle?", new String[]{"puid", "bbsid", "check"}, new String[]{puid, bbsid, validate + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircle?", new String[]{"puid", "circleId", "check"}, new String[]{puid, groupId, validate + ""});
    }

    /* renamed from: q6 */
    public static String m87217q6(String notebookCid, String lastValue, int pageSize, int page) {
        return m86604A8(C2986a.f3177c + "apis/read/getNotebookReadPersons?", new String[]{"puid", "notebookCid", "lastValue", "pageSize", "page"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), notebookCid, lastValue, pageSize + "", page + ""});
    }

    /* renamed from: qa */
    public static String m87221qa(Context context, String lastGetId, String type, String notice_type, int from, int pageSize) {
        return m86604A8(C2986a.f3180f + "apis/notice/myNotices_v2?", new String[]{"puid", "lastGetId", "type", "notice_type", "from", "pageSize"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), lastGetId, type, notice_type, from + "", pageSize + ""});
    }

    /* renamed from: qb */
    public static String m87222qb(String uId, int type, String kw2, int maxW, int page, int pageSize) {
        String str;
        if (C26117w.m106865q(kw2)) {
            str = "";
        } else {
            str = kw2;
        }
        return m86604A8("https://specie.chaoxing.com/apis/message/getMessageNewsList?", new String[]{"puid", "type", "kw", "maxW", "page", "pageSize", "version"}, new String[]{uId, type + "", str, maxW + "", page + "", pageSize + "", "20160429"});
    }

    /* renamed from: qd */
    public static String m87224qd(Context context) {
        return m87055f9("https://learn.chaoxing.com/apis/im/updatetUserImPass?", new String[]{"uid"}, new String[]{AccountManager.m97946E().m97969F().getUid()}, true);
    }

    /* renamed from: r1 */
    public static String m87227r1(String puid, String circleId, String bbsid, String uuid, String topicId) {
        if (C26117w.m106867s(bbsid)) {
            return m87257t1(circleId, puid, topicId);
        }
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/deleteTopic?", new String[]{"puid", "bbsid", "uuid"}, new String[]{puid, bbsid, uuid});
    }

    /* renamed from: r2 */
    public static String m87228r2(String groupId, int from) {
        return String.format("https://mobilelearn.chaoxing.com/phoneactivehistory/phonetimelist?chatId=%s&from=%d", groupId, Integer.valueOf(from));
    }

    /* renamed from: r6 */
    public static String m87232r6(Context context, String lastUpdateTime, String page, String pageSize) {
        return m86604A8(C2986a.f3177c + "apis/note_rtfnote/getNotesVersion?", new String[]{"puid", "lastUpdateTime", "page", "pageSize"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), lastUpdateTime, page, pageSize});
    }

    /* renamed from: r8 */
    public static String m87234r8(String courseId, String uuid) {
        return m86604A8("https://appswh.chaoxing.com/apis/teach/getTeachPlan?", new String[]{"puid", "courseId", "uuid"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), courseId, uuid});
    }

    /* renamed from: ra */
    public static String m87236ra(Context context, String lastGetId, String type, String notice_type, int from, int folderId, int pageSize, String read) {
        return m86604A8(C2986a.f3180f + "apis/notice/myNotices_v2?", new String[]{"puid", "lastGetId", "type", "notice_type", "from", "folderId", "pageSize", "read"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), lastGetId, type, notice_type, from + "", folderId + "", pageSize + "", read});
    }

    /* renamed from: rd */
    public static String m87239rd(Context context) {
        return m86604A8(C2986a.f3180f + "apis/notice/updateNotice?", new String[]{"puid"}, new String[]{AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: s1 */
    public static String m87242s1(String puid, String circleId, String bbsid, String uuid, String topicId, String reason) {
        if (C26117w.m106867s(bbsid)) {
            return m87257t1(circleId, puid, topicId);
        }
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/deleteTopic?", new String[]{"puid", "bbsid", "uuid", C8560b.f28065B}, new String[]{puid, bbsid, uuid, reason});
    }

    /* renamed from: s5 */
    public static String m87246s5(Context context) {
        return m86762L1(C8510b0.f27891Q0, AccountManager.m97946E().m97969F().getDxfid());
    }

    /* renamed from: s6 */
    public static String m87247s6(Context context, String lastUpdateTime, String page, String pageSize) {
        return m86604A8(C2986a.f3177c + "apis/note_note/getNotesVersion?", new String[]{"puid", "lastUpdateTime", "page", "pageSize"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), lastUpdateTime, page, pageSize});
    }

    /* renamed from: sa */
    public static String m87251sa(String uId, String kw2, int page, int pageSize, int maxW) {
        if (C26117w.m106865q(kw2)) {
            kw2 = "";
        }
        return m86604A8("https://specie.chaoxing.com/apis/message/myReplys2?", new String[]{"puid", "kw", "page", "pageSize", "maxW"}, new String[]{uId, kw2, page + "", pageSize + "", maxW + ""});
    }

    /* renamed from: sd */
    public static String m87254sd(Context context, String noticeId, int sourceType, int status, String remark) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m86604A8(C2986a.f3180f + "apis/other/updateNoticeApprove?", new String[]{"puid", C33668q.f128738h, C33654c.a.f128542f, "status", "remark"}, new String[]{puid, noticeId, sourceType + "", status + "", remark});
    }

    /* renamed from: t4 */
    public static String m87260t4(Context context) {
        return m86604A8(C2986a.f3180f + "apis/notice/getFolders?", new String[]{"puid"}, new String[]{AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: t5 */
    public static String m87261t5(Context context, String id2, String receiver) {
        return m86762L1("https://mc.m.5read.com/apis/message/messageDetail.jspx?id=%s&uid=%s&receiver=%s&clientType=android", id2, AccountManager.m97946E().m97969F().getUid(), receiver);
    }

    /* renamed from: t6 */
    public static String m87262t6(String lastUpdateTime, String lastAuxValue, String pageSize, int needCount) {
        return m86604A8(C2986a.f3177c + "apis/note_note/getNotesVersionWithPoff?", new String[]{"puid", "lastUpdateTime", "lastAuxValue", "pageSize", "needCount"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), lastUpdateTime, lastAuxValue, pageSize, needCount + ""});
    }

    /* renamed from: ta */
    public static String m87266ta(String uId, String kw2, String lastValue, int pageSize, int maxW) {
        if (C26117w.m106865q(kw2)) {
            kw2 = "";
        }
        return m86604A8("https://specie.chaoxing.com/apis/message/myReplysWithPoff?", new String[]{"puid", "kw", "lastValue", "pageSize", "maxW"}, new String[]{uId, kw2, lastValue + "", pageSize + "", maxW + ""});
    }

    /* renamed from: u */
    public static String m87270u(Context context, String folderId, String msgId, int type) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m87040e9("https://specie.chaoxing.com/apis/folder/addToFolder?", new String[]{"puid", "folderId", RemoteMessageConst.MSGID, "type"}, new String[]{puid, folderId, msgId, type + ""});
    }

    /* renamed from: u0 */
    public static String m87271u0(Context context) {
        return String.format("https://mobilelearn.chaoxing.com/pingfen/chatPingfen?tid=%s&uid=%s", AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: u3 */
    public static String m87274u3(String parentId, String folderName, int shareType, Context context) {
        if (C26117w.m106865q(parentId)) {
            parentId = "";
        }
        return m87304w3(new String[]{"pid", "cfname", "uid", "shareType", "version"}, new String[]{parentId, folderName, AccountManager.m97946E().m97969F().getUid(), shareType + "", C26108n.f100229c});
    }

    /* renamed from: u4 */
    public static String m87275u4(Context context, int page, int pageSize) {
        String str;
        String uid = AccountManager.m97946E().m97969F().getUid();
        String[] strArr = {"uid", "cpage", "pageSize"};
        String str2 = "";
        if (page == 0) {
            str = "";
        } else {
            str = page + "";
        }
        if (pageSize != 0) {
            str2 = pageSize + "";
        }
        return m87055f9("https://learn.chaoxing.com/apis/friend/getUserFriendGroup?", strArr, new String[]{uid, str, str2}, true);
    }

    /* renamed from: u5 */
    public static String m87276u5(Context context, int cataId, String clientId, long time, int page, int pageSize) {
        return m86762L1("https://mc.m.5read.com/apis/message/messageList.jspx?cataid=%d&clientid=%s&areaid=%s&unitid=%s&uid=%s&time=%d&cpage=%d&pageSize=%d&clientType=android", Integer.valueOf(cataId), clientId, f80785w, AccountManager.m97946E().m97969F().getDxfid(), AccountManager.m97946E().m97969F().getUid(), Long.valueOf(time), Integer.valueOf(page), Integer.valueOf(pageSize));
    }

    /* renamed from: u6 */
    public static String m87277u6(Context context, int id2, String sid, String s_noticeId, int maxW) {
        return m86604A8(C2986a.f3180f + "apis/notice/getNotice?", new String[]{"id", "sid", "s_noticeId", "maxW", "puid"}, new String[]{id2 + "", sid, s_noticeId + "", maxW + "", AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: u9 */
    public static String m87280u9(Context context) {
        return m86604A8("https://money.chaoxing.com/apis/pay/getPurse?", new String[]{"uid", "puid"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: ua */
    public static String m87281ua(String uId, int maxW, int order, int page, int pageSize, String kw2) {
        String str;
        if (C26117w.m106865q(kw2)) {
            str = "";
        } else {
            str = kw2;
        }
        return m86604A8(C2986a.f3179e + "apis/topic/myTopics?", new String[]{"uid", "maxW", C21091c.f77346c, "page", "pageSize", "kw"}, new String[]{uId, String.valueOf(maxW), String.valueOf(order), String.valueOf(page), String.valueOf(pageSize), str});
    }

    /* renamed from: uc */
    public static String m87283uc(String groupId, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/topSet?", new String[]{"bbsid", "puid"}, new String[]{bbsid, puid});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/topSet?", new String[]{"circleId", "puid"}, new String[]{groupId, puid});
    }

    /* renamed from: v0 */
    public static String m87286v0(String uid, String puid, String folderName) {
        if (!TextUtils.isEmpty(puid)) {
            return m86604A8(C2986a.f3179e + "apis/circle_folder/addCircleFolder?", new String[]{"puid", "name"}, new String[]{puid, folderName});
        }
        return m86604A8(C2986a.f3179e + "apis/circle_folder/addCircleFolder?", new String[]{"uid", "name"}, new String[]{uid, folderName});
    }

    /* renamed from: v3 */
    public static String m87289v3(String parentId, String folderName, Context context) {
        if (C26117w.m106865q(parentId)) {
            parentId = "";
        }
        return m87304w3(new String[]{"pid", "cfname", "uid", "version"}, new String[]{parentId, folderName, AccountManager.m97946E().m97969F().getUid(), C26108n.f100229c});
    }

    /* renamed from: v6 */
    public static String m87292v6(Context context, String type, String tag, String lastGetId, int pageSize) {
        return m86604A8(C2986a.f3180f + "apis/notice/myNotices_v2?", new String[]{"type", "tag", "puid", "lastGetId", "pageSize"}, new String[]{type, tag, AccountManager.m97946E().m97969F().getPuid(), lastGetId, pageSize + ""});
    }

    /* renamed from: v7 */
    public static String m87293v7(Context context, String cataId) {
        return m87354z8("https://apps.chaoxing.com/apis/app/appInfos.jspx?", new String[]{C10256w.f34819A, "unitId", "fid", "uid", "version", "clientType", "cataid", "page", "pageSize"}, new Object[]{Integer.valueOf(C26108n.f100227a), AccountManager.m97946E().m97969F().getDxfid(), AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid(), C26108n.f100229c, Integer.valueOf(C26108n.f100228b), cataId, 1, 10000});
    }

    /* renamed from: v9 */
    public static String m87295v9(long topicId) {
        return String.format("https://mobilelearn.chaoxing.com/widget/discuss/wordCloud?topicId=%s", Long.valueOf(topicId));
    }

    /* renamed from: vb */
    public static String m87297vb(String streamName, String vdoid) {
        return String.format("https://live.chaoxing.com/liveAPI/newLiveDetail?streamName=%s&vdoid=%s", m86784M9(streamName), m86784M9(vdoid));
    }

    /* renamed from: vd */
    public static String m87299vd(String puid, String groupId, String bbsid, int replyListOrderType) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/updateCircleExtend?", new String[]{"puid", "bbsid", "replyListOrderType"}, new String[]{puid, bbsid, replyListOrderType + ""});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/updateCircleExtend?", new String[]{"puid", "circleId", "replyListOrderType"}, new String[]{puid, groupId, replyListOrderType + ""});
    }

    /* renamed from: w5 */
    public static String m87306w5(Context context, String clientId, String msgId) {
        return m86762L1(C8510b0.f27901V0, clientId, AccountManager.m97946E().m97969F().getUid(), msgId);
    }

    /* renamed from: w6 */
    public static String m87307w6(Context context, String type, int mMaxW, String kw2, String tag, int contSize, int page, int pageSize) {
        return m86604A8(C2986a.f3180f + "apis/notice/myNotices?", new String[]{"type", "mMaxW", "kw", "tag", "contSize", "page", "pageSize", "puid"}, new String[]{type, mMaxW + "", kw2, tag, contSize + "", page + "", pageSize + "", AccountManager.m97946E().m97969F().getPuid()});
    }

    /* renamed from: w9 */
    public static String m87310w9(long topicId) {
        return String.format("https://mobilelearn.chaoxing.com/widget/discuss/wordCloudPage?topicId=%s", Long.valueOf(topicId));
    }

    /* renamed from: x */
    public static String m87315x(Context context, String fuid, String fpuid, String gids) {
        return m87055f9("https://learn.chaoxing.com/apis/friend/addUserFollow?", new String[]{"uid", "puid", "followedUid", "followedPuid", "gids", "alias"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), fuid, fpuid, gids, null}, true);
    }

    /* renamed from: x0 */
    public static String m87316x0(Context context, int appType) {
        return m87055f9("https://live.chaoxing.com/zhibo/newchatzhibo?", new String[]{"tid", "uid", "appType"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), appType + ""}, false);
    }

    /* renamed from: x3 */
    public static String m87319x3(String uid, String puid, String groupId, String bbsid, String pcode, String invite) {
        if (!TextUtils.isEmpty(bbsid)) {
            if (!TextUtils.isEmpty(puid)) {
                return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/circleGroupChat2?", new String[]{"puid", "bbsid", "pcode", C10256w.f34845x}, new String[]{puid, bbsid, pcode, invite});
            }
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/circle/circleGroupChat2?", new String[]{"uid", "bbsid", "pcode", C10256w.f34845x}, new String[]{uid, bbsid, pcode, invite});
        }
        if (!TextUtils.isEmpty(puid)) {
            return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/circleGroupChat2?", new String[]{"puid", "circleId", "pcode", C10256w.f34845x}, new String[]{puid, groupId, pcode, invite});
        }
        return m86604A8(C2989d.m4505b().m4506a(groupId) + "apis/circle/circleGroupChat2?", new String[]{"uid", "circleId", "pcode", C10256w.f34845x}, new String[]{uid, groupId, pcode, invite});
    }

    /* renamed from: x5 */
    public static String m87321x5(String msgId) {
        return m87055f9("https://message.chaoxing.com/apis/msg/messageDetail?", new String[]{"puid", "id", "version"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), msgId, "20190725"}, true);
    }

    /* renamed from: x6 */
    public static String m87322x6(String sign) {
        return m86604A8(C2986a.f3180f + "apis/notice/getNoReadCount?", new String[]{"puid", C10256w.f34819A, "sign", "red_dots"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), String.valueOf(C26108n.f100227a), sign, "1"});
    }

    /* renamed from: xa */
    public static String m87326xa(String puid, int type, String kw2, int maxW, int pageSize, String lastValue) {
        if (C26117w.m106865q(kw2)) {
            kw2 = "";
        }
        return m86604A8("https://specie.chaoxing.com/apis/message/getMsgNewsListWithPoff?", new String[]{"puid", "type", "kw", "maxW", "pageSize", "lastValue"}, new String[]{puid, type + "", kw2, maxW + "", pageSize + "", lastValue});
    }

    /* renamed from: xb */
    public static String m87327xb(Context context, int isGroup, String chatManId, String hxMsgId) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        return m87040e9("https://im.chaoxing.com/apis/message/revokeMessage?", new String[]{"isGroup", "hxMsgId", C2970w.f3128i, "chatManId"}, new String[]{isGroup + "", hxMsgId, uid, chatManId});
    }

    /* renamed from: xd */
    public static String m87329xd(String streamName, String vdoid, int status, int flag) {
        return String.format("https://live.chaoxing.com/liveAPI/updateLiveStatus?streamName=%s&vdoid=%s&liveStatus=%d&forbiddenReview=%d", m86784M9(streamName), m86784M9(vdoid), Integer.valueOf(status), Integer.valueOf(flag));
    }

    /* renamed from: y0 */
    public static String m87331y0(Context context, int type) {
        return m87055f9("https://live.chaoxing.com/zhibo/noteLive?", new String[]{"userId", "type"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), String.valueOf(type)}, false);
    }

    /* renamed from: y2 */
    public static String m87333y2(Context context, String chatManId, boolean isGroup, long last_msg_time, int pageSize) {
        String str;
        String str2;
        String uid = AccountManager.m97946E().m97969F().getUid();
        String[] strArr = {C2970w.f3128i, "chat_man_id", "msg_status", "last_msg_time", "pageSize"};
        if (isGroup) {
            str = "0";
        } else {
            str = "1";
        }
        if (last_msg_time == 0) {
            str2 = "";
        } else {
            str2 = last_msg_time + "";
        }
        return m87040e9("https://im.chaoxing.com/apis/message/getHistory?", strArr, new String[]{uid, chatManId, str, str2, pageSize + ""});
    }

    /* renamed from: y5 */
    public static String m87336y5(Context context, int speciesId, String extend_param, String kw2, int page, int pageSize) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        return m87055f9(C2986a.f3179e + "apis/message/getMessageList?", new String[]{C2970w.f3128i, "id", "extend_param", "kw", "page", "pageSize"}, new String[]{uid, speciesId + "", extend_param, kw2, page + "", pageSize + ""}, true);
    }

    /* renamed from: y6 */
    public static String m87337y6(Context context, int noticeId, String sid, String noticeUUID, String kw2, String lastId, int pageSize) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return m86604A8(C2986a.f3180f + "apis/notice/getOtherReaders?", new String[]{"puid", C33668q.f128738h, "sid", "noticeUUID", "kw", "lastId", "pageSize"}, new String[]{puid, noticeId + "", sid, noticeUUID, kw2, lastId, pageSize + ""});
    }

    /* renamed from: yb */
    public static String m87342yb() {
        return m86757Kb();
    }

    /* renamed from: yc */
    public static String m87343yc(String bbsid, String puid, String kw2, int maxW, int order, int folderId, String tags, String folder_uuid) {
        String str;
        if (!TextUtils.isEmpty(folder_uuid)) {
            str = folder_uuid;
            if (str.equals("0")) {
                return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getTopTopicList?", new String[]{"bbsid", "puid", "kw", "maxW", C21091c.f77346c, "folder_uuid", "tags"}, new String[]{bbsid, puid, kw2, String.valueOf(maxW), String.valueOf(order), "", tags});
            }
        } else {
            str = folder_uuid;
        }
        if (!TextUtils.isEmpty(str)) {
            return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getTopTopicList?", new String[]{"bbsid", "puid", "kw", "maxW", C21091c.f77346c, "folder_uuid", "tags"}, new String[]{bbsid, puid, kw2, String.valueOf(maxW), String.valueOf(order), str, tags});
        }
        return m86604A8(C2989d.m4505b().m4506a(bbsid) + "apis/topic/getTopTopicList?", new String[]{"bbsid", "puid", "kw", "maxW", C21091c.f77346c, "folderId", "tags"}, new String[]{bbsid, puid, kw2, String.valueOf(maxW), String.valueOf(order), String.valueOf(folderId), tags});
    }

    /* renamed from: z */
    public static String m87345z(Context context, String name) {
        return m87055f9("https://learn.chaoxing.com/apis/persongroup/addPersonGroup?", new String[]{"tid", "puid", "name"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), name}, true);
    }

    /* renamed from: z0 */
    public static String m87346z0(Context context, int appType) {
        return m87055f9("https://mobilelearn.chaoxing.com/answer/productAnswerView?", new String[]{"tid", "uid", "appType"}, new String[]{AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), appType + ""}, false);
    }

    /* renamed from: z2 */
    public static String m87348z2(Context context, String folderId, long index_insertTime, int pageSize) {
        String str;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String[] strArr = {"puid", "folderId", RemoteMessageConst.MSGID, "pageSize"};
        String str2 = "";
        if (index_insertTime == 0) {
            str = "";
        } else {
            str = index_insertTime + "";
        }
        if (pageSize > 0) {
            str2 = pageSize + "";
        }
        return m87040e9("https://specie.chaoxing.com/apis/folder/getChatList?", strArr, new String[]{puid, folderId, str, str2});
    }

    /* renamed from: z3 */
    public static String m87349z3(String uid, String name, int check, int groupPublic, String folderid, String groupIntroduct) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(puid)) {
            return m86604A8(C2986a.f3179e + "apis/circle/addCircle?", new String[]{"puid", "name", "check", "folderId", "introduce"}, new String[]{puid, name, check + "", folderid, groupIntroduct});
        }
        return m86604A8(C2986a.f3179e + "apis/circle/addCircle?", new String[]{"uid", "name", "check", "folderId", "introduce"}, new String[]{uid, name, check + "", folderid, groupIntroduct});
    }

    /* renamed from: z5 */
    public static String m87351z5(Context context, String sign, String fid) {
        return m87055f9("https://specie.chaoxing.com/apis/message/getSpecies?", new String[]{"puid", "sign", "version", "fid"}, new String[]{AccountManager.m97946E().m97969F().getPuid(), sign, f80763a, fid}, true);
    }

    /* renamed from: z6 */
    public static String m87352z6(Context context, String relationId, String lastId, int pageSize, int order) {
        return m86604A8(C2986a.f3180f + "apis/notice/getPraises_v2?", new String[]{"puid", "type", C13436b.f46169f, "lastId", "pageSize", C21091c.f77346c}, new String[]{AccountManager.m97946E().m97969F().getPuid(), "0", relationId, String.valueOf(lastId), String.valueOf(pageSize), String.valueOf(order)});
    }

    /* renamed from: zd */
    public static String m87359zd(Context context, String gid, String name) {
        return m87055f9("https://learn.chaoxing.com/apis/friend/updateUserFriendGroup?", new String[]{"uid", C35197k.f132975C, "name"}, new String[]{AccountManager.m97946E().m97969F().getUid(), gid, name}, true);
    }
}
