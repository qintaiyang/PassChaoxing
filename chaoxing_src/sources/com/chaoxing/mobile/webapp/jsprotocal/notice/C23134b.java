package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.notify.InterfaceC19020b;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.UploadResult;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import hk.C33659h;
import hk.C33666o;
import java.io.IOException;
import java.util.HashMap;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p658ik.C33982d;
import p688jk.C35157c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_NOTICE_APPROVAL_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23134b extends AbstractC22898a {

    /* renamed from: k */
    public static final String f85338k = "b";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.b$a */
    public class a implements InterfaceC40499d<NoticeInfo> {

        /* renamed from: a */
        public final /* synthetic */ int f85339a;

        /* renamed from: b */
        public final /* synthetic */ String f85340b;

        /* renamed from: c */
        public final /* synthetic */ String f85341c;

        /* renamed from: d */
        public final /* synthetic */ String f85342d;

        public a(final int val$isProcess, final String val$logo, final String val$idCode, final String val$uuid) {
            this.f85339a = val$isProcess;
            this.f85340b = val$logo;
            this.f85341c = val$idCode;
            this.f85342d = val$uuid;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoticeInfo info) {
            if (info == null) {
                C6335d.m22919d().m23008u().mo22909i(C23134b.f85338k, " setNoticeApprovalStatus info is null");
                return;
            }
            if (this.f85339a != 1 || C26117w.m106867s(this.f85340b)) {
                return;
            }
            info.setLogo(this.f85340b);
            C33659h.m136085t(C23134b.this.m91909j()).m136144s0(info, AccountManager.m97946E().m97969F().getPuid());
            EventBus.getDefault().post(new C33982d(info, 6));
            C23134b.this.m92682L(!C26117w.m106867s(this.f85341c) ? this.f85341c : info.getIdCode(), !C26117w.m106867s(this.f85342d) ? this.f85342d : info.getUuid(), this.f85339a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22907e(C23134b.f85338k, " error " + tr2.getMessage());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.b$b */
    public class b implements InterfaceC40498c<NoticeInfo> {

        /* renamed from: a */
        public final /* synthetic */ String f85344a;

        /* renamed from: b */
        public final /* synthetic */ String f85345b;

        public b(final String val$idCode, final String val$uuid) {
            this.f85344a = val$idCode;
            this.f85345b = val$uuid;
        }

        /* renamed from: a */
        public NoticeInfo m92684a() {
            NoticeInfo noticeInfoM136097I;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C26117w.m106867s(this.f85344a)) {
                noticeInfoM136097I = C33659h.m136085t(C23134b.this.m91909j()).m136095G(this.f85344a);
            } else if (!C26117w.m106867s(this.f85345b)) {
                noticeInfoM136097I = C33659h.m136085t(C23134b.this.m91909j()).m136097I(this.f85345b);
            } else {
                noticeInfoM136097I = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noticeInfoM136097I;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoticeInfo doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeInfo noticeInfoM92684a = m92684a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noticeInfoM92684a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.b$c */
    public class c implements InterfaceC40499d<Void> {
        public c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void unused) {
            C6335d.m22919d().m23008u().mo22909i(C23134b.f85338k, "uploadNotice onComplete");
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22909i(C23134b.f85338k, "uploadNotice onError = " + tr2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.b$d */
    public class d implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f85348a;

        /* renamed from: b */
        public final /* synthetic */ String f85349b;

        /* renamed from: c */
        public final /* synthetic */ int f85350c;

        public d(final String val$idCode, final String val$noticeUUID, final int val$isProcess) {
            this.f85348a = val$idCode;
            this.f85349b = val$noticeUUID;
            this.f85350c = val$isProcess;
        }

        /* renamed from: a */
        public Void m92686a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39533e0<TData<UploadResult>> c39533e0Execute = ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74866h(C23134b.this.m92680J(this.f85348a, this.f85349b, this.f85350c)).execute();
                if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
                    TData<UploadResult> tDataM160413a = c39533e0Execute.m160413a();
                    C6335d.m22919d().m23008u().mo22909i(C23134b.f85338k, "uploadNotice result=" + tDataM160413a.getResult());
                }
                C35157c.m139515a(C23134b.this.m91909j(), "===uploadNotice===" + this.f85348a);
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM92686a = m92686a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM92686a;
        }
    }

    /* renamed from: J */
    public final HashMap<String, String> m92680J(String idCode, String noticeUUID, int isProcess) {
        HashMap<String, String> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("sid", idCode + "");
        map.put("noticeUUID", noticeUUID);
        map.put(C33666o.f128677K, isProcess + "");
        return map;
    }

    /* renamed from: K */
    public final void m92681K(String json) {
        try {
            JSONObject jSONObject = new JSONObject(json);
            String strOptString = jSONObject.optString("idCode", "");
            String strOptString2 = jSONObject.optString("uuid", "");
            String strOptString3 = jSONObject.optString("logo", "");
            int iOptInt = jSONObject.optInt(C33666o.f128677K, 0);
            C6335d.m22919d().m23008u().mo22909i(f85338k, " setNoticeApprovalStatus  idCode== " + strOptString + " logo== " + strOptString3 + " isProcess==" + iOptInt + " uuid== " + strOptString2);
            C40496a.m164886b().mo31222a(new b(strOptString, strOptString2)).mo31205b(new a(iOptInt, strOptString3, strOptString, strOptString2));
        } catch (JSONException e11) {
            C6335d.m22919d().m23008u().mo22908e(f85338k, " JSONException ", e11);
        }
    }

    public C23134b(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: L */
    public final void m92682L(String idCode, String noticeUUID, int isProcess) {
        C40496a.m164886b().mo31222a(new d(idCode, noticeUUID, isProcess)).mo31205b(new c());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        m92681K(value);
    }
}
