package p684jg;

import com.android.common.utils.HttpUtils;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import p963tb.C40267b;
import p963tb.C40268c;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jg.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C35149h {
    /* renamed from: e */
    public static String m139492e(String fid) {
        return String.format("https://passport2.chaoxing.com/api/cookies?fid=%s", fid);
    }

    /* renamed from: b */
    public static String m139489b(String personId, String courseId) {
        StringBuilder sb2 = new StringBuilder(C40267b.f146611a);
        sb2.append("gas/course?id=");
        sb2.append(courseId);
        if (!C26117w.m106867s(personId)) {
            sb2.append("&personid=");
            sb2.append(personId);
        }
        sb2.append("&fields=id,name,role,objectid,app,mappingcourseid,bulletformat,imageurl,privately,teacherfactor,expandreadstate,");
        sb2.append("coursesetting.fields(id,courseid,hiddencoursecover,hiddenwrongset),");
        sb2.append("knowledge.fields(id,name,indexOrder,parentnodeid,status,layer,label,begintime).display(1)");
        sb2.append("&view=json");
        if (C40268c.f146635b) {
            sb2.replace(0, C40267b.f146611a.length(), C40267b.f146614d);
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public static String m139490c(String clazzId, String personId) {
        StringBuilder sb2 = new StringBuilder(C40267b.f146611a);
        sb2.append("gas/clazz?id=");
        sb2.append(clazzId);
        sb2.append("&personid=");
        sb2.append(personId);
        sb2.append("&fields=id,bbsid,classscore,isstart,allowdownload,chatid,name,state,isfiled,visiblescore,hideclazz,begindate,forbidintoclazz,");
        sb2.append("coursesetting.fields(id,courseid,hiddencoursecover,coursefacecheck),");
        sb2.append("course.fields(id,belongschoolid,name,infocontent,objectid,app,appinfo,bulletformat,mappingcourseid,imageurl,teacherfactor,jobcount,");
        sb2.append("knowledge.fields(id,name,indexOrder,parentnodeid,status,isReview,layer,label,jobcount,begintime,endtime,clickcount,finishcount,openlock,unfinishcount,newchapterrule,attachment.fields(id,type,objectid,extension).type(video)))");
        sb2.append("&view=json");
        if (C40268c.f146635b) {
            sb2.replace(0, C40267b.f146611a.length(), C40267b.f146614d);
        }
        return sb2.toString();
    }

    /* renamed from: d */
    public static String m139491d() {
        return "https://passport2.chaoxing.com/api/cookie";
    }

    /* renamed from: g */
    public static String m139494g() {
        return C40267b.f146614d + "gas/taskmsg?id=%s&userid=%s&type=%s&limit=%s&offset=%s&order=time&orderway=%s&fields=id,userid,taskrefid,classid,courseid,taskcreatetime,taskopentime,taskendtime,status,type,coursename,coursecover,title,dotaskurl,clientexam,finishstandard&view=json";
    }

    /* renamed from: a */
    public static String m139488a(String courseid, String clazzid, String userid, String personId) {
        if (C26117w.m106867s(personId)) {
            return String.format(C40267b.f146614d + "gas/clazzperson?courseid=%s&clazzid=%s&userid=%s&view=json&fields=clazzid,popupagreement,personid,clazzname,createtime", courseid, clazzid, userid);
        }
        return String.format(C40267b.f146614d + "gas/clazzperson?courseid=%s&clazzid=%s&userid=%s&personid=%s&view=json&fields=clazzid,popupagreement,personid,clazzname,createtime", courseid, clazzid, userid, personId);
    }

    /* renamed from: f */
    public static String m139493f(String courseId, String clazzId, String chapterId, String personId) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String encode = HttpUtils.getEncode();
        String strM164755d0 = C40492a.m164755d0(puid, courseId, clazzId, chapterId, personId, encode);
        if (C40268c.f146635b) {
            return C40492a.m164743a3(puid, courseId, clazzId, chapterId, personId, encode);
        }
        return strM164755d0;
    }
}
