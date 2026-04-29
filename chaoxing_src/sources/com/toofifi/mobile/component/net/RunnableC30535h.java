package com.toofifi.mobile.component.net;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.component.net.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC30535h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ UdpService f116327a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30535h(UdpService udpService) {
        this.f116327a = udpService;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            byte[] bArr = new byte[13];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 13);
            UdpService.m123707E(this.f116327a, (short) 161, bArr);
            bArr[5] = (byte) (this.f116327a.f116228r & 255);
            bArr[6] = (byte) ((this.f116327a.f116228r >> 8) & 255);
            datagramPacket.setData(bArr, 0, 13);
            datagramPacket.setPort(6891);
            datagramPacket.setAddress(InetAddress.getByName("255.255.255.255"));
            this.f116327a.f116209e.send(datagramPacket);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
