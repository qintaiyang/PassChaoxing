package com.umeng.message.proguard;

import android.net.Uri;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.h2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31112h2 implements InterfaceC31247t5 {

    /* renamed from: a */
    public final /* synthetic */ C31117h7 f119932a;

    public C31112h2(C31117h7 c31117h7) {
        this.f119932a = c31117h7;
    }

    @Override // com.umeng.message.proguard.InterfaceC31247t5
    public final void onSuccess(String str) throws IOException, IllegalArgumentException {
        this.f119932a.f119936c.m126832a(Uri.parse(str));
    }

    @Override // com.umeng.message.proguard.InterfaceC31247t5
    /* renamed from: a */
    public final void mo126744a() {
    }
}
