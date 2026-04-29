package com.arthenica.ffmpegkit;

import android.util.Log;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4025i extends AbstractC4016a implements InterfaceC4039x {

    /* renamed from: p */
    public final InterfaceC4041z f8168p;

    /* renamed from: q */
    public final InterfaceC4026j f8169q;

    /* renamed from: r */
    public final List<C4040y> f8170r;

    /* renamed from: s */
    public final Object f8171s;

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: g */
    public boolean mo8953g() {
        return false;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: i */
    public boolean mo8954i() {
        return false;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: q */
    public boolean mo8955q() {
        return true;
    }

    /* renamed from: A */
    public static C4025i m8943A(String[] strArr) {
        return new C4025i(strArr, null, null, null, FFmpegKitConfig.m8815G());
    }

    /* renamed from: B */
    public static C4025i m8944B(String[] strArr, InterfaceC4026j interfaceC4026j) {
        return new C4025i(strArr, interfaceC4026j, null, null, FFmpegKitConfig.m8815G());
    }

    /* renamed from: C */
    public static C4025i m8945C(String[] strArr, InterfaceC4026j interfaceC4026j, InterfaceC4031o interfaceC4031o, InterfaceC4041z interfaceC4041z) {
        return new C4025i(strArr, interfaceC4026j, interfaceC4031o, interfaceC4041z, FFmpegKitConfig.m8815G());
    }

    /* renamed from: D */
    public static C4025i m8946D(String[] strArr, InterfaceC4026j interfaceC4026j, InterfaceC4031o interfaceC4031o, InterfaceC4041z interfaceC4041z, LogRedirectionStrategy logRedirectionStrategy) {
        return new C4025i(strArr, interfaceC4026j, interfaceC4031o, interfaceC4041z, logRedirectionStrategy);
    }

    /* renamed from: E */
    public List<C4040y> m8947E() {
        return m8948F(5000);
    }

    /* renamed from: G */
    public InterfaceC4026j m8949G() {
        return this.f8169q;
    }

    /* renamed from: H */
    public C4040y m8950H() {
        synchronized (this.f8171s) {
            try {
                if (this.f8170r.size() <= 0) {
                    return null;
                }
                return this.f8170r.get(r1.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: I */
    public List<C4040y> m8951I() {
        List<C4040y> list;
        synchronized (this.f8171s) {
            list = this.f8170r;
        }
        return list;
    }

    /* renamed from: J */
    public InterfaceC4041z m8952J() {
        return this.f8168p;
    }

    public String toString() {
        return "FFmpegSession{sessionId=" + this.f8125a + ", createTime=" + this.f8127c + ", startTime=" + this.f8128d + ", endTime=" + this.f8129e + ", arguments=" + FFmpegKitConfig.m8839c(this.f8130f) + ", logs=" + mo8890t() + ", state=" + this.f8134j + ", returnCode=" + this.f8135k + ", failStackTrace='" + this.f8136l + "'}";
    }

    /* renamed from: z */
    public void m8956z(C4040y c4040y) {
        synchronized (this.f8171s) {
            this.f8170r.add(c4040y);
        }
    }

    public C4025i(String[] strArr, InterfaceC4026j interfaceC4026j, InterfaceC4031o interfaceC4031o, InterfaceC4041z interfaceC4041z, LogRedirectionStrategy logRedirectionStrategy) {
        super(strArr, interfaceC4031o, logRedirectionStrategy);
        this.f8169q = interfaceC4026j;
        this.f8168p = interfaceC4041z;
        this.f8170r = new LinkedList();
        this.f8171s = new Object();
    }

    /* renamed from: F */
    public List<C4040y> m8948F(int i9) {
        m8895y(i9);
        if (mo8884m()) {
            Log.i(FFmpegKitConfig.f8098a, String.format("getAllStatistics was called to return all statistics but there are still statistics being transmitted for session id %d.", Long.valueOf(this.f8125a)));
        }
        return m8951I();
    }
}
