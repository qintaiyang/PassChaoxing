package com.alibaba.sdk.android.httpdns.p072n;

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
public class RunnableC3866c implements Runnable {

    /* renamed from: a */
    private final InterfaceC3864a f7675a;

    /* renamed from: a */
    private final String f7676a;

    /* renamed from: a */
    private final int[] f7677a;

    /* renamed from: a */
    private final String[] f7678a;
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
    private int m8422a(String str, int i9) throws IOException {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(str, CommonUtil.getPort(i9, this.f7676a)), 5000);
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

    public RunnableC3866c(String str, String[] strArr, int[] iArr, InterfaceC3864a interfaceC3864a) {
        this.f7676a = str;
        this.f7678a = strArr;
        this.f7677a = iArr;
        this.f7675a = interfaceC3864a;
    }

    /* renamed from: a */
    private List<Pair<String, Integer>> m8423a(String[] strArr, int[] iArr, int[] iArr2) {
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (i9 < strArr.length) {
            arrayList.add(new Pair(new Pair(strArr[i9], Integer.valueOf((iArr == null || i9 >= iArr.length) ? -1 : iArr[i9])), Integer.valueOf(iArr2[i9])));
            i9++;
        }
        Collections.sort(arrayList, new a());
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            arrayList2.add((Pair) ((Pair) arrayList.get(i10)).first);
        }
        return arrayList2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String[] strArr;
        int i9;
        NBSRunnableInstrumentation.preRunMethod(this);
        int[] iArr = new int[this.f7678a.length];
        int i10 = 0;
        while (true) {
            strArr = this.f7678a;
            if (i10 >= strArr.length) {
                break;
            }
            String str = strArr[i10];
            int[] iArr2 = this.f7677a;
            if (iArr2 != null && i10 < iArr2.length) {
                i9 = iArr2[i10];
            } else {
                i9 = -1;
            }
            iArr[i10] = m8422a(str, i9);
            i10++;
        }
        List<Pair<String, Integer>> listM8423a = m8423a(strArr, this.f7677a, iArr);
        String[] strArr2 = new String[listM8423a.size()];
        int[] iArr3 = new int[listM8423a.size()];
        for (int i11 = 0; i11 != listM8423a.size(); i11++) {
            strArr2[i11] = (String) listM8423a.get(i11).first;
            iArr3[i11] = ((Integer) listM8423a.get(i11).second).intValue();
        }
        InterfaceC3864a interfaceC3864a = this.f7675a;
        if (interfaceC3864a != null) {
            if (this.f7677a == null) {
                iArr3 = null;
            }
            interfaceC3864a.mo8419a(strArr2, iArr3);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
