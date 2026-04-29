package com.efs.sdk.base.core.cache;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.config.remote.C25520b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p282c.p283a.C25503c;
import com.efs.sdk.base.core.p282c.p283a.C25504d;
import com.efs.sdk.base.core.p285d.C25530f;
import com.efs.sdk.base.core.util.C25535a;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.concurrent.C25542a;
import com.efs.sdk.base.core.util.secure.EncodeUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.efs.sdk.base.core.cache.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class HandlerC25516e extends Handler implements InterfaceC25515d {

    /* renamed from: a */
    private final ConcurrentHashMap<String, a> f97155a;

    /* renamed from: b */
    private C25504d f97156b;

    /* renamed from: c */
    private C25503c f97157c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: b */
    private static long m104294b(String str) {
        Map<String, String> mapM104325c = C25520b.m104308a().m104325c();
        String strConcat = "record_accumulation_time_".concat(String.valueOf(str));
        if (!mapM104325c.containsKey(strConcat)) {
            return 60000L;
        }
        String str2 = mapM104325c.get(strConcat);
        if (TextUtils.isEmpty(str2)) {
            return 60000L;
        }
        try {
            return Math.max(Long.parseLong(str2) * 1000, 1000L);
        } catch (Throwable th2) {
            Log.m104356e("efs.cache", "get cache interval error", th2);
            return 60000L;
        }
    }

    @Override // com.efs.sdk.base.core.cache.InterfaceC25515d
    /* renamed from: a */
    public final void mo104289a(LogDto logDto) {
        Message messageObtain = Message.obtain();
        messageObtain.obj = logDto;
        messageObtain.what = 0;
        sendMessage(messageObtain);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.cache.e$a */
    public static class a extends FileOutputStream {

        /* renamed from: a */
        long f97158a;

        /* renamed from: b */
        File f97159b;

        public a(@NonNull File file) {
            super(file);
            this.f97159b = file;
            this.f97158a = System.currentTimeMillis();
        }
    }

    public HandlerC25516e() {
        super(C25542a.f97280a.getLooper());
        this.f97155a = new ConcurrentHashMap<>();
        this.f97156b = new C25504d();
        this.f97157c = new C25503c();
    }

    /* renamed from: c */
    private void m104296c(String str) {
        a aVar;
        if (this.f97155a.containsKey(str) && (aVar = this.f97155a.get(str)) != null) {
            try {
                aVar.flush();
                FileUtil.safeClose(aVar);
                Log.m104359i("RecordLogCacheProcessor", "save file, type is ".concat(String.valueOf(str)));
                mo104290a(aVar.f97159b);
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                    this.f97155a.remove(str);
                    if ("wa".equalsIgnoreCase(str)) {
                        return;
                    }
                    C25530f.a.f97237a.f97235c.m104340c();
                } finally {
                    this.f97155a.remove(str);
                    if (!"wa".equalsIgnoreCase(str)) {
                        C25530f.a.f97237a.f97235c.m104340c();
                    }
                }
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(@NonNull Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = message.what;
        if (i11 == 0) {
            LogDto logDto = (LogDto) message.obj;
            for (int i12 = 0; i12 < 3; i12++) {
                try {
                    a aVarM104295b = m104295b(logDto);
                    if (aVarM104295b == null) {
                        Log.m104367w("efs.cache", "writer is null for type " + logDto.getLogType());
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (aVarM104295b.getChannel().position() + logDto.getData().length > 819200) {
                        m104296c(logDto.getLogType());
                        aVarM104295b = m104295b(logDto);
                        if (aVarM104295b == null) {
                            Log.m104367w("efs.cache", "writer is null for type " + logDto.getLogType());
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    }
                    aVarM104295b.write(EncodeUtil.base64Encode(logDto.getData()));
                    aVarM104295b.write("\n".getBytes());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } catch (Throwable th2) {
                    Log.m104356e("efs.cache", "cache file error", th2);
                }
            }
        } else if (i11 == 1) {
            Object obj = message.obj;
            if (obj instanceof String) {
                m104296c(obj.toString());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    @Override // com.efs.sdk.base.core.cache.InterfaceC25515d
    /* renamed from: a */
    public final boolean mo104292a(File file, LogDto logDto) {
        if (!logDto.isCp()) {
            mo104290a(file);
            return false;
        }
        if (!file.exists()) {
            return false;
        }
        logDto.setFile(file);
        logDto.setSendImediately(true);
        logDto.setLogBodyType(1);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c0  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private a m104295b(LogDto logDto) {
        File file;
        a aVar;
        Throwable th2;
        a aVarPutIfAbsent;
        if (this.f97155a.containsKey(logDto.getLogType())) {
            return this.f97155a.get(logDto.getLogType());
        }
        if (Constants.LOG_TYPE_CODELOGPERF.equals(logDto.getLogType())) {
            file = new File(C25535a.m104378g(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), FileUtil.getCodelogFileName(logDto));
        } else {
            file = new File(C25535a.m104377f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), FileUtil.getFileName(logDto));
        }
        try {
            aVar = new a(file);
            try {
                aVarPutIfAbsent = this.f97155a.putIfAbsent(logDto.getLogType(), aVar);
            } catch (Throwable th3) {
                th2 = th3;
                th2.printStackTrace();
                if (!"wa".equalsIgnoreCase(logDto.getLogType())) {
                }
                return aVar;
            }
        } catch (Throwable th4) {
            aVar = null;
            th2 = th4;
        }
        if (aVarPutIfAbsent != null) {
            FileUtil.safeClose(aVar);
            FileUtil.delete(file);
            return aVarPutIfAbsent;
        }
        if (Constants.LOG_TYPE_CODELOGPERF.equals(logDto.getLogType())) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = logDto.getLogType();
            messageObtain.what = 1;
            sendMessage(messageObtain);
        } else {
            Message messageObtain2 = Message.obtain();
            messageObtain2.obj = logDto.getLogType();
            messageObtain2.what = 1;
            sendMessageDelayed(messageObtain2, m104294b(logDto.getLogType()));
        }
        if (!"wa".equalsIgnoreCase(logDto.getLogType())) {
            C25530f.a.f97237a.f97235c.m104339b();
        }
        return aVar;
    }

    @Override // com.efs.sdk.base.core.cache.InterfaceC25515d
    /* renamed from: a */
    public final void mo104291a(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.obj = str;
        messageObtain.what = 1;
        sendMessage(messageObtain);
    }

    @Override // com.efs.sdk.base.core.cache.InterfaceC25515d
    /* renamed from: a */
    public final void mo104290a(File file) {
        LogDto logDtoCreateLogDtoByName;
        String fileName;
        File fileM104379h;
        String name = file.getName();
        if (!TextUtils.isEmpty(name) && name.startsWith(Constants.LOG_TYPE_CODELOGPERF)) {
            logDtoCreateLogDtoByName = FileUtil.createCodeLogDtoByName(name);
        } else {
            logDtoCreateLogDtoByName = FileUtil.createLogDtoByName(name);
        }
        if (logDtoCreateLogDtoByName == null) {
            CacheManager.getInstance().onChangeDtoError(file);
            return;
        }
        if (m104293a(logDtoCreateLogDtoByName, file) && logDtoCreateLogDtoByName.getData() != null && logDtoCreateLogDtoByName.getData().length > 0) {
            if (Constants.LOG_TYPE_CODELOGPERF.equals(logDtoCreateLogDtoByName.getLogType())) {
                fileName = FileUtil.getCodelogFileName(logDtoCreateLogDtoByName);
                fileM104379h = C25535a.m104380i(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
            } else {
                fileName = FileUtil.getFileName(logDtoCreateLogDtoByName);
                fileM104379h = C25535a.m104379h(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
            }
            File file2 = new File(fileM104379h, fileName);
            Log.m104359i("RecordLogCacheProcessor", "upload file, name is ".concat(String.valueOf(name)));
            FileUtil.write(file2, logDtoCreateLogDtoByName.getData());
            FileUtil.delete(file);
            return;
        }
        CacheManager.getInstance().onChangeDtoError(file);
    }

    /* renamed from: a */
    private boolean m104293a(LogDto logDto, File file) {
        BufferedReader bufferedReader;
        FileReader fileReader;
        StringBuilder sb2 = new StringBuilder();
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(file);
            try {
                bufferedReader = new BufferedReader(fileReader);
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
        try {
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                String strBase64DecodeToStr = EncodeUtil.base64DecodeToStr(line.getBytes());
                if (!TextUtils.isEmpty(strBase64DecodeToStr)) {
                    sb2.append(strBase64DecodeToStr);
                    sb2.append("\n");
                }
            }
            logDto.setData(sb2.toString().getBytes());
            logDto.setSendImediately(true);
            this.f97157c.mo104277a(logDto);
            logDto.setFile(file);
            FileUtil.safeClose(bufferedReader);
            FileUtil.safeClose(fileReader);
            return true;
        } catch (Throwable th4) {
            th = th4;
            fileReader2 = fileReader;
            try {
                Log.m104356e("efs.cache", "local decode error", th);
                FileUtil.safeClose(bufferedReader);
                FileUtil.safeClose(fileReader2);
                return false;
            } catch (Throwable th5) {
                FileUtil.safeClose(bufferedReader);
                FileUtil.safeClose(fileReader2);
                throw th5;
            }
        }
    }
}
