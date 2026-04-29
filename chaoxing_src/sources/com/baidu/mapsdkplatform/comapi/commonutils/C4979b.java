package com.baidu.mapsdkplatform.comapi.commonutils;

import android.text.TextUtils;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.engine.NAEngine;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4979b {

    /* renamed from: a */
    private static boolean f13927a = true;

    /* renamed from: b */
    private static boolean f13928b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ c f13929a;

        /* renamed from: b */
        final /* synthetic */ String f13930b;

        /* renamed from: c */
        final /* synthetic */ String f13931c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(c cVar, String str, String str2) {
            this.f13929a = cVar;
            this.f13930b = str;
            this.f13931c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NAEngine.m16581a(this.f13929a.ordinal(), this.f13930b, this.f13931c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b$b */
    public enum b {
        eMonitorConsole(1),
        eMonitorNative(2),
        eMonitorNet(4);


        /* renamed from: e */
        private int f13937e;

        /* renamed from: a */
        public int m14860a() {
            return this.f13937e;
        }

        b(int i11) {
            this.f13937e = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b$c */
    public enum c {
        eNone,
        eMonitorVerbose,
        eMonitorDebug,
        eMonitorInfo,
        eMonitorWarn,
        eMonitorError,
        eMonitorRealTime
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b$d */
    public static class d {

        /* renamed from: a */
        private static final C4979b f13946a = new C4979b(null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b$e */
    public enum e {
        SDK_MAP,
        Net,
        Engine
    }

    public /* synthetic */ C4979b(a aVar) {
        this();
    }

    /* renamed from: a */
    public static C4979b m14854a() {
        return d.f13946a;
    }

    private C4979b() {
    }

    /* renamed from: d */
    private void m14856d() {
        NAEngine.m16584a(new String[]{e.SDK_MAP.name(), e.Engine.name()});
    }

    /* renamed from: a */
    public void m14857a(String str) {
        m14855a(c.eMonitorRealTime, e.SDK_MAP.name(), str);
    }

    /* renamed from: c */
    public void m14859c() {
        if (f13927a && f13928b) {
            f13928b = false;
            f13927a = false;
            NAEngine.m16583a(false);
        }
    }

    /* renamed from: a */
    private void m14855a(c cVar, String str, String str2) {
        if (f13927a) {
            MapTaskManager.getSingleThreadPool().submit(new a(cVar, str, str2));
        }
    }

    /* renamed from: b */
    public void m14858b() {
        boolean zIsMapLogEnable = OpenLogUtil.isMapLogEnable();
        f13927a = zIsMapLogEnable;
        if (zIsMapLogEnable && !f13928b) {
            String mapLogFilePath = OpenLogUtil.getMapLogFilePath();
            if (TextUtils.isEmpty(mapLogFilePath)) {
                mapLogFilePath = SysOSUtil.getInstance().getExternalFilesDir();
            }
            NAEngine.m16583a(false);
            NAEngine.m16582a(mapLogFilePath);
            NAEngine.m16586b(b.eMonitorNative.m14860a());
            NAEngine.m16580a(c.eMonitorError.ordinal());
            m14856d();
            NAEngine.m16583a(true);
            f13928b = true;
        }
    }
}
