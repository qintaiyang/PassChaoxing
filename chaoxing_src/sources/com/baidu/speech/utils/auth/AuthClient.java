package com.baidu.speech.utils.auth;

import android.content.Context;
import anet.channel.util.ErrorConstant;
import com.baidu.speech.utils.LogUtil;
import com.baidu.speech.utils.auth.OfflineAuth;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AuthClient {
    private static final String TAG = "AuthClient";
    private static volatile AuthClient mInstance;
    private Context context;
    private Memorizer<OfflineAuth, OfflineAuth.OfflineResult> mOfflineMemorizer = new Memorizer<>();

    @NBSInstrumented
    public class OfflineWork implements Callable<OfflineAuth.OfflineResult> {
        private OfflineParams mParams;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public OfflineAuth.OfflineResult call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            new OfflineAuth.OfflineResult();
            String appCode = this.mParams.getAppCode();
            String authSN = this.mParams.getAuthSN();
            String licenseFilePath = this.mParams.getLicenseFilePath();
            if (StringTool.isEmpty(licenseFilePath) || !new File(licenseFilePath).exists()) {
                licenseFilePath = AuthClient.this.getDefaultLicenseFilePath();
            }
            LogUtil.m16921d(AuthClient.TAG, "appCode=" + appCode + " SN=" + authSN);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("licenseFilePath=");
            sb2.append(licenseFilePath);
            LogUtil.m16921d(AuthClient.TAG, sb2.toString());
            OfflineAuth offlineAuth = new OfflineAuth();
            offlineAuth.setContext(AuthClient.this.context);
            offlineAuth.setAuthSN(authSN);
            offlineAuth.setAppCode(appCode);
            offlineAuth.setLicenseFilePath(licenseFilePath);
            OfflineAuth.OfflineResult offlineResult = (OfflineAuth.OfflineResult) AuthClient.this.mOfflineMemorizer.memory(offlineAuth);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return offlineResult;
        }

        public OfflineWork(OfflineParams offlineParams) {
            this.mParams = offlineParams;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ OfflineAuth.OfflineResult call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            OfflineAuth.OfflineResult offlineResultCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return offlineResultCall;
        }
    }

    private <T> FutureTask<T> executeTask(Callable<T> callable) {
        FutureTask<T> futureTask = new FutureTask<>(callable);
        Thread thread = new Thread(futureTask);
        thread.setName("bdtts-AuthClient");
        thread.start();
        return futureTask;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDefaultLicenseFilePath() {
        String str = this.context.getFilesDir().getAbsolutePath() + "/";
        String str2 = File.separator;
        if (str.endsWith(str2)) {
            return str + "asr_license";
        }
        return str + str2 + "asr_license";
    }

    public static AuthClient getInstance() {
        if (mInstance == null) {
            synchronized (AuthClient.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new AuthClient();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public OfflineAuth.OfflineResult authOffline(OfflineParams offlineParams) {
        int i11;
        OfflineAuth.OfflineResult offlineResult = new OfflineAuth.OfflineResult();
        offlineResult.setAppId(offlineParams.getAppCode());
        offlineResult.setAuthSN(offlineParams.getAuthSN());
        try {
            return (OfflineAuth.OfflineResult) executeTaskAndGet(new OfflineWork(offlineParams), C23470c.f86893b);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            i11 = -105;
            offlineResult.setError(i11);
            return offlineResult;
        } catch (CancellationException unused2) {
            i11 = ErrorConstant.ERROR_GET_PROCESS_NULL;
            offlineResult.setError(i11);
            return offlineResult;
        } catch (ExecutionException unused3) {
            i11 = -106;
            offlineResult.setError(i11);
            return offlineResult;
        } catch (TimeoutException unused4) {
            i11 = -107;
            offlineResult.setError(i11);
            return offlineResult;
        }
    }

    public void clear() {
        Memorizer<OfflineAuth, OfflineAuth.OfflineResult> memorizer = this.mOfflineMemorizer;
        if (memorizer != null) {
            memorizer.clear();
        }
    }

    public void setContext(Context context) {
        this.context = context;
    }

    private AuthClient() {
    }

    private <T> T executeTaskAndGet(Callable<T> callable, long j11) throws ExecutionException, InterruptedException, TimeoutException {
        return executeTask(callable).get(j11, TimeUnit.MILLISECONDS);
    }
}
