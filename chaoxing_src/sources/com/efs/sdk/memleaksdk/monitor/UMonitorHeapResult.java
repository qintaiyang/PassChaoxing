package com.efs.sdk.memleaksdk.monitor;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.efs.sdk.memleaksdk.monitor.internal.C25661g;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UMonitorHeapResult extends ResultReceiver {

    /* renamed from: a */
    private InterfaceC25565a f97347a;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.UMonitorHeapResult$a */
    public interface InterfaceC25565a {
        /* renamed from: a */
        void mo104440a();

        /* renamed from: b */
        void mo104441b();
    }

    public UMonitorHeapResult() {
        super(null);
    }

    /* renamed from: a */
    public void m104439a(InterfaceC25565a interfaceC25565a) {
        this.f97347a = interfaceC25565a;
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i11, Bundle bundle) {
        super.onReceiveResult(i11, bundle);
        try {
            InterfaceC25565a interfaceC25565a = this.f97347a;
            if (interfaceC25565a != null) {
                if (i11 == 1001) {
                    interfaceC25565a.mo104440a();
                } else {
                    interfaceC25565a.mo104441b();
                }
            }
        } catch (Throwable th2) {
            C25661g.m104974b("UMonitorHeapResult", "onReceiveResult", th2);
        }
    }
}
