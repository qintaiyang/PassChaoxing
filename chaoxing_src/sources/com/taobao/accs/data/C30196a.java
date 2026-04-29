package com.taobao.accs.data;

import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.p440ut.monitor.AssembleMonitor;
import com.taobao.accs.utl.ALog;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.C38283a;
import p865pv.C39136a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.data.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30196a {
    public static final int SPLITTED_DATA_INDEX = 17;
    public static final int SPLITTED_DATA_MD5 = 18;
    public static final int SPLITTED_DATA_NUMS = 16;
    public static final int SPLITTED_TIME_OUT = 15;

    /* renamed from: a */
    private static final char[] f114878a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    private String f114879b;

    /* renamed from: c */
    private int f114880c;

    /* renamed from: d */
    private String f114881d;

    /* renamed from: e */
    private long f114882e;

    /* renamed from: g */
    private ScheduledFuture<?> f114884g;

    /* renamed from: f */
    private volatile int f114883f = 0;

    /* renamed from: h */
    private Map<Integer, byte[]> f114885h = new TreeMap(new C30197b(this));

    public C30196a(String str, int i11, String str2) {
        this.f114879b = str;
        this.f114880c = i11;
        this.f114881d = str2;
    }

    /* renamed from: a */
    public void m122288a(long j11) {
        if (j11 <= 0) {
            j11 = 30000;
        }
        this.f114884g = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new RunnableC30198c(this), j11, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00fe  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] m122289a(int i11, int i12, byte[] bArr) {
        long length;
        long jCurrentTimeMillis;
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m122465d("AssembleMessage", "putBurst", "dataId", this.f114879b, "index", Integer.valueOf(i11));
        }
        byte[] bArr2 = null;
        if (i12 != this.f114880c) {
            ALog.m122467e("AssembleMessage", "putBurst fail as burstNums not match", new Object[0]);
            return null;
        }
        if (i11 >= 0 && i11 < i12) {
            synchronized (this) {
                try {
                    if (this.f114883f == 0) {
                        if (this.f114885h.get(Integer.valueOf(i11)) != null) {
                            ALog.m122467e("AssembleMessage", "putBurst fail as exist old", new Object[0]);
                            return null;
                        }
                        if (this.f114885h.isEmpty()) {
                            this.f114882e = System.currentTimeMillis();
                        }
                        this.f114885h.put(Integer.valueOf(i11), bArr);
                        if (this.f114885h.size() == this.f114880c) {
                            byte[] bArr3 = null;
                            for (byte[] bArr4 : this.f114885h.values()) {
                                if (bArr3 == null) {
                                    bArr3 = bArr4;
                                } else {
                                    byte[] bArr5 = new byte[bArr3.length + bArr4.length];
                                    System.arraycopy(bArr3, 0, bArr5, 0, bArr3.length);
                                    System.arraycopy(bArr4, 0, bArr5, bArr3.length, bArr4.length);
                                    bArr3 = bArr5;
                                }
                            }
                            if (!TextUtils.isEmpty(this.f114881d)) {
                                String str = new String(m122285a(C38283a.m158036a(bArr3)));
                                if (this.f114881d.equals(str)) {
                                    bArr2 = bArr3;
                                } else {
                                    ALog.m122471w("AssembleMessage", "putBurst fail", "dataId", this.f114879b, "dataMd5", this.f114881d, "finalDataMd5", str);
                                    this.f114883f = 3;
                                }
                            }
                            if (bArr2 != null) {
                                length = bArr2.length;
                                jCurrentTimeMillis = System.currentTimeMillis() - this.f114882e;
                                this.f114883f = 2;
                                ALog.m122468i("AssembleMessage", "putBurst completed", "dataId", this.f114879b, C39136a.f142301d, Long.valueOf(length), "cost", Long.valueOf(jCurrentTimeMillis));
                            } else {
                                length = 0;
                                jCurrentTimeMillis = 0;
                            }
                            AssembleMonitor assembleMonitor = new AssembleMonitor(this.f114879b, String.valueOf(this.f114883f));
                            assembleMonitor.assembleLength = length;
                            assembleMonitor.assembleTimes = jCurrentTimeMillis;
                            AppMonitor.getInstance().commitStat(assembleMonitor);
                            this.f114885h.clear();
                            ScheduledFuture<?> scheduledFuture = this.f114884g;
                            if (scheduledFuture != null) {
                                scheduledFuture.cancel(false);
                            }
                            return bArr2;
                        }
                    } else {
                        ALog.m122467e("AssembleMessage", "putBurst fail", "status", Integer.valueOf(this.f114883f));
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        ALog.m122467e("AssembleMessage", "putBurst fail as burstIndex invalid", new Object[0]);
        return null;
    }

    /* renamed from: a */
    private static char[] m122285a(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i11 = 0;
        for (byte b11 : bArr) {
            int i12 = i11 + 1;
            char[] cArr2 = f114878a;
            cArr[i11] = cArr2[(b11 & InterfaceC3877j.a.f7822b0) >>> 4];
            i11 += 2;
            cArr[i12] = cArr2[b11 & 15];
        }
        return cArr;
    }
}
