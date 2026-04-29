package com.networkbench.agent.impl.base;

import com.networkbench.agent.impl.base.Logger;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class MonitorLog {

    @NotNull
    public static final MonitorLog INSTANCE = new MonitorLog();

    @InterfaceC38930o
    /* renamed from: d */
    public static final int m117047d(@NotNull String tag, @NotNull String msg) {
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(msg, "msg");
        return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getLog$koom_monitor_base_release().mo117037d(tag, msg);
    }

    @InterfaceC38930o
    /* renamed from: e */
    public static final int m117049e(@NotNull String tag, @NotNull String msg) {
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(msg, "msg");
        return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getLog$koom_monitor_base_release().mo117038e(tag, msg);
    }

    @InterfaceC38930o
    /* renamed from: i */
    public static final int m117051i(@NotNull String tag, @NotNull String msg) {
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(msg, "msg");
        return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getLog$koom_monitor_base_release().mo117039i(tag, msg);
    }

    @InterfaceC38930o
    /* renamed from: v */
    public static final int m117053v(@NotNull String tag, @NotNull String msg) {
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(msg, "msg");
        return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getLog$koom_monitor_base_release().mo117040v(tag, msg);
    }

    @InterfaceC38930o
    /* renamed from: w */
    public static final int m117055w(@NotNull String tag, @NotNull String msg) {
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(msg, "msg");
        return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getLog$koom_monitor_base_release().mo117041w(tag, msg);
    }

    @InterfaceC38930o
    /* renamed from: d */
    public static final int m117048d(@NotNull String tag, @NotNull String msg, boolean z11) {
        String str;
        String str2;
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(msg, "msg");
        if (z11) {
            str = tag;
            str2 = msg;
            Logger.DefaultImpls.addCustomStatEvent$default(MonitorLogger.INSTANCE, str, str2, false, 4, null);
        } else {
            str = tag;
            str2 = msg;
        }
        return m117047d(str, str2);
    }

    @InterfaceC38930o
    /* renamed from: e */
    public static final int m117050e(@NotNull String tag, @NotNull String msg, boolean z11) {
        String str;
        String str2;
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(msg, "msg");
        if (z11) {
            str = tag;
            str2 = msg;
            Logger.DefaultImpls.addCustomStatEvent$default(MonitorLogger.INSTANCE, str, str2, false, 4, null);
        } else {
            str = tag;
            str2 = msg;
        }
        return m117049e(str, str2);
    }

    @InterfaceC38930o
    /* renamed from: i */
    public static final int m117052i(@NotNull String tag, @NotNull String msg, boolean z11) {
        String str;
        String str2;
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(msg, "msg");
        if (z11) {
            str = tag;
            str2 = msg;
            Logger.DefaultImpls.addCustomStatEvent$default(MonitorLogger.INSTANCE, str, str2, false, 4, null);
        } else {
            str = tag;
            str2 = msg;
        }
        return m117051i(str, str2);
    }

    @InterfaceC38930o
    /* renamed from: v */
    public static final int m117054v(@NotNull String tag, @NotNull String msg, boolean z11) {
        String str;
        String str2;
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(msg, "msg");
        if (z11) {
            str = tag;
            str2 = msg;
            Logger.DefaultImpls.addCustomStatEvent$default(MonitorLogger.INSTANCE, str, str2, false, 4, null);
        } else {
            str = tag;
            str2 = msg;
        }
        return m117053v(str, str2);
    }

    @InterfaceC38930o
    /* renamed from: w */
    public static final int m117056w(@NotNull String tag, @NotNull String msg, boolean z11) {
        String str;
        String str2;
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(msg, "msg");
        if (z11) {
            str = tag;
            str2 = msg;
            Logger.DefaultImpls.addCustomStatEvent$default(MonitorLogger.INSTANCE, str, str2, false, 4, null);
        } else {
            str = tag;
            str2 = msg;
        }
        return m117055w(str, str2);
    }

    private MonitorLog() {
    }
}
