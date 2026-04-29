package com.efs.sdk.base.core.cache;

import androidx.annotation.Nullable;
import com.efs.sdk.base.core.util.Log;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.cache.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25512a {

    /* renamed from: a */
    private ConcurrentHashMap<Byte, InterfaceC25515d> f97151a = new ConcurrentHashMap<>();

    @Nullable
    /* renamed from: a */
    public final InterfaceC25515d m104286a(byte b11) {
        if (!this.f97151a.containsKey(Byte.valueOf(b11))) {
            if (b11 == 1) {
                this.f97151a.putIfAbsent(Byte.valueOf(b11), new HandlerC25516e());
            } else if (b11 != 2) {
                Log.m104367w("efs.cache", "Cache module not support protocol ".concat(String.valueOf((int) b11)));
            } else {
                this.f97151a.putIfAbsent(Byte.valueOf(b11), new C25514c());
            }
        }
        return this.f97151a.get(Byte.valueOf(b11));
    }
}
