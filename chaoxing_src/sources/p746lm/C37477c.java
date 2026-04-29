package p746lm;

import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lm.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final /* synthetic */ class C37477c {
    /* renamed from: a */
    public static String m154035a(String courseId, String classId) {
        return String.format("https://mooc1-api.chaoxing.com/course-ans/courseportal/cxstudy/protal?courseId=%s&clazzId=%s", courseId, classId);
    }

    /* renamed from: k */
    public static String m154045k(String courseId) {
        return String.format("https://cv-p.chaoxing.com/teaching/toAuthorize?courseId=%s", courseId);
    }

    /* renamed from: l */
    public static String m154046l(String courseId) {
        return String.format("https://cv-p.chaoxing.com/teaching/importCoursePage?courseId=%s", courseId);
    }

    /* renamed from: n */
    public static String m154048n(String courseId, String fid) {
        return String.format("https://mobilelearn.chaoxing.com/page/ppt/mobile/addPlan?fid=%s&courseId=%s", fid, courseId);
    }

    /* renamed from: o */
    public static String m154049o(String courseId, String clazzId) {
        return String.format("https://mobilelearn.chaoxing.com/widget/teachingPlan/pptListView?courseId=%s&classId=%s", courseId, clazzId);
    }

    /* renamed from: q */
    public static String m154051q(String courseId) {
        return String.format("https://mobilelearn.chaoxing.com/widget/teachingPlan/teachingPlanListView?courseId=%s&choiceBox=1", courseId);
    }

    /* renamed from: r */
    public static String m154052r(String fid, String courseId, String classId) {
        return String.format("https://mobilelearn.chaoxing.com/page/active/mobile/mobileActiveRecycleBin?fid=%s&courseId=%s&classId=%s", fid, courseId, classId);
    }

    /* renamed from: s */
    public static String m154053s(String courseId, String fid) {
        return String.format("https://jczt.chaoxing.com/fanyaCoursePage?moocid=%s&schoolid=%s", courseId, fid);
    }

    /* renamed from: t */
    public static String m154054t(String courseId, String clazzId) {
        return String.format("https://mobilelearn.chaoxing.com/widget/whiteboard/addwb?courseId=%s&classId=%s", courseId, clazzId);
    }

    /* renamed from: b */
    public static String m154036b(String courseId, String userId, String personid) {
        return String.format(C40267b.f146614d + "gas/course?id=%s&userid=%s&personid=%s&fields=clazz.fields(id,name,chatid,bbsid,studentcount,invitecode).rankid(2)&view=json", courseId, userId, personid);
    }

    /* renamed from: c */
    public static String m154037c(String coureId, String userId) {
        return String.format(C40267b.f146614d + "gas/course?id=%s&userid=%s&fields=role,personid,bbsid,bulletformat,teacherfactor,objectid,id,infocontent,name,mappingcourseid,classscore,imageurl,isfiled,createrid,coursesetting.fields(id,courseid,hiddencoursecover)&isteachcourse=true&view=json", coureId, userId);
    }

    /* renamed from: d */
    public static String m154038d(String coureId, String userId, String personid) {
        return String.format(C40267b.f146614d + "gas/course?id=%s&userid=%s&personid=%s&fields=role,belongschoolid,personid,bbsid,bulletformat,teacherfactor,objectid,id,charge,infocontent,schools,name,mappingcourseid,classscore,imageurl,isfiled,createrid,coursestate,appinfo,clazz.fields(id,name,chatid,bbsid,studentcount,invitecode,visiblescore).rankid(2),coursesetting.fields(id,courseid,hiddencoursecover)&isteachcourse=true&view=json", coureId, userId, personid);
    }

    /* renamed from: e */
    public static String m154039e(String courseId) {
        return String.format(C40267b.f146614d + "course/%s.html", courseId);
    }

    /* renamed from: h */
    public static String m154042h(String courseId, String classId, int openMode) {
        return String.format(C40267b.f146614d + "work/phone/workLib-list?courseId=%s&classId=%s&openMode=%s", courseId, classId, Integer.valueOf(openMode));
    }

    /* renamed from: i */
    public static String m154043i() {
        return C40267b.f146614d + "mycourse/getdropclazzlist?backDataType=1";
    }

    /* renamed from: j */
    public static String m154044j(String dropClazzRecordId) {
        return String.format(C40267b.f146614d + "visit/recoveryDropClazzRecord?dropClazzRecordId=%s", dropClazzRecordId);
    }

    /* renamed from: m */
    public static String m154047m(String id2, String courseid) {
        return String.format(C40267b.f146614d + "gas/knowledge?id=%s&courseid=%s&fields=id,name,card.fields(id,description,title,cardorder)", id2, courseid);
    }

    /* renamed from: p */
    public static String m154050p() {
        return "https://m.chaoxing.com/mobile/searchbox?type=select";
    }

    /* renamed from: f */
    public static String m154040f(String fid, int funTag, String folderId) {
        return String.format("https://cv-p.chaoxing.com/teaching/mobileIndex?fid=%s&funTag=%d&folderId=%s", fid, Integer.valueOf(funTag), folderId);
    }

    /* renamed from: g */
    public static String m154041g(String fid, int funTag, String folderId) {
        return String.format("https://cv-p.chaoxing.com/teaching/mobileIndex?wfid=%s&funTag=%d&folderId=%s", fid, Integer.valueOf(funTag), folderId);
    }
}
