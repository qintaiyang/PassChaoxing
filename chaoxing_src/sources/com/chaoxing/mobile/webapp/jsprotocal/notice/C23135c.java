package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.NoticeReadResult;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import hk.C33659h;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p658ik.C33982d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_NOTICE_READ_BYID")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23135c extends AbstractC22898a {

    /* renamed from: k */
    public static final String f85352k = "c";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.c$a */
    public class a implements Observer<C32518b<TData<NoticeReadResult>>> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeReadResult>> response) {
            if (response.m132373d()) {
                C6335d.m22919d().m23008u().mo22909i(C23135c.f85352k, " response.isError() ");
                return;
            }
            if (response.m132376g()) {
                TData<NoticeReadResult> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    C6335d.m22919d().m23008u().mo22909i(C23135c.f85352k, " tData == null  ");
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.c$b */
    public class b implements InterfaceC40499d<NoticeInfo> {
        public b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoticeInfo info) {
            if (info == null || info.getIsread() == 1) {
                C6335d.m22919d().m23008u().mo22909i(C23135c.f85352k, " setNoticeRead " + info);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(C23135c.f85352k, " info.getIsread()== " + info.getIsread() + " info.getRedDot() " + info.getRedDot());
            info.setIsread(1);
            info.setRedDot(1);
            info.setCount_read(info.getCount_read() + 1);
            C33659h.m136085t(C23135c.this.m91909j()).m136144s0(info, AccountManager.m97946E().m97969F().getPuid());
            C8814z2.m34267t(C23135c.this.m91909j()).m34276J(3);
            EventBus.getDefault().post(new C33982d(info, 2));
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22907e(C23135c.f85352k, " error " + tr2.getMessage());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.c$c */
    public class c implements InterfaceC40498c<NoticeInfo> {

        /* renamed from: a */
        public final /* synthetic */ String f85355a;

        /* renamed from: b */
        public final /* synthetic */ String f85356b;

        public c(final String val$idCode, final String val$uuid) {
            this.f85355a = val$idCode;
            this.f85356b = val$uuid;
        }

        /* renamed from: a */
        public NoticeInfo m92691a() {
            NoticeInfo noticeInfoM136097I;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C26117w.m106867s(this.f85355a)) {
                noticeInfoM136097I = C33659h.m136085t(C23135c.this.m91909j()).m136095G(this.f85355a);
            } else if (!C26117w.m106867s(this.f85356b)) {
                noticeInfoM136097I = C33659h.m136085t(C23135c.this.m91909j()).m136097I(this.f85356b);
            } else {
                noticeInfoM136097I = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noticeInfoM136097I;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoticeInfo doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeInfo noticeInfoM92691a = m92691a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noticeInfoM92691a;
        }
    }

    /* renamed from: H */
    public final void m92688H(String json) {
        try {
            JSONObject jSONObject = new JSONObject(json);
            String strOptString = jSONObject.optString("idCode", "");
            String strOptString2 = jSONObject.optString("uuid", "");
            int iOptInt = jSONObject.optInt("readRequest", 0);
            C6335d.m22919d().m23008u().mo22909i(f85352k, " setNoticeRead  idCode== " + strOptString + " readRequest== " + iOptInt + " uuid== " + strOptString2);
            if (iOptInt == 1 && (!C26117w.m106867s(strOptString) || !C26117w.m106867s(strOptString2))) {
                ((NoticeViewModel) new ViewModelProvider(m91910k()).get(NoticeViewModel.class)).m77454G("", strOptString, strOptString2).observe(m91910k(), new a());
            }
            C40496a.m164886b().mo31222a(new c(strOptString, strOptString2)).mo31205b(new b());
        } catch (JSONException e11) {
            C6335d.m22919d().m23008u().mo22908e(f85352k, " JSONException ", e11);
        }
    }

    public C23135c(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        m92688H(value);
    }
}
