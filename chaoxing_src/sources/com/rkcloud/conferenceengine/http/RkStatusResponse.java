package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RkStatusResponse<DATA> {

    /* renamed from: a */
    public final Object f113597a;

    /* renamed from: b */
    public final int f113598b;

    /* renamed from: c */
    public final String f113599c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RkStatusResponse)) {
            return false;
        }
        RkStatusResponse rkStatusResponse = (RkStatusResponse) obj;
        return C35645f0.m144267g(this.f113597a, rkStatusResponse.f113597a) && this.f113598b == rkStatusResponse.f113598b && C35645f0.m144267g(this.f113599c, rkStatusResponse.f113599c);
    }

    /* renamed from: a */
    public final Object m121226a() {
        return this.f113597a;
    }

    /* renamed from: b */
    public final String m121227b() {
        return this.f113599c;
    }

    /* renamed from: c */
    public final int m121228c() {
        return this.f113598b;
    }

    public final RkStatusResponse<DATA> copy(@InterfaceC30153g(name = "data") DATA data, @InterfaceC30153g(name = "status") int i11, @InterfaceC30153g(name = "message") String str) {
        return new RkStatusResponse<>(data, i11, str);
    }

    public int hashCode() {
        Object obj = this.f113597a;
        int iHashCode = (((obj == null ? 0 : obj.hashCode()) * 31) + this.f113598b) * 31;
        String str = this.f113599c;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "RkStatusResponse(data=" + this.f113597a + ", status=" + this.f113598b + ", message=" + this.f113599c + ")";
    }

    public RkStatusResponse(@InterfaceC30153g(name = "data") DATA data, @InterfaceC30153g(name = "status") int i11, @InterfaceC30153g(name = "message") String str) {
        this.f113597a = data;
        this.f113598b = i11;
        this.f113599c = str;
    }
}
