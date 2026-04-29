package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class TransHostRequest {

    /* renamed from: a */
    public final String f113627a;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TransHostRequest) && C35645f0.m144267g(this.f113627a, ((TransHostRequest) obj).f113627a);
    }

    /* renamed from: a */
    public final String m121249a() {
        return this.f113627a;
    }

    public int hashCode() {
        return this.f113627a.hashCode();
    }

    public String toString() {
        return "TransHostRequest(ss=" + this.f113627a + ")";
    }

    public TransHostRequest(@InterfaceC30153g(name = "ss") String ss2) {
        C35645f0.m144276p(ss2, "ss");
        this.f113627a = ss2;
    }

    public final TransHostRequest copy(@InterfaceC30153g(name = "ss") String ss2) {
        C35645f0.m144276p(ss2, "ss");
        return new TransHostRequest(ss2);
    }
}
