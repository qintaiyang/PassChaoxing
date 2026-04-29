package p839ou;

import android.annotation.SuppressLint;
import android.os.Debug;
import com.chaoxing.xingyun.apm.monitor.memory.Memory;
import com.chaoxing.xingyun.apm.monitor.memory.Memory2;
import com.networkbench.agent.impl.NBSSpanMetricUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ou.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38836a {
    @SuppressLint({"DefaultLocale"})
    /* renamed from: a */
    public static String m158619a(long kb2) {
        return String.format("%.1f", Float.valueOf(kb2 / 1024.0f)) + NBSSpanMetricUnit.Megabytes;
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: b */
    public static String m158620b(long b11) {
        return String.format("%.1f", Float.valueOf(b11 / 1048576.0f)) + NBSSpanMetricUnit.Megabytes;
    }

    /* renamed from: c */
    public static Memory m158621c() {
        Memory memory = new Memory();
        try {
            Debug.getMemoryInfo(new Debug.MemoryInfo());
            memory.setTotalPss(m158619a(r1.getTotalPss()));
            memory.setNativePss(m158619a(r1.nativePss));
            memory.setDalvikPss(m158619a(r1.dalvikPss));
            memory.setOtherPss(m158619a(r1.otherPss));
            return memory;
        } catch (Exception e11) {
            e11.printStackTrace();
            return memory;
        }
    }

    /* renamed from: d */
    public static Memory2 m158622d() {
        Memory2 memory2 = new Memory2();
        try {
            long jMaxMemory = Runtime.getRuntime().maxMemory();
            long j11 = Runtime.getRuntime().totalMemory();
            long jFreeMemory = Runtime.getRuntime().freeMemory();
            memory2.setMaxMemory(m158620b(jMaxMemory));
            memory2.setTotalMemory(m158620b(j11));
            memory2.setFreeMemory(m158620b(jFreeMemory));
            return memory2;
        } catch (Exception e11) {
            e11.printStackTrace();
            return memory2;
        }
    }
}
