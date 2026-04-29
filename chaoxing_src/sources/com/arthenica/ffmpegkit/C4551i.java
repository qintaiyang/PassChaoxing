package com.arthenica.ffmpegkit;

import android.util.Log;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4551i extends AbstractC4542a implements InterfaceC4565x {

    /* renamed from: p */
    public final InterfaceC4567z f9895p;

    /* renamed from: q */
    public final InterfaceC4552j f9896q;

    /* renamed from: r */
    public final List<C4566y> f9897r;

    /* renamed from: s */
    public final Object f9898s;

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: g */
    public boolean mo12234g() {
        return false;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: i */
    public boolean mo12235i() {
        return false;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: q */
    public boolean mo12236q() {
        return true;
    }

    /* renamed from: A */
    public static C4551i m12224A(String[] strArr) {
        return new C4551i(strArr, null, null, null, FFmpegKitConfig.m12096G());
    }

    /* renamed from: B */
    public static C4551i m12225B(String[] strArr, InterfaceC4552j interfaceC4552j) {
        return new C4551i(strArr, interfaceC4552j, null, null, FFmpegKitConfig.m12096G());
    }

    /* renamed from: C */
    public static C4551i m12226C(String[] strArr, InterfaceC4552j interfaceC4552j, InterfaceC4557o interfaceC4557o, InterfaceC4567z interfaceC4567z) {
        return new C4551i(strArr, interfaceC4552j, interfaceC4557o, interfaceC4567z, FFmpegKitConfig.m12096G());
    }

    /* renamed from: D */
    public static C4551i m12227D(String[] strArr, InterfaceC4552j interfaceC4552j, InterfaceC4557o interfaceC4557o, InterfaceC4567z interfaceC4567z, LogRedirectionStrategy logRedirectionStrategy) {
        return new C4551i(strArr, interfaceC4552j, interfaceC4557o, interfaceC4567z, logRedirectionStrategy);
    }

    /* renamed from: E */
    public List<C4566y> m12228E() {
        return m12229F(5000);
    }

    /* renamed from: G */
    public InterfaceC4552j m12230G() {
        return this.f9896q;
    }

    /* renamed from: H */
    public C4566y m12231H() {
        synchronized (this.f9898s) {
            try {
                if (this.f9897r.size() <= 0) {
                    return null;
                }
                return this.f9897r.get(r1.size() - 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: I */
    public List<C4566y> m12232I() {
        List<C4566y> list;
        synchronized (this.f9898s) {
            list = this.f9897r;
        }
        return list;
    }

    /* renamed from: J */
    public InterfaceC4567z m12233J() {
        return this.f9895p;
    }

    public String toString() {
        return "FFmpegSession{sessionId=" + this.f9852a + ", createTime=" + this.f9854c + ", startTime=" + this.f9855d + ", endTime=" + this.f9856e + ", arguments=" + FFmpegKitConfig.m12120c(this.f9857f) + ", logs=" + mo12171t() + ", state=" + this.f9861j + ", returnCode=" + this.f9862k + ", failStackTrace='" + this.f9863l + "'}";
    }

    /* renamed from: z */
    public void m12237z(C4566y c4566y) {
        synchronized (this.f9898s) {
            this.f9897r.add(c4566y);
        }
    }

    public C4551i(String[] strArr, InterfaceC4552j interfaceC4552j, InterfaceC4557o interfaceC4557o, InterfaceC4567z interfaceC4567z, LogRedirectionStrategy logRedirectionStrategy) {
        super(strArr, interfaceC4557o, logRedirectionStrategy);
        this.f9896q = interfaceC4552j;
        this.f9895p = interfaceC4567z;
        this.f9897r = new LinkedList();
        this.f9898s = new Object();
    }

    /* renamed from: F */
    public List<C4566y> m12229F(int i11) {
        m12176y(i11);
        if (mo12165m()) {
            Log.i(FFmpegKitConfig.f9825a, String.format("getAllStatistics was called to return all statistics but there are still statistics being transmitted for session id %d.", Long.valueOf(this.f9852a)));
        }
        return m12232I();
    }
}
