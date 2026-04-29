package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class SdkConfig {

    /* renamed from: a */
    public final String f113610a;

    /* renamed from: b */
    public final Boolean f113611b;

    /* renamed from: c */
    public final String f113612c;

    /* renamed from: d */
    public final List f113613d;

    public SdkConfig(@InterfaceC30153g(name = "name") String name, @InterfaceC30153g(name = "enable") Boolean bool, @InterfaceC30153g(name = "mode") String str, @InterfaceC30153g(name = "list") List<String> list) {
        C35645f0.m144276p(name, "name");
        this.f113610a = name;
        this.f113611b = bool;
        this.f113612c = str;
        this.f113613d = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SdkConfig)) {
            return false;
        }
        SdkConfig sdkConfig = (SdkConfig) obj;
        return C35645f0.m144267g(this.f113610a, sdkConfig.f113610a) && C35645f0.m144267g(this.f113611b, sdkConfig.f113611b) && C35645f0.m144267g(this.f113612c, sdkConfig.f113612c) && C35645f0.m144267g(this.f113613d, sdkConfig.f113613d);
    }

    /* renamed from: a */
    public final Boolean m121237a() {
        return this.f113611b;
    }

    /* renamed from: b */
    public final List m121238b() {
        return this.f113613d;
    }

    /* renamed from: c */
    public final String m121239c() {
        return this.f113612c;
    }

    public final SdkConfig copy(@InterfaceC30153g(name = "name") String name, @InterfaceC30153g(name = "enable") Boolean bool, @InterfaceC30153g(name = "mode") String str, @InterfaceC30153g(name = "list") List<String> list) {
        C35645f0.m144276p(name, "name");
        return new SdkConfig(name, bool, str, list);
    }

    /* renamed from: d */
    public final String m121240d() {
        return this.f113610a;
    }

    public int hashCode() {
        int iHashCode = this.f113610a.hashCode() * 31;
        Boolean bool = this.f113611b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.f113612c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.f113613d;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SdkConfig(name=" + this.f113610a + ", enable=" + this.f113611b + ", mode=" + this.f113612c + ", list=" + this.f113613d + ")";
    }

    public /* synthetic */ SdkConfig(String str, Boolean bool, String str2, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : bool, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : list);
    }
}
