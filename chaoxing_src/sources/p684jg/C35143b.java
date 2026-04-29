package p684jg;

import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jg.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final /* synthetic */ class C35143b {
    /* renamed from: h */
    public static String m139383h(String courseId) {
        return String.format("https://mobilelearn.chaoxing.com/widget/teachingPlan/teachPlan_App?courseId=%s&choiceBox=1&DB_STRATEGY=COURSEID&STRATEGY_PARA=courseId&pageType=1", courseId);
    }

    /* renamed from: j */
    public static String m139385j(String clazzId, String cpi, String courseId) {
        return String.format("https://jcxygl.chaoxing.com/lab_m/#/redirect?key=labTemplate/report/my&courseId=%s", courseId);
    }

    /* renamed from: l */
    public static String m139387l(String id2) {
        return String.format("https://v1.chaoxing.com/teaching/teachUnitIndex?courseId=%s", id2);
    }

    /* renamed from: m */
    public static String m139388m(String courseId, String clazzId, String cpi, String bbsId) {
        return String.format("https://mooc2-ans.chaoxing.com/topic-ans/phone/index.html#/tempPage?courseId=%s&clazzId=%s&cpi=%s&ut=t&bbsId=%s", courseId, clazzId, cpi, bbsId);
    }

    /* renamed from: o */
    public static String m139390o(String classId, String courseId, String cpi, String topicId) {
        return String.format("https://mooc2-ans.chaoxing.com/topic-ans/phone/index.html#/knowledgeDetailTeacher?courseId=%s&clazzId=%s&cpi=%s&ut=t&topicId=%s", courseId, classId, cpi, topicId);
    }

    /* renamed from: s */
    public static String m139394s(String classId, String courseId, String cpi, String topicId, String isMicroCourse) {
        return String.format("https://mooc1-api.chaoxing.com/exam/phone/selftest-list?courseId=%s&classId=%s&cpi=%s&microTopicId=%s&isMicroCourse=%s", courseId, classId, cpi, topicId, isMicroCourse);
    }

    /* renamed from: t */
    public static String m139395t(String courseid, String clazzid, String cpi, String ut2, String t11, String stuenc) {
        return String.format("https://sx.chaoxing.com/training/page/stu/app?courseid=%s&clazzid=%s&cpi=%s&ut=%s&t=%s&stuenc=%s", courseid, clazzid, cpi, ut2, t11, stuenc);
    }

    /* renamed from: v */
    public static String m139397v(String courseId, String belongschoolid) {
        return String.format("https://task.chaoxing.com/mobile/teacherMyTask/myTaskList?courseId=%s&belongschoolid=%s&type=course", courseId, belongschoolid);
    }

    /* renamed from: w */
    public static String m139398w(String courseid, String clazzid, String cpi, String ut2, String t11, String stuenc) {
        return String.format("https://sx.chaoxing.com/training/page/teacher/app?courseid=%s&clazzid=%s&cpi=%s&ut=%s&t=%s&enc=%s", courseid, clazzid, cpi, ut2, t11, stuenc);
    }

    /* renamed from: a */
    public static String m139376a(String courseId, String knowledgeId, String cardId, String clazzId, String cpi, String objectId, String ut2) {
        return String.format(C40267b.f146614d + "mooc-ans/course/phone/ai-video-summary?courseid=%s&knowledgeid=%s&cardid=%s&clazzid=%s&cpi=%s&objectid=%s&ut=%s", courseId, knowledgeId, cardId, clazzId, cpi, objectId, ut2);
    }

    /* renamed from: c */
    public static String m139378c(String courseId, String clazzId, String personId) {
        return String.format(C40267b.f146614d + "mycourse/to-agreement?courseid=%s&clazzid=%s&personid=%s", courseId, clazzId, personId);
    }

    /* renamed from: d */
    public static String m139379d() {
        return C40267b.f146614d + "ai-ans/chat/get-chat-window";
    }

    /* renamed from: e */
    public static String m139380e(String courseId, String classId, String personId) {
        return String.format(C40267b.f146614d + "phone/data/api/certificate-download?courseId=%s&clazzId=%s", courseId, classId);
    }

    /* renamed from: f */
    public static String m139381f(String courseId, String courseName, int type, String role) {
        return String.format(C40267b.f146614d + "mooc-ans/course/phone/courselistdata?courseId=%s&query=%s&action=%s&role=%s", courseId, courseName, Integer.valueOf(type), role);
    }

    /* renamed from: g */
    public static String m139382g(String courseId, String classId, String cpi) {
        return String.format(C40267b.f146614d + "work/task-list?courseId=%s&classId=%s&cpi=%s", courseId, classId, cpi);
    }

    /* renamed from: i */
    public static String m139384i(String courseId, String unitId, String personId) {
        return String.format(C40267b.f146614d + "knowledge/unit/listknowledge?view=json&courseid=%s&unitid=%s&cpi=%s", courseId, unitId, personId);
    }

    /* renamed from: k */
    public static String m139386k() {
        return "https://sharewh2.xuexi365.com/share/15a12d39-650f-411f-8b1e-946fa7836ffa?t=3";
    }

    /* renamed from: q */
    public static String m139392q(String courseId, String classId, String ut2) {
        return String.format(C40267b.f146614d + "phone/data?courseId=%s&classId=%s&ut=%s", courseId, classId, ut2);
    }

    /* renamed from: u */
    public static String m139396u(String courseId, String classId, String cpi) {
        return String.format(C40267b.f146614d + "mooc-ans/exam/phone/task-list?courseId=%s&classId=%s&cpi=%s", courseId, classId, cpi);
    }

    /* renamed from: x */
    public static String m139399x(String id2) {
        return "https://kb.chaoxing.com/res/app/curriculum/schedule.html?role=1";
    }

    /* renamed from: y */
    public static String m139400y(String courseId, String courseName, int type) {
        return String.format(C40267b.f146614d + "mooc-ans/course/phone/courselistdata?courseId=%s&query=%s&action=%s&role=t", courseId, courseName, Integer.valueOf(type));
    }

    /* renamed from: z */
    public static String m139401z(String classId, String courseId, String cpi) {
        return String.format(C40267b.f146614d + "phone/moocanalysis/selfscoredetail?classId=%s&courseId=%s&cpi=%s", classId, courseId, cpi);
    }

    /* renamed from: b */
    public static String m139377b(int type) {
        return String.format("https://mobile3.chaoxing.com/fanya/coursetransfer?type=%d", Integer.valueOf(type));
    }

    /* renamed from: n */
    public static String m139389n(String classId, String courseId, String cpi, String bbsId, String personId) {
        return String.format("https://mooc2-ans.chaoxing.com/topic-ans/phone/index.html#/tempPage?clazzId=%s&courseId=%s&cpi=%s&bbsId=%s&personId=%s&ut=s&t=%s", classId, courseId, cpi, bbsId, personId, Long.valueOf(System.currentTimeMillis()));
    }

    /* renamed from: p */
    public static String m139391p(String classId, String courseId, String cpi, String topicId) {
        return String.format("https://mooc2-ans.chaoxing.com/topic-ans/phone/index.html#/knowledgeDetail?clazzId=%s&courseId=%s&cpi=%s&topicId=%s&ut=s&t=%s", classId, courseId, cpi, topicId, Long.valueOf(System.currentTimeMillis()));
    }

    /* renamed from: r */
    public static String m139393r(String courseId, String puid, String fid, int opration) {
        return String.format("https://mobilelearn.chaoxing.com/widget/chooseClass?courseId=%s&uid=%s&fid=%s&opration=%d", courseId, puid, fid, Integer.valueOf(opration));
    }
}
