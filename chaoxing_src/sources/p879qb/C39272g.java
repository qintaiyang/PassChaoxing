package p879qb;

import com.android.common.utils.HttpUtils;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import java.security.NoSuchAlgorithmException;
import p584ft.C33154n;
import p684jg.InterfaceC35144c;
import p963tb.C40267b;
import p963tb.C40268c;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qb.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39272g {

    /* renamed from: a */
    public C39267b f142761a;

    /* renamed from: b */
    public String m159837b() {
        StringBuilder sb2 = new StringBuilder(C40492a.f147820b);
        sb2.append("knowledge?id=");
        sb2.append(this.f142761a.m159802u());
        sb2.append("&courseid=");
        sb2.append(this.f142761a.m159796o());
        sb2.append("&fields=");
        sb2.append("id,optype,parentnodeid,indexorder,label,layer,name,begintime,createtime,lastmodifytime,status,jobUnfinishedCount,clickcount,openlock,");
        sb2.append("card.fields(id,knowledgeid,title,knowledgeTitile,description,cardorder,usetp).contentcard(all)");
        sb2.append("&view=json");
        if (C40268c.f146635b) {
            sb2.replace(0, C40267b.f146611a.length(), C40267b.f146614d);
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public String m159838c() {
        StringBuilder sb2 = new StringBuilder(C40267b.f146611a);
        sb2.append("job/myjobsnodesmap?nodes=");
        sb2.append(this.f142761a.m159802u());
        if (!C26117w.m106867s(this.f142761a.m159804w())) {
            sb2.append("&cpi=");
            sb2.append(this.f142761a.m159804w());
        }
        sb2.append("&userid=");
        sb2.append(AccountManager.m97946E().m97969F().getPuid());
        sb2.append("&clazzid=");
        sb2.append(this.f142761a.m159792k());
        sb2.append("&courseid=");
        sb2.append(this.f142761a.m159796o());
        sb2.append("&view=json");
        if (C40268c.f146635b) {
            sb2.replace(0, C40267b.f146611a.length(), C40267b.f146614d);
        }
        return sb2.toString();
    }

    /* renamed from: e */
    public String m159840e(boolean isStudent) {
        StringBuilder sb2 = new StringBuilder(C40492a.f147820b);
        if (isStudent) {
            if (C26117w.m106867s(this.f142761a.m159804w())) {
                sb2.append("clazz?id=");
                sb2.append(this.f142761a.m159792k());
            } else {
                sb2.append("clazz?id=");
                sb2.append(this.f142761a.m159792k());
                sb2.append("&personid=");
                sb2.append(this.f142761a.m159804w());
            }
            sb2.append("&fields=id,name,state,isstart,isfiled,chatid,bbsid,studentcount,invitecode,course.fields(");
            sb2.append("id,name,bbsid,imageurl,teacherfactor,mappingcourseid,bulletformat,");
            sb2.append("knowledge.fields(id,indexOrder,optype,parentnodeid,label,layer,status,begintime,endtime,clickcount,finishcount,openlock,unfinishcount,newchapterrule).type(video))");
            sb2.append("&view=json");
        } else {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            if (C26117w.m106865q(puid)) {
                puid = "";
            }
            boolean zEquals = "teacher".equals(this.f142761a.m159793l());
            if (C26117w.m106867s(this.f142761a.m159804w())) {
                sb2.append("course?id=");
                sb2.append(this.f142761a.m159796o());
            } else {
                sb2.append("course?id=");
                sb2.append(this.f142761a.m159796o());
                sb2.append("&personid=");
                sb2.append(this.f142761a.m159804w());
            }
            sb2.append("&userid=");
            sb2.append(puid);
            sb2.append("&fields=id,bbsid,name,imageurl,teacherfactor,mappingcourseid,role,personid,bulletformat,");
            sb2.append(zEquals ? "clazz.fields(id,name,state,isstart,isfiled,chatid,bbsid,studentcount,invitecode).rankid(2)," : "");
            sb2.append("knowledge.fields(id,indexOrder,optype,parentnodeid,label,layer,status,begintime).display(1).ut(t).judgeTecherIsHidden(1)");
            sb2.append("&view=json");
        }
        if (C40268c.f146635b) {
            sb2.replace(0, C40267b.f146611a.length(), C40267b.f146614d);
        }
        return sb2.toString();
    }

    public C39272g(C39267b dataSource) {
        this.f142761a = dataSource;
    }

    /* renamed from: a */
    public String m159836a(String cardId) throws NoSuchAlgorithmException {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String strM159796o = this.f142761a.m159796o();
        String strM134641f = C33154n.m134641f(strM159796o + puid + InterfaceC35144c.f132714f);
        if (cardId == null) {
            return C40492a.m164799m(strM159796o, this.f142761a.m159802u());
        }
        return C40492a.m164804n(cardId, strM159796o, puid, strM134641f);
    }

    /* renamed from: d */
    public String m159839d() {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            return "";
        }
        String str = String.format(C40492a.m164846v1(), this.f142761a.m159802u(), puid, this.f142761a.m159792k(), this.f142761a.m159796o(), this.f142761a.m159804w());
        if (C40268c.f146635b) {
            return str.replace(C40267b.f146611a, C40267b.f146614d);
        }
        return str;
    }

    /* renamed from: f */
    public String m159841f() {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            return "";
        }
        String encode = HttpUtils.getEncode();
        String strM159796o = this.f142761a.m159796o();
        String strM159792k = this.f142761a.m159792k();
        String strM159802u = this.f142761a.m159802u();
        String strM164755d0 = C40492a.m164755d0(puid, strM159796o, strM159792k, strM159802u, this.f142761a.m159804w(), encode);
        if (C40268c.f146635b) {
            return C40492a.m164743a3(puid, strM159796o, strM159792k, strM159802u, this.f142761a.m159804w(), encode);
        }
        return strM164755d0;
    }
}
