package com.alibaba.sdk.android.beacon;

import com.alibaba.sdk.android.beacon.Beacon;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.alibaba.sdk.android.beacon.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C4300b {

    /* renamed from: a */
    private final List<Beacon.Config> f9001a = new ArrayList();

    /* renamed from: a */
    public List<Beacon.Config> m11295a() {
        return Collections.unmodifiableList(this.f9001a);
    }

    public C4300b(Beacon beacon) {
    }
}
