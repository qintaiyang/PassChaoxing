package com.networkbench.agent.impl.base;

import android.app.ActivityManager;
import android.os.Process;
import io.noties.markwon.ext.latex.C34207e;
import java.io.File;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.p721io.C35505l;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Monitor_ProcessKt {
    private static volatile Abi mCurrentAbi = Abi.UNKNOWN;
    private static String mProcessName;

    private static final String getProcessNameByProc() {
        try {
            return C36680l0.m150184g6(C35505l.m143825D(new File("/proc/" + Process.myPid() + "/cmdline"), null, 1, null), C34207e.f129636e, 0);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @NotNull
    public static final Abi getCurrentAbi() {
        Object objCallStaticMethod$default;
        Integer num;
        Object objCallStaticMethod$default2;
        Boolean bool;
        if (mCurrentAbi != Abi.UNKNOWN) {
            return mCurrentAbi;
        }
        Class<?> cls = Monitor_ReflectKt.toClass("dalvik.system.VMRuntime");
        if (cls != null && (objCallStaticMethod$default2 = Monitor_ReflectKt.callStaticMethod$default(cls, "getRuntime", null, null, 6, null)) != null && (bool = (Boolean) Monitor_ReflectKt.callMethod$default(objCallStaticMethod$default2, "is64Bit", null, null, 6, null)) != null) {
            mCurrentAbi = bool.booleanValue() ? Abi.ARM64_V8A : Abi.ARMEABI_V7A;
            return mCurrentAbi;
        }
        Class<?> cls2 = Monitor_ReflectKt.toClass("sun.misc.Unsafe");
        if (cls2 != null && (objCallStaticMethod$default = Monitor_ReflectKt.callStaticMethod$default(cls2, "getUnsafe", null, null, 6, null)) != null && (num = (Integer) Monitor_ReflectKt.callMethod$default(objCallStaticMethod$default, "addressSize", null, null, 6, null)) != null) {
            mCurrentAbi = num.intValue() == 8 ? Abi.ARM64_V8A : Abi.ARMEABI_V7A;
            return mCurrentAbi;
        }
        try {
            String str = MonitorManager.getApplication().getApplicationInfo().nativeLibraryDir;
            C35645f0.m144275o(str, "getApplication().applica…o\n      .nativeLibraryDir");
            mCurrentAbi = C36680l0.m150209n3(str, "arm64", false, 2, null) ? Abi.ARM64_V8A : Abi.ARMEABI_V7A;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return mCurrentAbi;
    }

    @Nullable
    public static final String getProcessName() {
        String processNameByAms = mProcessName;
        if (processNameByAms == null) {
            processNameByAms = getProcessNameByAms();
            if (processNameByAms != null) {
                mProcessName = processNameByAms;
            } else {
                processNameByAms = null;
            }
        }
        if (processNameByAms != null) {
            return processNameByAms;
        }
        String processNameByProc = getProcessNameByProc();
        if (processNameByProc == null) {
            return null;
        }
        mProcessName = processNameByProc;
        return processNameByProc;
    }

    private static final String getProcessNameByAms() {
        try {
            Object systemService = MonitorManager.getApplication().getSystemService("activity");
            if (systemService != null) {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
                if (runningAppProcesses == null) {
                    runningAppProcesses = C35381h0.m142535J();
                }
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == Process.myPid()) {
                        return runningAppProcessInfo.processName;
                    }
                }
                return null;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static final boolean isArm64() {
        if (getCurrentAbi() == Abi.ARM64_V8A) {
            return true;
        }
        return false;
    }

    public static final boolean isMainProcess() {
        return C35645f0.m144267g(MonitorManager.getApplication().getPackageName(), getProcessName());
    }
}
