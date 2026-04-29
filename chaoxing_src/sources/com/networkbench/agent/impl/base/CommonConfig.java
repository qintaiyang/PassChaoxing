package com.networkbench.agent.impl.base;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Handler;
import com.networkbench.agent.impl.base.CommonConfig;
import com.networkbench.agent.impl.base.Log;
import com.networkbench.agent.impl.base.Logger;
import com.networkbench.agent.impl.base.loop.LoopThread;
import java.io.File;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class CommonConfig {

    @NotNull
    private final Application application;
    private final boolean debugMode;

    @Nullable
    private final InterfaceC39199a<ExecutorService> executorServiceInvoker;

    @NotNull
    private final InterfaceC39210l<String, C35487h2> loadSoInvoker;

    @NotNull
    private final Log log;

    @NotNull
    private final Logger logger;

    @NotNull
    private final InterfaceC39199a<Handler> loopHandlerInvoker;

    @NotNull
    private final InterfaceC39210l<String, File> rootFileInvoker;
    private final boolean sdkVersionMatch;

    @NotNull
    private final InterfaceC39210l<String, SharedPreferences> sharedPreferencesInvoker;

    @NotNull
    private final InterfaceC39210l<SharedPreferences, Set<String>> sharedPreferencesKeysInvoker;

    @NotNull
    private final InterfaceC39199a<String> versionNameInvoker;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Builder {
        private Application mApplication;
        private boolean mDebugMode;
        private InterfaceC39199a<String> mDeviceIdInvoker;
        private InterfaceC39199a<? extends ExecutorService> mExecutorServiceInvoker;
        private InterfaceC39210l<? super String, C35487h2> mLoadSoInvoker;
        private Log mLog;
        private Logger mLogger;
        private InterfaceC39199a<? extends Handler> mLoopHandlerInvoker;
        private InterfaceC39210l<? super String, ? extends File> mRootFileInvoker;
        private boolean mSdkVersionMatch;
        private InterfaceC39210l<? super String, ? extends SharedPreferences> mSharedPreferencesInvoker;
        private InterfaceC39210l<? super SharedPreferences, ? extends Set<String>> mSharedPreferencesKeysInvoker;
        private InterfaceC39199a<String> mVersionNameInvoker;

        public static final /* synthetic */ Application access$getMApplication$p(Builder builder) {
            Application application = builder.mApplication;
            if (application == null) {
                C35645f0.m144260S("mApplication");
            }
            return application;
        }

        @NotNull
        public final CommonConfig build() {
            Application application = this.mApplication;
            if (application == null) {
                C35645f0.m144260S("mApplication");
            }
            boolean z11 = this.mDebugMode;
            boolean z12 = this.mSdkVersionMatch;
            InterfaceC39199a<String> interfaceC39199a = this.mVersionNameInvoker;
            if (interfaceC39199a == null) {
                C35645f0.m144260S("mVersionNameInvoker");
            }
            InterfaceC39210l interfaceC39210l = this.mRootFileInvoker;
            if (interfaceC39210l == null) {
                interfaceC39210l = new InterfaceC39210l<String, File>() { // from class: com.networkbench.agent.impl.base.CommonConfig$Builder$build$1
                    {
                        super(1);
                    }

                    @Override // q50.InterfaceC39210l
                    @NotNull
                    public final File invoke(@NotNull String it) {
                        Object objM170506constructorimpl;
                        C35645f0.m144276p(it, "it");
                        CommonConfig.Builder builder = this.this$0;
                        try {
                            Result.C35324a c35324a = Result.Companion;
                            objM170506constructorimpl = Result.m170506constructorimpl(CommonConfig.Builder.access$getMApplication$p(builder).getExternalFilesDir(""));
                        } catch (Throwable th2) {
                            Result.C35324a c35324a2 = Result.Companion;
                            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
                        }
                        if (Result.m170512isFailureimpl(objM170506constructorimpl)) {
                            objM170506constructorimpl = null;
                        }
                        File filesDir = (File) objM170506constructorimpl;
                        if (filesDir == null) {
                            filesDir = CommonConfig.Builder.access$getMApplication$p(this.this$0).getFilesDir();
                        }
                        File file = new File(filesDir, "nbsperformance/" + it);
                        file.mkdirs();
                        return file;
                    }
                };
            }
            InterfaceC39210l interfaceC39210l2 = this.mSharedPreferencesInvoker;
            if (interfaceC39210l2 == null) {
                interfaceC39210l2 = new InterfaceC39210l<String, SharedPreferences>() { // from class: com.networkbench.agent.impl.base.CommonConfig$Builder$build$2
                    {
                        super(1);
                    }

                    @Override // q50.InterfaceC39210l
                    public final SharedPreferences invoke(@NotNull String it) {
                        C35645f0.m144276p(it, "it");
                        return CommonConfig.Builder.access$getMApplication$p(this.this$0).getSharedPreferences("nbsperformance", 0);
                    }
                };
            }
            InterfaceC39210l interfaceC39210l3 = this.mSharedPreferencesKeysInvoker;
            if (interfaceC39210l3 == null) {
                interfaceC39210l3 = new InterfaceC39210l<SharedPreferences, Set<String>>() { // from class: com.networkbench.agent.impl.base.CommonConfig$Builder$build$3
                    @Override // q50.InterfaceC39210l
                    @NotNull
                    public final Set<String> invoke(@NotNull SharedPreferences it) {
                        C35645f0.m144276p(it, "it");
                        return it.getAll().keySet();
                    }
                };
            }
            Logger logger = this.mLogger;
            if (logger == null) {
                logger = new Logger() { // from class: com.networkbench.agent.impl.base.CommonConfig$Builder$build$4
                    @Override // com.networkbench.agent.impl.base.Logger
                    public void addCustomStatEvent(@NotNull String key, @Nullable String str, boolean z13) {
                        C35645f0.m144276p(key, "key");
                        Logger.DefaultImpls.addCustomStatEvent(this, key, str, z13);
                    }

                    @Override // com.networkbench.agent.impl.base.Logger
                    public void addExceptionEvent(@NotNull String message, int i11) {
                        C35645f0.m144276p(message, "message");
                        Logger.DefaultImpls.addExceptionEvent(this, message, i11);
                    }
                };
            }
            Log log = this.mLog;
            if (log == null) {
                log = new Log() { // from class: com.networkbench.agent.impl.base.CommonConfig$Builder$build$5
                    @Override // com.networkbench.agent.impl.base.Log
                    /* renamed from: d */
                    public int mo117037d(@NotNull String tag, @NotNull String msg) {
                        C35645f0.m144276p(tag, "tag");
                        C35645f0.m144276p(msg, "msg");
                        return Log.DefaultImpls.m117042d(this, tag, msg);
                    }

                    @Override // com.networkbench.agent.impl.base.Log
                    /* renamed from: e */
                    public int mo117038e(@NotNull String tag, @NotNull String msg) {
                        C35645f0.m144276p(tag, "tag");
                        C35645f0.m144276p(msg, "msg");
                        return Log.DefaultImpls.m117043e(this, tag, msg);
                    }

                    @Override // com.networkbench.agent.impl.base.Log
                    /* renamed from: i */
                    public int mo117039i(@NotNull String tag, @NotNull String msg) {
                        C35645f0.m144276p(tag, "tag");
                        C35645f0.m144276p(msg, "msg");
                        return Log.DefaultImpls.m117044i(this, tag, msg);
                    }

                    @Override // com.networkbench.agent.impl.base.Log
                    /* renamed from: v */
                    public int mo117040v(@NotNull String tag, @NotNull String msg) {
                        C35645f0.m144276p(tag, "tag");
                        C35645f0.m144276p(msg, "msg");
                        return Log.DefaultImpls.m117045v(this, tag, msg);
                    }

                    @Override // com.networkbench.agent.impl.base.Log
                    /* renamed from: w */
                    public int mo117041w(@NotNull String tag, @NotNull String msg) {
                        C35645f0.m144276p(tag, "tag");
                        C35645f0.m144276p(msg, "msg");
                        return Log.DefaultImpls.m117046w(this, tag, msg);
                    }
                };
            }
            InterfaceC39210l interfaceC39210l4 = this.mLoadSoInvoker;
            if (interfaceC39210l4 == null) {
                interfaceC39210l4 = new InterfaceC39210l<String, C35487h2>() { // from class: com.networkbench.agent.impl.base.CommonConfig$Builder$build$6
                    @Override // q50.InterfaceC39210l
                    public /* bridge */ /* synthetic */ C35487h2 invoke(String str) {
                        invoke2(str);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String it) {
                        C35645f0.m144276p(it, "it");
                        System.loadLibrary(it);
                    }
                };
            }
            InterfaceC39199a<? extends ExecutorService> interfaceC39199a2 = this.mExecutorServiceInvoker;
            InterfaceC39199a interfaceC39199a3 = this.mLoopHandlerInvoker;
            if (interfaceC39199a3 == null) {
                interfaceC39199a3 = new InterfaceC39199a<Handler>() { // from class: com.networkbench.agent.impl.base.CommonConfig$Builder$build$7
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // q50.InterfaceC39199a
                    @NotNull
                    public final Handler invoke() {
                        return LoopThread.INSTANCE.getLOOP_HANDLER$koom_monitor_base_release();
                    }
                };
            }
            return new CommonConfig(application, interfaceC39210l, interfaceC39210l2, interfaceC39210l3, z11, z12, interfaceC39199a, logger, log, interfaceC39210l4, interfaceC39199a2, interfaceC39199a3, null);
        }

        @NotNull
        public final Builder setApplication(@NotNull Application application) {
            C35645f0.m144276p(application, "application");
            this.mApplication = application;
            return this;
        }

        @NotNull
        public final Builder setDebugMode(boolean z11) {
            this.mDebugMode = z11;
            return this;
        }

        @NotNull
        public final Builder setExecutorServiceInvoker(@NotNull InterfaceC39199a<? extends ExecutorService> executorServiceInvoker) {
            C35645f0.m144276p(executorServiceInvoker, "executorServiceInvoker");
            this.mExecutorServiceInvoker = executorServiceInvoker;
            return this;
        }

        @NotNull
        public final Builder setLoadSoInvoker(@NotNull InterfaceC39210l<? super String, C35487h2> LoadSoInvoker) {
            C35645f0.m144276p(LoadSoInvoker, "LoadSoInvoker");
            this.mLoadSoInvoker = LoadSoInvoker;
            return this;
        }

        @NotNull
        public final Builder setLog(@NotNull Log log) {
            C35645f0.m144276p(log, "log");
            this.mLog = log;
            return this;
        }

        @NotNull
        public final Builder setLogger(@NotNull Logger logger) {
            C35645f0.m144276p(logger, "logger");
            this.mLogger = logger;
            return this;
        }

        @NotNull
        public final Builder setLoopHandlerInvoker(@NotNull InterfaceC39199a<? extends Handler> loopHandlerInvoker) {
            C35645f0.m144276p(loopHandlerInvoker, "loopHandlerInvoker");
            this.mLoopHandlerInvoker = loopHandlerInvoker;
            return this;
        }

        @NotNull
        public final Builder setRootFileInvoker(@NotNull InterfaceC39210l<? super String, ? extends File> rootFileInvoker) {
            C35645f0.m144276p(rootFileInvoker, "rootFileInvoker");
            this.mRootFileInvoker = rootFileInvoker;
            return this;
        }

        @NotNull
        public final Builder setSdkVersionMatch(boolean z11) {
            this.mSdkVersionMatch = z11;
            return this;
        }

        @NotNull
        public final Builder setSharedPreferencesInvoker(@NotNull InterfaceC39210l<? super String, ? extends SharedPreferences> sharedPreferencesInvoker) {
            C35645f0.m144276p(sharedPreferencesInvoker, "sharedPreferencesInvoker");
            this.mSharedPreferencesInvoker = sharedPreferencesInvoker;
            return this;
        }

        @NotNull
        public final Builder setSharedPreferencesKeysInvoker(@NotNull InterfaceC39210l<? super SharedPreferences, ? extends Set<String>> sharedPreferencesKeysInvoker) {
            C35645f0.m144276p(sharedPreferencesKeysInvoker, "sharedPreferencesKeysInvoker");
            this.mSharedPreferencesKeysInvoker = sharedPreferencesKeysInvoker;
            return this;
        }

        @NotNull
        public final Builder setVersionNameInvoker(@NotNull InterfaceC39199a<String> versionNameInvoker) {
            C35645f0.m144276p(versionNameInvoker, "versionNameInvoker");
            this.mVersionNameInvoker = versionNameInvoker;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private CommonConfig(Application application, InterfaceC39210l<? super String, ? extends File> interfaceC39210l, InterfaceC39210l<? super String, ? extends SharedPreferences> interfaceC39210l2, InterfaceC39210l<? super SharedPreferences, ? extends Set<String>> interfaceC39210l3, boolean z11, boolean z12, InterfaceC39199a<String> interfaceC39199a, Logger logger, Log log, InterfaceC39210l<? super String, C35487h2> interfaceC39210l4, InterfaceC39199a<? extends ExecutorService> interfaceC39199a2, InterfaceC39199a<? extends Handler> interfaceC39199a3) {
        this.application = application;
        this.rootFileInvoker = interfaceC39210l;
        this.sharedPreferencesInvoker = interfaceC39210l2;
        this.sharedPreferencesKeysInvoker = interfaceC39210l3;
        this.debugMode = z11;
        this.sdkVersionMatch = z12;
        this.versionNameInvoker = interfaceC39199a;
        this.logger = logger;
        this.log = log;
        this.loadSoInvoker = interfaceC39210l4;
        this.executorServiceInvoker = interfaceC39199a2;
        this.loopHandlerInvoker = interfaceC39199a3;
    }

    public /* synthetic */ CommonConfig(Application application, InterfaceC39210l interfaceC39210l, InterfaceC39210l interfaceC39210l2, InterfaceC39210l interfaceC39210l3, boolean z11, boolean z12, InterfaceC39199a interfaceC39199a, Logger logger, Log log, InterfaceC39210l interfaceC39210l4, InterfaceC39199a interfaceC39199a2, InterfaceC39199a interfaceC39199a3, DefaultConstructorMarker defaultConstructorMarker) {
        this(application, interfaceC39210l, interfaceC39210l2, interfaceC39210l3, z11, z12, interfaceC39199a, logger, log, interfaceC39210l4, interfaceC39199a2, interfaceC39199a3);
    }

    @NotNull
    public final Application getApplication() {
        return this.application;
    }

    public final boolean getDebugMode$koom_monitor_base_release() {
        return this.debugMode;
    }

    @Nullable
    public final InterfaceC39199a<ExecutorService> getExecutorServiceInvoker$koom_monitor_base_release() {
        return this.executorServiceInvoker;
    }

    @NotNull
    public final InterfaceC39210l<String, C35487h2> getLoadSoInvoker$koom_monitor_base_release() {
        return this.loadSoInvoker;
    }

    @NotNull
    public final Log getLog$koom_monitor_base_release() {
        return this.log;
    }

    @NotNull
    public final Logger getLogger$koom_monitor_base_release() {
        return this.logger;
    }

    @NotNull
    public final InterfaceC39199a<Handler> getLoopHandlerInvoker$koom_monitor_base_release() {
        return this.loopHandlerInvoker;
    }

    @NotNull
    public final InterfaceC39210l<String, File> getRootFileInvoker() {
        return this.rootFileInvoker;
    }

    public final boolean getSdkVersionMatch$koom_monitor_base_release() {
        return this.sdkVersionMatch;
    }

    @NotNull
    public final InterfaceC39210l<String, SharedPreferences> getSharedPreferencesInvoker() {
        return this.sharedPreferencesInvoker;
    }

    @NotNull
    public final InterfaceC39210l<SharedPreferences, Set<String>> getSharedPreferencesKeysInvoker() {
        return this.sharedPreferencesKeysInvoker;
    }

    @NotNull
    public final InterfaceC39199a<String> getVersionNameInvoker$koom_monitor_base_release() {
        return this.versionNameInvoker;
    }
}
