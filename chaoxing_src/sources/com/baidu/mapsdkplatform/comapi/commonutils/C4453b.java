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
public class C4453b {

    /* renamed from: a */
    private static boolean f12200a = true;

    /* renamed from: b */
    private static boolean f12201b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ c f12202a;

        /* renamed from: b */
        final /* synthetic */ String f12203b;

        /* renamed from: c */
        final /* synthetic */ String f12204c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(c cVar, String str, String str2) {
            this.f12202a = cVar;
            this.f12203b = str;
            this.f12204c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NAEngine.m13300a(this.f12202a.ordinal(), this.f12203b, this.f12204c);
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
        private int f12210e;

        /* renamed from: a */
        public int m11579a() {
            return this.f12210e;
        }

        b(int i9) {
            this.f12210e = i9;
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
        private static final C4453b f12219a = new C4453b(null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b$e */
    public enum e {
        SDK_MAP,
        Net,
        Engine
    }

    public /* synthetic */ C4453b(a aVar) {
        this();
    }

    /* renamed from: a */
    public static C4453b m11573a() {
        return d.f12219a;
    }

    private C4453b() {
    }

    /* renamed from: d */
    private void m11575d() {
        NAEngine.m13303a(new String[]{e.SDK_MAP.name(), e.Engine.name()});
    }

    /* renamed from: a */
    public void m11576a(String str) {
        m11574a(c.eMonitorRealTime, e.SDK_MAP.name(), str);
    }

    /* renamed from: c */
    public void m11578c() {
        if (f12200a && f12201b) {
            f12201b = false;
            f12200a = false;
            NAEngine.m13302a(false);
        }
    }

    /* renamed from: a */
    private void m11574a(c cVar, String str, String str2) {
        if (f12200a) {
            MapTaskManager.getSingleThreadPool().submit(new a(cVar, str, str2));
        }
    }

    /* renamed from: b */
    public void m11577b() {
        boolean zIsMapLogEnable = OpenLogUtil.isMapLogEnable();
        f12200a = zIsMapLogEnable;
        if (zIsMapLogEnable && !f12201b) {
            String mapLogFilePath = OpenLogUtil.getMapLogFilePath();
            if (TextUtils.isEmpty(mapLogFilePath)) {
                mapLogFilePath = SysOSUtil.getInstance().getExternalFilesDir();
            }
            NAEngine.m13302a(false);
            NAEngine.m13301a(mapLogFilePath);
            NAEngine.m13305b(b.eMonitorNative.m11579a());
            NAEngine.m13299a(c.eMonitorError.ordinal());
            m11575d();
            NAEngine.m13302a(true);
            f12201b = true;
        }
    }
}
