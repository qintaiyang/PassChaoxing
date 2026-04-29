package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class TransHostResponse {

    /* renamed from: a */
    public final String f113630a;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TransHostResponse) && C35645f0.m144267g(this.f113630a, ((TransHostResponse) obj).f113630a);
    }

    public TransHostResponse(@InterfaceC30153g(name = "addr") String addr) {
        C35645f0.m144276p(addr, "addr");
        this.f113630a = addr;
    }

    /* renamed from: a */
    public final String m121252a() {
        return this.f113630a;
    }

    public final TransHostResponse copy(@InterfaceC30153g(name = "addr") String addr) {
        C35645f0.m144276p(addr, "addr");
        return new TransHostResponse(addr);
    }

    public int hashCode() {
        return this.f113630a.hashCode();
    }

    public String toString() {
        return "TransHostResponse(addr=" + this.f113630a + ")";
    }
}
