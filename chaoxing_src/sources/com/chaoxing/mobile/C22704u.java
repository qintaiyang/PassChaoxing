package com.chaoxing.mobile;

import android.app.Application;
import android.database.SQLException;
import bm.C2994b;
import com.chaoxing.fanya.PPTActiveController;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.activity.AgreeConfig;
import com.chaoxing.mobile.activity.C8251b;
import com.chaoxing.mobile.activity.PrivacyPolicyHelper;
import com.chaoxing.mobile.activity.PromotionData;
import com.chaoxing.mobile.chat.manager.C8695c;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8719g2;
import com.chaoxing.mobile.chat.util.C10033r;
import com.chaoxing.mobile.clouddisk.C10350d;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.fanya.p229ui.ExamListFragment;
import com.chaoxing.mobile.fanya.p229ui.HomeworkListFragment;
import com.chaoxing.mobile.group.C13672b;
import com.chaoxing.mobile.group.C14196n;
import com.chaoxing.mobile.live.C16612c;
import com.chaoxing.mobile.live.voicelive.C16729l;
import com.chaoxing.mobile.login.util.C16861a;
import com.chaoxing.mobile.miaoyan.MobManager;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.push.C20729q;
import com.chaoxing.mobile.recent.C20742j;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.ResCourseFragment;
import com.chaoxing.mobile.settings.account.C21976a;
import com.chaoxing.mobile.study.account.LoginMethodHelper;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeData;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.study.home.mainpage2.active.CourseStateManager;
import com.chaoxing.mobile.subject.C22702k;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.C24180m;
import com.fanzhou.util.C26112r;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.MobclickAgent;
import de.C32535s;
import hm.C33670a;
import ie.C33967m;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.util.List;
import ne.C37911g;
import nr.C38004i;
import p047bk.C2988c;
import p1156zg.C41932a;
import p746lm.InterfaceC37480f;
import p808ob.C38126c;
import p899qv.C39327a;
import p963tb.C40267b;
import p963tb.C40268c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import ro.C39590a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C22704u implements InterfaceC24057a {

    /* renamed from: a */
    public Application f83861a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.u$a */
    public class a implements InterfaceC40498c<Void> {
        public a() {
        }

        /* renamed from: a */
        public Void m90985a() throws InterruptedException, SQLException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17334f.m67173u(C22704u.this.f83861a).m67212k0();
            C17337i.m67293t(C22704u.this.f83861a).m67319d0();
            C2994b.m4529l(C22704u.this.f83861a).m4539q();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() throws InterruptedException, SQLException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM90985a = m90985a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM90985a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.u$b */
    public class b implements InterfaceC33958d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.u$b$a */
        public class a implements InterfaceC39534f<String> {
            public a() {
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: a */
            public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: b */
            public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            }
        }

        public b() {
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            ((InterfaceC37480f) C32535s.m132431c("https://passport2-api.chaoxing.com/").m160426g(InterfaceC37480f.class)).m154211a().mo160392i(new a());
        }
    }

    /* renamed from: f */
    public final void m90981f() {
        C40268c.f146638e = false;
        C33967m.m137196c(C8104e.m30969l().m30979m(), "course");
    }

    @Override // com.chaoxing.study.account.InterfaceC24057a
    /* renamed from: a */
    public void mo25592a() throws Throwable {
        if (!PrivacyPolicyHelper.m31548e(this.f83861a)) {
            PrivacyPolicyHelper.m31553j(this.f83861a);
            PrivacyPolicyHelper.m31549f();
        }
        String switchInfo = AccountManager.m97946E().m97969F().getSwitchInfo();
        if (switchInfo != null && !C33670a.m136191b(this.f83861a).m136192a().m136194b()) {
            C21976a.m87735a(this.f83861a, C21976a.m87736b(AccountManager.m97946E().m97969F(), switchInfo));
        }
        if (m90983h()) {
            InviteCodeManager.m88225n().m88238s(this.f83861a);
        }
        C20742j.m82062g().m82065h(this.f83861a);
        C8717g0.m33312u0(this.f83861a);
        C20729q.m81990m().m82002r(this.f83861a);
        m90984i();
        C8717g0.m33312u0(this.f83861a).m33363q1();
        C38004i.m156555f(this.f83861a, AccountManager.m97946E().m97969F().getPuid());
        C17267s.m66913g(this.f83861a, AccountManager.m97946E().m97969F().getPuid());
        C39590a.m160590n(this.f83861a).m160600t();
        NBSAppAgent.setUserIdentifier(AccountManager.m97946E().m97969F().getPuid());
        MobclickAgent.onProfileSignIn(AccountManager.m97946E().m97969F().getPuid());
        C2988c.m4501a().m4502b();
        C41932a.m169674g();
    }

    @Override // com.chaoxing.study.account.InterfaceC24057a
    /* renamed from: b */
    public void mo25593b() {
        PromotionData promotionDataM31637a = C8251b.m31637a(this.f83861a);
        AgreeConfig agreeConfig = promotionDataM31637a != null ? promotionDataM31637a.getAgreeConfig() : null;
        if (agreeConfig != null) {
            PrivacyPolicyHelper.m31554k(this.f83861a, agreeConfig.getAgreeVersion());
        }
        C8719g2.m33401f().m33408e();
    }

    @Override // com.chaoxing.study.account.InterfaceC24057a
    /* renamed from: c */
    public void mo25594c() throws Throwable {
        C33968n.m137221b(new b());
        LessonOnlineManager.m41732W3(this.f83861a).m41823A5();
        C20729q.m81990m().m81995j(this.f83861a, null);
        C21586v.m85230F().m85292v(this.f83861a);
        C16861a.m65272a(this.f83861a);
        C22702k.m90966y(this.f83861a).m90975v();
        C37911g.m155910D(this.f83861a).m155932q().m23297O();
        C10350d.m39415l(this.f83861a).m39417d().m23297O();
        C38126c.m156937e().m156938d();
        C16729l.m64894i(this.f83861a.getApplicationContext()).m64905t();
        PPTActiveController.m25585e().m25586d();
        C38004i.m156552c(this.f83861a);
        C17267s.m66907a(this.f83861a);
        C24180m.f90994b = null;
        HomeworkListFragment.f44049s = 0;
        ExamListFragment.f43994t = 0;
        C14196n.m54831e().m54832c();
        C13672b.m52568d().m52569c();
        C26112r.m106726K0(this.f83861a);
        C40268c.f146638e = false;
        C33967m.m137218y(C8104e.m30969l().m30979m(), "course", "last_update_cookie", 0L);
        C40267b.m163477b(null, null, null, null, null, null);
        C16612c.m64598e(this.f83861a);
        C8695c.m32979h(this.f83861a).m32990m();
        ResCourseFragment.m82440j9();
        C38004i.m156552c(this.f83861a);
        C10033r.m38320g().m38322d();
        C8104e.m30969l().m30991z();
        m90981f();
        if (C39327a.f143007M) {
            MobManager.m66610i();
        }
        MobclickAgent.onProfileSignOff();
        CourseStateManager.m89269d().m89274h();
        LoginMethodHelper.m87944a().m87947d();
        C41932a.m169671a();
    }

    public C22704u(Application application) {
        this.f83861a = application;
    }

    /* renamed from: g */
    public final boolean m90982g() {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (accountM97969F.getUnitConfigInfos() != null && !accountM97969F.getUnitConfigInfos().isEmpty()) {
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public final boolean m90983h() {
        InviteCodeData inviteCodeDataM88235p = InviteCodeManager.m88225n().m88235p(this.f83861a);
        if (inviteCodeDataM88235p == null || inviteCodeDataM88235p.getList() == null) {
            return true;
        }
        List<InviteCode> list = inviteCodeDataM88235p.getList();
        if (list.size() == 1 && InviteCodeHelper.m88171C(list.get(0)) && m90982g()) {
            return true;
        }
        return list.isEmpty();
    }

    /* renamed from: i */
    public final void m90984i() {
        C40496a.m164886b().mo31222a(new a()).execute();
    }

    @Override // com.chaoxing.study.account.InterfaceC24057a
    /* renamed from: d */
    public void mo31479d() {
    }
}
