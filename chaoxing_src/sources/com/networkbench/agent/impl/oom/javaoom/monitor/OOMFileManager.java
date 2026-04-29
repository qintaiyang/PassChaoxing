package com.networkbench.agent.impl.oom.javaoom.monitor;

import android.os.StatFs;
import com.networkbench.agent.impl.base.MonitorBuildConfig;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class OOMFileManager {
    private static final String TIME_FORMAT = "yyyy-MM-dd_HH-mm-ss_SSS";
    private static String mPrefix;
    private static InterfaceC39210l<? super String, ? extends File> mRootDirInvoker;
    private static String mRootPath;

    @NotNull
    public static final OOMFileManager INSTANCE = new OOMFileManager();

    @NotNull
    private static final InterfaceC35477f0 rootDir$delegate = C35485h0.m143661c(new InterfaceC39199a<File>() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.OOMFileManager$rootDir$2

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.networkbench.agent.impl.oom.javaoom.monitor.OOMFileManager$rootDir$2$1 */
        final /* synthetic */ class C295551 extends MutablePropertyReference0Impl {
            public C295551(OOMFileManager oOMFileManager) {
                super(oOMFileManager, OOMFileManager.class, "mRootDirInvoker", "getMRootDirInvoker()Lkotlin/jvm/functions/Function1;", 0);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.InterfaceC36575o
            @Nullable
            public Object get() {
                return OOMFileManager.access$getMRootDirInvoker$p((OOMFileManager) this.receiver);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.InterfaceC36571k
            public void set(@Nullable Object obj) {
                OOMFileManager.mRootDirInvoker = (InterfaceC39210l) obj;
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final File invoke() {
            OOMFileManager oOMFileManager = OOMFileManager.INSTANCE;
            return OOMFileManager.mRootDirInvoker != null ? (File) OOMFileManager.access$getMRootDirInvoker$p(oOMFileManager).invoke("oom") : new File(OOMFileManager.access$getMRootPath$p(oOMFileManager));
        }
    });

    @NotNull
    private static final InterfaceC35477f0 hprofAnalysisDir$delegate = C35485h0.m143661c(new InterfaceC39199a<File>() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.OOMFileManager$hprofAnalysisDir$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final File invoke() {
            File file = new File(OOMFileManager.INSTANCE.getRootDir(), "memory/hprof-aly");
            file.mkdirs();
            return file;
        }
    });

    @NotNull
    private static final InterfaceC35477f0 manualDumpDir$delegate = C35485h0.m143661c(new InterfaceC39199a<File>() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.OOMFileManager$manualDumpDir$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final File invoke() {
            File file = new File(OOMFileManager.INSTANCE.getRootDir(), "memory/hprof-man");
            file.mkdirs();
            return file;
        }
    });

    @NotNull
    private static final InterfaceC35477f0 threadDumpDir$delegate = C35485h0.m143661c(new InterfaceC39199a<File>() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.OOMFileManager$threadDumpDir$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final File invoke() {
            File file = new File(OOMFileManager.getHprofAnalysisDir(), "thread");
            file.mkdirs();
            return file;
        }
    });

    @NotNull
    private static final InterfaceC35477f0 fdDumpDir$delegate = C35485h0.m143661c(new InterfaceC39199a<File>() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.OOMFileManager$fdDumpDir$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final File invoke() {
            File file = new File(OOMFileManager.getHprofAnalysisDir(), IjkMediaPlayer.OnNativeInvokeListener.ARG_FD);
            file.mkdirs();
            return file;
        }
    });

    @InterfaceC38930o
    public static final void init(@NotNull InterfaceC39210l<? super String, ? extends File> rootDirInvoker) {
        C35645f0.m144276p(rootDirInvoker, "rootDirInvoker");
        mRootDirInvoker = rootDirInvoker;
        mPrefix = MonitorBuildConfig.getVERSION_NAME() + '_';
    }

    public static final /* synthetic */ InterfaceC39210l access$getMRootDirInvoker$p(OOMFileManager oOMFileManager) {
        InterfaceC39210l<? super String, ? extends File> interfaceC39210l = mRootDirInvoker;
        if (interfaceC39210l == null) {
            C35645f0.m144260S("mRootDirInvoker");
        }
        return interfaceC39210l;
    }

    public static final /* synthetic */ String access$getMRootPath$p(OOMFileManager oOMFileManager) {
        String str = mRootPath;
        if (str == null) {
            C35645f0.m144260S("mRootPath");
        }
        return str;
    }

    @InterfaceC38930o
    @NotNull
    public static final File createDumpFile(@NotNull File dumpDir) {
        C35645f0.m144276p(dumpDir, "dumpDir");
        File file = new File(dumpDir, "dump.txt");
        dumpDir.mkdirs();
        return file;
    }

    @InterfaceC38930o
    @NotNull
    public static final File createHprofAnalysisFile(@NotNull Date date) {
        C35645f0.m144276p(date, "date");
        String str = new SimpleDateFormat(TIME_FORMAT, Locale.CHINESE).format(date);
        File hprofAnalysisDir = getHprofAnalysisDir();
        StringBuilder sb2 = new StringBuilder();
        String str2 = mPrefix;
        if (str2 == null) {
            C35645f0.m144260S("mPrefix");
        }
        sb2.append(str2);
        sb2.append(str);
        sb2.append(".hprof");
        File file = new File(hprofAnalysisDir, sb2.toString());
        getHprofAnalysisDir().mkdirs();
        return file;
    }

    @InterfaceC38930o
    @NotNull
    public static final File createHprofOOMDumpFile(@NotNull Date date) {
        C35645f0.m144276p(date, "date");
        String str = new SimpleDateFormat(TIME_FORMAT, Locale.CHINESE).format(date);
        File manualDumpDir = getManualDumpDir();
        StringBuilder sb2 = new StringBuilder();
        String str2 = mPrefix;
        if (str2 == null) {
            C35645f0.m144260S("mPrefix");
        }
        sb2.append(str2);
        sb2.append(str);
        sb2.append(".hprof");
        File file = new File(manualDumpDir, sb2.toString());
        getManualDumpDir().mkdirs();
        return file;
    }

    @InterfaceC38930o
    @NotNull
    public static final File createJsonAnalysisFile(@NotNull Date date) {
        C35645f0.m144276p(date, "date");
        String str = new SimpleDateFormat(TIME_FORMAT, Locale.CHINESE).format(date);
        File hprofAnalysisDir = getHprofAnalysisDir();
        StringBuilder sb2 = new StringBuilder();
        String str2 = mPrefix;
        if (str2 == null) {
            C35645f0.m144260S("mPrefix");
        }
        sb2.append(str2);
        sb2.append(str);
        sb2.append(".json");
        File file = new File(hprofAnalysisDir, sb2.toString());
        getHprofAnalysisDir().mkdirs();
        return file;
    }

    @InterfaceC38930o
    @NotNull
    public static final File createOOMContextFile(@NotNull Date date) {
        C35645f0.m144276p(date, "date");
        String str = new SimpleDateFormat(TIME_FORMAT, Locale.CHINESE).format(date);
        File hprofAnalysisDir = getHprofAnalysisDir();
        StringBuilder sb2 = new StringBuilder();
        String str2 = mPrefix;
        if (str2 == null) {
            C35645f0.m144260S("mPrefix");
        }
        sb2.append(str2);
        sb2.append(str);
        sb2.append(".content");
        File file = new File(hprofAnalysisDir, sb2.toString());
        getHprofAnalysisDir().mkdirs();
        return file;
    }

    @NotNull
    public static final File getFdDumpDir() {
        return (File) fdDumpDir$delegate.getValue();
    }

    @NotNull
    public static final File getHprofAnalysisDir() {
        return (File) hprofAnalysisDir$delegate.getValue();
    }

    @NotNull
    public static final File getManualDumpDir() {
        return (File) manualDumpDir$delegate.getValue();
    }

    @NotNull
    public static final File getThreadDumpDir() {
        return (File) threadDumpDir$delegate.getValue();
    }

    @InterfaceC38930o
    public static final boolean isSpaceEnough() {
        StatFs statFs = new StatFs(getHprofAnalysisDir().getCanonicalPath());
        return ((double) (statFs.getBlockSizeLong() * ((long) statFs.getAvailableBlocks()))) > 1258291.2d;
    }

    @NotNull
    public final File getRootDir() {
        return (File) rootDir$delegate.getValue();
    }

    private OOMFileManager() {
    }

    @InterfaceC38930o
    public static final void init(@Nullable String str) {
        if (str != null) {
            mRootPath = str;
        }
        mPrefix = MonitorBuildConfig.getVERSION_NAME() + '_';
    }

    @InterfaceC38930o
    public static /* synthetic */ void getFdDumpDir$annotations() {
    }

    @InterfaceC38930o
    public static /* synthetic */ void getHprofAnalysisDir$annotations() {
    }

    @InterfaceC38930o
    public static /* synthetic */ void getManualDumpDir$annotations() {
    }

    @InterfaceC38930o
    public static /* synthetic */ void getThreadDumpDir$annotations() {
    }
}
