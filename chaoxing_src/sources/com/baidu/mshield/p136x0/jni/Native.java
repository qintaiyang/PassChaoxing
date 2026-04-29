package com.baidu.mshield.p136x0.jni;

import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p136x0.EngineImpl;
import com.baidu.mshield.p136x0.p138d.C4555d;
import com.baidu.mshield.p136x0.p147l.C4574a;
import com.baidu.mshield.p148x6.p153f.C4603j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Native {
    public static String nsctl(String str, int i9) {
        C4510a.m12010b("native shell, cmd: " + str + ", max: " + i9);
        try {
            if (!C4555d.m12315a(EngineImpl.mContext, "plc62", false)) {
                return null;
            }
            if (new C4574a(EngineImpl.mContext).m12457l() != 1) {
                return null;
            }
            return "#NULL";
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return "#NULL";
        }
    }

    public static String doExecNonStaticMethod(String str, String str2, String str3, String str4) {
        try {
            return C4603j.m12703a(str, str2, str3, str4);
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return "";
        }
    }

    public static String doExecStaticMethod(String str, String str2, String str3, String str4) {
        try {
            return C4603j.m12707b(str, str2, str3, str4);
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return "";
        }
    }
}
