package com.efs.sdk.base.core.p281b;

import android.os.Handler;
import android.os.Message;
import com.efs.sdk.base.core.cache.C25517f;
import com.efs.sdk.base.core.cache.CacheManager;
import com.efs.sdk.base.core.cache.IFileFilter;
import com.efs.sdk.base.core.config.GlobalInfoManager;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p281b.C25499h;
import com.efs.sdk.base.core.p285d.C25529e;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.concurrent.C25542a;
import com.efs.sdk.base.core.util.concurrent.WorkThreadUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.efs.sdk.base.core.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class HandlerC25496e extends Handler {

    /* renamed from: a */
    public int f97115a;

    /* renamed from: b */
    public int f97116b;

    /* renamed from: c */
    public InterfaceC25495d f97117c;

    /* renamed from: d */
    public IFileFilter f97118d;

    /* renamed from: e */
    private InterfaceC25495d f97119e;

    /* renamed from: f */
    private InterfaceC25495d f97120f;

    /* renamed from: g */
    private List<String> f97121g;

    /* renamed from: h */
    private List<String> f97122h;

    /* renamed from: i */
    private AtomicInteger f97123i;

    /* renamed from: j */
    private AtomicInteger f97124j;

    /* renamed from: k */
    private IFileFilter f97125k;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.b.e$a */
    public static class a {

        /* renamed from: a */
        private static final HandlerC25496e f97126a = new HandlerC25496e(0);
    }

    public /* synthetic */ HandlerC25496e(byte b11) {
        this();
    }

    /* renamed from: a */
    public static HandlerC25496e m104268a() {
        return a.f97126a;
    }

    private HandlerC25496e() {
        super(C25542a.f97280a.getLooper());
        this.f97115a = 5;
        this.f97116b = 1000;
        this.f97121g = new ArrayList();
        this.f97122h = new ArrayList();
        this.f97123i = new AtomicInteger(0);
        this.f97124j = new AtomicInteger(0);
        this.f97117c = new C25492a();
        this.f97119e = new C25493b();
        this.f97120f = new C25529e();
        this.f97125k = new C25517f();
    }

    /* renamed from: a */
    public final void m104269a(Object obj, int i11) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = obj;
        messageObtain.arg1 = i11;
        sendMessage(messageObtain);
    }

    /* renamed from: b */
    public final void m104270b(Object obj, int i11) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 11;
        messageObtain.obj = obj;
        messageObtain.arg1 = i11;
        sendMessage(messageObtain);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int iIncrementAndGet;
        int iIncrementAndGet2;
        NBSRunnableInstrumentation.preRunMethod(this);
        super.handleMessage(message);
        if (C25499h.a.f97137a.m104273a()) {
            int i11 = message.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 10) {
                        if (i11 == 11) {
                            Object obj = message.obj;
                            if (obj != null) {
                                this.f97122h.remove(obj.toString());
                            }
                            if (message.arg1 != 0) {
                                iIncrementAndGet2 = this.f97124j.incrementAndGet();
                            } else {
                                iIncrementAndGet2 = 0;
                            }
                            if (this.f97122h.isEmpty()) {
                                if (iIncrementAndGet2 == 0) {
                                    Log.m104359i("efs.send_log", "send secess.");
                                    this.f97118d.finish();
                                }
                                if (iIncrementAndGet2 < 5) {
                                    sendEmptyMessage(10);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                } else {
                                    this.f97124j.set(0);
                                    sendEmptyMessageDelayed(10, ControllerCenter.getGlobalEnvStruct().getLogSendDelayMills());
                                    Log.m104359i("efs.send_log", "request error cnt gt 5, next request delay 10s");
                                }
                            }
                        }
                    } else {
                        if (!this.f97118d.hasTask()) {
                            Log.m104359i("efs.send_log", "-> none task. return.");
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        String netStatus = GlobalInfoManager.getInstance().getNetStatus();
                        if (!NetworkUtil.NETWORK_CLASS_DENIED.equalsIgnoreCase(netStatus) && !NetworkUtil.NETWORK_CLASS_DISCONNECTED.equalsIgnoreCase(netStatus)) {
                            List<LogDto> logDtoCodeLog = Collections.EMPTY_LIST;
                            try {
                                logDtoCodeLog = CacheManager.getInstance().getLogDtoCodeLog(this.f97116b, this.f97118d);
                            } catch (Throwable unused) {
                            }
                            for (LogDto logDto : logDtoCodeLog) {
                                InterfaceC25495d interfaceC25495d = this.f97119e;
                                String string = UUID.randomUUID().toString();
                                this.f97122h.add(string);
                                if (WorkThreadUtil.submit(new RunnableC25498g(logDto, interfaceC25495d, string)) == null) {
                                    m104270b(string, -1);
                                }
                            }
                            if (this.f97122h.size() <= 0) {
                                if (CacheManager.getInstance().getCodeLogList() != null && !CacheManager.getInstance().getCodeLogList().isEmpty()) {
                                    if (this.f97118d.hasTask()) {
                                        Log.m104359i("efs.send_log", "-> deal done and has task. next interval.");
                                        this.f97118d.finish();
                                        sendEmptyMessageDelayed(10, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        return;
                                    }
                                    Log.m104359i("efs.send_log", "-> deal done and none task. return.");
                                } else {
                                    Log.m104359i("efs.send_log", "-> deal done and none log. return.");
                                    sendEmptyMessageDelayed(10, 300000L);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                }
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        Log.m104359i("efs.send_log", "log cann't be send because net status is ".concat(String.valueOf(netStatus)));
                        Log.m104359i("efs.send_log", "-> none net. over.");
                        sendEmptyMessageDelayed(10, 300000L);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } else {
                    Object obj2 = message.obj;
                    if (obj2 != null) {
                        this.f97121g.remove(obj2.toString());
                    }
                    if (message.arg1 != 0) {
                        iIncrementAndGet = this.f97123i.incrementAndGet();
                    } else {
                        iIncrementAndGet = 0;
                    }
                    if (this.f97121g.isEmpty()) {
                        if (iIncrementAndGet < 5) {
                            sendEmptyMessage(0);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        } else {
                            this.f97123i.set(0);
                            sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendDelayMills());
                            Log.m104359i("efs.send_log", "request error cnt gt 5, next request delay 10s");
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            } else {
                String netStatus2 = GlobalInfoManager.getInstance().getNetStatus();
                if (!NetworkUtil.NETWORK_CLASS_DENIED.equalsIgnoreCase(netStatus2) && !NetworkUtil.NETWORK_CLASS_DISCONNECTED.equalsIgnoreCase(netStatus2)) {
                    List<LogDto> logDto2 = Collections.EMPTY_LIST;
                    try {
                        logDto2 = CacheManager.getInstance().getLogDto(this.f97115a, this.f97125k);
                    } catch (Throwable unused2) {
                    }
                    for (LogDto logDto3 : logDto2) {
                        if ("wa".equals(logDto3.getLogType()) || HandlerC25494c.m104260a().m104266a(logDto3.getLogType(), logDto3.getBodySize())) {
                            InterfaceC25495d interfaceC25495d2 = this.f97117c;
                            if ("wa".equals(logDto3.getLogType())) {
                                interfaceC25495d2 = this.f97120f;
                            }
                            String string2 = UUID.randomUUID().toString();
                            this.f97121g.add(string2);
                            if (WorkThreadUtil.submit(new RunnableC25497f(logDto3, interfaceC25495d2, string2)) == null) {
                                m104269a(string2, -1);
                            }
                        }
                    }
                    if (this.f97121g.size() <= 0) {
                        sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                Log.m104359i("efs.send_log", "log cann't be send because net status is ".concat(String.valueOf(netStatus2)));
                sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
