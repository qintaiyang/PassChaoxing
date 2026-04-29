package com.networkbench.agent.impl.coulometry.p384c.p387c;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.c.c.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29196d implements InterfaceC29193a {

    /* renamed from: a */
    int f110135a;

    /* renamed from: b */
    private File f110136b = new File("/proc/net/xt_qtaguid/stats");

    /* renamed from: c */
    private long f110137c;

    @Override // com.networkbench.agent.impl.coulometry.p384c.p387c.InterfaceC29193a
    /* renamed from: a */
    public void mo117220a() {
        this.f110137c = m117227c();
        C29245h.m117499z("TrafficHook  this.allData : " + this.f110137c);
    }

    /* renamed from: c */
    public long m117227c() throws IOException {
        long j11;
        long j12;
        long j13;
        long j14;
        int i11;
        long j15 = 0;
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.f110136b));
            j11 = 0;
            j12 = 0;
            j13 = 0;
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    String[] strArrSplit = line.split("\\s+");
                    if (TextUtils.equals(strArrSplit[3], "uid_tag_int") || strArrSplit.length < 9 || this.f110135a != (i11 = Integer.parseInt(strArrSplit[3]))) {
                        j14 = j15;
                        j15 = j14;
                    } else {
                        long j16 = Long.parseLong(strArrSplit[5]);
                        j14 = j15;
                        try {
                            long j17 = Long.parseLong(strArrSplit[6]);
                            C29245h.m117499z("bucket.getUid() :" + i11);
                            C29245h.m117499z("myUid :" + this.f110135a);
                            C29245h.m117499z("rxBytes :" + j16);
                            C29245h.m117499z("txBytes :" + j17);
                            int i12 = Integer.parseInt(strArrSplit[4]);
                            if (i12 == 0) {
                                j12 += j16;
                                j13 += j17;
                            } else if (i12 == 1) {
                                j11 += j17;
                                j15 = j14 + j16;
                            }
                            j15 = j14;
                        } catch (Throwable unused) {
                            bufferedReader = bufferedReader2;
                            j15 = j14;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e11) {
                                    C29245h.m117499z("TrafficLowData  reader.close() has error : " + e11.getMessage());
                                }
                            }
                            return (((j15 + j11) + j12) + j13) / 1024;
                        }
                    }
                } catch (Throwable unused2) {
                    bufferedReader = bufferedReader2;
                }
            }
            long j18 = j15;
            try {
                bufferedReader2.close();
            } catch (IOException e12) {
                C29245h.m117499z("TrafficLowData  reader.close() has error : " + e12.getMessage());
            }
            j15 = j18;
        } catch (Throwable unused3) {
            j11 = 0;
            j12 = 0;
            j13 = 0;
        }
        return (((j15 + j11) + j12) + j13) / 1024;
    }

    public C29196d() {
        m117226a(C29705p.m119822v().m119833K());
        this.f110137c = 0L;
    }

    /* renamed from: a */
    private void m117226a(Context context) {
        this.f110135a = Process.myUid();
    }

    @Override // com.networkbench.agent.impl.coulometry.p384c.p387c.InterfaceC29193a
    /* renamed from: b */
    public long mo117221b() throws IOException {
        long jM117227c = m117227c();
        long j11 = jM117227c - this.f110137c;
        this.f110137c = jM117227c;
        return j11;
    }
}
