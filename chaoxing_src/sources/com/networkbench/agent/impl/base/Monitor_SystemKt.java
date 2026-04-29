package com.networkbench.agent.impl.base;

import android.app.ActivityManager;
import android.content.Context;
import com.bumptech.glide.load.engine.executor.C5464b;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.collections.C35340a0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.p721io.C35493b;
import kotlin.p721io.C35629t;
import kotlin.text.C36665e;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import kotlin.text.InterfaceC36687p;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Monitor_SystemKt {
    private static Integer mCpuCoreCount;
    private static Double mCpuMaxFreq;
    private static Long mRamTotalSize;
    private static final Regex VSS_REGEX = new Regex("VmSize:\\s*(\\d+)\\s*kB");
    private static final Regex RSS_REGEX = new Regex("VmRSS:\\s*(\\d+)\\s*kB");
    private static final Regex THREADS_REGEX = new Regex("Threads:\\s*(\\d+)\\s*");
    private static final Regex MEM_TOTAL_REGEX = new Regex("MemTotal:\\s*(\\d+)\\s*kB");
    private static final Regex MEM_FREE_REGEX = new Regex("MemFree:\\s*(\\d+)\\s*kB");
    private static final Regex MEM_AVA_REGEX = new Regex("MemAvailable:\\s*(\\d+)\\s*kB");
    private static final Regex MEM_CMA_REGEX = new Regex("CmaTotal:\\s*(\\d+)\\s*kB");
    private static final Regex MEM_ION_REGEX = new Regex("ION_heap:\\s*(\\d+)\\s*kB");

    @InterfaceC38922g
    @NotNull
    public static ProcessStatus lastProcessStatus = new ProcessStatus();

    @InterfaceC38922g
    @NotNull
    public static MemInfo lastMemInfo = new MemInfo(0, 0, 0, 0, 0, 0.0f, 63, null);

    @InterfaceC38922g
    @NotNull
    public static JavaHeap lastJavaHeap = new JavaHeap(0, 0, 0, 0, 0.0f, 31, null);

    public static final int getCpuCoreCount() {
        Object objM170506constructorimpl;
        Integer num = mCpuCoreCount;
        if (num != null) {
            return num.intValue();
        }
        try {
            Result.C35324a c35324a = Result.Companion;
            File[] fileArrListFiles = new File(C5464b.f15975c).listFiles(new FileFilter() { // from class: com.networkbench.agent.impl.base.Monitor_SystemKt$getCpuCoreCount$1$1
                @Override // java.io.FileFilter
                public final boolean accept(File pathname) {
                    C35645f0.m144275o(pathname, "pathname");
                    return Pattern.matches(C5464b.f15974b, pathname.getName());
                }
            });
            objM170506constructorimpl = Result.m170506constructorimpl(Integer.valueOf(fileArrListFiles != null ? fileArrListFiles.length : 0));
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        Integer numValueOf = Integer.valueOf(Runtime.getRuntime().availableProcessors());
        if (Result.m170512isFailureimpl(objM170506constructorimpl)) {
            objM170506constructorimpl = numValueOf;
        }
        Number number = (Number) objM170506constructorimpl;
        mCpuCoreCount = Integer.valueOf(number.intValue());
        return number.intValue();
    }

    public static final double getCpuMaxFreq() {
        Object objM170506constructorimpl;
        String string;
        Double d11 = mCpuMaxFreq;
        if (d11 != null) {
            return d11.doubleValue();
        }
        try {
            Result.C35324a c35324a = Result.Companion;
            String firstLine = Monitor_FileKt.readFirstLine(new File("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq"));
            objM170506constructorimpl = Result.m170506constructorimpl(Double.valueOf(((firstLine == null || (string = C36680l0.m150164b6(firstLine).toString()) == null) ? 0.0d : Double.parseDouble(string)) / 1000));
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        Double dValueOf = Double.valueOf(0.0d);
        if (Result.m170512isFailureimpl(objM170506constructorimpl)) {
            objM170506constructorimpl = dValueOf;
        }
        Number number = (Number) objM170506constructorimpl;
        mCpuMaxFreq = Double.valueOf(number.doubleValue());
        return number.doubleValue();
    }

    @NotNull
    public static final JavaHeap getJavaHeap() {
        JavaHeap javaHeap = new JavaHeap(0L, 0L, 0L, 0L, 0.0f, 31, null);
        javaHeap.max = Runtime.getRuntime().maxMemory();
        javaHeap.total = Runtime.getRuntime().totalMemory();
        long jFreeMemory = Runtime.getRuntime().freeMemory();
        javaHeap.free = jFreeMemory;
        long j11 = javaHeap.total - jFreeMemory;
        javaHeap.used = j11;
        javaHeap.rate = (j11 * 1.0f) / javaHeap.max;
        lastJavaHeap = javaHeap;
        return javaHeap;
    }

    @NotNull
    public static final MemInfo getMemoryInfo() {
        MemInfo memInfo = new MemInfo(0L, 0L, 0L, 0L, 0L, 0.0f, 63, null);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File("/proc/meminfo")), C36665e.f136435b), 8192);
        try {
            for (String str : C35629t.m144197i(bufferedReader)) {
                if (C36670g0.m149884J2(str, "MemTotal", false, 2, null)) {
                    memInfo.totalInKb = matchValue(MEM_TOTAL_REGEX, str);
                } else if (C36670g0.m149884J2(str, "MemFree", false, 2, null)) {
                    memInfo.freeInKb = matchValue(MEM_FREE_REGEX, str);
                } else if (C36670g0.m149884J2(str, "MemAvailable", false, 2, null)) {
                    memInfo.availableInKb = matchValue(MEM_AVA_REGEX, str);
                } else if (C36670g0.m149884J2(str, "CmaTotal", false, 2, null)) {
                    memInfo.cmaTotal = matchValue(MEM_CMA_REGEX, str);
                } else if (C36670g0.m149884J2(str, "ION_heap", false, 2, null)) {
                    memInfo.IONHeap = matchValue(MEM_ION_REGEX, str);
                }
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35493b.m143717a(bufferedReader, null);
            memInfo.rate = (memInfo.availableInKb * 1.0f) / memInfo.totalInKb;
            lastMemInfo = memInfo;
            return memInfo;
        } finally {
        }
    }

    @NotNull
    public static final ProcessStatus getProcessStatus() {
        ProcessStatus processStatus = new ProcessStatus();
        try {
            Result.C35324a c35324a = Result.Companion;
            File file = new File("/proc/self/status");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), C36665e.f136435b), 8192);
            try {
                for (String str : C35629t.m144197i(bufferedReader)) {
                    if (processStatus.vssKbSize != 0 && processStatus.rssKbSize != 0 && processStatus.threadsCount != 0) {
                        lastProcessStatus = processStatus;
                        C35493b.m143717a(bufferedReader, null);
                        return processStatus;
                    }
                    if (C36670g0.m149884J2(str, "VmSize", false, 2, null)) {
                        processStatus.vssKbSize = matchValue(VSS_REGEX, str);
                    } else if (C36670g0.m149884J2(str, "VmRSS", false, 2, null)) {
                        processStatus.rssKbSize = matchValue(RSS_REGEX, str);
                    } else if (C36670g0.m149884J2(str, "Threads", false, 2, null)) {
                        processStatus.threadsCount = matchValue(THREADS_REGEX, str);
                    }
                }
                C35487h2 c35487h2 = C35487h2.f133515a;
                C35493b.m143717a(bufferedReader, null);
                Result.m170506constructorimpl(c35487h2);
            } finally {
            }
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        lastProcessStatus = processStatus;
        return processStatus;
    }

    public static final long getRamAvailableSize(@NotNull Context context) {
        C35645f0.m144276p(context, "context");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        Object systemService = context.getSystemService("activity");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
        }
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    public static final long getRamTotalSize() {
        long j11;
        Long l11 = mRamTotalSize;
        if (l11 != null) {
            return l11.longValue();
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File("/proc/meminfo")), C36665e.f136435b), 8192);
        try {
            Iterator<String> it = C35629t.m144197i(bufferedReader).iterator();
            while (true) {
                if (!it.hasNext()) {
                    j11 = 0;
                    break;
                }
                String next = it.next();
                if (C36680l0.m150209n3(next, "MemTotal", false, 2, null)) {
                    Object[] array = new Regex("\\s+").split(next, 0).toArray(new String[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    String[] strArr = (String[]) array;
                    j11 = Long.parseLong(1 <= C35340a0.m140913Fe(strArr) ? strArr[1] : "0") << 10;
                }
            }
            C35493b.m143717a(bufferedReader, null);
            mRamTotalSize = Long.valueOf(j11);
            return j11;
        } finally {
        }
    }

    private static final long matchValue(Regex regex, String str) {
        List<String> listMo150272c;
        String str2;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        InterfaceC36687p interfaceC36687pMatchEntire = regex.matchEntire(C36680l0.m150164b6(str).toString());
        if (interfaceC36687pMatchEntire == null || (listMo150272c = interfaceC36687pMatchEntire.mo150272c()) == null || (str2 = (String) C35411r0.m143290b3(listMo150272c, 1)) == null) {
            return 0L;
        }
        return Long.parseLong(str2);
    }
}
