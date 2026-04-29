package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeResult;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.p295ui.WebClient;
import de.C32518b;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33958d;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import p816oj.C38151a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CHANGE_CODE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22929e extends AbstractC22898a {

    /* renamed from: k */
    public Activity f84647k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.e$a */
    public class a implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ String f84648a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.e$a$a, reason: collision with other inner class name */
        public class C42154a implements Observer<C32518b<InviteCodeResult>> {

            /* renamed from: a */
            public final /* synthetic */ String f84650a;

            public C42154a(final String val$inviteCode) {
                this.f84650a = val$inviteCode;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable C32518b<InviteCodeResult> response) {
                if (response.m132376g()) {
                    C22929e.this.m92053I(this.f84650a, response.f125855c);
                }
            }
        }

        public a(final String val$value) {
            this.f84648a = val$value;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            JSONObject jSONObject = new JSONObject(this.f84648a);
            String strOptString = jSONObject.optString("incode");
            int iOptInt = jSONObject.optInt("type");
            if (jSONObject.optInt("showInput") == 1) {
                InviteCodeManager.m88225n().m88230j(C22929e.this.m91909j());
            } else if (C33960f.m137137m(strOptString)) {
                InviteCodeManager.m88225n().m88244y(C22929e.this.m91910k(), strOptString, -1, iOptInt, 0, new C42154a(strOptString));
            } else {
                C6518a.m23606k(C22929e.this.f84647k, "邀请码为空").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.e$b */
    public class b implements InterfaceC24070g0 {

        /* renamed from: a */
        public final /* synthetic */ InviteCode f84652a;

        public b(final InviteCode val$selectedCode) {
            this.f84652a = val$selectedCode;
        }

        @Override // com.chaoxing.study.account.InterfaceC24070g0
        /* renamed from: a */
        public boolean mo65079a(Account account) {
            account.setInvitecode(this.f84652a.getDwcode());
            return true;
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) {
        C33968n.m137221b(new a(value));
    }

    public C22929e(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84647k = activity;
    }

    /* renamed from: I */
    public final void m92053I(String inviteCode, InviteCodeResult codeResult) {
        int result = codeResult.getResult();
        if (result == 0) {
            int errorCode = codeResult.getErrorCode();
            if (errorCode == -2) {
                Account account = new Account();
                account.setUid(codeResult.getData().getNewfid() + "");
                account.setDxfid(codeResult.getData().getNewdxfid());
                account.setSchoolname(codeResult.getData().getNewfname());
                InviteCodeManager.m88225n().m88229i(m91909j(), account, codeResult.getData().getLoginid(), inviteCode);
                return;
            }
            if (errorCode == -3) {
                C6518a.m23606k(m91910k().getContext(), codeResult.getErrorMsg()).m23623s();
                AccountManager.m97946E().m98044x0();
                return;
            } else {
                if (errorCode == -4) {
                    C6518a.m23606k(m91910k().getContext(), codeResult.getErrorMsg()).m23623s();
                    return;
                }
                String errorMsg = codeResult.getErrorMsg();
                if (errorMsg == null) {
                    errorMsg = "邀请码验证失败";
                }
                C6518a.m23606k(m91910k().getContext(), errorMsg).m23623s();
                return;
            }
        }
        if (result == 1) {
            AccountManager.m97946E().m98006X0(new b(codeResult.getData().getHomeConfig()));
            C6518a.m23606k(m91910k().getContext(), codeResult.getMsg()).m23623s();
        } else {
            if (result == 2) {
                InviteCode homeConfig = codeResult.getData().getHomeConfig();
                if (homeConfig.getIsActive() == 1) {
                    InviteCodeManager.m88225n().m88226A(m91910k().getContext(), homeConfig);
                    m92054J();
                    return;
                }
                return;
            }
            if (result == 3) {
                AccountManager.m97946E().m97988O0();
            } else if (result == 4) {
                InviteCodeManager.m88225n().m88237r(m91909j(), codeResult.getData());
            }
        }
    }

    /* renamed from: J */
    public final void m92054J() {
        if (m91909j() != null && !m91909j().isFinishing()) {
            Intent intent = new Intent(m91909j(), (Class<?>) MainTabActivity.class);
            intent.addFlags(67108864);
            m91909j().startActivity(intent);
        }
        EventBus.getDefault().post(new C38151a(0));
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 889 && resultCode == -1) {
            m92054J();
        }
    }
}
