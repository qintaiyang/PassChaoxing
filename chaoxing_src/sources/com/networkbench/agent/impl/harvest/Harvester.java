package com.networkbench.agent.impl.harvest;

import android.os.Build;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.NBSLogger;
import com.networkbench.agent.impl.crash.C29224d;
import com.networkbench.agent.impl.crash.C29227g;
import com.networkbench.agent.impl.crash.oom.C29234d;
import com.networkbench.agent.impl.crash.p389a.C29215a;
import com.networkbench.agent.impl.data.C29285f;
import com.networkbench.agent.impl.data.C29286g;
import com.networkbench.agent.impl.data.p392a.C29257g;
import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.data.p392a.C29261k;
import com.networkbench.agent.impl.data.p393b.C29267a;
import com.networkbench.agent.impl.data.p394c.C29269a;
import com.networkbench.agent.impl.data.p395d.C29279f;
import com.networkbench.agent.impl.data.p395d.C29281h;
import com.networkbench.agent.impl.data.type.C29293b;
import com.networkbench.agent.impl.floatbtnmanager.C29357e;
import com.networkbench.agent.impl.harvest.p406a.C29412e;
import com.networkbench.agent.impl.harvest.p406a.C29420m;
import com.networkbench.agent.impl.harvest.p408b.C29429a;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.harvest.p409c.C29431a;
import com.networkbench.agent.impl.harvest.type.Harvestable;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.instrumentation.NetworkLibInit;
import com.networkbench.agent.impl.p377b.C29141k;
import com.networkbench.agent.impl.p377b.C29143m;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p410i.C29438a;
import com.networkbench.agent.impl.p410i.C29440c;
import com.networkbench.agent.impl.p412j.C29471e;
import com.networkbench.agent.impl.p412j.EnumC29470d;
import com.networkbench.agent.impl.p414l.C29516b;
import com.networkbench.agent.impl.plugin.EnumC29586e;
import com.networkbench.agent.impl.plugin.p421f.C29597g;
import com.networkbench.agent.impl.plugin.p421f.C29598h;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.session.screen.NBSSessionConfig;
import com.networkbench.agent.impl.util.AbstractRunnableC29711v;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29692c;
import com.networkbench.agent.impl.util.C29700k;
import com.networkbench.agent.impl.util.C29701l;
import com.networkbench.agent.impl.util.C29704o;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29706q;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.agent.impl.util.p430b.C29688c;
import com.networkbench.agent.impl.util.p430b.C29690e;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonParseException;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Harvester implements NBSUploadDataInterface {
    private static final int FAILECOUNT = 100;
    private static final String TAG = "NBSAgent.Harvester";
    private static boolean isSendLocalOOM;

    /* renamed from: a */
    protected boolean f111063a;
    private HarvestConnection harvestConnection;
    private HarvestData harvestData;
    private C29690e scheduleSingleThread;
    private final InterfaceC29242e log = C29243f.m117462a();
    private AtomicBoolean isSendState = new AtomicBoolean(false);
    private State state = State.UNINITIALIZED;

    /* renamed from: b */
    protected long f111064b = 60;
    private HarvestConfiguration configuration = HarvestConfiguration.getDefaultHarvestConfiguration();
    private final Collection<HarvestLifecycleAware> harvestListeners = new ArrayList();

    /* renamed from: c */
    AtomicInteger f111065c = new AtomicInteger(0);

    /* renamed from: d */
    AtomicInteger f111066d = new AtomicInteger(0);
    private boolean isSendSaveDataIng = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        UNINITIALIZED,
        DISCONNECTED,
        REDIRECTED,
        CONNECTED,
        DISABLED
    }

    private boolean isSessionCertRight(X509Certificate x509Certificate) {
        try {
            if (C29438a.m118502a().m118509b(x509Certificate)) {
                if (C29438a.m118502a().m118506a(x509Certificate)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            this.log.mo117455a("isSessionCertRight error", th2);
            return false;
        }
    }

    private boolean responseDispose(AbstractC29433c abstractC29433c) {
        if (abstractC29433c == null || abstractC29433c.m118487g()) {
            fireOnHarvestSendFailed();
            return true;
        }
        if (abstractC29433c.m118486f()) {
            processError(abstractC29433c);
            if (abstractC29433c.m118490j().f111207s != 460 && abstractC29433c.m118490j().f111207s != 462 && abstractC29433c.m118490j().f111207s != 464 && abstractC29433c.m118490j().f111207s != -1) {
                return true;
            }
        }
        return false;
    }

    private boolean responseDisposeReplayData(AbstractC29433c abstractC29433c) {
        if (abstractC29433c == null || abstractC29433c.m118487g() || !abstractC29433c.m118483d()) {
            return true;
        }
        processError(abstractC29433c);
        return false;
    }

    private boolean stateIn(State state, State... stateArr) {
        for (State state2 : stateArr) {
            if (state == state2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public void m118341f() {
        this.f111063a = false;
        try {
            expireHarvestData();
            int i11 = C294036.f111073a[this.state.ordinal()];
            if (i11 == 1) {
                m118336a();
                return;
            }
            if (i11 == 2) {
                m118337b();
                return;
            }
            if (i11 == 3) {
                fireOnHarvestBefore();
                m118338c();
            } else if (i11 == 4) {
                sendData();
            } else {
                if (i11 != 5) {
                    throw new IllegalStateException();
                }
                m118340e();
            }
        } catch (C29700k e11) {
            this.log.mo117457b("certificate is wrong, please check");
            e11.printStackTrace();
        } catch (C29701l e12) {
            this.log.mo117457b("please check if bcprov jar is implementation in build.gradle");
            e12.printStackTrace();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void saveHttpData() {
        try {
            expireOverLapData();
            offerAndFilterData();
            refreshSendState(true);
            C29516b.m118670a(this.harvestData.getBatchDataCommonData().formatInfo() + HarvestDataProcessing.processingBatchData(this.harvestData), System.currentTimeMillis(), ConfigurationName.BATCH_DATA_PATH);
            refreshSendState(false);
        } catch (Throwable unused) {
            refreshSendState(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.harvest.Harvester$6 */
    public static /* synthetic */ class C294036 {

        /* renamed from: a */
        static final /* synthetic */ int[] f111073a;

        static {
            int[] iArr = new int[State.values().length];
            f111073a = iArr;
            try {
                iArr[State.UNINITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f111073a[State.DISCONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f111073a[State.REDIRECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f111073a[State.CONNECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f111073a[State.DISABLED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void changeState(State state) {
        State state2 = State.CONNECTED;
        if (state == state2) {
            this.log.mo117457b("connect success");
            C29429a.m118448a().m118454c();
            if (C29682ag.m119624b(C29705p.m119822v().m119833K()) && C29705p.m119822v().m119869aF()) {
                C29227g.m117360a().m117373b();
                C29143m.m117015a().m117024b();
                sendPluginTaskCrash();
                sendLocalOOMJsonFiles();
            }
        }
        if (this.state == state2) {
            if (state == State.REDIRECTED) {
                fireOnHarvestDisconnected();
            } else if (state == State.DISABLED) {
                fireOnHarvestDisabled();
            }
        }
        this.state = state;
        this.f111063a = true;
    }

    private void configureHarvester(HarvestConfiguration harvestConfiguration) {
        try {
            this.configuration.reconfigure(harvestConfiguration);
            NBSSessionConfig nbsSessionConfig = this.configuration.getNbsSessionConfig();
            this.log.mo117454a("configureHarvester NBSSessionConfig : " + nbsSessionConfig.toString());
            C29705p.m119822v().m119913d(this.configuration.getFeature());
            Harvest.setHarvestConfiguration(this.configuration);
        } catch (Throwable th2) {
            this.log.mo117454a("configureHarvester has error : " + th2.getMessage());
        }
    }

    private String convertHarvestableArrayToString(Harvestable... harvestableArr) {
        if (harvestableArr == null) {
            throw new IllegalArgumentException();
        }
        JsonArray jsonArray = new JsonArray();
        for (Harvestable harvestable : harvestableArr) {
            jsonArray.add(harvestable.asJson());
        }
        return jsonArray.toString();
    }

    private void extracted(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        try {
            File file = new File(C29357e.m118161a(C29705p.m119822v().m119833K()) + File.separator + "ReplayData");
            if (!file.exists()) {
                file.mkdirs();
            }
            long jM119581a = C29682ag.m119581a(file);
            if (bArr.length + jM119581a > NBSBitmapBeansControl.getInstance().getSessionConfig().replayCacheSize * 1048576) {
                if (jM119581a > NBSBitmapBeansControl.getInstance().getSessionConfig().replayCacheSize * 1048576) {
                    while (C29682ag.m119581a(file) + bArr.length > NBSBitmapBeansControl.getInstance().getSessionConfig().replayCacheSize * 1048576) {
                        File[] fileArrListFiles = file.listFiles();
                        Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.networkbench.agent.impl.harvest.Harvester.3
                            @Override // java.util.Comparator
                            /* renamed from: a, reason: merged with bridge method [inline-methods] */
                            public int compare(File file2, File file3) {
                                if (file2.lastModified() - file3.lastModified() >= 0) {
                                    return 1;
                                }
                                return -1;
                            }
                        });
                        File file2 = fileArrListFiles[0];
                        if (file2 == null) {
                            return;
                        } else {
                            file2.delete();
                        }
                    }
                } else {
                    long length = 0;
                    while (length < bArr.length) {
                        File[] fileArrListFiles2 = file.listFiles();
                        Arrays.sort(fileArrListFiles2, new Comparator<File>() { // from class: com.networkbench.agent.impl.harvest.Harvester.4
                            @Override // java.util.Comparator
                            /* renamed from: a, reason: merged with bridge method [inline-methods] */
                            public int compare(File file3, File file4) {
                                if (file3.lastModified() - file4.lastModified() >= 0) {
                                    return 1;
                                }
                                return -1;
                            }
                        });
                        File file3 = fileArrListFiles2[0];
                        if (file3 == null) {
                            return;
                        }
                        length += file3.length();
                        this.log.mo117454a("sendReplayData save error  oldSize :" + length);
                        this.log.mo117454a("sendReplayData save error , space is full  !!!! , delete file :" + file3.getPath());
                        file3.delete();
                    }
                }
            }
            if (!file.exists()) {
                file.mkdirs();
            }
            File file4 = new File(file, NBSBitmapBeansControl.getInstance().getSessionId() + System.currentTimeMillis());
            this.log.mo117454a("sendReplayData save  path   :" + file4.getPath());
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file4);
                try {
                    fileOutputStream2.write(bArr);
                    fileOutputStream2.flush();
                    C29682ag.m119622b(fileOutputStream2);
                } catch (Throwable unused) {
                    fileOutputStream = fileOutputStream2;
                    C29682ag.m119622b(fileOutputStream);
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void extractedPlugin(C29269a c29269a) {
        if (c29269a != null) {
            try {
                C29598h.m119055a(c29269a);
            } catch (Throwable th2) {
                this.log.mo117455a("startSchele has an error : ", th2);
                return;
            }
        }
        registerOnTaskConfig();
    }

    private String formatSecret(String str) {
        return str.startsWith("04") ? str.substring(2) : str;
    }

    private String getBatchDataString() {
        try {
            String info = this.harvestData.getBatchDataCommonData().formatInfo();
            String strProcessingBatchData = HarvestDataProcessing.processingBatchData(this.harvestData);
            if (C29682ag.m119682r(strProcessingBatchData)) {
                return "";
            }
            return info + strProcessingBatchData;
        } catch (Throwable th2) {
            this.log.mo117454a("getBatchDataString has error :" + th2);
            return "";
        }
    }

    private String getBatchOldDataString() {
        try {
            String historyData = getHistoryData(this.harvestData.getBatchDataCommonData().formatInfo());
            return historyData + getOldData(historyData.length());
        } catch (Throwable unused) {
            return "";
        }
    }

    private Collection<HarvestLifecycleAware> getHarvestListeners() {
        return new ArrayList(this.harvestListeners);
    }

    private String getHistoryData(String str) {
        try {
            String strProcessingOldBatchData = HarvestDataProcessing.processingOldBatchData(ConfigurationName.PLUGIN_DATA_STORE_PATH, str.length(), true);
            String str2 = strProcessingOldBatchData + HarvestDataProcessing.processingOldBatchData(ConfigurationName.ACTION_DATA_STORE_PATH, strProcessingOldBatchData.length(), true);
            String str3 = str2 + HarvestDataProcessing.processingOldBatchData(ConfigurationName.PAGE_DATA_STORE_PATH, str2.length(), true);
            String str4 = str3 + HarvestDataProcessing.processingOldBatchData(ConfigurationName.TRANSACTIONSPAN_DATA_PATH, str3.length(), true);
            String str5 = str4 + HarvestDataProcessing.processingOldBatchData(ConfigurationName.APPHOTSTART_DATA_STORE_PATH, str4.length(), true);
            String str6 = str5 + HarvestDataProcessing.sendSaveCustomData(str5.length(), 102400L);
            if (C29682ag.m119682r(str6)) {
                return "";
            }
            return str + str6;
        } catch (Throwable th2) {
            this.log.mo117454a("getHistoryData has error :" + th2);
            return "";
        }
    }

    private String getOldData(int i11) {
        try {
            String strProcessingOldBatchData = HarvestDataProcessing.processingOldBatchData(ConfigurationName.BATCH_DATA_PATH, i11, false);
            return C29682ag.m119682r(strProcessingOldBatchData) ? "" : strProcessingOldBatchData;
        } catch (Throwable th2) {
            this.log.mo117454a("getOldData has error :" + th2);
            return "";
        }
    }

    private boolean isInitMobileAgentInvoke() {
        HarvestConnection harvestConnection = this.harvestConnection;
        return (harvestConnection == null || TextUtils.isEmpty(harvestConnection.getApplicationToken())) ? false : true;
    }

    private void processInitError(AbstractC29433c abstractC29433c) {
        this.log.mo117460d("initMobileAgent errorCode is:" + abstractC29433c.m118490j().f111207s);
        int i11 = abstractC29433c.m118490j().f111207s;
        if (i11 == -1) {
            this.log.mo117460d("errorCode:-1,init error so redirect. HarvestConnection.isRedirectSuccess: " + HarvestConnection.isRedirectSuccess);
            if (HarvestConnection.isRedirectSuccess) {
                return;
            }
            transition(State.DISCONNECTED);
            return;
        }
        switch (i11) {
            case 460:
                this.log.mo117457b("errorCode:460, Invalid key(" + C29705p.m119822v().m119823A() + ")");
                fireOnHarvestDisabled();
                transition(State.DISABLED);
                break;
            case 461:
                if (HarvestConnection.isRedirectSuccess) {
                    transition(State.REDIRECTED);
                } else {
                    transition(State.DISCONNECTED);
                }
                C29293b.m117884a().m117898h();
                this.harvestConnection.setApplicationToken("");
                break;
            case 462:
                this.log.mo117460d("invalid data 462");
                break;
            case 463:
                this.log.mo117457b("errorCode:463, Invalid device id(did).");
                if (HarvestConnection.isRedirectSuccess) {
                    transition(State.REDIRECTED);
                } else {
                    transition(State.DISCONNECTED);
                }
                this.harvestConnection.setApplicationToken("");
                C29293b.m117884a().m117898h();
                break;
            case 464:
                fireOnHarvestDisabled();
                transition(State.DISABLED);
                break;
            case 465:
                this.log.mo117460d("decrypt data failed 465");
                transition(State.REDIRECTED);
                this.harvestConnection.setApplicationToken("");
                break;
            default:
                switch (i11) {
                    case 470:
                        this.log.mo117457b("errorCode:470,Configuration has been overdue.");
                        if (HarvestConnection.isRedirectSuccess) {
                            transition(State.REDIRECTED);
                        } else {
                            transition(State.DISCONNECTED);
                        }
                        this.harvestConnection.setApplicationToken("");
                        C29293b.m117884a().m117898h();
                        break;
                    case 471:
                        this.log.mo117457b("errorCode:471.");
                        break;
                    case 472:
                        this.log.mo117457b("errorCode:472.");
                        break;
                    default:
                        this.log.mo117454a("An unknown error occurred when sent data to the Collector. errorcode is " + abstractC29433c.m118490j().f111207s);
                        break;
                }
        }
    }

    private void refreshSendState(boolean z11) {
        this.harvestData.getActionDatas().isSendState.set(z11);
        this.harvestData.getHttpErrors().f110591a.set(z11);
        if (z11) {
            return;
        }
        this.harvestData.getActionDatas().recoverData();
        this.harvestData.getHttpErrors().m117830d();
    }

    private void registerOnTaskConfig() {
        C29245h.m117478e("registerOnTaskConfig  ");
        if (C29598h.f111760g) {
            C29245h.m117478e("registerOnTaskConfig  run");
            C29597g c29597g = new C29597g(EnumC29586e.on_task);
            C29598h.m119057a(c29597g);
            c29597g.m119066d();
        }
    }

    private void sendBlockDatas() throws JsonParseException {
        if (this.harvestData.blockInfos.size() <= 0) {
            this.log.mo117454a("sendBlockDatas : 内存中没有卡顿数据...停止发送..");
            return;
        }
        if (!isEnableUpload()) {
            this.log.mo117454a("sendBlockDatas  : skipping upload  EnableUpload = false");
            return;
        }
        C29245h.m117490q("sendBlockDatas : " + this.harvestData.blockInfos.size());
        for (int i11 = 0; i11 < this.harvestData.blockInfos.size(); i11++) {
            C29141k c29141k = this.harvestData.blockInfos.get(i11);
            C29143m.m117015a().m117025b(c29141k, false);
            this.harvestData.blockInfos.remove(c29141k);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void sendData() {
        if (this.isSendState.get()) {
            return;
        }
        try {
            this.isSendState.set(true);
            C29705p.m119822v().m119899ay();
            fireOnHarvestBefore();
            fireOnHarvest();
            fireOnHarvestFinalize();
            C29680ae.m119553b();
            m118339d();
            sendSaveData();
        } finally {
            try {
            } finally {
            }
        }
    }

    private void sendSaveData() {
        if (this.isSendSaveDataIng) {
            C29245h.m117497x("正在上传缓存的数据, 此次不上传.... ");
            return;
        }
        if (this.harvestConnection == null) {
            C29245h.m117497x("harvestConnection == null ");
            return;
        }
        this.isSendSaveDataIng = true;
        try {
            sendSaveReplayData();
        } finally {
            this.isSendSaveDataIng = false;
        }
    }

    private String setSM4key() {
        try {
            Class.forName(BouncyCastleProvider.class.getName());
            return C29440c.m118514a();
        } catch (Throwable th2) {
            this.log.mo117455a("error setSM4Key:", th2);
            return "";
        }
    }

    private void transition(State state) {
        if (this.f111063a) {
            this.log.mo117461e("Ignoring multiple transition: " + state);
            return;
        }
        State state2 = this.state;
        if (state2 == state) {
            return;
        }
        int i11 = C294036.f111073a[state2.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException();
                    }
                    if (!stateIn(state, State.DISCONNECTED, State.REDIRECTED, State.DISABLED)) {
                        throw new IllegalStateException();
                    }
                } else if (!stateIn(state, State.UNINITIALIZED, State.DISCONNECTED, State.CONNECTED, State.DISABLED)) {
                    throw new IllegalStateException();
                }
            } else if (!stateIn(state, State.UNINITIALIZED, State.REDIRECTED, State.CONNECTED, State.DISABLED)) {
                throw new IllegalStateException();
            }
        } else if (!stateIn(state, State.DISCONNECTED, State.REDIRECTED, state, State.CONNECTED, State.DISABLED)) {
            throw new IllegalStateException();
        }
        changeState(state);
    }

    public void addHarvestListener(HarvestLifecycleAware harvestLifecycleAware) {
        if (harvestLifecycleAware == null) {
            this.log.mo117460d("Can't add null harvest listener");
            new Exception().printStackTrace();
            return;
        }
        synchronized (this.harvestListeners) {
            try {
                if (this.harvestListeners.contains(harvestLifecycleAware)) {
                    return;
                }
                this.harvestListeners.add(harvestLifecycleAware);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public void m118337b() {
        if (isInitMobileAgentInvoke()) {
            this.log.mo117459c("Skipping connect call, saved state is available: " + this.harvestConnection.getApplicationToken());
            fireOnHarvestConnected();
            transition(State.CONNECTED);
            m118341f();
            return;
        }
        if (this.f111066d.get() >= 100) {
            this.log.mo117457b("Three consecutive failures in redirect, stopping polling...");
            return;
        }
        AbstractC29433c redirectHost = this.harvestConnection.getRedirectHost();
        if (redirectHost == null) {
            this.log.mo117460d("Unable to connect to the Redirect.");
            AtomicInteger atomicInteger = this.f111066d;
            atomicInteger.set(atomicInteger.get() + 1);
            return;
        }
        if (redirectHost.m118485e()) {
            transition(State.DISABLED);
            NBSAppAgent.disableTimeUnit(TimeUnit.MILLISECONDS, redirectHost.m118471a());
            return;
        }
        if (!redirectHost.m118488h()) {
            AtomicInteger atomicInteger2 = this.f111066d;
            atomicInteger2.set(atomicInteger2.get() + 1);
            return;
        }
        String strM118491k = redirectHost.m118491k();
        C29706q.f112311a = strM118491k;
        this.harvestConnection.setCollectorHost(strM118491k);
        this.harvestConnection.setSoDisable(redirectHost.m118495o());
        C29704o.m119812a(C29420m.m118433a().f111130b);
        C29704o.m119814b(C29420m.m118433a().f111129a);
        if (C29705p.m119822v().f112239C) {
            try {
                Security.addProvider(new BouncyCastleProvider());
                if (TextUtils.isEmpty(C29420m.m118433a().f111133e) || C29420m.m118433a().f111133e.equalsIgnoreCase("null")) {
                    throw new C29700k("certificate download config is error");
                }
                this.log.mo117454a("sessionCertificate:" + C29420m.m118433a().f111133e);
                X509Certificate x509CertificateM118507b = C29438a.m118502a().m118507b(C29420m.m118433a().f111133e);
                if (x509CertificateM118507b == null || !isSessionCertRight(x509CertificateM118507b)) {
                    throw new C29700k("certificate verify error");
                }
                String sM4key = setSM4key();
                C29705p.m119822v().m119972t(sM4key);
                C29705p.m119822v().m119861a(x509CertificateM118507b);
                C29412e.f111117c = sM4key;
                C29412e.f111116b = C29438a.m118502a().m118504a(x509CertificateM118507b, C29412e.f111117c);
                this.log.mo117454a("sm4 raw value:" + C29412e.f111117c + ", secret value:" + C29412e.f111116b);
                if (NBSLogger.getLogTraceWrapper() != null) {
                    Logger.debug(TAG, "sm2 encrypt log aes key");
                    NBSLogger.getLogTraceWrapper().m118960a(formatSecret(C29438a.m118502a().m118504a(x509CertificateM118507b, NBSLogger.getLogTraceWrapper().m118956a())));
                } else {
                    Logger.warning(TAG, "logger is not init ,please check");
                }
            } catch (NoClassDefFoundError unused) {
                throw new C29701l("not find bcprov jar");
            }
        }
        transition(State.REDIRECTED);
        m118341f();
    }

    public void doDisabledTimeout(long j11) {
        transition(State.DISABLED);
        NBSAppAgent.disableTimeUnit(TimeUnit.MILLISECONDS, j11);
    }

    public void expireHttpErrors() {
        try {
            C29286g httpErrors = this.harvestData.getHttpErrors();
            synchronized (httpErrors) {
                try {
                    ArrayList<C29285f> arrayList = new ArrayList();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jConvert = TimeUnit.MILLISECONDS.convert(this.configuration.getActionAge(), TimeUnit.SECONDS);
                    for (C29285f c29285f : httpErrors.m117827b()) {
                        Long lM117821q = c29285f.m117821q();
                        if (lM117821q != null && lM117821q.longValue() < jCurrentTimeMillis - jConvert) {
                            arrayList.add(c29285f);
                        }
                    }
                    for (C29285f c29285f2 : arrayList) {
                        if (c29285f2.m117804b() != 1 && c29285f2.m117804b() != 2 && c29285f2.m117804b() != 3) {
                            this.harvestData.getHttpErrors().m117828b(c29285f2);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception unused) {
        }
    }

    public void expireHttpTransactions() {
        ActionDatas actionDatas = this.harvestData.getActionDatas();
        synchronized (actionDatas) {
            try {
                ArrayList<ActionData> arrayList = new ArrayList();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jConvert = TimeUnit.MILLISECONDS.convert(this.configuration.getActionAge(), TimeUnit.SECONDS);
                for (ActionData actionData : actionDatas.getActionDatas()) {
                    Long timestamp = actionData.getTimestamp();
                    if (timestamp != null && timestamp.longValue() < jCurrentTimeMillis - jConvert) {
                        arrayList.add(actionData);
                    }
                }
                for (ActionData actionData2 : arrayList) {
                    if (actionData2.getAppPhase() != 1 && actionData2.getAppPhase() != 2 && actionData2.getAppPhase() != 3) {
                        actionDatas.remove(actionData2);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void expireOverLapData() {
        Logger.debug(TAG, "expireOverLapData pageData size is:" + Harvest.getInstance().getHarvestData().getPageDatas().m117702c().size());
        HarvestData.successPageDatas.reset();
        for (HarvestableArray harvestableArray : Harvest.getInstance().getHarvestData().getPageDatas().m117702c()) {
            if ((harvestableArray instanceof C29279f) && System.currentTimeMillis() - ((C29279f) harvestableArray).m117761l() >= 10000) {
                HarvestData.successPageDatas.mo117699a(harvestableArray);
                try {
                    if (C29705p.m119822v().m119870aG()) {
                        NBSAppAgent.debugLog(harvestableArray.toJsonString(), "TingyunSDK_page");
                    }
                } catch (Throwable th2) {
                    C29245h.m117483j("NBSPageData addAll() has an error : " + th2);
                }
                C29245h.m117497x("expireOverLapData  successPageDatas : " + HarvestData.successPageDatas.m117766e());
            }
        }
        try {
            List<HarvestableArray> listM117782c = C29281h.m117782c();
            if (listM117782c.size() > 0) {
                Harvest.getInstance().getHarvestData().getPageDatas().m117765a(listM117782c);
                HarvestData.successPageDatas.m117765a(listM117782c);
                try {
                    for (HarvestableArray harvestableArray2 : listM117782c) {
                        if (C29705p.m119822v().m119870aG()) {
                            NBSAppAgent.debugLog(harvestableArray2.toJsonString(), "TingyunSDK_page");
                        }
                    }
                } catch (Throwable th3) {
                    C29245h.m117483j("NBSPageData addAll() has an error : " + th3);
                }
            }
        } catch (Throwable th4) {
            this.log.mo117455a("error overlaps:", th4);
        }
    }

    public AtomicBoolean getIsSendState() {
        return this.isSendState;
    }

    public C29690e getScheduleSingleThread() {
        return this.scheduleSingleThread;
    }

    public void immediatelyInitMobileAgent() {
        transition(State.REDIRECTED);
        this.harvestConnection.setApplicationToken("");
    }

    public boolean isConnect() {
        return State.CONNECTED == this.state;
    }

    public boolean isDisabled() {
        return State.DISABLED == this.state;
    }

    public void processError(AbstractC29433c abstractC29433c) {
        this.log.mo117460d("errorCode is:" + abstractC29433c.m118490j().f111207s);
        switch (abstractC29433c.m118490j().f111207s) {
            case 460:
                this.log.mo117457b("errorCode:460, Invalid key(" + C29705p.m119822v().m119823A() + ")");
                fireOnHarvestDisabled();
                transition(State.DISABLED);
                break;
            case 461:
                transition(State.REDIRECTED);
                C29293b.m117884a().m117898h();
                this.harvestConnection.setApplicationToken("");
                break;
            case 462:
                this.log.mo117460d("invalid data 462");
                break;
            case 463:
                this.log.mo117457b("errorCode:463, Invalid device id(did).");
                transition(State.REDIRECTED);
                this.harvestConnection.setApplicationToken("");
                C29293b.m117884a().m117898h();
                break;
            case 464:
                this.log.mo117457b("errorCode:464,");
                fireOnHarvestDisabled();
                transition(State.DISABLED);
                break;
            case 465:
                this.log.mo117460d("decrypt data failed 465");
                transition(State.REDIRECTED);
                this.harvestConnection.setApplicationToken("");
                break;
            case 466:
            case 467:
            case 468:
            case 469:
            default:
                this.log.mo117454a("An unknown error occurred when sent data to the Collector. errorcode is " + abstractC29433c.m118490j().f111207s);
                break;
            case 470:
                this.log.mo117457b("errorCode:470,Configuration has been overdue.");
                transition(State.REDIRECTED);
                this.harvestConnection.setApplicationToken("");
                C29293b.m117884a().m117898h();
                break;
            case 471:
                this.log.mo117457b("errorCode:471.");
                break;
            case 472:
                this.log.mo117457b("errorCode:472.");
                break;
        }
    }

    public void removeHarvestListener(HarvestLifecycleAware harvestLifecycleAware) {
        synchronized (this.harvestListeners) {
            try {
                if (this.harvestListeners.contains(harvestLifecycleAware)) {
                    this.harvestListeners.remove(harvestLifecycleAware);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void saveReplayData() {
        if (C29705p.f112228q == 0 && C29705p.m119822v().m119954m()) {
            extracted(NBSBitmapBeansControl.getInstance().getBitmapBeans().getSendData(false));
        }
    }

    public void sendBatchDataNoCommonData(String str) {
        sendBatchData(this.harvestData.getBatchDataCommonData().formatInfo() + str);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x011d A[Catch: all -> 0x0145, TryCatch #4 {all -> 0x0145, blocks: (B:19:0x006b, B:21:0x0074, B:23:0x009e, B:59:0x0137, B:39:0x00ec, B:55:0x011d, B:57:0x012d, B:58:0x0134, B:60:0x013b, B:61:0x0144, B:52:0x0111), top: B:68:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void sendSaveReplayData() {
        BufferedOutputStream bufferedOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e11;
        BufferedInputStream bufferedInputStream;
        if (C29705p.f112228q == 0 && C29705p.m119822v().m119954m() && isEnableUpload()) {
            if (NBSBitmapBeansControl.getInstance().getSessionConfig().replayUploadType == 0 && !C29709t.m120044b(C29705p.m119822v().m119833K())) {
                this.log.mo117454a("sendSaveReplayData  replayUploadType==0  , isWifiNetworkAvailable = false  ,  return!  ");
                return;
            }
            File file = new File(C29357e.m118161a(C29705p.m119822v().m119833K()) + File.separator + "ReplayData");
            if (file.exists()) {
                try {
                    for (File file2 : file.listFiles()) {
                        this.log.mo117454a("sendSaveReplayData  childFile path:" + file2.getPath());
                        if (file2.getName().startsWith(C3734b.f7400h)) {
                            this.log.mo117454a("sendSaveReplayData  childFile name:" + file2.getName() + ",  continue !");
                        } else {
                            BufferedInputStream bufferedInputStream2 = null;
                            try {
                                bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                                try {
                                    try {
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        try {
                                            bufferedOutputStream = new BufferedOutputStream(byteArrayOutputStream);
                                        } catch (IOException e12) {
                                            bufferedOutputStream = null;
                                            e11 = e12;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bufferedOutputStream = null;
                                    }
                                    try {
                                        try {
                                            byte[] bArr = new byte[1024];
                                            while (true) {
                                                int i11 = bufferedInputStream.read(bArr);
                                                if (i11 == -1) {
                                                    break;
                                                } else {
                                                    bufferedOutputStream.write(bArr, 0, i11);
                                                }
                                            }
                                            C29682ag.m119622b(bufferedInputStream, bufferedOutputStream);
                                        } catch (IOException e13) {
                                            e11 = e13;
                                            C29245h.m117475c(" sendSaveReplayData error : ", e11);
                                            C29682ag.m119622b(bufferedInputStream, bufferedOutputStream);
                                            if (byteArrayOutputStream != null) {
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        bufferedInputStream2 = bufferedInputStream;
                                        C29682ag.m119622b(bufferedInputStream2, bufferedOutputStream);
                                        throw th;
                                    }
                                } catch (IOException e14) {
                                    bufferedOutputStream = null;
                                    e11 = e14;
                                    byteArrayOutputStream = null;
                                }
                            } catch (IOException e15) {
                                byteArrayOutputStream = null;
                                bufferedOutputStream = null;
                                e11 = e15;
                                bufferedInputStream = null;
                            } catch (Throwable th4) {
                                th = th4;
                                bufferedOutputStream = null;
                            }
                            if (byteArrayOutputStream != null) {
                                return;
                            }
                            if (responseDisposeReplayData(this.harvestConnection.sendData(byteArrayOutputStream.toByteArray()))) {
                                C29245h.m117483j("sendReplayData  has an error ,  stop to  send data!!");
                                return;
                            }
                            file2.delete();
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public void setConfiguration(HarvestConfiguration harvestConfiguration) {
        this.configuration = harvestConfiguration;
    }

    public void setHarvestConnection(HarvestConnection harvestConnection) {
        this.harvestConnection = harvestConnection;
    }

    public void setHarvestData(HarvestData harvestData) {
        this.harvestData = harvestData;
    }

    public void startSchele(final C29269a c29269a) {
        C29245h.m117478e("extensionGetTaskDefs");
        C29598h.m119054a();
        C29688c.m119730a().m119733a(new Runnable() { // from class: com.networkbench.agent.impl.harvest.Harvester.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Harvester.this.extractedPlugin(c29269a);
                } catch (Throwable th2) {
                    Harvester.this.log.mo117455a("startSchele isRunNingOfIdentification  has an error : ", th2);
                }
            }
        });
    }

    private void fireOnHarvest() {
        try {
            Iterator<HarvestLifecycleAware> it = getHarvestListeners().iterator();
            while (it.hasNext()) {
                it.next().onHarvest();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void fireOnHarvestBefore() {
        try {
            Iterator<HarvestLifecycleAware> it = getHarvestListeners().iterator();
            while (it.hasNext()) {
                it.next().onHarvestBefore();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void fireOnHarvestComplete() {
        try {
            Iterator<HarvestLifecycleAware> it = getHarvestListeners().iterator();
            while (it.hasNext()) {
                it.next().onHarvestComplete();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void fireOnHarvestConnected() {
        try {
            Iterator<HarvestLifecycleAware> it = getHarvestListeners().iterator();
            while (it.hasNext()) {
                it.next().onHarvestConnected();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void fireOnHarvestDeviceIdError() {
        try {
            Iterator<HarvestLifecycleAware> it = getHarvestListeners().iterator();
            while (it.hasNext()) {
                it.next().onHarvestDeviceIdError();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void fireOnHarvestDisabled() {
        try {
            Iterator<HarvestLifecycleAware> it = getHarvestListeners().iterator();
            while (it.hasNext()) {
                it.next().onHarvestDisabled();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void fireOnHarvestDisconnected() {
        try {
            Iterator<HarvestLifecycleAware> it = getHarvestListeners().iterator();
            while (it.hasNext()) {
                it.next().onHarvestDisconnected();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void fireOnHarvestError() {
        try {
            Iterator<HarvestLifecycleAware> it = getHarvestListeners().iterator();
            while (it.hasNext()) {
                it.next().onHarvestError();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void fireOnHarvestFilter() {
        try {
            Iterator<HarvestLifecycleAware> it = getHarvestListeners().iterator();
            while (it.hasNext()) {
                it.next().onHarvestFilter();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void fireOnHarvestFinalize() {
        try {
            Iterator<HarvestLifecycleAware> it = getHarvestListeners().iterator();
            while (it.hasNext()) {
                it.next().onHarvestFinalize();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void fireOnHarvestSendFailed() {
        try {
            Iterator<HarvestLifecycleAware> it = getHarvestListeners().iterator();
            while (it.hasNext()) {
                it.next().onHarvestSendFailed();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void fireOnHarvestStart() {
        try {
            Iterator<HarvestLifecycleAware> it = getHarvestListeners().iterator();
            while (it.hasNext()) {
                it.next().onHarvestStart();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void fireOnHarvestStop() {
        try {
            Iterator<HarvestLifecycleAware> it = getHarvestListeners().iterator();
            while (it.hasNext()) {
                it.next().onHarvestStop();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private boolean isInitNetwork() {
        if (C29705p.m119822v().m119847Y() && Build.VERSION.SDK_INT < 27 && !C29705p.m119822v().m119960o()) {
            return true;
        }
        return false;
    }

    private void offerAndFilterData() {
        C29258h.m117610d();
        C29261k.m117636a();
        fireOnHarvestFilter();
    }

    private void refreshSendCustomDataState(boolean z11) {
        C29215a.m117250c().f110162c.set(z11);
        if (!z11) {
            C29215a.m117250c().m117259f();
        }
    }

    private void sendBatchOldData() {
        String batchOldDataString = getBatchOldDataString();
        boolean zSendBatchData = sendBatchData(batchOldDataString);
        int length = batchOldDataString.length();
        if (zSendBatchData) {
            for (int i11 = 0; length > 102400 && i11 < 10; i11++) {
                String batchOldDataString2 = getBatchOldDataString();
                sendBatchData(batchOldDataString2);
                length = batchOldDataString2.length();
            }
        }
    }

    private void sendLocalOOMJsonFiles() {
        if (!isEnableUpload()) {
            this.log.mo117454a("sendLocalOOMJsonFiles  : skipping upload  EnableUpload = false");
        } else {
            C29688c.m119730a().m119733a(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.harvest.Harvester.1
                @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
                public void tryCatchRun() {
                    if (!Harvester.isSendLocalOOM) {
                        Logger.debug(Harvester.TAG, "sendLocalOOMJsonFiles");
                        new C29234d(new C29692c(C29705p.m119822v().m119833K())).m117415a((File) null);
                        boolean unused = Harvester.isSendLocalOOM = true;
                    }
                }
            });
        }
    }

    private void sendPluginTaskCrash() {
        if (!isEnableUpload()) {
            this.log.mo117454a("sendLocalOOMJsonFiles  : skipping upload  EnableUpload = false");
        } else {
            C29688c.m119730a().m119733a(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.harvest.Harvester.2
                @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
                public void tryCatchRun() {
                    try {
                        Harvester harvester = Harvester.this;
                        HarvestData unused = harvester.harvestData;
                        harvester.sendBatchDataNoCommonData(HarvestData.getPluginData().m117724a());
                        HarvestData unused2 = Harvester.this.harvestData;
                        HarvestData.getPluginData().m117726b();
                    } catch (Throwable th2) {
                        C29245h.m117490q("sendPluginTaskCrash   has an error : " + th2.getMessage());
                    }
                }
            });
        }
    }

    /* renamed from: c */
    public void m118338c() {
        if (isInitMobileAgentInvoke()) {
            this.log.mo117459c("Skipping connect call, saved state is available: " + this.harvestConnection.getApplicationToken());
            fireOnHarvestConnected();
            transition(State.CONNECTED);
            m118341f();
            return;
        }
        if (this.f111065c.get() >= 100) {
            this.log.mo117457b("Three consecutive failures in initMobileAgent, stopping polling...");
            return;
        }
        AbstractC29433c abstractC29433cSendConnect = this.harvestConnection.sendConnect();
        if (abstractC29433cSendConnect == null) {
            this.log.mo117460d("Unable to connect to the Collector.");
            AtomicInteger atomicInteger = this.f111065c;
            atomicInteger.set(atomicInteger.get() + 1);
            return;
        }
        HarvestConfiguration harvestConfigurationM118497q = abstractC29433cSendConnect.m118497q();
        if (abstractC29433cSendConnect.m118485e()) {
            this.log.mo117457b("NBSAgent isNeedDisabled disabled");
            transition(State.DISABLED);
            NBSAppAgent.disableTimeUnit(TimeUnit.MILLISECONDS, abstractC29433cSendConnect.m118471a());
            return;
        }
        if (harvestConfigurationM118497q == null) {
            processInitError(abstractC29433cSendConnect);
            fireOnHarvestDeviceIdError();
            AtomicInteger atomicInteger2 = this.f111065c;
            atomicInteger2.set(atomicInteger2.get() + 1);
            return;
        }
        this.harvestConnection.setApplicationToken(harvestConfigurationM118497q.getToken());
        if (harvestConfigurationM118497q.getEnabled() != 1) {
            this.log.mo117457b("NBSAgent disabled");
            configureHarvester(harvestConfigurationM118497q);
            fireOnHarvestConnected();
            transition(State.DISABLED);
            C29705p.m119822v().m119915d(false);
            fireOnHarvestDeviceIdError();
            return;
        }
        configureHarvester(harvestConfigurationM118497q);
        C29705p c29705pM119822v = C29705p.m119822v();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long jCurrentTimeMillis = System.currentTimeMillis();
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        c29705pM119822v.m119908c(timeUnit.convert(jCurrentTimeMillis, timeUnit2));
        this.log.mo117454a(" setLastConnectedTime : " + timeUnit.convert(System.currentTimeMillis(), timeUnit2));
        C29705p.m119822v().m119943j(harvestConfigurationM118497q.getToken());
        C29705p.m119822v().m119923f(harvestConfigurationM118497q.getCrashTrails());
        Harvest.getInstance().initCrashActions();
        fireOnHarvestConnected();
        C29705p.f112228q = 1 ^ (C29682ag.m119624b(C29705p.m119822v().m119833K()) ? 1 : 0);
        if (isInitNetwork()) {
            C29705p.m119822v().m119920e(NetworkLibInit.installNetworkMonitor());
            C29705p.f112214B.mo117454a("--->init network in : initMobileAgent connect end...");
        }
        if (C29705p.m119822v().m119882ag()) {
            try {
                startSchele(abstractC29433cSendConnect.m118498r());
            } catch (Throwable th2) {
                this.log.mo117455a("extensionGetTaskDefs has error : ", th2);
            }
        }
        DeviceData.oldUserId = C29705p.m119822v().m119974u();
        transition(State.CONNECTED);
        m118341f();
    }

    /* renamed from: d */
    public void m118339d() {
        try {
            if (C29705p.m119822v().m119847Y()) {
                C29680ae.m119549a();
            }
            refreshSendCustomDataState(true);
            refreshSendState(true);
            offerAndFilterData();
            if (sendBatchData(getBatchDataString())) {
                sendBatchOldData();
            }
            refreshSendCustomDataState(false);
            refreshSendState(false);
            C29471e.m118634a();
            sendBlockDatas();
            if (C29705p.f112228q == 0 && C29705p.m119822v().m119954m()) {
                sendReplayData();
            }
            C29598h.m119059b();
        } catch (Exception unused) {
            C29598h.m119059b();
        } catch (Throwable th2) {
            C29598h.m119059b();
            throw th2;
        }
    }

    /* renamed from: e */
    public void m118340e() {
        Harvest.stop();
        fireOnHarvestDisabled();
    }

    public void expireHarvestData() {
        expireHttpErrors();
        expireHttpTransactions();
        expireOverLapData();
    }

    @Override // com.networkbench.agent.impl.harvest.NBSUploadDataInterface
    public boolean isEnableUpload() {
        return C29705p.m119822v().m119869aF();
    }

    public boolean sendBatchData(String str) {
        if (C29705p.m119822v().m119952l() && C29705p.m119822v().m119892aq()) {
            if (!TextUtils.isEmpty(str)) {
                this.log.mo117454a("begin send sendBatchData:" + str);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.state != State.CONNECTED) {
                    C29516b.m118670a(str, jCurrentTimeMillis, ConfigurationName.BATCH_DATA_PATH);
                    return false;
                }
                if (!isEnableUpload()) {
                    C29516b.m118670a(str, jCurrentTimeMillis, ConfigurationName.BATCH_DATA_PATH);
                    this.log.mo117454a("skip sendBatchData, isEnableUpload  =  false");
                    return false;
                }
                C29431a c29431a = (C29431a) this.harvestConnection.sendData(str);
                if (c29431a.m118485e()) {
                    transition(State.DISABLED);
                    NBSAppAgent.disableTimeUnit(TimeUnit.MILLISECONDS, c29431a.m118471a());
                }
                if (responseDispose(c29431a)) {
                    C29516b.m118670a(str, jCurrentTimeMillis, ConfigurationName.BATCH_DATA_PATH);
                } else {
                    if (C29705p.m119822v().m119882ag()) {
                        try {
                            if (C29705p.f112228q == 0) {
                                extractedPlugin(c29431a.m118498r());
                            }
                        } catch (Throwable th2) {
                            this.log.mo117455a("extensionGetTaskDefs has error : ", th2);
                        }
                    }
                    this.log.mo117454a("send sendBatchData success");
                    return true;
                }
            } else {
                this.log.mo117454a("skip sendBatchData, sendBatchData is empty");
            }
        }
        return false;
    }

    public void sendForgeUserActionItemHttp(String str, String str2) {
        if (!Harvest.isUI_enabled()) {
            return;
        }
        C29257g c29257g = new C29257g(0L, str, C29258h.m117604b());
        c29257g.m117584a(C29257g.a.appCrash.m117590a());
        c29257g.m117587b(0L);
        c29257g.m117586a(str2);
        if (C29224d.f110240b) {
            this.harvestData.getNbsEventActions().reset();
            this.harvestData.getNbsEventActions().m117617a(c29257g);
            sendBatchDataNoCommonData(this.harvestData.getNbsEventActions().formatInfo());
            return;
        }
        this.harvestData.getNbsEventActions().m117617a(c29257g);
    }

    public void sendForgeUserActionItemPb(String str) {
        if (!Harvest.isUI_enabled()) {
            return;
        }
        C29257g c29257g = new C29257g(0L, str, C29258h.m117604b());
        c29257g.m117584a(C29257g.a.appCrash.m117590a());
        c29257g.m117587b(0L);
        this.harvestData.getNbsEventActions().reset();
        this.harvestData.getNbsEventActions().m117617a(c29257g);
        sendPbData(this.harvestData.getNbsEventActions());
    }

    public void sendPbData(C29267a c29267a) {
        if (c29267a.m117700b() <= 0) {
            C29245h.m117483j("sendPbData, data  size:" + c29267a.m117700b());
            return;
        }
        if (responseDispose(this.harvestConnection.sendDataPb(convertHarvestableArrayToString(c29267a), EnumC29470d.UPLOAD_MOBILE_DATA.m118633a(), this.harvestConnection.getApplicationToken(), "token="))) {
            return;
        }
        c29267a.reset();
    }

    public void sendReplayData() {
        byte[] sendData = NBSBitmapBeansControl.getInstance().getBitmapBeans().getSendData(false);
        if (!isEnableUpload()) {
            extracted(sendData);
            return;
        }
        if (NBSBitmapBeansControl.getInstance().getSessionConfig().replayUploadType == 0 && !C29709t.m120044b(C29705p.m119822v().m119833K())) {
            extracted(sendData);
            this.log.mo117454a("sendReplayData  replayUploadType==0  , isWifiNetworkAvailable = false  ,  return!  ");
            return;
        }
        AbstractC29433c abstractC29433cSendData = this.harvestConnection.sendData(sendData);
        if (abstractC29433cSendData != null && abstractC29433cSendData.m118485e()) {
            transition(State.DISABLED);
            NBSAppAgent.disableTimeUnit(TimeUnit.MILLISECONDS, abstractC29433cSendData.m118471a());
        }
        if (responseDisposeReplayData(abstractC29433cSendData)) {
            extracted(sendData);
        }
    }

    public void start() {
        fireOnHarvestStart();
    }

    public void stop() {
        fireOnHarvestStop();
    }

    /* renamed from: a */
    public void m118336a() {
        this.harvestConnection.setConnectInformation(new ConnectInformation());
        this.harvestConnection.setApplicationToken(C29705p.m119822v().m119834L());
        this.harvestConnection.useSsl(C29705p.m119822v().m119840R());
        transition(State.DISCONNECTED);
        m118341f();
    }
}
