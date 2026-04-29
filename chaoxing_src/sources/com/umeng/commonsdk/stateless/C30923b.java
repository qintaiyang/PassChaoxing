package com.umeng.commonsdk.stateless;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.IntentFilter;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.C30901a;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.vchannel.C30966a;
import java.io.File;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.stateless.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30923b {

    /* renamed from: a */
    public static final int f119136a = 273;

    /* renamed from: b */
    private static Context f119137b = null;

    /* renamed from: c */
    private static HandlerThread f119138c = null;

    /* renamed from: d */
    private static Handler f119139d = null;

    /* renamed from: f */
    private static final int f119141f = 274;

    /* renamed from: g */
    private static final int f119142g = 275;

    /* renamed from: h */
    private static final int f119143h = 512;

    /* renamed from: i */
    private static a f119144i;

    /* renamed from: j */
    private static IntentFilter f119145j;

    /* renamed from: k */
    private static volatile boolean f119146k;

    /* renamed from: e */
    private static Object f119140e = new Object();

    /* renamed from: l */
    private static LinkedList<String> f119147l = new LinkedList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.stateless.b$a */
    public static class a extends FileObserver {
        @Override // android.os.FileObserver
        public void onEvent(int i11, String str) {
            if ((i11 & 8) != 8) {
                return;
            }
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            C30923b.m126073a(274);
        }

        public a(String str) {
            super(str);
        }
    }

    /* renamed from: a */
    public static void m126074a(boolean z11) {
        f119146k = z11;
        if (!z11) {
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>>网络断连： 2号数据仓");
        } else {
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>>网络可用： 触发2号数据仓信封消费动作。");
            m126077b(274);
        }
    }

    /* renamed from: b */
    public static void m126077b(int i11) {
        Handler handler;
        try {
            if (!f119146k || (handler = f119139d) == null || handler.hasMessages(i11)) {
                return;
            }
            Message messageObtainMessage = f119139d.obtainMessage();
            messageObtainMessage.what = i11;
            f119139d.sendMessage(messageObtainMessage);
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(f119137b, th2);
        }
    }

    /* renamed from: j */
    private static String m126085j() {
        try {
            String strPeek = f119147l.peek();
            if (strPeek == null) {
                return strPeek;
            }
            try {
                f119147l.removeFirst();
                return strPeek;
            } catch (Throwable unused) {
                return strPeek;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: c */
    public static void m126078c() {
        m126077b(f119142g);
    }

    /* renamed from: d */
    public static void m126079d() {
        m126077b(512);
    }

    /* renamed from: i */
    private static void m126084i() {
        File[] fileArrM126111c = C30925d.m126111c(f119137b);
        if (fileArrM126111c != null) {
            if (f119147l.size() > 0) {
                f119147l.clear();
            }
            for (File file : fileArrM126111c) {
                f119147l.add(file.getAbsolutePath());
            }
        }
    }

    @TargetApi(9)
    /* renamed from: k */
    private static void m126086k() {
        String strPollFirst;
        byte[] bArrM126104a;
        if (f119147l.size() <= 0) {
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> todoList无内容，无需处理。");
            return;
        }
        do {
            strPollFirst = f119147l.pollFirst();
            if (!TextUtils.isEmpty(strPollFirst)) {
                File file = new File(strPollFirst);
                if (file.exists()) {
                    C30924c c30924c = new C30924c(f119137b);
                    try {
                        bArrM126104a = C30925d.m126104a(strPollFirst);
                    } catch (Exception unused) {
                        bArrM126104a = null;
                    }
                    String name = file.getName();
                    String strSubstring = !TextUtils.isEmpty(name) ? name.substring(0, 1) : C30777bt.f117964aN;
                    String strM126110c = C30925d.m126110c(C30925d.m126112d(name));
                    if (SdkVersion.SDK_TYPE == 0) {
                        c30924c.m126094a();
                    } else {
                        C30922a.f119132g = C30922a.f119135j;
                        c30924c.m126096b();
                    }
                    if (c30924c.m126095a(bArrM126104a, strM126110c, C30966a.f119478c.equalsIgnoreCase(strM126110c) ? C30966a.f119476a : C30922a.f119133h, strSubstring) && !file.delete()) {
                        file.delete();
                    }
                } else {
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 信封文件不存在，处理下一个文件。");
                }
            }
        } while (strPollFirst != null);
        f119147l.clear();
    }

    /* renamed from: m */
    private static void m126088m() {
        try {
            File file = new File(f119137b.getFilesDir() + File.separator + C30922a.f119130e);
            if (file.exists() && file.isDirectory()) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓：删除stateless目录。");
                C30925d.m126103a(file);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static void m126089n() {
        if (!f119146k || f119137b == null) {
            return;
        }
        m126084i();
        m126086k();
        m126078c();
    }

    /* renamed from: o */
    private static void m126090o() {
        try {
            File file = new File(f119137b.getFilesDir() + File.separator + C30922a.f119130e);
            if (file.exists() && file.isDirectory()) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>>2号数据仓：检测到stateless目录。");
                m126077b(273);
            }
        } catch (Throwable unused) {
        }
    }

    public C30923b(Context context) {
        synchronized (f119140e) {
            try {
                if (context != null) {
                    try {
                        Context applicationContext = context.getApplicationContext();
                        f119137b = applicationContext;
                        if (applicationContext != null && f119138c == null) {
                            HandlerThread handlerThread = new HandlerThread("SL-NetWorkSender");
                            f119138c = handlerThread;
                            handlerThread.start();
                            if (f119144i == null) {
                                String str = f119137b.getFilesDir() + File.separator + C30922a.f119131f;
                                File file = new File(str);
                                if (!file.exists()) {
                                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓目录不存在，创建之。");
                                    file.mkdir();
                                }
                                a aVar = new a(str);
                                f119144i = aVar;
                                aVar.startWatching();
                                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓File Monitor启动.");
                            }
                            if (f119139d == null) {
                                f119139d = new Handler(f119138c.getLooper()) { // from class: com.umeng.commonsdk.stateless.b.1
                                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                    @Override // android.os.Handler
                                    public void handleMessage(Message message) {
                                        NBSRunnableInstrumentation.preRunMethod(this);
                                        int i11 = message.what;
                                        if (i11 != 512) {
                                            switch (i11) {
                                                case 273:
                                                    C30923b.m126087l();
                                                    break;
                                                case 274:
                                                    C30923b.m126089n();
                                                    break;
                                                case C30923b.f119142g /* 275 */:
                                                    C30923b.m126091p();
                                                    C30923b.m126092q();
                                                    break;
                                            }
                                        } else {
                                            C30923b.m126092q();
                                        }
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    }
                                };
                            }
                        }
                    } finally {
                    }
                }
            } catch (Throwable th2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static void m126087l() {
        File fileM126098a;
        byte[] bArrM126104a;
        String str;
        if (f119146k && f119137b != null) {
            do {
                try {
                    fileM126098a = C30925d.m126098a(f119137b);
                    if (fileM126098a != null && fileM126098a.getParentFile() != null && !TextUtils.isEmpty(fileM126098a.getParentFile().getName())) {
                        C30924c c30924c = new C30924c(f119137b);
                        String str2 = new String(Base64.decode(fileM126098a.getParentFile().getName(), 0));
                        if (!C30901a.f119032a.equalsIgnoreCase(str2) && !C30901a.f119033b.equalsIgnoreCase(str2) && !C30901a.f119027H.equalsIgnoreCase(str2)) {
                            ULog.m126181i("walle", "[stateless] handleProcessNext, pathUrl is " + str2);
                            try {
                                bArrM126104a = C30925d.m126104a(fileM126098a.getAbsolutePath());
                            } catch (Exception unused) {
                                bArrM126104a = null;
                            }
                            String str3 = C30777bt.f117964aN;
                            if (UMServerURL.PATH_SHARE.equalsIgnoreCase(str2)) {
                                str3 = "s";
                            }
                            if (UMServerURL.PATH_PUSH_LAUNCH.equalsIgnoreCase(str2) || UMServerURL.PATH_PUSH_REGIST.equalsIgnoreCase(str2) || UMServerURL.PATH_PUSH_LOG.equalsIgnoreCase(str2)) {
                                str3 = "p";
                            }
                            if (SdkVersion.SDK_TYPE == 0) {
                                c30924c.m126094a();
                            } else {
                                C30922a.f119132g = C30922a.f119135j;
                                c30924c.m126096b();
                            }
                            if (C30966a.f119478c.equalsIgnoreCase(str2)) {
                                str = C30966a.f119476a;
                            } else {
                                str = C30922a.f119133h;
                            }
                            if (c30924c.m126095a(bArrM126104a, str2, str, str3)) {
                                ULog.m126181i("walle", "[stateless] Send envelope file success, delete it.");
                                File file = new File(fileM126098a.getAbsolutePath());
                                if (!file.delete()) {
                                    ULog.m126181i("walle", "[stateless] Failed to delete already processed file. We try again after delete failed.");
                                    file.delete();
                                }
                            } else {
                                ULog.m126181i("walle", "[stateless] Send envelope file failed, abandon and wait next trigger!");
                                return;
                            }
                        } else {
                            new File(fileM126098a.getAbsolutePath()).delete();
                        }
                    }
                } catch (Throwable th2) {
                    UMCrashManager.reportCrash(f119137b, th2);
                }
            } while (fileM126098a != null);
            m126088m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static void m126091p() {
        m126090o();
    }

    /* renamed from: a */
    public static boolean m126075a() {
        synchronized (f119140e) {
            try {
                return f119144i != null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public static void m126076b() {
        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>>信封构建成功： 触发2号数据仓信封消费动作。");
        m126077b(274);
    }

    /* renamed from: a */
    public static void m126073a(int i11) {
        Handler handler;
        if (!f119146k || (handler = f119139d) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i11;
        f119139d.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m126092q() {
    }
}
