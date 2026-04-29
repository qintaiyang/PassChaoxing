package com.chaoxing.mobile.settings;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.account.LoginParams;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.settings.account.C21976a;
import com.chaoxing.mobile.settings.account.LocalAccount;
import com.chaoxing.mobile.study.account.cache.C22096d;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24103s;
import com.chaoxing.study.account.model.Account;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import ke.C35304b;
import okhttp3.FormBody;
import org.json.JSONObject;
import p678j9.C35095f;
import p921rh.C39569b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SwitchAccountViewModel extends AndroidViewModel {

    /* renamed from: i */
    public static final long f81113i = 500;

    /* renamed from: a */
    public final Handler f81114a;

    /* renamed from: b */
    public MediatorLiveData<Boolean> f81115b;

    /* renamed from: c */
    public MediatorLiveData<List<LocalAccount>> f81116c;

    /* renamed from: d */
    public boolean f81117d;

    /* renamed from: e */
    public boolean f81118e;

    /* renamed from: f */
    public Account f81119f;

    /* renamed from: g */
    public LocalAccount f81120g;

    /* renamed from: h */
    public boolean f81121h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountViewModel$a */
    public class C21954a implements Comparator<LocalAccount> {
        public C21954a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(LocalAccount o12, LocalAccount o22) {
            return o22.compareTo(o12);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountViewModel$b */
    public class RunnableC21955b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ LocalAccount val$account;
        final /* synthetic */ AppCompatActivity val$activity;
        final /* synthetic */ InterfaceC24103s val$callback;

        public RunnableC21955b(final AppCompatActivity val$activity, final LocalAccount val$account, final InterfaceC24103s val$callback) {
            this.val$activity = val$activity;
            this.val$account = val$account;
            this.val$callback = val$callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!this.val$activity.isFinishing()) {
                SwitchAccountViewModel.this.m87643u(this.val$activity, this.val$account, this.val$callback);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountViewModel$c */
    public class RunnableC21956c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Activity val$activity;

        public RunnableC21956c(final Activity val$activity) {
            this.val$activity = val$activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!this.val$activity.isFinishing()) {
                SwitchAccountViewModel.this.m87625c(this.val$activity);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountViewModel$d */
    public class C21957d implements InterfaceC40499d<String[]> {
        public C21957d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String[] uids) {
            if (uids == null || C21976a.m87741g(SwitchAccountViewModel.this.getApplication(), uids) <= 0) {
                return;
            }
            SwitchAccountViewModel.this.m87635m();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.SwitchAccountViewModel$e */
    public class C21958e implements InterfaceC40498c<String[]> {

        /* renamed from: a */
        public final /* synthetic */ String f81124a;

        public C21958e(final String val$infos) {
            this.f81124a = val$infos;
        }

        /* renamed from: a */
        public String[] m87646a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                JSONObject jSONObject = new JSONObject(C35095f.m139230l("https://passport2.chaoxing.com/api/isAbandonedUid").m139280q(new FormBody.Builder().add(C39569b.a.f143600m, this.f81124a).build()).m139277n().m139179k());
                if (jSONObject.optBoolean("status")) {
                    String strOptString = jSONObject.optString("isAbandonedUid");
                    if (strOptString.length() > 0) {
                        String[] strArrSplit = strOptString.split(";");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return strArrSplit;
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String[] doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String[] strArrM87646a = m87646a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strArrM87646a;
        }
    }

    /* renamed from: d */
    public void m87626d() {
        List<LocalAccount> value;
        if (this.f81121h || (value = this.f81116c.getValue()) == null || value.isEmpty()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<LocalAccount> it = value.iterator();
        while (it.hasNext()) {
            String switchInfo = it.next().getSwitchInfo();
            if (switchInfo != null) {
                sb2.append(switchInfo);
                sb2.append(it.hasNext() ? ";" : "");
            }
        }
        String string = sb2.toString();
        if (string == null || sb2.length() == 0) {
            return;
        }
        this.f81121h = true;
        C40496a.m164887c().mo31222a(new C21958e(string)).mo31205b(new C21957d());
    }

    /* renamed from: f */
    public LiveData<List<LocalAccount>> m87628f() {
        return this.f81116c;
    }

    /* renamed from: g */
    public LiveData<Boolean> m87629g() {
        return this.f81115b;
    }

    /* renamed from: j */
    public boolean m87632j() {
        Boolean value = this.f81115b.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    /* renamed from: k */
    public boolean m87633k(LocalAccount account) {
        if (!this.f81118e) {
            return false;
        }
        if (account != null) {
            return this.f81120g != null && Objects.equals(account.getPuid(), this.f81120g.getPuid());
        }
        return true;
    }

    /* renamed from: l */
    public boolean m87634l(LocalAccount account) {
        if (!this.f81117d) {
            return false;
        }
        if (account != null) {
            return this.f81119f != null && Objects.equals(account.getPuid(), this.f81119f.getPuid());
        }
        return true;
    }

    /* renamed from: p */
    public void m87638p(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) SwitchAccountActivity.class);
        intent.addFlags(268468224);
        activity.startActivities(new Intent[]{intent, C35304b.m140469b(activity, LoginParams.create(1))});
    }

    /* renamed from: q */
    public void m87639q(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) MainTabActivity.class);
        intent.addFlags(268468224);
        activity.startActivity(intent);
        activity.finish();
    }

    /* renamed from: r */
    public void m87640r(boolean editState) {
        this.f81115b.postValue(Boolean.valueOf(editState));
    }

    /* renamed from: s */
    public void m87641s(boolean loggingIn) {
        this.f81118e = loggingIn;
        if (loggingIn) {
            return;
        }
        this.f81120g = null;
    }

    /* renamed from: t */
    public void m87642t(boolean loggingOut) {
        this.f81117d = loggingOut;
        if (loggingOut) {
            return;
        }
        this.f81119f = null;
    }

    public SwitchAccountViewModel(@NonNull Application application) {
        super(application);
        this.f81114a = new Handler();
        this.f81115b = new MediatorLiveData<>();
        this.f81116c = new MediatorLiveData<>();
        this.f81115b.setValue(Boolean.FALSE);
    }

    /* renamed from: c */
    public final void m87625c(Activity activity) {
        AccountManager.m97946E().m98044x0();
        activity.startActivity(C35304b.m140469b(activity, LoginParams.create(1)));
    }

    /* renamed from: e */
    public boolean m87627e(LocalAccount account) {
        C22096d.m88031f().m88033e(account.getAccount());
        if (C21976a.m87737c(getApplication(), account) > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public String m87630h(LocalAccount account) {
        if (m87634l(account)) {
            return getApplication().getString(C8207R.string.settings_logging_out);
        }
        if (m87633k(account)) {
            return getApplication().getString(C8207R.string.settings_logging_in);
        }
        return null;
    }

    /* renamed from: i */
    public boolean m87631i(LocalAccount account) {
        return Objects.equals(AccountManager.m97946E().m97969F().getPuid(), account.getPuid());
    }

    /* renamed from: m */
    public void m87635m() {
        List<LocalAccount> listM87739e = C21976a.m87739e(getApplication());
        Collections.sort(listM87739e, new C21954a());
        this.f81116c.postValue(listM87739e);
    }

    /* renamed from: n */
    public void m87636n(final Activity activity) {
        this.f81119f = AccountManager.m97946E().m97969F();
        if (!AccountManager.m97946E().m98012c0()) {
            m87642t(true);
            this.f81114a.postDelayed(new RunnableC21956c(activity), 500L);
        } else {
            m87625c(activity);
        }
    }

    /* renamed from: o */
    public void m87637o(final AppCompatActivity activity, LocalAccount account, InterfaceC24103s callback) {
        this.f81119f = AccountManager.m97946E().m97969F();
        this.f81120g = account;
        if (!AccountManager.m97946E().m98012c0()) {
            m87642t(true);
            this.f81114a.postDelayed(new RunnableC21955b(activity, account, callback), 500L);
        } else {
            m87643u(activity, account, callback);
        }
    }

    /* renamed from: u */
    public final void m87643u(AppCompatActivity activity, LocalAccount account, InterfaceC24103s callback) {
        AccountManager.m97946E().m98044x0();
        if (account.getSwitchInfo() != null) {
            AccountManager.m97946E().m98000U0(activity, account.getSwitchInfo(), callback);
        } else {
            AccountManager.m97946E().m97998T0(activity, account.getCookies(), callback);
        }
    }
}
