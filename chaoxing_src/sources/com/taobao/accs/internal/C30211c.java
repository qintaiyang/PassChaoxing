package com.taobao.accs.internal;

import androidx.annotation.Keep;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.InterfaceC30190c;
import com.taobao.accs.base.AccsConnectStateListener;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.data.Message;
import com.taobao.accs.net.AbstractC30214a;
import com.taobao.accs.net.C30224k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Keep
/* renamed from: com.taobao.accs.internal.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30211c implements InterfaceC30190c {

    /* renamed from: a */
    private AbstractC30214a f114935a;

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: a */
    public void mo122241a() {
        this.f114935a.mo122367a();
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: b */
    public void mo122250b() {
        this.f114935a.m122392k();
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: c */
    public String mo122252c() {
        return this.f114935a.m122390i();
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: d */
    public String mo122254d() {
        return this.f114935a.f114950i.getAppSecret();
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: e */
    public boolean mo122257e(String str) {
        return this.f114935a.m122391j().m122271c(str);
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: f */
    public boolean mo122259f(String str) {
        return this.f114935a.m122391j().m122272d(str);
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: a */
    public void mo122246a(boolean z11, boolean z12) {
        this.f114935a.mo122373a(z11, z12);
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: b */
    public String mo122249b(String str) {
        return this.f114935a.mo122376b(str);
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: c */
    public void mo122253c(String str) {
        this.f114935a.f114942a = str;
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: d */
    public void mo122255d(String str) {
        this.f114935a.f114943b = str;
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: e */
    public String mo122256e() {
        return this.f114935a.f114950i.getStoreId();
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: f */
    public boolean mo122258f() {
        return this.f114935a.mo122394m();
    }

    public C30211c(String str) {
        this.f114935a = new C30224k(GlobalClientInfo.f114807a, 1, str);
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: a */
    public boolean mo122247a(String str) {
        return this.f114935a.mo122375a(str);
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: b */
    public void mo122251b(AccsConnectStateListener accsConnectStateListener) {
        this.f114935a.m122379b(accsConnectStateListener);
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: a */
    public void mo122244a(Message message, int i11) {
        this.f114935a.m122380b(message, i11);
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: a */
    public void mo122245a(Message message, boolean z11) {
        this.f114935a.m122381b(message, z11);
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: a */
    public void mo122242a(AccsClientConfig accsClientConfig) {
        AbstractC30214a abstractC30214a = this.f114935a;
        if (abstractC30214a instanceof C30224k) {
            ((C30224k) abstractC30214a).m122416a(accsClientConfig);
        }
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: a */
    public boolean mo122248a(String str, String str2) {
        return this.f114935a.m122391j().m122270b(str, str2);
    }

    @Override // com.taobao.accs.InterfaceC30190c
    /* renamed from: a */
    public void mo122243a(AccsConnectStateListener accsConnectStateListener) {
        this.f114935a.m122369a(accsConnectStateListener);
    }
}
