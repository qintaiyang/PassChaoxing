package com.chaoxing.mobile.miaoyan;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.study.account.AccountRecord;
import com.chaoxing.mobile.study.account.C22081a;
import com.chaoxing.mobile.study.account.C22103i;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.C24112x;
import com.chaoxing.study.account.InterfaceC24103s;
import hm.C33670a;
import ie.C33960f;
import java.net.SocketException;
import p1088xj.C41414f;
import p1159zj.C41943a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MobHandler implements LifecycleOwner {

    /* renamed from: d */
    public static final String f61375d = "MobHandler";

    /* renamed from: a */
    public final LifecycleRegistry f61376a;

    /* renamed from: b */
    public InterfaceC17170c f61377b;

    /* renamed from: c */
    public final InterfaceC24103s f61378c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.miaoyan.MobHandler$a */
    public class C17168a extends C24062c0 {
        public C17168a() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            AccountManager.m97946E().m97972G0(this);
            if (MobHandler.this.f61377b != null) {
                MobHandler.this.f61377b.mo66602a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.miaoyan.MobHandler$b */
    public class C17169b implements InterfaceC24103s {
        public C17169b() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: b */
        public void mo66599b(String account) {
            if (!C33670a.m136191b(C8104e.m30969l().m30979m()).m136192a().m136194b() && C33960f.m137137m(account)) {
                AccountRecord accountRecord = new AccountRecord();
                accountRecord.setAccount(account);
                C22103i.m88052a(C8104e.m30969l().m30979m(), accountRecord);
            }
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: c */
        public void mo31515c(String message) {
            C6518a.m23606k(C8104e.m30969l().m30979m(), message).m23623s();
            MobManager.m66606d();
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: e */
        public void mo66601e(final String bindUrl, final String ignoreUrl) {
            MobManager.m66608f();
            Activity activityM30980n = C8104e.m30969l().m30980n();
            if (activityM30980n != null && !activityM30980n.isFinishing()) {
                C22081a.m88005b(activityM30980n, bindUrl, ignoreUrl);
            }
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: a */
        public void mo31514a() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24103s
        /* renamed from: d */
        public void mo66600d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.miaoyan.MobHandler$c */
    public interface InterfaceC17170c {
        /* renamed from: a */
        void mo66602a();
    }

    /* renamed from: b */
    public void m66595b() {
        this.f61376a.setCurrentState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: e */
    public void m66598e(InterfaceC17170c callback) {
        this.f61377b = callback;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f61376a;
    }

    public MobHandler() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f61376a = lifecycleRegistry;
        this.f61378c = new C17169b();
        lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
        AccountManager.m97946E().m98021l(this, new C17168a());
    }

    /* renamed from: c */
    public void m66596c(String token, String opToken, String operator) throws SocketException {
        String strM167714a = C41414f.m167714a();
        AccountManager.m97946E().m97993R().m98165i(this.f61378c);
        C41943a.m169823a().m169824b(token, opToken, operator, strM167714a, new C24112x(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97993R()));
    }

    /* renamed from: d */
    public void m66597d(String token, String opToken, String operator) throws SocketException {
        String strM167714a = C41414f.m167714a();
        AccountManager.m97946E().m97993R().m98165i(this.f61378c);
        C41943a.m169823a().m169825c(token, opToken, operator, strM167714a, new C24112x(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97993R()));
    }
}
