package com.networkbench.agent.impl.util.p430b;

import android.os.Looper;
import androidx.annotation.RequiresApi;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29691f {

    /* renamed from: b */
    private static final int f112186b = 1048576;

    /* renamed from: a */
    private int f112187a;

    @RequiresApi(api = 3)
    /* renamed from: a */
    public String m119742a() {
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            if (entry.getKey().getName().equals(Looper.getMainLooper().getThread().getName())) {
                return m119741a(entry.getValue());
            }
        }
        return "";
    }

    /* renamed from: b */
    public String m119743b() {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            if (sb2.length() >= 1048576) {
                break;
            }
            Thread key = entry.getKey();
            sb2.append("--- ");
            sb2.append(key.getName());
            sb2.append(" ---");
            sb2.append("\r\n");
            sb2.append(m119741a(entry.getValue()));
        }
        return sb2.toString();
    }

    public C29691f(int i11) {
        this.f112187a = i11;
    }

    /* renamed from: a */
    private String m119741a(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb2 = new StringBuilder();
        int length = stackTraceElementArr.length;
        int i11 = this.f112187a;
        if (i11 < length) {
            length = i11;
        }
        for (int i12 = 0; i12 < length; i12++) {
            sb2.append("\tat " + stackTraceElementArr[i12] + "\n");
        }
        return sb2.toString();
    }
}
