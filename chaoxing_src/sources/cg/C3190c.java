package cg;

import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cg.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C3190c {
    /* renamed from: a */
    public static void m5487a(String tag) {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                sb2.append(stackTraceElement.toString());
                sb2.append("\n");
            }
            C6335d.m22919d().m23008u().mo22909i(tag, sb2.toString());
        } catch (Exception unused) {
            C6335d.m22919d().m23008u().mo22909i(tag, "dumpCurrentThreadStackTrace err");
        }
    }
}
