package p032ap;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiIntentData;
import com.chaoxing.aicore.data.AiIntentExtra;
import com.chaoxing.aicore.data.AiIntentListData;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aicore.data.AiResource;
import com.chaoxing.aicore.data.AiResourceData;
import com.chaoxing.aicore.persistent.message.C5806l;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.stream.C5829c;
import com.chaoxing.aicore.request.C5906f;
import com.chaoxing.aicore.request.C5907g;
import com.chaoxing.aicore.request.C5929s;
import com.chaoxing.aicore.request.agent.InterfaceC5882a;
import com.chaoxing.aicore.request.model.AgentResult;
import com.chaoxing.aicore.request.model.CloudData;
import com.chaoxing.aicore.request.model.CloudResult;
import com.chaoxing.aicore.request.model.CloudSearchResponse;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.MessageSearchResult;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.FolderShare;
import com.chaoxing.mobile.course.persistence.C11585k;
import com.chaoxing.mobile.forward.ForwardHeader;
import com.chaoxing.mobile.notify.C19069i;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.resource.ResNotice;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMConversation;
import com.taobao.accs.common.Constants;
import hk.C33659h;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p011aa.C0117a;
import p1063wv.C41243d;
import p1145z4.C41869a;
import p1147z6.C41879b;
import p495cp.C32288b;
import p495cp.C32289c;
import p495cp.C32290d;
import p553ep.C32877a;
import p584ft.C33154n;
import p684jg.C35143b;
import p761m6.C37666d;
import p777n5.C37875a;
import p777n5.C37876b;
import p874q5.C39198a;
import p910r5.C39444a;
import p956t4.C40159b;
import p958t6.C40206j;
import p958t6.InterfaceC40207k;
import p961t9.C40262a;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.C40447f;
import p978u5.C40448g;
import p978u5.C40450i;
import p978u5.C40459r;
import p978u5.C40461t;
import p983ub.C40492a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ap.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2784a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ap.a$a */
    public class a implements C40206j.a {

        /* renamed from: a */
        public final /* synthetic */ String f2715a;

        /* renamed from: b */
        public final /* synthetic */ String f2716b;

        /* renamed from: c */
        public final /* synthetic */ String f2717c;

        public a(final String val$msgId, final String val$intentId, final String val$finalContent) {
            this.f2715a = val$msgId;
            this.f2716b = val$intentId;
            this.f2717c = val$finalContent;
        }

        @Override // p958t6.C40206j.a
        /* renamed from: a */
        public Object mo2885a(InterfaceC40207k task) {
            List list;
            if (!(task instanceof C32288b) || (list = (List) ((C32288b) task).f146472c) == null || list.size() <= 3) {
                return null;
            }
            return list.subList(0, 3);
        }

        @Override // p958t6.C40206j.a
        /* renamed from: b */
        public void mo2886b(InterfaceC40207k task) {
            List list = task instanceof C32290d ? (List) ((C32290d) task).f146472c : task instanceof C32289c ? (List) ((C32289c) task).f146472c : null;
            if (list == null) {
                C40461t c40461tM19394n = C5807m.m19394n("未找到该用户");
                c40461tM19394n.m164458Y(this.f2715a);
                MessageCenter.m19324q().m19338v(c40461tM19394n);
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((AiIntentData) it.next()).setType(this.f2716b);
            }
            C40450i c40450iM19385e = C5807m.m19385e(this.f2715a);
            AiIntentListData aiIntentListData = new AiIntentListData();
            aiIntentListData.setData(new ArrayList());
            aiIntentListData.setAnswer("为您找到以下信息");
            aiIntentListData.setType(this.f2716b);
            aiIntentListData.setExtra(C2784a.m2862d(this.f2716b, this.f2717c));
            c40450iM19385e.m164424x0(aiIntentListData);
            c40450iM19385e.m164423w0().getData().addAll(list);
            MessageCenter.m19324q().m19338v(c40450iM19385e);
        }

        @Override // p958t6.C40206j.a
        public void onCancel() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x035e  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC40454m m2858C(AbstractC40445d askMessage, String msgId, AiData data, Uri uri) throws NumberFormatException, UnsupportedEncodingException {
        int i11;
        if (uri == null) {
            return C5807m.m19394n("指令参数错误");
        }
        String path = uri.getPath();
        if (C0117a.m582d(path)) {
            return C5807m.m19394n("指令参数错误");
        }
        if (C37875a.f139858M.equals(path)) {
            return m2863e(data, uri, m2864f(C8104e.m30969l().m30979m().getString(C8207R.string.site_id_res_course), C8104e.m30969l().m30979m().getString(C8207R.string.bookCollections_myCourse), "https://home-yd.chaoxing.com/res/images/home/cxjt/applicationWhite/mycourse.png"));
        }
        if (C37875a.f139859N.equals(path)) {
            try {
                String strDecode = URLDecoder.decode(uri.getQueryParameter("courseName"), "UTF-8");
                return C26117w.m106867s(strDecode) ? C5807m.m19394n("暂不支持该指令") : m2879u((FragmentActivity) C8104e.m30969l().m30980n(), strDecode, data, uri);
            } catch (Exception unused) {
                return C5807m.m19394n("指令参数错误");
            }
        }
        if (C37875a.f139860O.equals(path)) {
            try {
                String strDecode2 = URLDecoder.decode(uri.getQueryParameter("courseName"), "UTF-8");
                return C26117w.m106867s(strDecode2) ? C5807m.m19394n("暂不支持该指令") : m2877s((FragmentActivity) C8104e.m30969l().m30980n(), strDecode2, data, uri);
            } catch (Exception unused2) {
                return C5807m.m19394n("指令参数错误");
            }
        }
        if (C37875a.f139861P.equals(path)) {
            String queryParameter = uri.getQueryParameter("courseName");
            if (!C26117w.m106867s(queryParameter)) {
                try {
                    queryParameter = URLDecoder.decode(queryParameter, "UTF-8");
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            return m2878t(queryParameter, data, uri);
        }
        if (C37875a.f139862Q.equals(path)) {
            String queryParameter2 = uri.getQueryParameter("courseName");
            if (!C26117w.m106867s(queryParameter2)) {
                try {
                    queryParameter2 = URLDecoder.decode(queryParameter2, "UTF-8");
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            return m2881w(queryParameter2, data, uri);
        }
        if (C37875a.f139863R.equals(path)) {
            String queryParameter3 = uri.getQueryParameter("courseName");
            if (!C26117w.m106867s(queryParameter3)) {
                try {
                    queryParameter3 = URLDecoder.decode(queryParameter3, "UTF-8");
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
            return m2882x(queryParameter3, data, uri);
        }
        if (C37875a.f139865T.equals(path)) {
            String queryParameter4 = uri.getQueryParameter("courseName");
            if (!C26117w.m106867s(queryParameter4)) {
                try {
                    queryParameter4 = URLDecoder.decode(queryParameter4, "UTF-8");
                } catch (Exception e14) {
                    e14.printStackTrace();
                }
            }
            return m2880v(C8104e.m30969l().m30979m(), queryParameter4, data, uri);
        }
        if (C37875a.f139864S.equals(path)) {
            String queryParameter5 = uri.getQueryParameter("courseName");
            if (!C26117w.m106867s(queryParameter5)) {
                try {
                    queryParameter5 = URLDecoder.decode(queryParameter5, "UTF-8");
                } catch (Exception e15) {
                    e15.printStackTrace();
                }
            }
            return m2876r((FragmentActivity) C8104e.m30969l().m30980n(), queryParameter5, data, uri);
        }
        if (C37875a.f139856K.equals(path)) {
            String queryParameter6 = uri.getQueryParameter("courseName");
            if (!C26117w.m106867s(queryParameter6)) {
                try {
                    queryParameter6 = URLDecoder.decode(queryParameter6, "UTF-8");
                } catch (Exception e16) {
                    e16.printStackTrace();
                }
            }
            return m2875q((FragmentActivity) C8104e.m30969l().m30980n(), queryParameter6, data, uri);
        }
        if (C37875a.f139851F.equals(path)) {
            return m2863e(data, uri, m2864f("res_shoujianxiang", "收件箱", "https://home-yd.chaoxing.com/res/images/home/cxjt/app/shoujianxiang.png"));
        }
        if (C37875a.f139854I.equals(path)) {
            return m2863e(data, uri, m2864f("tongxunlu", "通讯录", "https://home-yd.chaoxing.com/res/images/home/cxjt/app/tongxunlu.png"));
        }
        if (C37875a.f139893s.equals(path)) {
            return m2863e(data, uri, m2864f(C8104e.m30969l().m30979m().getString(C8207R.string.site_id_res_cloud), C8104e.m30969l().m30979m().getString(C8207R.string.mine_cloud), "https://home-yd.chaoxing.com/res/images/home/cxjt/app/yunpan.png"));
        }
        if (C37875a.f139894t.equals(path)) {
            String queryParameter7 = uri.getQueryParameter("shareId");
            String queryParameter8 = uri.getQueryParameter("resId");
            String strDecode3 = "资源文件夹";
            try {
                strDecode3 = URLDecoder.decode(uri.getQueryParameter("folderName"), "UTF-8");
            } catch (Exception e17) {
                e17.printStackTrace();
            }
            return (C26117w.m106865q(queryParameter8) && TextUtils.isEmpty(queryParameter7)) ? C5807m.m19394n("指令参数错误") : m2863e(data, uri, m2874p(queryParameter8, strDecode3, queryParameter7));
        }
        if (C37875a.f139900z.equals(path)) {
            return m2863e(data, uri, m2864f(C8104e.m30969l().m30979m().getString(C8207R.string.site_id_my_bookshelf), C8104e.m30969l().m30979m().getString(C8207R.string.mine_bookshelf), "https://home-yd.chaoxing.com/res/images/home/cxjt/app/shujia.png"));
        }
        if (C37875a.f139847B.equals(path)) {
            m2860b(C39198a.f142503a, data, uri, msgId);
            return C5807m.m19401u();
        }
        if (C37875a.f139848C.equals(path)) {
            m2860b("100001", data, uri, msgId);
            return C5807m.m19401u();
        }
        if (C37875a.f139846A.equals(path)) {
            return m2863e(data, uri, m2864f(C8104e.m30969l().m30979m().getString(C8207R.string.site_id_kebiao), "课表", "https://home-yd.chaoxing.com/res/images/home/cxjt/applicationWhite/timetable.png"));
        }
        if (C37875a.f139884j.equals(path)) {
            Resource resourceM2864f = m2864f("res_note_book", "笔记本", "https://home-yd.chaoxing.com/res/images/home/cxjt/app/bijiben.png");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("newPage", 1);
                resourceM2864f.setExtInfo(jSONObject.toString());
            } catch (Exception e18) {
                e18.printStackTrace();
            }
            return m2863e(data, uri, resourceM2864f);
        }
        if (C37875a.f139892r.equals(path)) {
            String queryParameter9 = uri.getQueryParameter("fileType");
            return (C0117a.m582d(queryParameter9) || !C10355f0.m39487j0(queryParameter9)) ? C5807m.m19394n("暂不支持该指令") : m2856A((FragmentActivity) C8104e.m30969l().m30980n(), queryParameter9, data, uri);
        }
        if (C37875a.f139857L.equals(path)) {
            return m2884z((FragmentActivity) C8104e.m30969l().m30980n(), data, uri);
        }
        if (C37875a.f139878d.equals(path)) {
            String queryParameter10 = uri.getQueryParameter("noticeType");
            JSONObject jSONObject2 = new JSONObject();
            try {
                i11 = Integer.parseInt(queryParameter10);
            } catch (Exception e19) {
                e = e19;
                i11 = 0;
            }
            try {
                jSONObject2.put(Constants.KEY_SEND_TYPE, i11);
            } catch (Exception e21) {
                e = e21;
                e.printStackTrace();
                Resource resourceM2864f2 = m2864f("fatongzhi", i11 != 0 ? "发站内信" : "发通知", i11 != 0 ? "http://p.cldisk.com/star3/origin/1f699a05390ef07f54d27e9b9d396f66.png" : "http://p.cldisk.com/star3/origin/02a6d4377246d85f904f0e92394895ee.png");
                resourceM2864f2.setExtInfo(jSONObject2.toString());
                return m2863e(data, uri, resourceM2864f2);
            }
            Resource resourceM2864f22 = m2864f("fatongzhi", i11 != 0 ? "发站内信" : "发通知", i11 != 0 ? "http://p.cldisk.com/star3/origin/1f699a05390ef07f54d27e9b9d396f66.png" : "http://p.cldisk.com/star3/origin/02a6d4377246d85f904f0e92394895ee.png");
            resourceM2864f22.setExtInfo(jSONObject2.toString());
            return m2863e(data, uri, resourceM2864f22);
        }
        if (C37875a.f139879e.equals(path)) {
            return m2871m(C8104e.m30969l().m30980n(), data, uri);
        }
        if (C37875a.f139880f.equals(path)) {
            return m2857B(data, uri);
        }
        if (C37875a.f139881g.equals(path)) {
            return m2883y(data, uri);
        }
        if (C37875a.f139883i.equals(path)) {
            return m2863e(data, uri, m2864f(C39444a.f143188e, "写笔记", "https://p.cldisk.com/star3/origin/735f972f140c053d915ad680ebb2ca3c.png"));
        }
        if (C37875a.f139885k.equals(path)) {
            return m2863e(data, uri, m2864f(C39444a.f143190g, "工作日志", "https://p.cldisk.com/star3/origin/91016497ae370e238076d1fe3fde31c9"));
        }
        if (C37875a.f139887m.equals(path)) {
            return m2863e(data, uri, m2864f(C8104e.m30969l().m30979m().getString(C8207R.string.site_id_wifi_punch_clock), "Wifi打卡", "https://p.cldisk.com/star3/origin/36f86d80a159a9cd05868f35a7312fc4"));
        }
        if (C37875a.f139888n.equals(path)) {
            return m2863e(data, uri, m2864f("res_schedule", "待办", "https://home-yd.chaoxing.com/res/images/home/cxjt/app/daiban.png"));
        }
        if (C37875a.f139889o.equals(path)) {
            String queryParameter11 = uri.getQueryParameter("url");
            String queryParameter12 = uri.getQueryParameter("logo");
            String queryParameter13 = uri.getQueryParameter("title");
            if (C0117a.m582d(queryParameter11)) {
                return C5807m.m19394n("暂不支持该指令");
            }
            try {
                queryParameter11 = URLDecoder.decode(queryParameter11, "UTF-8");
                queryParameter12 = URLDecoder.decode(queryParameter12, "UTF-8");
                queryParameter13 = URLDecoder.decode(queryParameter13, "UTF-8");
            } catch (Exception e22) {
                e22.printStackTrace();
            }
            return C5807m.m19381a(data, queryParameter13, queryParameter12, C40262a.m163454g(m2865g(queryParameter11, queryParameter13, queryParameter12)));
        }
        if (C37875a.f139899y.equals(path)) {
            return m2863e(data, uri, m2864f(C39444a.f143184a, "扫一扫", "https://p.cldisk.com/star3/origin/648434f7b3dbaf3caf28020c3fdeed58.png"));
        }
        if (C37875a.f139850E.equals(path)) {
            return m2863e(data, uri, m2864f(C39444a.f143187d, "创建群聊", "https://p.cldisk.com/star3/origin/31e9eec703e278cd0d31c97cdaa2ceaf.png"));
        }
        if (C37875a.f139852G.equals(path)) {
            String queryParameter14 = uri.getQueryParameter("chatname");
            if (C0117a.m583e(queryParameter14)) {
                return C5807m.m19394n("暂不支持该指令");
            }
            try {
                return m2872n((FragmentActivity) C8104e.m30969l().m30980n(), URLDecoder.decode(queryParameter14, "UTF-8"), data, uri);
            } catch (Exception unused3) {
                return C5807m.m19394n("指令参数错误");
            }
        }
        if (C37875a.f139853H.equals(path)) {
            String queryParameter15 = uri.getQueryParameter("chatcontent");
            if (C0117a.m583e(queryParameter15)) {
                return C5807m.m19394n("暂不支持该指令");
            }
            try {
                return m2873o((FragmentActivity) C8104e.m30969l().m30980n(), URLDecoder.decode(queryParameter15, "UTF-8"), data, uri);
            } catch (Exception unused4) {
                return C5807m.m19394n("指令参数错误");
            }
        }
        if (C37875a.f139896v.equals(path)) {
            return m2863e(data, uri, m2864f(C8104e.m30969l().m30979m().getString(C8207R.string.site_id_scholarship), "学术资源", "https://p.cldisk.com/star3/origin/9205bdf6412e712486eb17f814b73da7"));
        }
        if (C37875a.f139877c0.equals(path)) {
            C40448g c40448gM19382b = C5807m.m19382b(data, uri);
            c40448gM19382b.m164406z0(C37876b.m155856a());
            return c40448gM19382b;
        }
        if (C37875a.f139867V.equals(path)) {
            AgentResult agentResult = new AgentResult();
            try {
                StringBuilder sb2 = new StringBuilder();
                for (String str : uri.getQueryParameterNames()) {
                    if ("data".equals(str)) {
                        sb2.append(new JSONObject(URLDecoder.decode(uri.getQueryParameter(str), "UTF-8")).getString("url"));
                    } else if (sb2.toString().contains("?")) {
                        sb2.append("&");
                        sb2.append(str);
                        sb2.append("=");
                        sb2.append(uri.getQueryParameter(str));
                    } else {
                        sb2.append("?");
                        sb2.append(str);
                        sb2.append("=");
                        sb2.append(uri.getQueryParameter(str));
                    }
                }
                agentResult.setResultType(2);
                agentResult.setUrl(sb2.toString());
            } catch (Exception e23) {
                e23.printStackTrace();
            }
            return m2869k(askMessage, msgId, agentResult, data);
        }
        if (C37875a.f139870Y.equals(path)) {
            AgentResult agentResult2 = new AgentResult();
            try {
                StringBuilder sb3 = new StringBuilder();
                Iterator<String> it = uri.getQueryParameterNames().iterator();
                while (it.hasNext()) {
                    sb3.append(uri.getQueryParameter(it.next()));
                }
                agentResult2.setResultType(4);
                agentResult2.setUrl(sb3.toString());
            } catch (Exception e24) {
                e24.printStackTrace();
            }
            return m2869k(askMessage, msgId, agentResult2, data);
        }
        if (Objects.equals(path, C37875a.f139868W)) {
            AgentResult agentResult3 = new AgentResult();
            agentResult3.setResultType(3);
            agentResult3.setUrl(uri.toString());
            return m2869k(askMessage, msgId, agentResult3, data);
        }
        if (!Objects.equals(path, C37875a.f139894t)) {
            return C5807m.m19394n("暂不支持该指令");
        }
        AgentResult agentResult4 = new AgentResult();
        agentResult4.setResultType(1);
        agentResult4.setUrl(uri.toString());
        return m2869k(askMessage, msgId, agentResult4, data);
    }

    /* renamed from: k */
    public static AbstractC40454m m2869k(AbstractC40445d askMessage, String msgId, AgentResult agentResult, AiData aiData) throws UnsupportedEncodingException {
        if (agentResult == null) {
            return null;
        }
        try {
            if (agentResult.getResultType() != 2) {
                if (agentResult.getResultType() == 1) {
                    AiData aiData2 = new AiData();
                    aiData2.setAnswerType("TEXT");
                    AiData.CmdAnswer cmdAnswer = new AiData.CmdAnswer();
                    cmdAnswer.setCmd(agentResult.getUrl());
                    aiData2.setCmdAnswer(C41869a.m169307g(cmdAnswer));
                    return C5806l.m19378c().mo19380b(askMessage, msgId, aiData2);
                }
                if (agentResult.getResultType() == 3) {
                    m2870l(agentResult, askMessage, msgId);
                    return C5807m.m19401u();
                }
                if (agentResult.getResultType() != 4) {
                    return null;
                }
                C5929s c5929s = new C5929s();
                c5929s.f17395a = agentResult.getUrl();
                C5907g.m20015w(askMessage, msgId, c5929s);
                return C5807m.m19401u();
            }
            C39533e0<CloudSearchResponse> c39533e0Execute = m2866h(agentResult.getUrl()).execute();
            if (c39533e0Execute.m160413a() == null || c39533e0Execute.m160413a().getCode() != 1 || c39533e0Execute.m160413a().getData() == null || TextUtils.isEmpty(c39533e0Execute.m160413a().getData())) {
                return null;
            }
            Uri uri = Uri.parse(c39533e0Execute.m160413a().getData());
            String path = uri.getPath();
            if (Objects.equals(path, C37875a.f139890p)) {
                AiData aiData3 = new AiData();
                aiData3.setAnswerType("TEXT");
                String queryParameter = uri.getQueryParameter("url");
                try {
                    queryParameter = URLDecoder.decode(queryParameter, "UTF-8");
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                aiData3.setMobileIframeUrl(m2861c(queryParameter));
                return C5806l.m19378c().mo19380b(askMessage, msgId, aiData3);
            }
            if (!Objects.equals(path, C37875a.f139866U)) {
                return null;
            }
            String queryParameter2 = uri.getQueryParameter("data");
            if (TextUtils.isEmpty(queryParameter2)) {
                C40447f c40447fM19401u = C5807m.m19401u();
                C5906f.m19976r().mo4551e(askMessage, msgId, new C5929s());
                return c40447fM19401u;
            }
            C40459r c40459rM19391k = C5807m.m19391k("");
            c40459rM19391k.m164458Y(msgId);
            AiResourceData aiResourceData = new AiResourceData();
            aiResourceData.setAnswer("为您找到以下信息");
            aiResourceData.setDataList(m2868j(((CloudResult) C41869a.m169301a(queryParameter2, CloudResult.class)).getList()));
            c40459rM19391k.m164530z0(aiResourceData);
            c40459rM19391k.m164481k0(new C5829c(c40459rM19391k));
            return c40459rM19391k;
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    /* renamed from: B */
    public static C40447f m2857B(AiData data, Uri uri) {
        Resource resourceM2864f = m2864f("res_shoujianxiang", "未读通知", "https://p.cldisk.com/star3/origin/f01ba72cd9450727fe9c5fc133d82be4.png");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("notice_type", 4);
            resourceM2864f.setExtInfo(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return m2863e(data, uri, resourceM2864f);
    }

    /* renamed from: b */
    public static void m2860b(String str, AiData aiData, Uri uri, String str2) throws UnsupportedEncodingException {
        String queryParameter = uri.getQueryParameter(C41199a.f149530c);
        String queryParameter2 = uri.getQueryParameter("content");
        try {
            if (!TextUtils.isEmpty(queryParameter)) {
                queryParameter = URLDecoder.decode(queryParameter, "UTF-8");
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                queryParameter2 = URLDecoder.decode(queryParameter2, "UTF-8");
            }
            if (C0117a.m582d(queryParameter)) {
                C40461t c40461tM19394n = C5807m.m19394n("指令参数错误");
                c40461tM19394n.m164458Y(str2);
                MessageCenter.m19324q().m19338v(c40461tM19394n);
            } else {
                C40206j c40206jMo91624P = C41879b.m169325b().mo91624P(!C39198a.f142503a.equals(str) ? 1 : 0);
                ArrayList arrayList = new ArrayList();
                arrayList.add(queryParameter);
                c40206jMo91624P.mo163350c(arrayList);
                c40206jMo91624P.m163363k(new a(str2, str, queryParameter2));
            }
        } catch (Exception unused) {
            C40461t c40461tM19394n2 = C5807m.m19394n("指令参数错误");
            c40461tM19394n2.m164458Y(str2);
            MessageCenter.m19324q().m19338v(c40461tM19394n2);
        }
    }

    /* renamed from: c */
    public static String m2861c(String iframeUrl) {
        try {
            URL url = new URL(iframeUrl);
            if (TextUtils.equals(url.getHost(), "m.chaoxing.com")) {
                String query = url.getQuery();
                if (!TextUtils.isEmpty(query)) {
                    String[] strArrSplit = query.split("&");
                    StringBuilder sb2 = new StringBuilder();
                    boolean z11 = false;
                    boolean z12 = false;
                    for (String str : strArrSplit) {
                        int iIndexOf = str.indexOf("=");
                        String strSubstring = str.substring(0, iIndexOf);
                        String strSubstring2 = str.substring(iIndexOf + 1);
                        if (!TextUtils.equals(strSubstring.trim(), "uid")) {
                            sb2.append(str);
                            sb2.append("&");
                        } else if (TextUtils.isEmpty(strSubstring2.trim())) {
                            String uid = AiAccountManager.m18917c().m18919d().getUid();
                            sb2.append(strSubstring);
                            sb2.append("=");
                            sb2.append(uid);
                            sb2.append("&");
                            z11 = true;
                            z12 = true;
                        } else {
                            z11 = true;
                            sb2.append(str);
                            sb2.append("&");
                        }
                    }
                    if (!z11) {
                        sb2.append("&");
                        sb2.append("uid");
                        sb2.append("=");
                        sb2.append(AiAccountManager.m18917c().m18919d().getUid());
                        z12 = true;
                    }
                    String string = sb2.toString();
                    if (string.endsWith("&")) {
                        string = string.substring(0, string.length() - 1);
                    }
                    if (z12) {
                        return iframeUrl.substring(0, iframeUrl.lastIndexOf("?")) + "?" + string;
                    }
                }
            }
            return iframeUrl;
        } catch (Exception e11) {
            e11.printStackTrace();
            return iframeUrl;
        }
    }

    /* renamed from: d */
    public static AiIntentExtra m2862d(String intentId, String finalContent) {
        if (!TextUtils.equals("100001", intentId)) {
            return null;
        }
        AiIntentExtra aiIntentExtra = new AiIntentExtra();
        aiIntentExtra.setContent(finalContent);
        return aiIntentExtra;
    }

    /* renamed from: f */
    public static Resource m2864f(String key, String appName, String logo) {
        Resource resource = new Resource();
        try {
            resource.setCfid(0L);
            resource.setOwner(AccountManager.m97946E().m97969F().getUid());
            resource.setCataid("100000009");
            resource.setCataName(C8104e.m30969l().m30979m().getString(C8207R.string.app));
            resource.setKey(key);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appid", key);
            jSONObject.put("cataid", "100000009");
            jSONObject.put("appname", appName);
            jSONObject.put("isWebapp", 0);
            jSONObject.put("logopath", logo);
            resource.setContent(jSONObject.toString());
            return resource;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return resource;
        }
    }

    /* renamed from: g */
    public static Resource m2865g(String url, String title, String logo) {
        ResWeb resWeb = new ResWeb();
        resWeb.setResUrl(url);
        resWeb.setResLogo(logo);
        resWeb.setToolbarType(2);
        Resource resource = new Resource();
        resWeb.setResTitle(title);
        resource.setCataid("100000015");
        resource.setKey(url.lastIndexOf("/") == url.length() + (-1) ? C33154n.m134641f(url.substring(0, url.length() - 1)) : C33154n.m134641f(url));
        resource.setContent(C40262a.m163454g(resWeb));
        return resource;
    }

    /* renamed from: h */
    public static InterfaceC39530d<CloudSearchResponse> m2866h(String url) {
        if (!url.contains("robotUid")) {
            StringBuilder sb2 = new StringBuilder(url);
            if (url.contains("?")) {
                sb2.append("&");
            } else {
                sb2.append("?");
            }
            sb2.append("robotUid=");
            sb2.append(AiAccountManager.m18917c().m18919d().getUid());
            sb2.append("&");
            sb2.append("robotTime=");
            sb2.append(System.currentTimeMillis());
            sb2.append("&");
            sb2.append("bot_source=");
            sb2.append("xiaoxing");
            url = sb2.toString();
        }
        return ((InterfaceC5882a) C40159b.m163172e("https://literaturesearch.mh.chaoxing.com/").m164368n(C37666d.m154745b()).m164369o(InterfaceC5882a.class)).m19834h(url);
    }

    /* renamed from: j */
    public static List<AiLocalResource> m2868j(List<CloudData> data) {
        ArrayList arrayList = new ArrayList();
        for (CloudData cloudData : data) {
            AiLocalResource aiLocalResource = new AiLocalResource();
            AiResource aiResource = new AiResource();
            try {
                aiLocalResource.setSource(AiLocalResource.Source.UNKNOWN.ordinal());
                aiResource.setLogo(TextUtils.isEmpty(cloudData.getLogo()) ? m2867i(cloudData) : cloudData.getLogo());
                aiResource.setResourceType("100000019");
                aiResource.setKey(cloudData.getObjectId());
                String title = cloudData.getTitle();
                if (TextUtils.isEmpty(title) && !TextUtils.isEmpty(cloudData.getName())) {
                    title = cloudData.getName().substring(0, title.indexOf(C3734b.f7400h));
                }
                aiResource.setTitle(title);
                aiResource.setAuthor(cloudData.getAuthor());
                aiResource.setSummary(cloudData.getAbstracts());
                aiResource.setSubtitle(cloudData.getFlags());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cataid", "100000019");
                jSONObject.put("key", cloudData.getObjectId());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("isfile", true);
                jSONObject2.put("name", cloudData.getName());
                jSONObject2.put("objectId", cloudData.getObjectId());
                jSONObject.put("content", jSONObject2.toString());
                aiResource.setExtJson(jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            aiLocalResource.setResource(aiResource);
            arrayList.add(aiLocalResource);
        }
        return arrayList;
    }

    /* renamed from: p */
    public static Resource m2874p(String resId, String folderName, String shareId) {
        CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
        cloudDiskFile1.setResid(resId);
        cloudDiskFile1.setIsfile(false);
        cloudDiskFile1.setRestype(CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_FOLDER.name());
        cloudDiskFile1.setName(folderName);
        cloudDiskFile1.setThumbnail("https://p.cldisk.com/star3/origin/f575fa8e370a43818159f1d346d2527e.png");
        if (!C26117w.m106867s(shareId)) {
            FolderShare folderShare = new FolderShare();
            folderShare.setShareid(shareId);
            folderShare.setRestype("RES_TYPE_YUNPAN_SHARE");
            folderShare.setType("SHARE_APP");
            cloudDiskFile1.setShareInfo(folderShare);
        }
        Resource resource = new Resource();
        resource.setKey(resId);
        resource.setCataid("100000036");
        resource.setContent(C40262a.m163454g(cloudDiskFile1));
        return resource;
    }

    /* renamed from: A */
    public static AbstractC40454m m2856A(FragmentActivity activity, String fileType, AiData data, Uri uri) {
        Resource resourceM2922h = C2792i.m2922h();
        if (resourceM2922h != null) {
            return m2863e(data, uri, resourceM2922h);
        }
        return C5807m.m19394n("未找到相关资源");
    }

    /* renamed from: e */
    public static C40447f m2863e(AiData data, Uri uri, Resource resource) {
        return C5807m.m19381a(data, C32877a.m133677c(resource), C32877a.m133676b(resource), C40262a.m163454g(resource));
    }

    /* renamed from: i */
    public static String m2867i(CloudData cloudData) {
        String name = cloudData.getName();
        if (TextUtils.isEmpty(name)) {
            return "";
        }
        String strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
        if (TextUtils.isEmpty(strSubstring)) {
            return "";
        }
        String lowerCase = strSubstring.toLowerCase();
        if (!TextUtils.equals("ppt", lowerCase) && !TextUtils.equals("pptx", lowerCase) && !TextUtils.equals("pptm", lowerCase)) {
            if (!TextUtils.equals("doc", lowerCase) && !TextUtils.equals("docx", lowerCase)) {
                if (!TextUtils.equals("rar", lowerCase) && !TextUtils.equals("zip", lowerCase)) {
                    if (TextUtils.equals("jpg", lowerCase) || TextUtils.equals("png", lowerCase) || TextUtils.equals("jpeg", lowerCase) || TextUtils.equals("psd", lowerCase) || TextUtils.equals("tiff", lowerCase) || TextUtils.equals("gif", lowerCase) || TextUtils.equals("bmp", lowerCase) || TextUtils.equals("heic", lowerCase)) {
                        return "";
                    }
                    if (!TextUtils.equals("mp4", lowerCase) && !TextUtils.equals("3gp", lowerCase) && !TextUtils.equals("avi", lowerCase) && !TextUtils.equals("rmvb", lowerCase) && !TextUtils.equals("rm", lowerCase) && !TextUtils.equals("asf", lowerCase) && !TextUtils.equals("divx", lowerCase) && !TextUtils.equals("mpg", lowerCase) && !TextUtils.equals("mpeg", lowerCase) && !TextUtils.equals("mpe", lowerCase) && !TextUtils.equals("mkv", lowerCase) && !TextUtils.equals("vob", lowerCase) && !TextUtils.equals("flv", lowerCase) && !TextUtils.equals("m4v", lowerCase) && !TextUtils.equals("mov", lowerCase) && !TextUtils.equals("f4v", lowerCase) && !TextUtils.equals("wmv", lowerCase)) {
                        if (!TextUtils.equals("mp3", lowerCase) && !TextUtils.equals("wav", lowerCase) && !TextUtils.equals("ogg", lowerCase) && !TextUtils.equals("amr", lowerCase) && !TextUtils.equals("mp3pro", lowerCase) && !TextUtils.equals("ra", lowerCase) && !TextUtils.equals("rma", lowerCase) && !TextUtils.equals("real", lowerCase) && !TextUtils.equals("midi", lowerCase) && !TextUtils.equals("mid", lowerCase) && !TextUtils.equals("mod", lowerCase) && !TextUtils.equals("flac", lowerCase) && !TextUtils.equals("ape", lowerCase) && !TextUtils.equals("aac", lowerCase) && !TextUtils.equals("aiff", lowerCase) && !TextUtils.equals("m4a", lowerCase) && !TextUtils.equals("wav", lowerCase) && !TextUtils.equals("wma", lowerCase)) {
                            if (TextUtils.equals("pdf", lowerCase)) {
                                return "https://p.cldisk.com/star3/origin/7580af734fbc443ecbaf6d9eb6c8591c.png";
                            }
                            if (TextUtils.equals("epub", lowerCase)) {
                                return "https://p.cldisk.com/star3/origin/0e382a293c0125572526af98b90a5e2b.png";
                            }
                            if (!TextUtils.equals("xlsx", lowerCase) && !TextUtils.equals("xls", lowerCase) && !TextUtils.equals("xlsm", lowerCase) && !TextUtils.equals("xltm", lowerCase) && !TextUtils.equals("xlsb", lowerCase)) {
                                if (TextUtils.equals("txt", lowerCase)) {
                                    return "https://p.cldisk.com/star3/origin/17763b324e3fed4edc97f6982f3931e9.png";
                                }
                                if (!TextUtils.equals("pdz", lowerCase)) {
                                    return "";
                                }
                                return "https://p.cldisk.com/star3/origin/db106630d1ce7d6f88dc8e6620af076e.png";
                            }
                            return "https://p.cldisk.com/star3/origin/dff28a7385d57357c2f7ac7be3136121.png";
                        }
                        return "https://p.cldisk.com/star3/origin/ab0d258a6d6172ba7cbe1731abdedbc4.png";
                    }
                    return "https://p.cldisk.com/star3/origin/49efb3f530899befe7a10626716cce73.png";
                }
                return "https://p.cldisk.com/star3/origin/03bc29e4d3ba4ee4f583fb8f50b58246.png";
            }
            return "https://p.cldisk.com/star3/origin/295bbf8234ae865c64af2c6a34f81d1a.png";
        }
        return "https://p.cldisk.com/star3/origin/0b7908f8d8c0849328a27b68e2e094ee.png";
    }

    /* renamed from: l */
    public static void m2870l(AgentResult result, AbstractC40445d askMessage, String msgId) throws UnsupportedEncodingException {
        Uri uri = Uri.parse(result.getUrl());
        HashMap map = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            map.put(str, uri.getQueryParameter(str));
        }
        String str2 = (String) map.get("robotId");
        String str3 = (String) map.get("robotUid");
        String strDecode = (String) map.get("robotName");
        String str4 = (String) map.get("robotKey");
        try {
            strDecode = URLDecoder.decode(strDecode, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        AiRobotConfig.C5686b c5686bM18998m = new AiRobotConfig.C5686b().m18993h("10008360").m18996k(str2).m18997l(strDecode).m18998m(str3);
        if (TextUtils.isEmpty(str4)) {
            str4 = "4a1e131bd4f6b1f779efed0134c34ef9";
        }
        AiRobotConfig aiRobotConfigM18992g = c5686bM18998m.m18994i(str4).m18992g();
        C5929s c5929s = new C5929s();
        c5929s.f17396b = aiRobotConfigM18992g;
        C5906f.m19976r().mo4551e(askMessage, msgId, c5929s);
    }

    /* renamed from: m */
    public static AbstractC40454m m2871m(Context context, AiData data, Uri uri) {
        int iM136153y = C33659h.m136085t(context).m136153y();
        NoticeInfo noticeInfoM136094F = C33659h.m136085t(context).m136094F(iM136153y + "");
        if (noticeInfoM136094F != null && !C26117w.m106867s(noticeInfoM136094F.getSourceUrl())) {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            if (noticeInfoM136094F.getIsread() != 0 && (noticeInfoM136094F.getIsread() != 0 || noticeInfoM136094F.getRedDot() != 1)) {
                if (noticeInfoM136094F.getReadStatus() == 1) {
                    noticeInfoM136094F.setReadStatus(0);
                    C33659h.m136085t(context).m136144s0(noticeInfoM136094F, puid);
                    C8814z2.m34267t(context).m34278L(1, false);
                }
            } else {
                noticeInfoM136094F.setIsread(1);
                noticeInfoM136094F.setRedDot(1);
                noticeInfoM136094F.setCount_read(noticeInfoM136094F.getCount_read() + 1);
                C33659h.m136085t(context).m136144s0(noticeInfoM136094F, puid);
                C8814z2.m34267t(context).m34276J(3);
            }
            return C5807m.m19381a(data, "最近的审批", "https://p.cldisk.com/star3/origin/5c2fa1eb11c51887586a10afa0611539.png", C40262a.m163454g(m2865g(noticeInfoM136094F.getSourceUrl(), "最近的审批", "https://p.cldisk.com/star3/origin/5c2fa1eb11c51887586a10afa0611539.png")));
        }
        return C5807m.m19394n("未找到相关资源");
    }

    /* renamed from: n */
    public static AbstractC40454m m2872n(FragmentActivity activity, String chatname, AiData data, Uri uri) {
        List<EMConversation> listM33781w0 = C8768q1.m33781w0(chatname);
        if (!listM33781w0.isEmpty()) {
            EMConversation eMConversation = listM33781w0.get(0);
            Resource resourceM2864f = m2864f(C39444a.f143189f, "聊天页面", "https://p.cldisk.com/star3/origin/90fbff5d2d9f191b55e371ef735376ed.png");
            ConversationInfo conversationInfo = new ConversationInfo();
            conversationInfo.setId(eMConversation.conversationId());
            conversationInfo.setType(eMConversation.getType().ordinal());
            resourceM2864f.setExtInfo(C40262a.m163454g(conversationInfo));
            return m2863e(data, uri, resourceM2864f);
        }
        return C5807m.m19394n("未找到相关资源");
    }

    /* renamed from: o */
    public static AbstractC40454m m2873o(FragmentActivity context, String chatcontent, AiData data, Uri uri) {
        MessageSearchResult messageSearchResult;
        List<MessageSearchResult> listM33904s2 = C8768q1.m33732N0().m33904s2(chatcontent);
        if (listM33904s2 != null && !listM33904s2.isEmpty() && (messageSearchResult = listM33904s2.get(0)) != null) {
            Resource resourceM2864f = m2864f(C39444a.f143189f, "聊天页面", "https://p.cldisk.com/star3/origin/90fbff5d2d9f191b55e371ef735376ed.png");
            resourceM2864f.setExtInfo(C40262a.m163454g(messageSearchResult.getConversationInfo()));
            return m2863e(data, uri, resourceM2864f);
        }
        return C5807m.m19394n("未找到相关资源");
    }

    /* renamed from: q */
    public static AbstractC40454m m2875q(FragmentActivity activity, String courseName, AiData data, Uri uri) {
        List<Resource> listM44559d = C11585k.m44556f().m44559d(courseName);
        if (listM44559d != null && !listM44559d.isEmpty()) {
            return m2863e(data, uri, listM44559d.get(0));
        }
        return C5807m.m19394n("未找到相关资源");
    }

    /* renamed from: r */
    public static AbstractC40454m m2876r(FragmentActivity context, String courseName, AiData data, Uri uri) {
        String strM164822q2;
        Object obj;
        List<Resource> listM44559d = C11585k.m44556f().m44559d(courseName);
        if (listM44559d != null && !listM44559d.isEmpty()) {
            Resource resource = listM44559d.get(0);
            if (resource != null) {
                Object contents = resource.getContents();
                if (contents instanceof Course) {
                    String strM164721V1 = C40492a.m164721V1();
                    Course course = (Course) contents;
                    String str = course.f23564id;
                    if (course.clazzList.isEmpty()) {
                        obj = 0;
                    } else {
                        obj = course.clazzList.get(0);
                    }
                    strM164822q2 = String.format(strM164721V1, str, obj, course.cpi);
                } else if (contents instanceof Clazz) {
                    Clazz clazz = (Clazz) contents;
                    strM164822q2 = C40492a.m164822q2(clazz.course.f23564id, clazz.f23564id, clazz.cpi);
                } else {
                    strM164822q2 = "";
                }
                return C5807m.m19381a(data, "课程统计", "https://p.cldisk.com/star3/origin/4587c474385a67ef30fb17e1793017e8.png", C40262a.m163454g(m2865g(strM164822q2, "课程统计", "https://p.cldisk.com/star3/origin/4587c474385a67ef30fb17e1793017e8.png")));
            }
            return C5807m.m19394n("未找到相关资源");
        }
        return C5807m.m19394n("未找到相关资源");
    }

    /* renamed from: s */
    public static AbstractC40454m m2877s(FragmentActivity context, String courseName, AiData data, Uri uri) {
        Resource resource;
        String strM139396u;
        List<Resource> listM44559d = C11585k.m44556f().m44559d(courseName);
        if (listM44559d != null && !listM44559d.isEmpty() && (resource = listM44559d.get(0)) != null) {
            Object contents = resource.getContents();
            if (contents instanceof Course) {
                strM139396u = String.format(C40492a.m164674J2(), ((Course) contents).f23564id);
            } else if (contents instanceof Clazz) {
                Clazz clazz = (Clazz) contents;
                strM139396u = C35143b.m139396u(clazz.course.f23564id, clazz.f23564id, clazz.cpi);
            } else {
                strM139396u = "";
            }
            return C5807m.m19381a(data, "考试", "https://p.cldisk.com/star3/origin/36bb3067d679d766c9a8a3a8cc934fcf", C40262a.m163454g(m2865g(strM139396u, "考试", "https://p.cldisk.com/star3/origin/36bb3067d679d766c9a8a3a8cc934fcf")));
        }
        return C5807m.m19394n("未找到相关资源");
    }

    /* renamed from: t */
    public static AbstractC40454m m2878t(String courseName, AiData data, Uri uri) {
        Clazz clazz;
        String strM139381f;
        List<Resource> listM44559d = C11585k.m44556f().m44559d(courseName);
        if (listM44559d != null && !listM44559d.isEmpty()) {
            Iterator<Resource> it = listM44559d.iterator();
            while (true) {
                if (it.hasNext()) {
                    Resource next = it.next();
                    if (next.getContents() instanceof Clazz) {
                        clazz = (Clazz) next.getContents();
                        break;
                    }
                } else {
                    clazz = null;
                    break;
                }
            }
            if (clazz != null) {
                strM139381f = C35143b.m139381f(clazz.course.f23564id, courseName, 3, "s");
            } else {
                strM139381f = C35143b.m139381f("", courseName, 3, "s");
            }
            return C5807m.m19381a(data, "成绩", "https://p.cldisk.com/star3/origin/078a42947f0c2380fa5ec9ff1fa3cfb9.png", C40262a.m163454g(m2865g(strM139381f, "成绩", "https://p.cldisk.com/star3/origin/078a42947f0c2380fa5ec9ff1fa3cfb9.png")));
        }
        return C5807m.m19381a(data, "成绩", "https://p.cldisk.com/star3/origin/078a42947f0c2380fa5ec9ff1fa3cfb9.png", C40262a.m163454g(m2865g(C35143b.m139381f("", courseName, 3, "s"), "成绩", "https://p.cldisk.com/star3/origin/078a42947f0c2380fa5ec9ff1fa3cfb9.png")));
    }

    /* renamed from: u */
    public static AbstractC40454m m2879u(FragmentActivity context, String courseName, AiData data, Uri uri) {
        Resource resource;
        String strM139382g;
        List<Resource> listM44559d = C11585k.m44556f().m44559d(courseName);
        if (listM44559d != null && !listM44559d.isEmpty() && (resource = listM44559d.get(0)) != null) {
            Object contents = resource.getContents();
            if (contents instanceof Course) {
                strM139382g = String.format(C40492a.m164682L2(), ((Course) contents).f23564id);
            } else if (contents instanceof Clazz) {
                Clazz clazz = (Clazz) contents;
                strM139382g = C35143b.m139382g(clazz.course.f23564id, clazz.f23564id, clazz.cpi);
            } else {
                strM139382g = "";
            }
            return C5807m.m19381a(data, "作业", "https://home-yd.chaoxing.com/res/images/home/cxjt/appMarket/wdzy.png", C40262a.m163454g(m2865g(strM139382g, "作业", "https://home-yd.chaoxing.com/res/images/home/cxjt/appMarket/wdzy.png")));
        }
        return C5807m.m19394n("未找到相关资源");
    }

    /* renamed from: v */
    public static AbstractC40454m m2880v(Context context, String courseName, AiData data, Uri uri) {
        Clazz clazz;
        List<Resource> listM44559d = C11585k.m44556f().m44559d(courseName);
        if (listM44559d != null && !listM44559d.isEmpty()) {
            Iterator<Resource> it = listM44559d.iterator();
            while (true) {
                if (it.hasNext()) {
                    Resource next = it.next();
                    if (next.getContents() instanceof Clazz) {
                        clazz = (Clazz) next.getContents();
                        break;
                    }
                } else {
                    clazz = null;
                    break;
                }
            }
            if (clazz != null) {
                return C5807m.m19381a(data, "错题集", "https://p.cldisk.com/star3/origin/ad01283b6bcefe810b4d1807e063d78c.png", C40262a.m163454g(m2865g(String.format(C40492a.m164797l2(), clazz.course.f23564id, clazz.f23564id, clazz.cpi), "错题集", "https://p.cldisk.com/star3/origin/ad01283b6bcefe810b4d1807e063d78c.png")));
            }
            return C5807m.m19394n("未找到相关资源");
        }
        return C5807m.m19394n("未找到相关资源");
    }

    /* renamed from: w */
    public static AbstractC40454m m2881w(String courseName, AiData data, Uri uri) {
        Course course;
        String strM139400y;
        List<Resource> listM44559d = C11585k.m44556f().m44559d(courseName);
        if (listM44559d != null && !listM44559d.isEmpty()) {
            Iterator<Resource> it = listM44559d.iterator();
            while (true) {
                if (it.hasNext()) {
                    Resource next = it.next();
                    if (next.getContents() instanceof Course) {
                        course = (Course) next.getContents();
                        break;
                    }
                } else {
                    course = null;
                    break;
                }
            }
            if (course != null) {
                strM139400y = C35143b.m139400y(course.f23564id, courseName, 2);
            } else {
                strM139400y = C35143b.m139400y("", courseName, 2);
            }
            return C5807m.m19381a(data, "待批阅考试", "https://home-yd.chaoxing.com/res/images/home/cxjt/appMarket/wdzy.png", C40262a.m163454g(m2865g(strM139400y, "待批阅考试", "https://home-yd.chaoxing.com/res/images/home/cxjt/appMarket/wdzy.png")));
        }
        return C5807m.m19381a(data, "待批阅考试", "https://home-yd.chaoxing.com/res/images/home/cxjt/appMarket/wdzy.png", C40262a.m163454g(m2865g(C35143b.m139400y("", courseName, 2), "待批阅考试", "https://home-yd.chaoxing.com/res/images/home/cxjt/appMarket/wdzy.png")));
    }

    /* renamed from: x */
    public static AbstractC40454m m2882x(String courseName, AiData data, Uri uri) {
        Course course;
        List<Resource> listM44559d = C11585k.m44556f().m44559d(courseName);
        if (listM44559d != null && !listM44559d.isEmpty()) {
            Iterator<Resource> it = listM44559d.iterator();
            while (true) {
                if (it.hasNext()) {
                    Resource next = it.next();
                    if (next.getContents() instanceof Course) {
                        course = (Course) next.getContents();
                        break;
                    }
                } else {
                    course = null;
                    break;
                }
            }
            if (course != null) {
                return C5807m.m19381a(data, "待批阅作业", "https://home-yd.chaoxing.com/res/images/home/cxjt/appMarket/wdzy.png", C40262a.m163454g(m2865g(C35143b.m139400y(course.f23564id, courseName, 1), "待批阅作业", "https://home-yd.chaoxing.com/res/images/home/cxjt/appMarket/wdzy.png")));
            }
            return C5807m.m19381a(data, "待批阅作业", "https://home-yd.chaoxing.com/res/images/home/cxjt/appMarket/wdzy.png", C40262a.m163454g(m2865g(C35143b.m139400y("", courseName, 1), "待批阅作业", "https://home-yd.chaoxing.com/res/images/home/cxjt/appMarket/wdzy.png")));
        }
        return C5807m.m19381a(data, "待批阅作业", "https://home-yd.chaoxing.com/res/images/home/cxjt/appMarket/wdzy.png", C40262a.m163454g(m2865g(C35143b.m139400y("", courseName, 1), "待批阅作业", "https://home-yd.chaoxing.com/res/images/home/cxjt/appMarket/wdzy.png")));
    }

    /* renamed from: y */
    public static AbstractC40454m m2883y(AiData data, Uri uri) {
        NoticeInfo noticeInfoM75051d = C19069i.m75050c(C8104e.m30969l().m30979m()).m75051d();
        if (noticeInfoM75051d != null) {
            ResNotice resNotice = new ResNotice();
            resNotice.setCreaterId(noticeInfoM75051d.getCreaterId() + "");
            resNotice.setCreaterName(noticeInfoM75051d.getCreaterName());
            resNotice.setCreaterPuid(noticeInfoM75051d.getCreaterPuid() + "");
            resNotice.setId(noticeInfoM75051d.getId());
            String title = noticeInfoM75051d.getTitle();
            if (C26117w.m106865q(title)) {
                title = ForwardHeader.m51625Q(noticeInfoM75051d.getContent());
            }
            if (C26117w.m106865q(title) && C26117w.m106865q(noticeInfoM75051d.getContent())) {
                title = "未命名通知";
            }
            resNotice.setTitle(title);
            resNotice.setIdCode(noticeInfoM75051d.getIdCode());
            resNotice.setLogo(noticeInfoM75051d.getLogo());
            resNotice.setInsertTime(noticeInfoM75051d.getInsertTime());
            resNotice.setSourceType(noticeInfoM75051d.getSourceType());
            resNotice.setShareUrl(noticeInfoM75051d.getShareUrl());
            Resource resource = new Resource();
            resource.setKey(noticeInfoM75051d.getId() + "");
            resource.setCataid("100000028");
            resource.setContent(C41243d.m166798a().m107913D(resNotice));
            return m2863e(data, uri, resource);
        }
        return C5807m.m19394n("未找到相关资源");
    }

    /* renamed from: z */
    public static AbstractC40454m m2884z(FragmentActivity activity, AiData data, Uri uri) {
        Resource resourceM2920f = C2792i.m2920f();
        if (resourceM2920f != null) {
            return m2863e(data, uri, resourceM2920f);
        }
        return C5807m.m19394n("未找到相关资源");
    }
}
