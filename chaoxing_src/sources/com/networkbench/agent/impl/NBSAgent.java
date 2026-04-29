package com.networkbench.agent.impl;

import com.networkbench.agent.impl.data.C29285f;
import com.networkbench.agent.impl.harvest.ApplicationInformation;
import com.networkbench.agent.impl.harvest.DeviceData;
import com.networkbench.agent.impl.harvest.DeviceInformation;
import com.networkbench.agent.impl.harvest.SystemInfo;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.NBSAndroidAgentImpl;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class NBSAgent {
    private static final String VERSION = "2.17.4";
    private static NBSAndroidAgentImpl sImpl;

    public static void disable() {
        sImpl.m119272j();
    }

    public static String getActiveNetworkCarrier() {
        if (sImpl == null) {
            return null;
        }
        return C29705p.m119822v().m119864aA() ? sImpl.m119274l() : "00000";
    }

    public static List<C29285f> getAndClearErrorData() {
        NBSAndroidAgentImpl nBSAndroidAgentImpl = sImpl;
        return nBSAndroidAgentImpl == null ? Collections.EMPTY_LIST : nBSAndroidAgentImpl.m119268f();
    }

    public static String getBuildId() {
        return "815cb4da-5824-49f0-ab34-25d6303eb6d5";
    }

    public static String getHttpDataVersion() {
        return "2.5.1";
    }

    public static NBSAndroidAgentImpl getImpl() {
        return sImpl;
    }

    public static int getResponseBodyLimit() {
        NBSAndroidAgentImpl nBSAndroidAgentImpl = sImpl;
        if (nBSAndroidAgentImpl == null) {
            return 1024;
        }
        return nBSAndroidAgentImpl.m119270h();
    }

    public static String getSocketDataVersion() {
        return "2.5.3";
    }

    public static int getStackTraceLimit() {
        NBSAndroidAgentImpl nBSAndroidAgentImpl = sImpl;
        if (nBSAndroidAgentImpl == null) {
            return 1024;
        }
        return nBSAndroidAgentImpl.m119269g();
    }

    public static String getTaskDataVersion() {
        return "1.0.0";
    }

    public static String getVersion() {
        return "2.17.4";
    }

    public static boolean isDisabled() {
        return sImpl.m119273k();
    }

    public static void mergeErrorData(List<C29285f> list) {
        NBSAndroidAgentImpl nBSAndroidAgentImpl = sImpl;
        if (nBSAndroidAgentImpl != null) {
            nBSAndroidAgentImpl.m119263a(list);
        }
    }

    public static void setImpl(NBSAndroidAgentImpl nBSAndroidAgentImpl) {
        sImpl = nBSAndroidAgentImpl;
    }

    public static void start() {
        sImpl.m119261a();
    }

    public static void stop() {
        sImpl.m119271i();
    }

    public static ApplicationInformation getApplicationInformation() {
        if (getImpl() == null) {
            return null;
        }
        return getImpl().m119267e();
    }

    public static DeviceData getDeviceData() {
        if (getImpl() == null) {
            return new DeviceData();
        }
        return getImpl().m119266d();
    }

    public static DeviceInformation getDeviceInformation() {
        return getImpl().m119265c();
    }

    public static SystemInfo getSystemInfo() {
        return getImpl().m119276n();
    }

    private void pokeCanary() {
    }
}
