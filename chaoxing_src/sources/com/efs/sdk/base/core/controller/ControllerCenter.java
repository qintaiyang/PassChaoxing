package com.efs.sdk.base.core.controller;

import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.location.LocationConst;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.config.GlobalInfoManager;
import com.efs.sdk.base.core.config.remote.C25520b;
import com.efs.sdk.base.core.controller.p284a.RunnableC25524a;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p281b.C25499h;
import com.efs.sdk.base.core.p281b.HandlerC25496e;
import com.efs.sdk.base.core.p282c.C25509d;
import com.efs.sdk.base.core.p285d.C25526b;
import com.efs.sdk.base.core.p285d.C25527c;
import com.efs.sdk.base.core.p285d.C25530f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.concurrent.C25542a;
import com.efs.sdk.base.core.util.concurrent.WorkThreadUtil;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.protocol.ILogProtocol;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.HashMap;
import ml.C37765b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ControllerCenter implements Handler.Callback {

    /* renamed from: h */
    private static GlobalEnvStruct f97206h;

    /* renamed from: a */
    private int f97207a = 0;

    /* renamed from: b */
    private final int f97208b = 0;

    /* renamed from: c */
    private final int f97209c = 1;

    /* renamed from: d */
    private final int f97210d = 2;

    /* renamed from: e */
    private final int f97211e = 3;

    /* renamed from: f */
    private volatile boolean f97212f = false;

    /* renamed from: g */
    private RunnableC25524a f97213g;

    /* renamed from: i */
    private boolean f97214i;

    /* renamed from: j */
    private Handler f97215j;

    /* renamed from: a */
    private void m104335a() {
        if (this.f97213g == null) {
            this.f97213g = new RunnableC25524a();
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            f97206h.mAppContext.registerReceiver(this.f97213g, intentFilter);
        } catch (Throwable th2) {
            Log.m104368w("efs.base", "register network change receiver error", th2);
            int i11 = this.f97207a + 1;
            this.f97207a = i11;
            if (i11 < 3) {
                this.f97215j.sendEmptyMessageDelayed(3, 6000L);
            }
        }
    }

    /* renamed from: b */
    private void m104337b(final ILogProtocol iLogProtocol) {
        if (iLogProtocol == null) {
            return;
        }
        WorkThreadUtil.submit(new Runnable() { // from class: com.efs.sdk.base.core.controller.ControllerCenter.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public final void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    iLogProtocol.insertGlobal(GlobalInfoManager.getInstance().getGlobalInfo());
                    if (!"wa".equalsIgnoreCase(iLogProtocol.getLogType())) {
                        ControllerCenter.m104336a(iLogProtocol);
                    }
                    if (!ControllerCenter.getGlobalEnvStruct().isEnableSendLog()) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    final LogDto logDtoBuildLogDto = LogDto.buildLogDto(iLogProtocol);
                    final C25509d c25509d = C25509d.a.f97144a;
                    WorkThreadUtil.submit(new Runnable() { // from class: com.efs.sdk.base.core.c.d.1

                        /* renamed from: a */
                        final /* synthetic */ LogDto f97142a;
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        public AnonymousClass1(final LogDto logDtoBuildLogDto2) {
                            logDto = logDtoBuildLogDto2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            C25509d.this.f97141a.m104276a(logDto);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th2) {
                    Log.m104356e("efs.base", "log send error", th2);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        });
    }

    @NonNull
    public static GlobalEnvStruct getGlobalEnvStruct() {
        return f97206h;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        int i11 = message.what;
        if (i11 == 0) {
            GlobalInfoManager.getInstance().initGlobalInfo();
            C25499h unused = C25499h.a.f97137a;
            C25520b.m104308a().m104324b();
            m104335a();
            C25530f c25530f = C25530f.a.f97237a;
            boolean zIsIntl = f97206h.isIntl();
            C25527c c25527c = c25530f.f97233a;
            if (zIsIntl) {
                c25527c.f97225a = "https://errnewlogos.umeng.com/api/crashsdk/logcollect";
                c25527c.f97226b = "4ea4e41a3993";
            } else {
                c25527c.f97225a = "https://errnewlog.umeng.com/api/crashsdk/logcollect";
                c25527c.f97226b = "28ef1713347d";
            }
            c25530f.f97234b = this;
            c25530f.f97235c.f97218a = this;
            c25530f.f97236d.f97218a = this;
            this.f97212f = true;
            HandlerC25496e.m104268a().sendEmptyMessageDelayed(0, f97206h.getLogSendDelayMills());
            if (this.f97214i) {
                HandlerC25496e.m104268a().sendEmptyMessageDelayed(10, f97206h.getLogSendDelayMills());
            }
            C25530f c25530f2 = C25530f.a.f97237a;
            if (c25530f2.f97234b != null && getGlobalEnvStruct().isEnableWaStat()) {
                c25530f2.f97234b.send(new C25526b("efs_core", "pvuv", c25530f2.f97233a.f97227c));
            }
        } else if (i11 == 1) {
            Object obj = message.obj;
            if (obj != null && (obj instanceof ILogProtocol)) {
                m104337b((ILogProtocol) obj);
            }
        } else if (i11 == 3) {
            m104335a();
        }
        return true;
    }

    public void send(ILogProtocol iLogProtocol) {
        if (this.f97212f) {
            m104337b(iLogProtocol);
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = iLogProtocol;
        this.f97215j.sendMessage(messageObtain);
    }

    @Nullable
    public HttpResponse sendSyncImmediately(String str, int i11, String str2, boolean z11, File file) {
        LogDto logDto = new LogDto(str, (byte) 2);
        logDto.setLogBodyType(1);
        logDto.setFile(file);
        logDto.setCp(str2);
        logDto.setDe(i11);
        logDto.setLimitByFlow(z11);
        logDto.setSendImediately(true);
        C25509d.a.f97144a.f97141a.m104276a(logDto);
        return logDto.getResponseDto();
    }

    public ControllerCenter(EfsReporter.Builder builder) {
        this.f97214i = false;
        GlobalEnvStruct globalEnvStruct = builder.getGlobalEnvStruct();
        f97206h = globalEnvStruct;
        this.f97214i = globalEnvStruct.isOpenCodeLog();
        Handler handler = new Handler(C25542a.f97280a.getLooper(), this);
        this.f97215j = handler;
        handler.sendEmptyMessage(0);
    }

    /* renamed from: a */
    public static /* synthetic */ void m104336a(ILogProtocol iLogProtocol) {
        for (ValueCallback<Pair<Message, Message>> valueCallback : getGlobalEnvStruct().getCallback(9)) {
            HashMap map = new HashMap(4);
            map.put("log_type", iLogProtocol.getLogType());
            map.put(C37765b.f139333g, iLogProtocol.generateString());
            map.put("link_key", iLogProtocol.getLinkKey());
            map.put(LocationConst.HDYawConst.KEY_HD_YAW_LINK_ID, iLogProtocol.getLinkId());
            Message messageObtain = Message.obtain(null, 9, map);
            Message messageObtain2 = Message.obtain();
            valueCallback.onReceiveValue(new Pair<>(messageObtain, messageObtain2));
            messageObtain.recycle();
            messageObtain2.recycle();
        }
    }
}
