package com.baidu.mapsdkplatform.comapi.map;

import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4998o {

    /* renamed from: a */
    private InterfaceC4997n f14099a;

    /* renamed from: a */
    public void m15101a(InterfaceC4997n interfaceC4997n) {
        this.f14099a = interfaceC4997n;
    }

    /* renamed from: b */
    public void m15102b(InterfaceC4997n interfaceC4997n) {
        this.f14099a = null;
    }

    /* renamed from: a */
    public void m15100a(Message message) {
        if (message.what != 65289) {
            return;
        }
        int i11 = message.arg1;
        if (i11 != 12 && i11 != 101 && i11 != 102) {
            switch (i11) {
            }
        }
        InterfaceC4997n interfaceC4997n = this.f14099a;
        if (interfaceC4997n != null) {
            interfaceC4997n.mo14565a(i11, message.arg2);
        }
    }
}
