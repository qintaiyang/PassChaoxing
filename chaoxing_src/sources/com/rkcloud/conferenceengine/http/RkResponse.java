package com.rkcloud.conferenceengine.http;

import com.huawei.hms.feature.dynamic.InterfaceC27329b;
import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RkResponse<DATA> {

    /* renamed from: a */
    public final Object f113590a;

    /* renamed from: b */
    public final int f113591b;

    /* renamed from: c */
    public final String f113592c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RkResponse)) {
            return false;
        }
        RkResponse rkResponse = (RkResponse) obj;
        return C35645f0.m144267g(this.f113590a, rkResponse.f113590a) && this.f113591b == rkResponse.f113591b && C35645f0.m144267g(this.f113592c, rkResponse.f113592c);
    }

    /* renamed from: a */
    public final Object m121221a() {
        return this.f113590a;
    }

    /* renamed from: b */
    public final int m121222b() {
        return this.f113591b;
    }

    /* renamed from: c */
    public final String m121223c() {
        return this.f113592c;
    }

    public final RkResponse<DATA> copy(@InterfaceC30153g(name = "data") DATA data, @InterfaceC30153g(name = InterfaceC27329b.f102986h) int i11, @InterfaceC30153g(name = "errmsg") String str) {
        return new RkResponse<>(data, i11, str);
    }

    public int hashCode() {
        Object obj = this.f113590a;
        int iHashCode = (((obj == null ? 0 : obj.hashCode()) * 31) + this.f113591b) * 31;
        String str = this.f113592c;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "RkResponse(data=" + this.f113590a + ", errcode=" + this.f113591b + ", errmsg=" + this.f113592c + ")";
    }

    public RkResponse(@InterfaceC30153g(name = "data") DATA data, @InterfaceC30153g(name = InterfaceC27329b.f102986h) int i11, @InterfaceC30153g(name = "errmsg") String str) {
        this.f113590a = data;
        this.f113591b = i11;
        this.f113592c = str;
    }
}
