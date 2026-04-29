package com.networkbench.agent.impl.p403h.p404a;

import android.os.Build;
import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.harvest.HarvestData;
import com.networkbench.agent.impl.session.Event;
import com.networkbench.agent.impl.session.screen.NBSScreenShotController;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.Gson;
import com.networkbench.com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.h.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29389e {

    /* renamed from: f */
    private static final String f111028f = "NBSAgent.NBSGestureCollection";

    /* renamed from: g */
    private static final int f111029g = 10000;

    /* renamed from: h */
    private static final int f111030h = 300;

    /* renamed from: b */
    @VisibleForTesting
    protected C29388d f111032b;

    /* renamed from: c */
    @VisibleForTesting
    protected C29388d f111033c;

    /* renamed from: d */
    protected C29388d f111034d;

    /* renamed from: e */
    boolean f111035e = false;

    /* renamed from: a */
    @VisibleForTesting
    protected Stack<C29388d> f111031a = new Stack<>();

    /* renamed from: i */
    private long f111036i = 0;

    /* renamed from: a */
    public int m118308a() {
        return 300;
    }

    @VisibleForTesting
    /* renamed from: b */
    public int m118312b() {
        return 10000;
    }

    @VisibleForTesting
    /* renamed from: c */
    public void m118316c(C29388d c29388d) {
        if (C29705p.f112228q != 0) {
            Logger.debug(f111028f, "angry happened  isMainProcess :  not  .. ");
            return;
        }
        if (this.f111032b != null && this.f111033c != null) {
            if (!m118317d(c29388d)) {
                this.f111035e = false;
            } else if (!this.f111035e) {
                m118307e(c29388d);
                this.f111035e = true;
            }
        }
        this.f111031a.add(c29388d);
        this.f111033c = this.f111032b;
        this.f111032b = c29388d;
    }

    @VisibleForTesting
    /* renamed from: d */
    public boolean m118317d(C29388d c29388d) {
        return (c29388d.m118300a(this.f111032b) || this.f111032b.m118300a(this.f111033c) || this.f111033c.m118302b(this.f111032b) || this.f111032b.m118302b(c29388d)) ? false : true;
    }

    /* renamed from: e */
    private void m118307e(C29388d c29388d) {
        Event event = new Event("rage click", 3, null);
        try {
            event.getAttributes().add("touchMap", new Gson().toJsonTree(c29388d.m118298a(this.f111031a, m118315c()), new TypeToken<ArrayList>() { // from class: com.networkbench.agent.impl.h.a.e.1
            }.getType()));
        } catch (Throwable unused) {
        }
        HarvestData.getSpanDatas().addEvent(event);
        this.f111031a.clear();
    }

    /* renamed from: a */
    public void m118311a(C29392h c29392h) {
        Logger.debug(f111028f, "processGesture:" + c29392h.toString());
        m118313b(c29392h);
        m118310a((C29388d) c29392h);
    }

    @VisibleForTesting
    /* renamed from: b */
    public void m118313b(C29392h c29392h) {
        if (m118314b((C29388d) c29392h)) {
            Logger.debug(f111028f, "drop gesture type is:" + c29392h.m118303c().name());
            this.f111034d.f111021a.add(c29392h);
            return;
        }
        Logger.debug(f111028f, "add gesture to queue gesture type is:" + c29392h.m118303c());
        this.f111034d = c29392h;
        m118309a(System.currentTimeMillis(), c29392h);
    }

    /* renamed from: d */
    private void m118306d() {
        this.f111033c = null;
        this.f111032b = null;
    }

    /* renamed from: a */
    public void m118310a(C29388d c29388d) {
        if (C29705p.m119822v().m119930g()) {
            if (c29388d.m118303c() == EnumC29385a.FLING) {
                Logger.debug(f111028f, "dropFlingWithDown invoke");
                m118306d();
            } else {
                if (!m118305a(c29388d.m118303c())) {
                    Logger.debug(f111028f, "gestureType is not suit for angry hit:" + c29388d.m118303c());
                    return;
                }
                m118316c(c29388d);
            }
        }
    }

    @VisibleForTesting
    /* renamed from: b */
    public boolean m118314b(C29388d c29388d) {
        Logger.debug(f111028f, "shouldDropGesture  gesture :" + c29388d.m118297a());
        if (c29388d.m118297a() - this.f111036i < m118308a()) {
            Logger.debug(f111028f, "shouldDropGesture  lastMotionEventTime :" + this.f111036i);
            return true;
        }
        this.f111036i = c29388d.m118297a();
        Logger.debug(f111028f, "shouldDropGesture  new :" + this.f111036i);
        return false;
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m118309a(long j11, C29392h c29392h) {
        if (Build.VERSION.SDK_INT < 26) {
            Logger.debug(f111028f, "os version is small 8.0, skip screen shot");
        } else {
            NBSScreenShotController.getShotController(NBSScreenShotController.ShotControllerType.SCREEN_SHOT_TYPE).doShot(j11, c29392h, null);
        }
    }

    @VisibleForTesting
    /* renamed from: c */
    public int m118315c() {
        return C29705p.m119822v().m119833K().getResources().getConfiguration().orientation == 1 ? 0 : 1;
    }

    /* renamed from: a */
    private boolean m118305a(EnumC29385a enumC29385a) {
        return enumC29385a == EnumC29385a.DOWN;
    }
}
