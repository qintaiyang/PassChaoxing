package com.networkbench.agent.impl.base;

import android.os.Build;
import kotlin.C35328a1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.Result;
import kotlin.collections.C35340a0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Monitor_SoKt {
    private static final String TAG = "MonitorSo";

    private static final String[] supportedABIs() {
        String[] strArr = Build.SUPPORTED_ABIS;
        C35645f0.m144275o(strArr, "Build.SUPPORTED_ABIS");
        if (!(strArr.length == 0)) {
            C35645f0.m144275o(strArr, "Build.SUPPORTED_ABIS");
            return strArr;
        }
        String str = Build.CPU_ABI2;
        if (str == null || str.length() == 0) {
            String str2 = Build.CPU_ABI;
            C35645f0.m144275o(str2, "Build.CPU_ABI");
            return new String[]{str2};
        }
        String str3 = Build.CPU_ABI;
        C35645f0.m144275o(str3, "Build.CPU_ABI");
        C35645f0.m144275o(str, "Build.CPU_ABI2");
        return new String[]{str3, str};
    }

    public static final boolean isSupportArm64() {
        return C35340a0.m140778B8(supportedABIs(), "arm64-v8a");
    }

    @InterfaceC35700o(message = "Deprecated", replaceWith = @InterfaceC36765z0(expression = "loadSoQuietly(soName)", imports = {}))
    public static final void loadSo(@NotNull String soName) {
        C35645f0.m144276p(soName, "soName");
        MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getLoadSoInvoker$koom_monitor_base_release().invoke(soName);
    }

    public static final boolean loadSoQuietly(@NotNull String soName) {
        Object objM170506constructorimpl;
        C35645f0.m144276p(soName, "soName");
        try {
            Result.C35324a c35324a = Result.Companion;
            MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getLoadSoInvoker$koom_monitor_base_release().invoke(soName);
            objM170506constructorimpl = Result.m170506constructorimpl(Boolean.TRUE);
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        Throwable thM170509exceptionOrNullimpl = Result.m170509exceptionOrNullimpl(objM170506constructorimpl);
        if (thM170509exceptionOrNullimpl != null) {
            thM170509exceptionOrNullimpl.printStackTrace();
            MonitorLog.m117049e(TAG, thM170509exceptionOrNullimpl.getMessage() + "\n" + android.util.Log.getStackTraceString(thM170509exceptionOrNullimpl));
        }
        if (Result.m170509exceptionOrNullimpl(objM170506constructorimpl) != null) {
            objM170506constructorimpl = Boolean.FALSE;
        }
        return ((Boolean) objM170506constructorimpl).booleanValue();
    }
}
