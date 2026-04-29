package p684jg;

import android.content.Context;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import ml.C37768e;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jg.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C35150i {
    /* renamed from: a */
    public static String m139495a(Context context, String courseId, String puid) {
        String strM155333p = C37768e.m155323q(context).m155333p(AccountManager.m97946E().m97969F().getUid(), courseId);
        StringBuilder sb2 = new StringBuilder(C40267b.f146614d);
        sb2.append("gas/course?id=");
        sb2.append(courseId);
        if (!C26117w.m106867s(strM155333p)) {
            sb2.append("&personid=");
            sb2.append(strM155333p);
        }
        sb2.append("&userid=");
        sb2.append(puid);
        sb2.append("&fields=id,name,role,objectid,app,mappingcourseid,imageurl,bbsid,app,teacherfactor,schools,personid,appinfo,");
        sb2.append("coursesetting.fields(id,courseid,hiddencoursecover,hiddenwrongset),");
        sb2.append("clazz.fields(id,name,chatid,bbsid,studentcount,invitecode,visiblescore).rankid(2)");
        sb2.append("&view=json");
        return sb2.toString();
    }

    /* renamed from: b */
    public static String m139496b(Context context, String courseId, String puid) {
        String strM155333p = C37768e.m155323q(context).m155333p(AccountManager.m97946E().m97969F().getUid(), courseId);
        StringBuilder sb2 = new StringBuilder(C40267b.f146614d);
        sb2.append("gas/course?id=");
        sb2.append(courseId);
        if (!C26117w.m106867s(strM155333p)) {
            sb2.append("&personid=");
            sb2.append(strM155333p);
        }
        sb2.append("&userid=");
        sb2.append(puid);
        sb2.append("&fields=clazz.fields(id,name,chatid,bbsid,studentcount,invitecode).rankid(2)");
        sb2.append("&view=json");
        return sb2.toString();
    }
}
