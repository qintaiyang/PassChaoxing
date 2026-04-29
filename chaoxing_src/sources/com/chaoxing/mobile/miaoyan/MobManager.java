package com.chaoxing.mobile.miaoyan;

import android.app.Activity;
import android.content.Context;
import cn.fly.verify.FlyVerify;
import cn.fly.verify.PreVerifyCallback;
import cn.fly.verify.VerifyCallback;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.VerifyResult;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.miaoyan.MobHandler;
import com.chaoxing.mobile.miaoyan.MobManager;
import com.chaoxing.mobile.study.account.LoginActivity;
import com.chaoxing.mobile.study.account.QuickLoginSelector;
import com.chaoxing.study.account.AccountManager;
import ie.C33960f;
import java.net.SocketException;
import org.greenrobot.eventbus.EventBus;
import p1088xj.C41409a;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MobManager {

    /* renamed from: c */
    public static final String f61381c = "https://wap.cmpassport.com/resources/html/contract.html";

    /* renamed from: d */
    public static final String f61382d = "https://wap.cmpassport.com/resources/html/contract.html";

    /* renamed from: e */
    public static final String f61383e = "https://wap.cmpassport.com/resources/html/contract.html";

    /* renamed from: f */
    public static final String f61384f = "cx_mob_config";

    /* renamed from: g */
    public static Mode f61385g = Mode.Login;

    /* renamed from: h */
    public static final MobManager f61386h = new MobManager();

    /* renamed from: a */
    public MobHandler f61387a;

    /* renamed from: b */
    public QuickLoginSelector.InterfaceC22079a f61388b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Mode {
        Login,
        Register
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.miaoyan.MobManager$b */
    public class C17172b extends VerifyCallback {

        /* renamed from: c */
        public final /* synthetic */ boolean f61389c;

        public C17172b(final boolean val$isRequestLogin) {
            this.f61389c = val$isRequestLogin;
        }

        @Override // cn.fly.verify.OperationCallback
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onComplete(VerifyResult verifyResult) throws SocketException {
            if (verifyResult == null || MobManager.this.f61387a == null) {
                C6518a.m23606k(C8104e.m30969l().m30979m(), "MOB登录失败").m23623s();
                MobManager.m66606d();
                return;
            }
            String token = verifyResult.getToken();
            String opToken = verifyResult.getOpToken();
            String operator = verifyResult.getOperator();
            if (MobManager.f61385g == Mode.Login) {
                MobManager.this.f61387a.m66596c(token, opToken, operator);
            } else {
                MobManager.this.f61387a.m66597d(token, opToken, operator);
            }
        }

        @Override // cn.fly.verify.OperationCallback
        public void onFailure(VerifyException e11) {
            C6335d.m22919d().mo22907e("cx_mob", e11.toString());
            Activity authPageActivity = FlyVerify.getAuthPageActivity();
            if (authPageActivity != null && !authPageActivity.isFinishing()) {
                C6518a.m23606k(C8104e.m30969l().m30979m(), "MOB[" + e11.getCode() + "]" + e11.getMessage()).m23623s();
                MobManager.m66606d();
                return;
            }
            if (MobManager.this.f61388b != null) {
                MobManager.this.f61388b.mo87917b(this.f61389c);
            }
            MobManager.this.m66613j();
        }

        @Override // cn.fly.verify.VerifyCallback
        public void onOtherLogin() {
        }

        @Override // cn.fly.verify.VerifyCallback
        public void onUserCanceled() {
        }
    }

    /* renamed from: l */
    public static void m66611l(Context context, boolean force) {
        if (force) {
            FlyVerify.submitPolicyGrantResult(true);
        } else {
            if (SharedPreferencesC32779b.m133260k(context, f61384f).getBoolean("policy_grant_fly", false)) {
                return;
            }
            FlyVerify.submitPolicyGrantResult(true);
            SharedPreferencesC32779b.m133260k(context, f61384f).edit().putBoolean("policy_grant_fly", true).apply();
        }
    }

    /* renamed from: j */
    public void m66613j() {
        this.f61388b = null;
        MobHandler mobHandler = this.f61387a;
        if (mobHandler != null) {
            mobHandler.m66595b();
        }
        this.f61387a = null;
    }

    /* renamed from: e */
    public static MobManager m66607e() {
        return f61386h;
    }

    /* renamed from: h */
    public void m66612h() {
        QuickLoginSelector.InterfaceC22079a interfaceC22079a = this.f61388b;
        if (interfaceC22079a != null) {
            interfaceC22079a.mo87918c(f61385g == Mode.Login);
        }
        if (this.f61387a == null) {
            MobHandler mobHandler = new MobHandler();
            this.f61387a = mobHandler;
            mobHandler.m66598e(new MobHandler.InterfaceC17170c() { // from class: xj.c
                @Override // com.chaoxing.mobile.miaoyan.MobHandler.InterfaceC17170c
                /* renamed from: a */
                public final void mo66602a() {
                    MobManager.m66603a();
                }
            });
        }
    }

    /* renamed from: k */
    public void m66614k(Context context, boolean isRequestLogin, QuickLoginSelector.InterfaceC22079a listener) {
        f61385g = isRequestLogin ? Mode.Login : Mode.Register;
        if (listener != null) {
            listener.mo87916a(isRequestLogin);
        }
        if (C33960f.m137136l(context)) {
            this.f61388b = listener;
            FlyVerify.verify(new C17172b(isRequestLogin));
        } else if (listener != null) {
            listener.mo87917b(isRequestLogin);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m66603a() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null && !activityM30980n.isFinishing()) {
            LoginActivity.m87874W5(activityM30980n, 3);
        }
        m66606d();
    }

    /* renamed from: d */
    public static void m66606d() {
        FlyVerify.finishOAuthPage();
    }

    /* renamed from: f */
    public static void m66608f() {
        EventBus.getDefault().post(new C41409a(false));
    }

    /* renamed from: g */
    public static void m66609g(Context context, boolean isDebug) {
        FlyVerify.setDebugMode(isDebug);
        FlyVerify.setTimeOut(15000);
        FlyVerify.closeOrientationDetector(true);
        FlyVerify.setAdapterClass(ViewOnClickListenerC17175a.class);
        FlyVerify.autoFinishOAuthPage(false);
        m66611l(context, false);
        m66610i();
    }

    /* renamed from: i */
    public static void m66610i() {
        if (AccountManager.m97946E().m98013d0()) {
            return;
        }
        FlyVerify.preVerify((PreVerifyCallback) new C17171a());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.miaoyan.MobManager$a */
    public class C17171a extends PreVerifyCallback {
        @Override // cn.fly.verify.OperationCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void unused) {
        }

        @Override // cn.fly.verify.OperationCallback
        public void onFailure(VerifyException e11) {
        }
    }
}
