package com.networkbench.agent.impl.oom.javaoom.monitor;

import android.content.SharedPreferences;
import com.networkbench.agent.impl.base.MonitorBuildConfig;
import com.networkbench.agent.impl.base.Monitor_SharedPreferencesKt;
import com.taobao.accs.common.Constants;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class OOMPreferenceManager {
    private static final String PREFERENCE_NAME = "koom_hprof_analysis";
    private static String mPrefix;
    private static InterfaceC39210l<? super String, ? extends SharedPreferences> mSharedPreferencesInvoker;

    @NotNull
    public static final OOMPreferenceManager INSTANCE = new OOMPreferenceManager();
    private static final InterfaceC35477f0 mPreferences$delegate = C35485h0.m143661c(new InterfaceC39199a<SharedPreferences>() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.OOMPreferenceManager$mPreferences$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final SharedPreferences invoke() {
            return (SharedPreferences) OOMPreferenceManager.access$getMSharedPreferencesInvoker$p(OOMPreferenceManager.INSTANCE).invoke("koom_hprof_analysis");
        }
    });

    public static final /* synthetic */ InterfaceC39210l access$getMSharedPreferencesInvoker$p(OOMPreferenceManager oOMPreferenceManager) {
        InterfaceC39210l<? super String, ? extends SharedPreferences> interfaceC39210l = mSharedPreferencesInvoker;
        if (interfaceC39210l == null) {
            C35645f0.m144260S("mSharedPreferencesInvoker");
        }
        return interfaceC39210l;
    }

    private final SharedPreferences getMPreferences() {
        return (SharedPreferences) mPreferences$delegate.getValue();
    }

    private OOMPreferenceManager() {
    }

    private final void clearUnusedPreference(SharedPreferences sharedPreferences, SharedPreferences.Editor editor) {
        for (String str : Monitor_SharedPreferencesKt.getAllKeys(sharedPreferences)) {
            String str2 = mPrefix;
            if (str2 == null) {
                C35645f0.m144260S("mPrefix");
            }
            if (!C36670g0.m149884J2(str, str2, false, 2, null)) {
                editor.remove(str);
            }
        }
    }

    public final int getAnalysisTimes() {
        SharedPreferences mPreferences = getMPreferences();
        StringBuilder sb2 = new StringBuilder();
        String str = mPrefix;
        if (str == null) {
            C35645f0.m144260S("mPrefix");
        }
        sb2.append(str);
        sb2.append(Constants.KEY_TIMES);
        return mPreferences.getInt(sb2.toString(), 0);
    }

    public final long getFirstLaunchTime() {
        SharedPreferences mPreferences = getMPreferences();
        StringBuilder sb2 = new StringBuilder();
        String str = mPrefix;
        if (str == null) {
            C35645f0.m144260S("mPrefix");
        }
        sb2.append(str);
        sb2.append("first_analysis_time");
        long j11 = mPreferences.getLong(sb2.toString(), 0L);
        if (j11 == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            setFirstLaunchTime(jCurrentTimeMillis);
            return jCurrentTimeMillis;
        }
        return j11;
    }

    public final void increaseAnalysisTimes() {
        SharedPreferences.Editor it = getMPreferences().edit();
        OOMPreferenceManager oOMPreferenceManager = INSTANCE;
        SharedPreferences mPreferences = oOMPreferenceManager.getMPreferences();
        C35645f0.m144275o(it, "it");
        oOMPreferenceManager.clearUnusedPreference(mPreferences, it);
        StringBuilder sb2 = new StringBuilder();
        String str = mPrefix;
        if (str == null) {
            C35645f0.m144260S("mPrefix");
        }
        sb2.append(str);
        sb2.append(Constants.KEY_TIMES);
        String string = sb2.toString();
        SharedPreferences mPreferences2 = getMPreferences();
        StringBuilder sb3 = new StringBuilder();
        String str2 = mPrefix;
        if (str2 == null) {
            C35645f0.m144260S("mPrefix");
        }
        sb3.append(str2);
        sb3.append(Constants.KEY_TIMES);
        it.putInt(string, mPreferences2.getInt(sb3.toString(), 0) + 1).apply();
    }

    public final void init(@NotNull InterfaceC39210l<? super String, ? extends SharedPreferences> sharedPreferencesInvoker) {
        C35645f0.m144276p(sharedPreferencesInvoker, "sharedPreferencesInvoker");
        mSharedPreferencesInvoker = sharedPreferencesInvoker;
        mPrefix = MonitorBuildConfig.getVERSION_NAME() + '_';
    }

    public final void setFirstLaunchTime(long j11) {
        SharedPreferences mPreferences = getMPreferences();
        StringBuilder sb2 = new StringBuilder();
        String str = mPrefix;
        if (str == null) {
            C35645f0.m144260S("mPrefix");
        }
        sb2.append(str);
        sb2.append("first_analysis_time");
        if (mPreferences.contains(sb2.toString())) {
            return;
        }
        SharedPreferences.Editor editorEdit = getMPreferences().edit();
        StringBuilder sb3 = new StringBuilder();
        String str2 = mPrefix;
        if (str2 == null) {
            C35645f0.m144260S("mPrefix");
        }
        sb3.append(str2);
        sb3.append("first_analysis_time");
        editorEdit.putLong(sb3.toString(), j11).apply();
    }
}
