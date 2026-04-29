package com.networkbench.agent.impl.socket;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29641j {

    /* renamed from: d */
    private static final InterfaceC29242e f111982d = C29243f.m117462a();

    /* renamed from: a */
    private boolean f111983a;

    /* renamed from: b */
    private long f111984b;

    /* renamed from: c */
    private String f111985c = "";

    /* renamed from: e */
    private int f111986e = -1;

    /* renamed from: f */
    private NBSTransactionState f111987f;

    /* renamed from: a */
    public void m119174a(boolean z11) {
        this.f111983a = z11;
    }

    /* renamed from: b */
    public void m119175b(long j11) {
        long j12 = j11 - this.f111984b;
        int i11 = this.f111986e;
        int i12 = (int) (j12 - i11);
        C29649r.m119220a(this.f111985c, i11, i12 > 0 ? i12 : 0);
        if (i12 <= 0) {
            i12 = 0;
        }
        m119168b(i12);
    }

    /* renamed from: a */
    public void m119173a(String str) {
        if (str == null) {
            return;
        }
        this.f111985c = str;
    }

    /* renamed from: c */
    public void m119176c(long j11) {
        long j12 = this.f111984b;
        if (j11 <= j12) {
            f111982d.mo117454a("get first package firstReadTime:" + j11 + ", lastWriteStamp:" + this.f111984b + ", hostName:" + this.f111985c);
            return;
        }
        if (j11 - j12 < 20000) {
            if (!this.f111983a) {
                this.f111983a = true;
                this.f111986e = (int) (j11 - j12);
            }
            m119175b(j11);
            return;
        }
        f111982d.mo117461e("first package is too big, firstReadTime:" + j11 + ", lastWriteStamp:" + this.f111984b + ", hostName:" + this.f111985c);
    }

    /* renamed from: a */
    public void m119172a(NBSTransactionState nBSTransactionState) {
        if (nBSTransactionState == null) {
            f111982d.mo117454a("transactionState == null aaaaaaaa");
        }
        this.f111987f = nBSTransactionState;
    }

    /* renamed from: b */
    private void m119168b(int i11) {
        if (this.f111987f == null || TextUtils.isEmpty(this.f111985c)) {
            return;
        }
        f111982d.mo117454a("begin set transaction first remain time");
        this.f111987f.setFirstPacketPeriod(this.f111986e);
        this.f111987f.setRemainPackage(i11);
    }

    /* renamed from: a */
    public NBSTransactionState m119169a() {
        return this.f111987f;
    }

    /* renamed from: a */
    public void m119170a(int i11) {
        NBSTransactionState nBSTransactionState = this.f111987f;
        if (nBSTransactionState != null) {
            nBSTransactionState.setTcpHandShakeTime(i11);
        }
    }

    /* renamed from: a */
    public void m119171a(long j11) {
        this.f111984b = j11;
        this.f111983a = false;
    }
}
