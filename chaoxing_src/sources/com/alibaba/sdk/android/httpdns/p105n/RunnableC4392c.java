package com.alibaba.sdk.android.httpdns.p105n;

import android.util.Pair;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alibaba.sdk.android.httpdns.n.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC4392c implements Runnable {

    /* renamed from: a */
    private final InterfaceC4390a f9402a;

    /* renamed from: a */
    private final String f9403a;

    /* renamed from: a */
    private final int[] f9404a;

    /* renamed from: a */
    private final String[] f9405a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.n.c$a */
    public class a implements Comparator<Pair<Pair<String, Integer>, Integer>> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Pair<Pair<String, Integer>, Integer> pair, Pair<Pair<String, Integer>, Integer> pair2) {
            return ((Integer) pair.second).intValue() - ((Integer) pair2.second).intValue();
        }
    }

    /* renamed from: a */
    private int m11704a(String str, int i11) throws IOException {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(str, CommonUtil.getPort(i11, this.f9403a)), 5000);
                jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            } finally {
            }
        } catch (IOException unused2) {
            jCurrentTimeMillis = Long.MAX_VALUE;
        }
        if (jCurrentTimeMillis == Long.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int) (jCurrentTimeMillis - jCurrentTimeMillis2);
    }

    public RunnableC4392c(String str, String[] strArr, int[] iArr, InterfaceC4390a interfaceC4390a) {
        this.f9403a = str;
        this.f9405a = strArr;
        this.f9404a = iArr;
        this.f9402a = interfaceC4390a;
    }

    /* renamed from: a */
    private List<Pair<String, Integer>> m11705a(String[] strArr, int[] iArr, int[] iArr2) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < strArr.length) {
            arrayList.add(new Pair(new Pair(strArr[i11], Integer.valueOf((iArr == null || i11 >= iArr.length) ? -1 : iArr[i11])), Integer.valueOf(iArr2[i11])));
            i11++;
        }
        Collections.sort(arrayList, new a());
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            arrayList2.add((Pair) ((Pair) arrayList.get(i12)).first);
        }
        return arrayList2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String[] strArr;
        int i11;
        NBSRunnableInstrumentation.preRunMethod(this);
        int[] iArr = new int[this.f9405a.length];
        int i12 = 0;
        while (true) {
            strArr = this.f9405a;
            if (i12 >= strArr.length) {
                break;
            }
            String str = strArr[i12];
            int[] iArr2 = this.f9404a;
            if (iArr2 != null && i12 < iArr2.length) {
                i11 = iArr2[i12];
            } else {
                i11 = -1;
            }
            iArr[i12] = m11704a(str, i11);
            i12++;
        }
        List<Pair<String, Integer>> listM11705a = m11705a(strArr, this.f9404a, iArr);
        String[] strArr2 = new String[listM11705a.size()];
        int[] iArr3 = new int[listM11705a.size()];
        for (int i13 = 0; i13 != listM11705a.size(); i13++) {
            strArr2[i13] = (String) listM11705a.get(i13).first;
            iArr3[i13] = ((Integer) listM11705a.get(i13).second).intValue();
        }
        InterfaceC4390a interfaceC4390a = this.f9402a;
        if (interfaceC4390a != null) {
            if (this.f9404a == null) {
                iArr3 = null;
            }
            interfaceC4390a.mo11701a(strArr2, iArr3);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
