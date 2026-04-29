package com.efs.sdk.base.core.config.remote;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import com.efs.sdk.base.IConfigRefreshAction;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p281b.C25499h;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.concurrent.C25542a;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.observer.IEfsReporterObserver;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.config.remote.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25520b implements Handler.Callback {

    /* renamed from: a */
    public static final Random f97189a = new Random();

    /* renamed from: b */
    public IConfigRefreshAction f97190b;

    /* renamed from: c */
    public boolean f97191c;

    /* renamed from: d */
    public RemoteConfig f97192d;

    /* renamed from: e */
    public Map<IConfigCallback, String[]> f97193e;

    /* renamed from: f */
    public Map<IConfigCallback, String[]> f97194f;

    /* renamed from: g */
    private Handler f97195g;

    /* renamed from: h */
    private SharedPreferencesOnSharedPreferenceChangeListenerC25522d f97196h;

    /* renamed from: i */
    private long f97197i;

    /* renamed from: j */
    private boolean f97198j;

    /* renamed from: k */
    private int f97199k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.config.remote.b$a */
    public static class a {

        /* renamed from: a */
        private static final C25520b f97203a = new C25520b(0);
    }

    public /* synthetic */ C25520b(byte b11) {
        this();
    }

    private C25520b() {
        this.f97191c = true;
        this.f97193e = new HashMap();
        this.f97194f = new HashMap();
        this.f97198j = false;
        this.f97199k = -1;
        this.f97195g = new Handler(C25542a.f97280a.getLooper(), this);
        this.f97196h = new SharedPreferencesOnSharedPreferenceChangeListenerC25522d();
        this.f97192d = RemoteConfig.m104301a();
        this.f97197i = ControllerCenter.getGlobalEnvStruct().configRefreshDelayMills;
        this.f97198j = ControllerCenter.getGlobalEnvStruct().isOpenCodeLog();
    }

    /* renamed from: e */
    private void m104314e() {
        if (!C25499h.a.f97137a.m104273a()) {
            Log.m104359i("efs.config", "has no permission to refresh config from remote");
            return;
        }
        if (!this.f97191c) {
            Log.m104359i("efs.config", "disable refresh config from remote");
            return;
        }
        String strRefresh = m104316g().refresh();
        Log.m104359i("efs.config", "from server. efs config is ".concat(String.valueOf(strRefresh)));
        if (TextUtils.isEmpty(strRefresh)) {
            Log.m104355e("efs.config", "config is empty");
        } else {
            m104323a(strRefresh);
        }
    }

    /* renamed from: f */
    private void m104315f() {
        boolean zM104333a;
        try {
            zM104333a = this.f97196h.m104333a(this.f97192d);
        } catch (Throwable unused) {
            zM104333a = false;
        }
        if (zM104333a) {
            return;
        }
        this.f97195g.sendEmptyMessageDelayed(3, 3000L);
    }

    @NonNull
    /* renamed from: g */
    private IConfigRefreshAction m104316g() {
        IConfigRefreshAction iConfigRefreshAction = this.f97190b;
        return iConfigRefreshAction == null ? C25519a.m104304a() : iConfigRefreshAction;
    }

    /* renamed from: j */
    private void m104319j() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.efs.sdk.base.core.config.remote.b.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public final void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    for (IConfigCallback iConfigCallback : C25520b.this.f97194f.keySet()) {
                        String[] strArr = (String[]) C25520b.this.f97194f.get(iConfigCallback);
                        HashMap map = new HashMap();
                        if (strArr != null && strArr.length != 0) {
                            for (String str : strArr) {
                                if (C25520b.this.f97192d.mSDKConfigMap.containsKey(str)) {
                                    map.put(str, C25520b.this.m104325c().get(str));
                                    Log.m104359i("efs.config.register", "[from server] configCallback key is " + str + " ## value is " + C25520b.this.m104325c().get(str));
                                }
                            }
                        }
                        iConfigCallback.onChange(map);
                    }
                    C25520b.this.f97194f.clear();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable unused) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        });
    }

    /* renamed from: b */
    public final void m104324b() {
        this.f97195g.sendEmptyMessage(0);
        this.f97195g.sendEmptyMessageDelayed(2, this.f97197i);
    }

    /* renamed from: c */
    public final Map<String, String> m104325c() {
        return new HashMap(this.f97192d.mSDKConfigMap);
    }

    /* renamed from: d */
    public final void m104326d() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.efs.sdk.base.core.config.remote.b.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public final void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    for (IConfigCallback iConfigCallback : C25520b.this.f97193e.keySet()) {
                        String[] strArr = (String[]) C25520b.this.f97193e.get(iConfigCallback);
                        HashMap map = new HashMap();
                        if (strArr != null && strArr.length != 0) {
                            for (String str : strArr) {
                                if (C25520b.this.f97192d.mSDKConfigMap.containsKey(str)) {
                                    map.put(str, C25520b.this.m104325c().get(str));
                                    Log.m104359i("efs.config.register", "configCallback key is " + str + " ## value is " + C25520b.this.m104325c().get(str));
                                }
                            }
                        }
                        iConfigCallback.onChange(map);
                    }
                    C25520b.this.f97193e.clear();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable unused) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        });
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(@NonNull Message message) {
        RemoteConfig remoteConfig;
        int i11 = message.what;
        if (i11 == 0) {
            boolean zM104330a = SharedPreferencesOnSharedPreferenceChangeListenerC25522d.m104330a();
            Log.m104359i("efs.config", "delete old config is ".concat(String.valueOf(zM104330a)));
            if (zM104330a) {
                this.f97195g.sendEmptyMessage(1);
            } else {
                SharedPreferencesOnSharedPreferenceChangeListenerC25522d sharedPreferencesOnSharedPreferenceChangeListenerC25522d = this.f97196h;
                sharedPreferencesOnSharedPreferenceChangeListenerC25522d.m104334c();
                if (sharedPreferencesOnSharedPreferenceChangeListenerC25522d.f97205a == null) {
                    remoteConfig = null;
                } else {
                    RemoteConfig remoteConfigM104301a = RemoteConfig.m104301a();
                    remoteConfigM104301a.mConfigVersion = sharedPreferencesOnSharedPreferenceChangeListenerC25522d.f97205a.getInt("cver", -1);
                    Set<String> setKeySet = sharedPreferencesOnSharedPreferenceChangeListenerC25522d.f97205a.getAll().keySet();
                    HashMap map = new HashMap();
                    for (String str : setKeySet) {
                        String string = sharedPreferencesOnSharedPreferenceChangeListenerC25522d.f97205a.getString(str, "");
                        if (!TextUtils.isEmpty(string)) {
                            map.put(str, string);
                        }
                    }
                    remoteConfigM104301a.m104303a(map);
                    remoteConfigM104301a.m104302a(sharedPreferencesOnSharedPreferenceChangeListenerC25522d.f97205a.getString("sign", ""));
                    remoteConfig = remoteConfigM104301a;
                }
                if (remoteConfig == null) {
                    Log.m104359i("efs.config", "first load local config false.");
                } else if (m104309a(remoteConfig)) {
                    Log.m104359i("efs.config", "current config to same.");
                } else {
                    this.f97192d = remoteConfig;
                    String str2 = "load config from storage";
                    if (-1 != remoteConfig.mConfigVersion) {
                        m104318i();
                        Log.m104359i("efs.config.register", "call back");
                        m104326d();
                        m104319j();
                        str2 = "load config from storage and notify observer";
                    }
                    Log.m104359i("efs.config", str2);
                }
            }
        } else if (i11 == 1) {
            int i12 = message.arg1;
            if (i12 <= this.f97192d.mConfigVersion) {
                Log.m104359i("efs.config", "current config version is " + i12 + ", no need to refresh");
                Log.m104359i("efs.config", "current config version(" + this.f97192d.mConfigVersion + ") is " + i12 + ", no need to refresh");
            } else {
                m104314e();
            }
        } else if (i11 == 2) {
            try {
                if (C25499h.a.f97137a.m104273a()) {
                    if (m104317h()) {
                        Log.m104359i("efs.config", "update config");
                        m104314e();
                    } else {
                        Log.m104359i("efs.config", "No update is required, less than 8h since the last update");
                        try {
                            int i13 = Integer.parseInt(UMEnvelopeBuild.imprintProperty(ControllerCenter.getGlobalEnvStruct().mAppContext, "apm_setting_cver", "-1"));
                            Log.m104351d("efs.config", "APM_CVER_FROM_COMMON from UMEnvelopeBuild.imprintProperty is " + i13 + " and mRemoteConfig.getConfigVersion() is " + this.f97192d.mConfigVersion);
                            if (i13 > this.f97192d.mConfigVersion) {
                                this.f97195g.sendEmptyMessage(4);
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    ImprintHandler.getImprintService(ControllerCenter.getGlobalEnvStruct().mAppContext).registImprintCallback("apm_setting_cver", new UMImprintChangeCallback() { // from class: com.efs.sdk.base.core.config.remote.b.1
                        @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                        public final void onImprintValueChanged(String str3, String str4) {
                            try {
                                int i14 = Integer.parseInt(str4);
                                if (C25520b.this.f97199k != i14) {
                                    C25520b.this.f97199k = i14;
                                    Log.m104351d("efs.config", "APM_CVER_FROM_COMMON from onImprintValueChanged is " + i14 + " and mRemoteConfig.getConfigVersion() is " + C25520b.this.f97192d.mConfigVersion);
                                    if (i14 > C25520b.this.f97192d.mConfigVersion) {
                                        C25520b.this.f97195g.sendEmptyMessage(4);
                                        return;
                                    }
                                    return;
                                }
                                Log.m104351d("efs.config", "APM_CVER_FROM_COMMON from onImprintValueChanged is equals to mCverFromCommonListener");
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                    });
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        } else if (i11 == 3) {
            m104315f();
        } else if (i11 == 4) {
            m104314e();
        }
        return true;
    }

    /* renamed from: a */
    public static C25520b m104308a() {
        return a.f97203a;
    }

    /* renamed from: h */
    private boolean m104317h() {
        boolean z11;
        SharedPreferencesOnSharedPreferenceChangeListenerC25522d.m104331b();
        long j11 = 0;
        try {
            SharedPreferencesOnSharedPreferenceChangeListenerC25522d sharedPreferencesOnSharedPreferenceChangeListenerC25522d = this.f97196h;
            sharedPreferencesOnSharedPreferenceChangeListenerC25522d.m104334c();
            if (sharedPreferencesOnSharedPreferenceChangeListenerC25522d.f97205a != null) {
                j11 = sharedPreferencesOnSharedPreferenceChangeListenerC25522d.f97205a.getLong("last_refresh_time", 0L);
            }
        } catch (Throwable unused) {
        }
        if (System.currentTimeMillis() - j11 >= this.f97192d.f97186d * 60000) {
            z11 = true;
        } else {
            z11 = false;
        }
        Log.m104359i("efs.config", "isUpdate ".concat(String.valueOf(z11)));
        return z11;
    }

    /* renamed from: i */
    private void m104318i() {
        try {
            for (ValueCallback<Pair<Message, Message>> valueCallback : ControllerCenter.getGlobalEnvStruct().getCallback(1)) {
                Message messageObtain = Message.obtain(null, 1, new JSONObject((Map) this.f97192d.mSDKConfigMap).toString());
                Message messageObtain2 = Message.obtain();
                valueCallback.onReceiveValue(new Pair<>(messageObtain, messageObtain2));
                messageObtain.recycle();
                messageObtain2.recycle();
            }
            Iterator<IEfsReporterObserver> it = ControllerCenter.getGlobalEnvStruct().getEfsReporterObservers().iterator();
            while (it.hasNext()) {
                it.next().onConfigChange();
            }
        } catch (Throwable th2) {
            Log.m104357e("efs.config", th2);
        }
    }

    /* renamed from: a */
    public final void m104322a(int i11) {
        if (i11 <= this.f97192d.mConfigVersion) {
            Log.m104359i("efs.config", "current config version is " + i11 + ", no need to refresh");
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.arg1 = i11;
        messageObtain.what = 1;
        this.f97195g.sendMessage(messageObtain);
    }

    /* renamed from: a */
    public final String m104320a(String str, String str2) {
        String str3 = this.f97192d.mSDKConfigMap.containsKey(str) ? this.f97192d.mSDKConfigMap.get(str) : str2;
        return TextUtils.isEmpty(str3) ? str2 : str3;
    }

    /* renamed from: a */
    public final String m104321a(boolean z11) {
        if (z11) {
            return "https://" + this.f97192d.f97185c;
        }
        return this.f97192d.f97184b + this.f97192d.f97185c;
    }

    /* renamed from: a */
    public final void m104323a(String str) {
        RemoteConfig remoteConfigM104301a = RemoteConfig.m104301a();
        if (C25521c.m104329a(str, remoteConfigM104301a)) {
            if (m104309a(remoteConfigM104301a)) {
                return;
            }
            this.f97192d = remoteConfigM104301a;
            m104315f();
            m104318i();
            m104326d();
            m104319j();
            return;
        }
        this.f97195g.sendEmptyMessageDelayed(1, 3000L);
    }

    /* renamed from: a */
    private boolean m104309a(RemoteConfig remoteConfig) {
        if (this.f97198j) {
            return false;
        }
        if (this.f97192d.mConfigVersion >= remoteConfig.mConfigVersion) {
            return true;
        }
        Log.m104359i("efs.config", "current config version (" + this.f97192d.mConfigVersion + ") is older than another (" + remoteConfig.mConfigVersion + ")");
        return false;
    }
}
