package com.alibaba.sdk.android.beacon;

import com.alibaba.sdk.android.beacon.Beacon;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.alibaba.sdk.android.beacon.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C3774b {

    /* renamed from: a */
    private final List<Beacon.Config> f7274a = new ArrayList();

    /* renamed from: a */
    public List<Beacon.Config> m8013a() {
        return Collections.unmodifiableList(this.f7274a);
    }

    public C3774b(Beacon beacon) {
    }
}
