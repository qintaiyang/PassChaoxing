package com.umeng.message.proguard;

import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.j4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31136j4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f119995a;

    /* renamed from: b */
    public final /* synthetic */ CountDownLatch f119996b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31136j4(AtomicReference atomicReference, CountDownLatch countDownLatch) {
        this.f119995a = atomicReference;
        this.f119996b = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BufferedReader bufferedReader;
        CountDownLatch countDownLatch;
        String str;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("stat -c %x /data/data").getInputStream()));
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        try {
            String line = bufferedReader.readLine();
            String str2 = "";
            if (line != null) {
                String[] strArrSplit = line.split("\\.");
                int i11 = 0;
                Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).parse(strArrSplit[0]);
                if (date != null) {
                    String str3 = (date.getTime() / 1000) + C3734b.f7400h;
                    String str4 = strArrSplit[1];
                    if (str4 != null) {
                        str2 = str4.split(" ")[0];
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            i11 = Integer.parseInt(str2);
                        } catch (Throwable unused3) {
                        }
                        str = str3 + i11;
                    } else {
                        str = str3 + 0;
                    }
                    str2 = str;
                }
            }
            this.f119995a.set(str2);
            AbstractC31194o7.m126793a(bufferedReader);
            countDownLatch = this.f119996b;
        } catch (Throwable unused4) {
            AbstractC31194o7.m126793a(bufferedReader);
            countDownLatch = this.f119996b;
            countDownLatch.countDown();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
        countDownLatch.countDown();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
