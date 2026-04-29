package com.networkbench.agent.impl.oom.javaoom.monitor.tracker.model;

import android.os.Build;
import android.text.TextUtils;
import androidx.collection.C0990a;
import com.networkbench.agent.impl.base.MonitorLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.collections.C35340a0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.p721io.C35629t;
import kotlin.text.C36665e;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import kotlin.text.InterfaceC36687p;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class SystemInfo {
    private static final String TAG = "OOMMonitor_SystemInfo";

    @NotNull
    private static MemInfo lastMemInfo;

    @NotNull
    private static ProcStatus lastProcStatus;

    @NotNull
    private static MemInfo memInfo;

    @NotNull
    private static ProcStatus procStatus;

    @NotNull
    public static final SystemInfo INSTANCE = new SystemInfo();
    private static final Regex VSS_REGEX = new Regex("VmSize:\\s*(\\d+)\\s*kB");
    private static final Regex RSS_REGEX = new Regex("VmRSS:\\s*(\\d+)\\s*kB");
    private static final Regex THREADS_REGEX = new Regex("Threads:\\s*(\\d+)\\s*");
    private static final Regex MEM_TOTAL_REGEX = new Regex("MemTotal:\\s*(\\d+)\\s*kB");
    private static final Regex MEM_FREE_REGEX = new Regex("MemFree:\\s*(\\d+)\\s*kB");
    private static final Regex MEM_AVA_REGEX = new Regex("MemAvailable:\\s*(\\d+)\\s*kB");
    private static final Regex MEM_CMA_REGEX = new Regex("CmaTotal:\\s*(\\d+)\\s*kB");
    private static final Regex MEM_ION_REGEX = new Regex("ION_heap:\\s*(\\d+)\\s*kB");

    @NotNull
    private static JavaHeap javaHeap = new JavaHeap(0, 0, 0, 0, 0.0f, 31, null);

    @NotNull
    private static JavaHeap lastJavaHeap = new JavaHeap(0, 0, 0, 0, 0.0f, 31, null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class JavaHeap {
        private long free;
        private long max;
        private float rate;
        private long total;
        private long used;

        public JavaHeap() {
            this(0L, 0L, 0L, 0L, 0.0f, 31, null);
        }

        public JavaHeap(long j11, long j12, long j13, long j14, float f11) {
            this.max = j11;
            this.total = j12;
            this.free = j13;
            this.used = j14;
            this.rate = f11;
        }

        public static /* synthetic */ JavaHeap copy$default(JavaHeap javaHeap, long j11, long j12, long j13, long j14, float f11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                j11 = javaHeap.max;
            }
            long j15 = j11;
            if ((i11 & 2) != 0) {
                j12 = javaHeap.total;
            }
            return javaHeap.copy(j15, j12, (i11 & 4) != 0 ? javaHeap.free : j13, (i11 & 8) != 0 ? javaHeap.used : j14, (i11 & 16) != 0 ? javaHeap.rate : f11);
        }

        public final long component1() {
            return this.max;
        }

        public final long component2() {
            return this.total;
        }

        public final long component3() {
            return this.free;
        }

        public final long component4() {
            return this.used;
        }

        public final float component5() {
            return this.rate;
        }

        @NotNull
        public final JavaHeap copy(long j11, long j12, long j13, long j14, float f11) {
            return new JavaHeap(j11, j12, j13, j14, f11);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof JavaHeap)) {
                return false;
            }
            JavaHeap javaHeap = (JavaHeap) obj;
            return this.max == javaHeap.max && this.total == javaHeap.total && this.free == javaHeap.free && this.used == javaHeap.used && Float.compare(this.rate, javaHeap.rate) == 0;
        }

        public final long getFree() {
            return this.free;
        }

        public final long getMax() {
            return this.max;
        }

        public final float getRate() {
            return this.rate;
        }

        public final long getTotal() {
            return this.total;
        }

        public final long getUsed() {
            return this.used;
        }

        public int hashCode() {
            return (((((((C0990a.m1535a(this.max) * 31) + C0990a.m1535a(this.total)) * 31) + C0990a.m1535a(this.free)) * 31) + C0990a.m1535a(this.used)) * 31) + Float.floatToIntBits(this.rate);
        }

        public final void setFree(long j11) {
            this.free = j11;
        }

        public final void setMax(long j11) {
            this.max = j11;
        }

        public final void setRate(float f11) {
            this.rate = f11;
        }

        public final void setTotal(long j11) {
            this.total = j11;
        }

        public final void setUsed(long j11) {
            this.used = j11;
        }

        @NotNull
        public String toString() {
            return "JavaHeap(max=" + this.max + ", total=" + this.total + ", free=" + this.free + ", used=" + this.used + ", rate=" + this.rate + ")";
        }

        public /* synthetic */ JavaHeap(long j11, long j12, long j13, long j14, float f11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0L : j11, (i11 & 2) != 0 ? 0L : j12, (i11 & 4) != 0 ? 0L : j13, (i11 & 8) != 0 ? 0L : j14, (i11 & 16) != 0 ? 0.0f : f11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MemInfo {
        private int IONHeap;
        private int availableInKb;
        private int cmaTotal;
        private int freeInKb;
        private float rate;
        private int totalInKb;

        public MemInfo() {
            this(0, 0, 0, 0, 0, 0.0f, 63, null);
        }

        public MemInfo(int i11, int i12, int i13, int i14, int i15, float f11) {
            this.totalInKb = i11;
            this.freeInKb = i12;
            this.availableInKb = i13;
            this.IONHeap = i14;
            this.cmaTotal = i15;
            this.rate = f11;
        }

        public static /* synthetic */ MemInfo copy$default(MemInfo memInfo, int i11, int i12, int i13, int i14, int i15, float f11, int i16, Object obj) {
            if ((i16 & 1) != 0) {
                i11 = memInfo.totalInKb;
            }
            if ((i16 & 2) != 0) {
                i12 = memInfo.freeInKb;
            }
            if ((i16 & 4) != 0) {
                i13 = memInfo.availableInKb;
            }
            if ((i16 & 8) != 0) {
                i14 = memInfo.IONHeap;
            }
            if ((i16 & 16) != 0) {
                i15 = memInfo.cmaTotal;
            }
            if ((i16 & 32) != 0) {
                f11 = memInfo.rate;
            }
            int i17 = i15;
            float f12 = f11;
            return memInfo.copy(i11, i12, i13, i14, i17, f12);
        }

        public final int component1() {
            return this.totalInKb;
        }

        public final int component2() {
            return this.freeInKb;
        }

        public final int component3() {
            return this.availableInKb;
        }

        public final int component4() {
            return this.IONHeap;
        }

        public final int component5() {
            return this.cmaTotal;
        }

        public final float component6() {
            return this.rate;
        }

        @NotNull
        public final MemInfo copy(int i11, int i12, int i13, int i14, int i15, float f11) {
            return new MemInfo(i11, i12, i13, i14, i15, f11);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MemInfo)) {
                return false;
            }
            MemInfo memInfo = (MemInfo) obj;
            return this.totalInKb == memInfo.totalInKb && this.freeInKb == memInfo.freeInKb && this.availableInKb == memInfo.availableInKb && this.IONHeap == memInfo.IONHeap && this.cmaTotal == memInfo.cmaTotal && Float.compare(this.rate, memInfo.rate) == 0;
        }

        public final int getAvailableInKb() {
            return this.availableInKb;
        }

        public final int getCmaTotal() {
            return this.cmaTotal;
        }

        public final int getFreeInKb() {
            return this.freeInKb;
        }

        public final int getIONHeap() {
            return this.IONHeap;
        }

        public final float getRate() {
            return this.rate;
        }

        public final int getTotalInKb() {
            return this.totalInKb;
        }

        public int hashCode() {
            return (((((((((this.totalInKb * 31) + this.freeInKb) * 31) + this.availableInKb) * 31) + this.IONHeap) * 31) + this.cmaTotal) * 31) + Float.floatToIntBits(this.rate);
        }

        public final void setAvailableInKb(int i11) {
            this.availableInKb = i11;
        }

        public final void setCmaTotal(int i11) {
            this.cmaTotal = i11;
        }

        public final void setFreeInKb(int i11) {
            this.freeInKb = i11;
        }

        public final void setIONHeap(int i11) {
            this.IONHeap = i11;
        }

        public final void setRate(float f11) {
            this.rate = f11;
        }

        public final void setTotalInKb(int i11) {
            this.totalInKb = i11;
        }

        @NotNull
        public String toString() {
            return "MemInfo(totalInKb=" + this.totalInKb + ", freeInKb=" + this.freeInKb + ", availableInKb=" + this.availableInKb + ", IONHeap=" + this.IONHeap + ", cmaTotal=" + this.cmaTotal + ", rate=" + this.rate + ")";
        }

        public /* synthetic */ MemInfo(int i11, int i12, int i13, int i14, int i15, float f11, int i16, DefaultConstructorMarker defaultConstructorMarker) {
            this((i16 & 1) != 0 ? 0 : i11, (i16 & 2) != 0 ? 0 : i12, (i16 & 4) != 0 ? 0 : i13, (i16 & 8) != 0 ? 0 : i14, (i16 & 16) != 0 ? 0 : i15, (i16 & 32) != 0 ? 0.0f : f11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ProcStatus {
        private int rssInKb;
        private int thread;
        private int vssInKb;

        public ProcStatus() {
            this(0, 0, 0, 7, null);
        }

        public ProcStatus(int i11, int i12, int i13) {
            this.thread = i11;
            this.vssInKb = i12;
            this.rssInKb = i13;
        }

        public static /* synthetic */ ProcStatus copy$default(ProcStatus procStatus, int i11, int i12, int i13, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                i11 = procStatus.thread;
            }
            if ((i14 & 2) != 0) {
                i12 = procStatus.vssInKb;
            }
            if ((i14 & 4) != 0) {
                i13 = procStatus.rssInKb;
            }
            return procStatus.copy(i11, i12, i13);
        }

        public final int component1() {
            return this.thread;
        }

        public final int component2() {
            return this.vssInKb;
        }

        public final int component3() {
            return this.rssInKb;
        }

        @NotNull
        public final ProcStatus copy(int i11, int i12, int i13) {
            return new ProcStatus(i11, i12, i13);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProcStatus)) {
                return false;
            }
            ProcStatus procStatus = (ProcStatus) obj;
            return this.thread == procStatus.thread && this.vssInKb == procStatus.vssInKb && this.rssInKb == procStatus.rssInKb;
        }

        public final int getRssInKb() {
            return this.rssInKb;
        }

        public final int getThread() {
            return this.thread;
        }

        public final int getVssInKb() {
            return this.vssInKb;
        }

        public int hashCode() {
            return (((this.thread * 31) + this.vssInKb) * 31) + this.rssInKb;
        }

        public final void setRssInKb(int i11) {
            this.rssInKb = i11;
        }

        public final void setThread(int i11) {
            this.thread = i11;
        }

        public final void setVssInKb(int i11) {
            this.vssInKb = i11;
        }

        @NotNull
        public String toString() {
            return "ProcStatus(thread=" + this.thread + ", vssInKb=" + this.vssInKb + ", rssInKb=" + this.rssInKb + ")";
        }

        public /* synthetic */ ProcStatus(int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? 0 : i11, (i14 & 2) != 0 ? 0 : i12, (i14 & 4) != 0 ? 0 : i13);
        }
    }

    static {
        int i11 = 0;
        int i12 = 0;
        procStatus = new ProcStatus(0, i11, i12, 7, null);
        int i13 = 0;
        lastProcStatus = new ProcStatus(i11, i12, i13, 7, null);
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        memInfo = new MemInfo(i12, i13, i14, i15, i16, 0.0f, 63, null);
        lastMemInfo = new MemInfo(i13, i14, i15, i16, 0, 0.0f, 63, null);
    }

    public static final /* synthetic */ Regex access$getMEM_AVA_REGEX$p(SystemInfo systemInfo) {
        return MEM_AVA_REGEX;
    }

    public static final /* synthetic */ Regex access$getMEM_CMA_REGEX$p(SystemInfo systemInfo) {
        return MEM_CMA_REGEX;
    }

    public static final /* synthetic */ Regex access$getMEM_FREE_REGEX$p(SystemInfo systemInfo) {
        return MEM_FREE_REGEX;
    }

    public static final /* synthetic */ Regex access$getMEM_ION_REGEX$p(SystemInfo systemInfo) {
        return MEM_ION_REGEX;
    }

    public static final /* synthetic */ Regex access$getMEM_TOTAL_REGEX$p(SystemInfo systemInfo) {
        return MEM_TOTAL_REGEX;
    }

    public static final /* synthetic */ Regex access$getRSS_REGEX$p(SystemInfo systemInfo) {
        return RSS_REGEX;
    }

    public static final /* synthetic */ Regex access$getTHREADS_REGEX$p(SystemInfo systemInfo) {
        return THREADS_REGEX;
    }

    public static final /* synthetic */ Regex access$getVSS_REGEX$p(SystemInfo systemInfo) {
        return VSS_REGEX;
    }

    private final void forEachLineQuietly(File file, Charset charset, InterfaceC39210l<? super String, C35487h2> interfaceC39210l) {
        Object objM170506constructorimpl;
        try {
            Result.C35324a c35324a = Result.Companion;
            C35629t.m144196h(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), interfaceC39210l);
            objM170506constructorimpl = Result.m170506constructorimpl(C35487h2.f133515a);
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        Throwable thM170509exceptionOrNullimpl = Result.m170509exceptionOrNullimpl(objM170506constructorimpl);
        if (thM170509exceptionOrNullimpl != null) {
            thM170509exceptionOrNullimpl.printStackTrace();
        }
    }

    public static /* synthetic */ void forEachLineQuietly$default(SystemInfo systemInfo, File file, Charset charset, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        systemInfo.forEachLineQuietly(file, charset, interfaceC39210l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int matchValue(Regex regex, String str) {
        List<String> listMo150272c;
        String str2;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        InterfaceC36687p interfaceC36687pMatchEntire = regex.matchEntire(C36680l0.m150164b6(str).toString());
        if (interfaceC36687pMatchEntire == null || (listMo150272c = interfaceC36687pMatchEntire.mo150272c()) == null || (str2 = (String) C35411r0.m143290b3(listMo150272c, 1)) == null) {
            return 0;
        }
        return Integer.parseInt(str2);
    }

    @NotNull
    public final JavaHeap getJavaHeap() {
        return javaHeap;
    }

    @NotNull
    public final JavaHeap getLastJavaHeap() {
        return lastJavaHeap;
    }

    @NotNull
    public final MemInfo getLastMemInfo() {
        return lastMemInfo;
    }

    @NotNull
    public final ProcStatus getLastProcStatus() {
        return lastProcStatus;
    }

    @NotNull
    public final MemInfo getMemInfo() {
        return memInfo;
    }

    @NotNull
    public final ProcStatus getProcStatus() {
        return procStatus;
    }

    public final void refresh() {
        lastJavaHeap = javaHeap;
        lastMemInfo = memInfo;
        lastProcStatus = procStatus;
        javaHeap = new JavaHeap(0L, 0L, 0L, 0L, 0.0f, 31, null);
        int i11 = 0;
        int i12 = 0;
        procStatus = new ProcStatus(0, i11, i12, 7, null);
        memInfo = new MemInfo(i11, i12, 0, 0, 0, 0.0f, 63, null);
        javaHeap.setMax(Runtime.getRuntime().maxMemory());
        javaHeap.setTotal(Runtime.getRuntime().totalMemory());
        javaHeap.setFree(Runtime.getRuntime().freeMemory());
        JavaHeap javaHeap2 = javaHeap;
        javaHeap2.setUsed(javaHeap2.getTotal() - javaHeap.getFree());
        javaHeap.setRate((r0.getUsed() * 1.0f) / javaHeap.getMax());
        forEachLineQuietly$default(this, new File("/proc/self/status"), null, new InterfaceC39210l<String, C35487h2>() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.tracker.model.SystemInfo.refresh.1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(String str) {
                invoke2(str);
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String line) {
                C35645f0.m144276p(line, "line");
                SystemInfo systemInfo = SystemInfo.INSTANCE;
                if (systemInfo.getProcStatus().getVssInKb() == 0 || systemInfo.getProcStatus().getRssInKb() == 0 || systemInfo.getProcStatus().getThread() == 0) {
                    if (C36670g0.m149884J2(line, "VmSize", false, 2, null)) {
                        systemInfo.getProcStatus().setVssInKb(systemInfo.matchValue(SystemInfo.access$getVSS_REGEX$p(systemInfo), line));
                    } else if (C36670g0.m149884J2(line, "VmRSS", false, 2, null)) {
                        systemInfo.getProcStatus().setRssInKb(systemInfo.matchValue(SystemInfo.access$getRSS_REGEX$p(systemInfo), line));
                    } else if (C36670g0.m149884J2(line, "Threads", false, 2, null)) {
                        systemInfo.getProcStatus().setThread(systemInfo.matchValue(SystemInfo.access$getTHREADS_REGEX$p(systemInfo), line));
                    }
                }
            }
        }, 1, null);
        forEachLineQuietly$default(this, new File("/proc/meminfo"), null, new InterfaceC39210l<String, C35487h2>() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.tracker.model.SystemInfo.refresh.2
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(String str) {
                invoke2(str);
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String line) {
                C35645f0.m144276p(line, "line");
                if (C36670g0.m149884J2(line, "MemTotal", false, 2, null)) {
                    SystemInfo systemInfo = SystemInfo.INSTANCE;
                    systemInfo.getMemInfo().setTotalInKb(systemInfo.matchValue(SystemInfo.access$getMEM_TOTAL_REGEX$p(systemInfo), line));
                    return;
                }
                if (C36670g0.m149884J2(line, "MemFree", false, 2, null)) {
                    SystemInfo systemInfo2 = SystemInfo.INSTANCE;
                    systemInfo2.getMemInfo().setFreeInKb(systemInfo2.matchValue(SystemInfo.access$getMEM_FREE_REGEX$p(systemInfo2), line));
                    return;
                }
                if (C36670g0.m149884J2(line, "MemAvailable", false, 2, null)) {
                    SystemInfo systemInfo3 = SystemInfo.INSTANCE;
                    systemInfo3.getMemInfo().setAvailableInKb(systemInfo3.matchValue(SystemInfo.access$getMEM_AVA_REGEX$p(systemInfo3), line));
                } else if (C36670g0.m149884J2(line, "CmaTotal", false, 2, null)) {
                    SystemInfo systemInfo4 = SystemInfo.INSTANCE;
                    systemInfo4.getMemInfo().setCmaTotal(systemInfo4.matchValue(SystemInfo.access$getMEM_CMA_REGEX$p(systemInfo4), line));
                } else if (C36670g0.m149884J2(line, "ION_heap", false, 2, null)) {
                    SystemInfo systemInfo5 = SystemInfo.INSTANCE;
                    systemInfo5.getMemInfo().setIONHeap(systemInfo5.matchValue(SystemInfo.access$getMEM_ION_REGEX$p(systemInfo5), line));
                }
            }
        }, 1, null);
        memInfo.setRate((r0.getAvailableInKb() * 1.0f) / memInfo.getTotalInKb());
        MonitorLog.m117051i(TAG, "----OOM Monitor Memory----");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[java] max:");
        sb2.append(javaHeap.getMax());
        sb2.append(" used ratio:");
        float f11 = 100;
        sb2.append((int) (javaHeap.getRate() * f11));
        sb2.append('%');
        MonitorLog.m117051i(TAG, sb2.toString());
        MonitorLog.m117051i(TAG, "[proc] VmSize:" + procStatus.getVssInKb() + "kB VmRss:" + procStatus.getRssInKb() + "kB Threads:" + procStatus.getThread());
        MonitorLog.m117051i(TAG, "[meminfo] MemTotal:" + memInfo.getTotalInKb() + "kB MemFree:" + memInfo.getFreeInKb() + "kB MemAvailable:" + memInfo.getAvailableInKb() + "kB");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("avaliable ratio:");
        sb3.append((int) (memInfo.getRate() * f11));
        sb3.append("% CmaTotal:");
        sb3.append(memInfo.getCmaTotal());
        sb3.append("kB ION_heap:");
        sb3.append(memInfo.getIONHeap());
        sb3.append("kB");
        MonitorLog.m117051i(TAG, sb3.toString());
    }

    public final void setJavaHeap(@NotNull JavaHeap javaHeap2) {
        C35645f0.m144276p(javaHeap2, "<set-?>");
        javaHeap = javaHeap2;
    }

    public final void setLastJavaHeap(@NotNull JavaHeap javaHeap2) {
        C35645f0.m144276p(javaHeap2, "<set-?>");
        lastJavaHeap = javaHeap2;
    }

    public final void setLastMemInfo(@NotNull MemInfo memInfo2) {
        C35645f0.m144276p(memInfo2, "<set-?>");
        lastMemInfo = memInfo2;
    }

    public final void setLastProcStatus(@NotNull ProcStatus procStatus2) {
        C35645f0.m144276p(procStatus2, "<set-?>");
        lastProcStatus = procStatus2;
    }

    public final void setMemInfo(@NotNull MemInfo memInfo2) {
        C35645f0.m144276p(memInfo2, "<set-?>");
        memInfo = memInfo2;
    }

    public final void setProcStatus(@NotNull ProcStatus procStatus2) {
        C35645f0.m144276p(procStatus2, "<set-?>");
        procStatus = procStatus2;
    }

    @NotNull
    public final String[] supportedAbis() {
        String[] strArr = Build.SUPPORTED_ABIS;
        C35645f0.m144275o(strArr, "Build.SUPPORTED_ABIS");
        if (strArr.length == 0) {
            String str = Build.CPU_ABI2;
            return !TextUtils.isEmpty(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
        }
        C35645f0.m144275o(strArr, "Build.SUPPORTED_ABIS");
        return strArr;
    }

    private SystemInfo() {
    }

    public final boolean isSupportArm64() {
        return C35340a0.m140778B8(supportedAbis(), "arm64-v8a");
    }
}
