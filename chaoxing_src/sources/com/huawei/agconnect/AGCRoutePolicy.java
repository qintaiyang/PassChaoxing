package com.huawei.agconnect;

import com.huawei.hms.feature.dynamic.p308f.C27341e;
import java.util.Arrays;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class AGCRoutePolicy {
    private final int route;
    public static final AGCRoutePolicy UNKNOWN = new AGCRoutePolicy(0);
    public static final AGCRoutePolicy CHINA = new AGCRoutePolicy(1);
    public static final AGCRoutePolicy GERMANY = new AGCRoutePolicy(2);
    public static final AGCRoutePolicy RUSSIA = new AGCRoutePolicy(3);
    public static final AGCRoutePolicy SINGAPORE = new AGCRoutePolicy(4);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && AGCRoutePolicy.class == obj.getClass() && this.route == ((AGCRoutePolicy) obj).route;
    }

    public String getRouteName() {
        int i11 = this.route;
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "UNKNOWN" : "SG" : "RU" : "DE" : C27341e.f103034e;
    }

    public int hashCode() {
        return hash(Integer.valueOf(this.route));
    }

    private AGCRoutePolicy(int i11) {
        this.route = i11;
    }

    private int hash(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
