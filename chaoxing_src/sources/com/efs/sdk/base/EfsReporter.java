package com.efs.sdk.base;

import android.app.Application;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import com.efs.sdk.base.core.cache.CacheManager;
import com.efs.sdk.base.core.cache.IFileFilter;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.config.remote.C25520b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p281b.HandlerC25496e;
import com.efs.sdk.base.core.util.C25535a;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.custommapping.IUMPerfCallback;
import com.efs.sdk.base.custommapping.InnerCustomMappingManager;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.observer.IEfsReporterObserver;
import com.efs.sdk.base.processor.action.ILogEncryptAction;
import com.efs.sdk.base.protocol.ILogProtocol;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.umcrash.UMCrash;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EfsReporter {
    private static ControllerCenter sControllerCenter;
    private static IUMPerfCallback sUMPerfCallback;
    private final String TAG;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        private static Map<String, EfsReporter> sInstanceMap = new ConcurrentHashMap();
        private static boolean sUseAppContext = true;
        private final String TAG;
        private GlobalEnvStruct mGlobalEnvStruct;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public interface IPublicParams {
            Map<String, String> getRecordHeaders();
        }

        public Builder(@NonNull Application application, @NonNull String str, @NonNull String str2) {
            this(application.getApplicationContext(), str, str2);
        }

        public Builder publicParams(@NonNull IPublicParams iPublicParams) {
            if (iPublicParams.getRecordHeaders() != null && iPublicParams.getRecordHeaders().size() > 0) {
                this.mGlobalEnvStruct.addPublicParams(iPublicParams.getRecordHeaders());
            }
            return this;
        }

        public Builder(@NonNull Context context, @NonNull String str, @NonNull String str2) {
            this.TAG = "efs.reporter.builder";
            Context contextCheckContext = checkContext(context);
            if (TextUtils.isEmpty(str)) {
                throw new RuntimeException("EfsReporter init, appid is empty");
            }
            if (TextUtils.isEmpty(str2)) {
                throw new RuntimeException("EfsReporter init, secret is empty");
            }
            GlobalEnvStruct globalEnvStruct = new GlobalEnvStruct();
            this.mGlobalEnvStruct = globalEnvStruct;
            globalEnvStruct.mAppContext = contextCheckContext;
            globalEnvStruct.setAppid(str);
            this.mGlobalEnvStruct.setSecret(str2);
        }

        private static Context checkContext(Context context) {
            if (context == null) {
                Log.m104354e("context can not be null!");
                throw null;
            }
            if (!sUseAppContext || (context instanceof Application)) {
                return context;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null && (applicationContext instanceof Application)) {
                return applicationContext;
            }
            Log.m104354e("Can not get Application context from given context!");
            throw new IllegalArgumentException("Can not get Application context from given context!");
        }

        private void checkParam(String str) {
            GlobalEnvStruct globalEnvStruct = sInstanceMap.get(str).getGlobalEnvStruct();
            if (!globalEnvStruct.mAppContext.equals(getGlobalEnvStruct().mAppContext)) {
                throw new RuntimeException("efs-core: duplicate init, but application context is different");
            }
            if (!TextUtils.isEmpty(globalEnvStruct.getSecret()) && !globalEnvStruct.getSecret().equals(getGlobalEnvStruct().getSecret())) {
                throw new RuntimeException("efs-core: duplicate init, but secret is different");
            }
            if (globalEnvStruct.isIntl() != getGlobalEnvStruct().isIntl()) {
                throw new RuntimeException("efs-core: duplicate init, but intl setting is different");
            }
            if (!TextUtils.isEmpty(getGlobalEnvStruct().getUid()) && !getGlobalEnvStruct().getUid().equals(globalEnvStruct.getUid())) {
                Log.m104367w("efs.reporter.builder", "efs-core: duplicate init, but  uid is different");
            }
            if (getGlobalEnvStruct().getPublicParamMap() == null || getGlobalEnvStruct().getPublicParamMap().size() <= 0) {
                return;
            }
            globalEnvStruct.addPublicParams(getGlobalEnvStruct().getPublicParamMap());
        }

        public Builder addEfsReporterObserver(IEfsReporterObserver iEfsReporterObserver) {
            this.mGlobalEnvStruct.addConfigObserver(iEfsReporterObserver);
            return this;
        }

        public Builder configRefreshDelayMills(long j11) {
            this.mGlobalEnvStruct.configRefreshDelayMills = j11;
            return this;
        }

        public Builder debug(boolean z11) {
            this.mGlobalEnvStruct.setDebug(z11);
            return this;
        }

        public Builder enablePaBackup(boolean z11) {
            this.mGlobalEnvStruct.setEnablePaBackup(z11);
            return this;
        }

        public Builder enableSendLog(boolean z11) {
            this.mGlobalEnvStruct.setEnableSendLog(z11);
            return this;
        }

        public Builder enableWaStat(boolean z11) {
            this.mGlobalEnvStruct.setEnableWaStat(z11);
            return this;
        }

        public GlobalEnvStruct getGlobalEnvStruct() {
            return this.mGlobalEnvStruct;
        }

        public Builder intl(boolean z11) {
            this.mGlobalEnvStruct.setIsIntl(z11);
            return this;
        }

        public Builder logDid(String str) {
            this.mGlobalEnvStruct.setLogDid(str);
            return this;
        }

        public Builder logEncryptAction(ILogEncryptAction iLogEncryptAction) {
            this.mGlobalEnvStruct.setLogEncryptAction(iLogEncryptAction);
            return this;
        }

        public Builder logUid(String str) {
            this.mGlobalEnvStruct.setLogUid(str);
            return this;
        }

        public Builder printLogDetail(boolean z11) {
            this.mGlobalEnvStruct.setPrintLogDetail(z11);
            return this;
        }

        public Builder setOpenCodeLog(boolean z11) {
            this.mGlobalEnvStruct.setOpenCodeLog(z11);
            return this;
        }

        public Builder uid(String str) {
            this.mGlobalEnvStruct.setUid(str);
            return this;
        }

        public EfsReporter build() {
            String appid = getGlobalEnvStruct().getAppid();
            if (!sInstanceMap.containsKey(appid)) {
                synchronized (EfsReporter.class) {
                    try {
                        if (!sInstanceMap.containsKey(appid)) {
                            EfsReporter efsReporter = new EfsReporter(this);
                            sInstanceMap.put(appid, efsReporter);
                            return efsReporter;
                        }
                    } finally {
                    }
                }
            }
            Log.m104367w("efs.reporter.builder", "efs-core: duplicate init");
            checkParam(appid);
            return sInstanceMap.get(appid);
        }

        public Builder configRefreshAction(@NonNull IConfigRefreshAction iConfigRefreshAction) {
            C25520b.m104308a().f97190b = iConfigRefreshAction;
            return this;
        }

        public Builder efsDirRootName(String str) {
            C25535a.m104372a(str);
            return this;
        }

        public Builder maxConcurrentUploadCnt(int i11) {
            HandlerC25496e.m104268a().f97115a = i11;
            return this;
        }

        public Builder maxConcurrentUploadCntCodeLog(int i11) {
            HandlerC25496e.m104268a().f97116b = i11;
            return this;
        }

        public Builder publicParams(@NonNull Map<String, String> map) {
            if (map.size() > 0) {
                this.mGlobalEnvStruct.addPublicParams(map);
            }
            return this;
        }
    }

    public void getAllSdkConfig(String[] strArr, IConfigCallback iConfigCallback) {
        C25520b c25520bM104308a = C25520b.m104308a();
        c25520bM104308a.f97193e.put(iConfigCallback, strArr);
        if (c25520bM104308a.f97192d.mSDKConfigMap.isEmpty()) {
            return;
        }
        c25520bM104308a.m104326d();
    }

    public HttpResponse sendSyncImediatelly(String str, int i11, String str2, File file) {
        return sendSyncImediatelly(str, i11, str2, true, file);
    }

    private EfsReporter(Builder builder) {
        this.TAG = "efs.reporter";
        sControllerCenter = new ControllerCenter(builder);
    }

    public static void registerPerfCallback(IUMPerfCallback iUMPerfCallback) {
        sUMPerfCallback = iUMPerfCallback;
    }

    public void send(ILogProtocol iLogProtocol) {
        try {
            if (iLogProtocol instanceof EfsJSONLog) {
                String logType = iLogProtocol.getLogType();
                int iHashCode = logType.hashCode();
                if (iHashCode != -2128464309) {
                    if (iHashCode == 846000494 && logType.equals("powerperf")) {
                        IUMPerfCallback iUMPerfCallback = sUMPerfCallback;
                        if (iUMPerfCallback != null) {
                            iUMPerfCallback.onCallback(IUMPerfCallback.PerfType.PERF_TYPE_POWER);
                        }
                        ((EfsJSONLog) iLogProtocol).put(UMCrash.KEY_CALLBACK_CUSTOM_MAPPING, InnerCustomMappingManager.getCustomMappingJsonStr());
                    }
                } else if (logType.equals(Constants.LOG_TYPE_STARTPERF)) {
                    IUMPerfCallback iUMPerfCallback2 = sUMPerfCallback;
                    if (iUMPerfCallback2 != null) {
                        iUMPerfCallback2.onCallback(IUMPerfCallback.PerfType.PERF_TYPE_START);
                    }
                    ((EfsJSONLog) iLogProtocol).put(UMCrash.KEY_CALLBACK_CUSTOM_MAPPING, InnerCustomMappingManager.getCustomMappingJsonStr());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        sControllerCenter.send(iLogProtocol);
    }

    public HttpResponse sendSyncImediatelly(String str, int i11, String str2, boolean z11, File file) {
        return sControllerCenter.sendSyncImmediately(str, i11, str2, z11, file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public GlobalEnvStruct getGlobalEnvStruct() {
        return ControllerCenter.getGlobalEnvStruct();
    }

    public void addPublicParams(@NonNull Map<String, String> map) {
        if (map.size() > 0) {
            getGlobalEnvStruct().addPublicParams(map);
        }
    }

    public void flushRecordLogImmediately(String str) {
        CacheManager.getInstance().flushImmediately((byte) 1, str);
    }

    public Map<String, String> getAllConfig() {
        return C25520b.m104308a().m104325c();
    }

    public void getAllSdkConfigFromServer(String[] strArr, IConfigCallback iConfigCallback) {
        C25520b.m104308a().f97194f.put(iConfigCallback, strArr);
    }

    public Map<String, Object> getStrategyMap() {
        return new HashMap(C25520b.m104308a().f97192d.mStrategyMap);
    }

    public void refreshConfig(String str) {
        C25520b.m104308a().m104323a(str);
    }

    public void registerCallback(int i11, ValueCallback<Pair<Message, Message>> valueCallback) {
        getGlobalEnvStruct().registerCallback(i11, valueCallback);
    }

    public void setEnableRefreshConfigFromRemote(boolean z11) {
        C25520b.m104308a().f97191c = z11;
    }

    public void setFileFilterCodeLog(IFileFilter iFileFilter) {
        HandlerC25496e.m104268a().f97118d = iFileFilter;
    }

    public Map<String, Object> getAllSdkConfig() {
        return new HashMap(C25520b.m104308a().f97192d.mSDKConfigMap);
    }
}
