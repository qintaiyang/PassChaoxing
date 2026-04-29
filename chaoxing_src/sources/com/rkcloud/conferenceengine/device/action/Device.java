package com.rkcloud.conferenceengine.device.action;

import androidx.collection.C0990a;
import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Device extends Action {

    /* renamed from: a */
    public final String f113496a;

    /* renamed from: b */
    public final String f113497b;

    /* renamed from: c */
    public final String f113498c;

    /* renamed from: d */
    public final String f113499d;

    /* renamed from: e */
    public final String f113500e;

    /* renamed from: f */
    public final long f113501f;

    public /* synthetic */ Device(String str, String str2, String str3, String str4, String str5, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? "change" : str3, (i11 & 8) != 0 ? "audiooutput" : str4, (i11 & 16) != 0 ? "device" : str5, (i11 & 32) != 0 ? System.currentTimeMillis() : j11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Device)) {
            return false;
        }
        Device device = (Device) obj;
        return C35645f0.m144267g(this.f113496a, device.f113496a) && C35645f0.m144267g(this.f113497b, device.f113497b) && C35645f0.m144267g(this.f113498c, device.f113498c) && C35645f0.m144267g(this.f113499d, device.f113499d) && C35645f0.m144267g(this.f113500e, device.f113500e) && this.f113501f == device.f113501f;
    }

    /* renamed from: a */
    public final String m121140a() {
        return this.f113497b;
    }

    /* renamed from: b */
    public final String m121141b() {
        return this.f113496a;
    }

    /* renamed from: c */
    public final String m121142c() {
        return this.f113498c;
    }

    public final Device copy(@InterfaceC30153g(name = "name") String name, @InterfaceC30153g(name = "devicetype") String deviceType, @InterfaceC30153g(name = "state") String state, @InterfaceC30153g(name = "type") String type, @InterfaceC30153g(name = "subtype") String subtype, @InterfaceC30153g(name = "timestamp") long j11) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(deviceType, "deviceType");
        C35645f0.m144276p(state, "state");
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(subtype, "subtype");
        return new Device(name, deviceType, state, type, subtype, j11);
    }

    /* renamed from: d */
    public final String m121143d() {
        return this.f113500e;
    }

    /* renamed from: e */
    public final long m121144e() {
        return this.f113501f;
    }

    /* renamed from: f */
    public final String m121145f() {
        return this.f113499d;
    }

    public int hashCode() {
        return (((((((((this.f113496a.hashCode() * 31) + this.f113497b.hashCode()) * 31) + this.f113498c.hashCode()) * 31) + this.f113499d.hashCode()) * 31) + this.f113500e.hashCode()) * 31) + C0990a.m1535a(this.f113501f);
    }

    public String toString() {
        return "Device(name=" + this.f113496a + ", deviceType=" + this.f113497b + ", state=" + this.f113498c + ", type=" + this.f113499d + ", subtype=" + this.f113500e + ", timestamp=" + this.f113501f + ")";
    }

    public Device(@InterfaceC30153g(name = "name") String name, @InterfaceC30153g(name = "devicetype") String deviceType, @InterfaceC30153g(name = "state") String state, @InterfaceC30153g(name = "type") String type, @InterfaceC30153g(name = "subtype") String subtype, @InterfaceC30153g(name = "timestamp") long j11) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(deviceType, "deviceType");
        C35645f0.m144276p(state, "state");
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(subtype, "subtype");
        this.f113496a = name;
        this.f113497b = deviceType;
        this.f113498c = state;
        this.f113499d = type;
        this.f113500e = subtype;
        this.f113501f = j11;
    }
}
