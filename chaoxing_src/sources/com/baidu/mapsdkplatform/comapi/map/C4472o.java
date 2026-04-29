package com.baidu.mapsdkplatform.comapi.map;

import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4472o {

    /* renamed from: a */
    private InterfaceC4471n f12372a;

    /* renamed from: a */
    public void m11820a(InterfaceC4471n interfaceC4471n) {
        this.f12372a = interfaceC4471n;
    }

    /* renamed from: b */
    public void m11821b(InterfaceC4471n interfaceC4471n) {
        this.f12372a = null;
    }

    /* renamed from: a */
    public void m11819a(Message message) {
        if (message.what != 65289) {
            return;
        }
        int i9 = message.arg1;
        if (i9 != 12 && i9 != 101 && i9 != 102) {
            switch (i9) {
            }
        }
        InterfaceC4471n interfaceC4471n = this.f12372a;
        if (interfaceC4471n != null) {
            interfaceC4471n.mo11284a(i9, message.arg2);
        }
    }
}
