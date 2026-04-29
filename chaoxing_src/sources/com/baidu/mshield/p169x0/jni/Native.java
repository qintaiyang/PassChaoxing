package com.baidu.mshield.p169x0.jni;

import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p169x0.EngineImpl;
import com.baidu.mshield.p169x0.p171d.C5081d;
import com.baidu.mshield.p169x0.p180l.C5100a;
import com.baidu.mshield.p181x6.p186f.C5129j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Native {
    public static String nsctl(String str, int i11) {
        C5036a.m15291b("native shell, cmd: " + str + ", max: " + i11);
        try {
            if (!C5081d.m15596a(EngineImpl.mContext, "plc62", false)) {
                return null;
            }
            if (new C5100a(EngineImpl.mContext).m15738l() != 1) {
                return null;
            }
            return "#NULL";
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return "#NULL";
        }
    }

    public static String doExecNonStaticMethod(String str, String str2, String str3, String str4) {
        try {
            return C5129j.m15984a(str, str2, str3, str4);
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return "";
        }
    }

    public static String doExecStaticMethod(String str, String str2, String str3, String str4) {
        try {
            return C5129j.m15988b(str, str2, str3, str4);
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return "";
        }
    }
}
