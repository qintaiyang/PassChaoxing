package org.joda.time.p831tz;

import java.util.Collections;
import java.util.Set;
import org.joda.time.DateTimeZone;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class UTCProvider implements Provider {
    private static final Set<String> AVAILABLE_IDS = Collections.singleton(C41784a.f151568a);

    @Override // org.joda.time.p831tz.Provider
    public Set<String> getAvailableIDs() {
        return AVAILABLE_IDS;
    }

    @Override // org.joda.time.p831tz.Provider
    public DateTimeZone getZone(String str) {
        if (C41784a.f151568a.equalsIgnoreCase(str)) {
            return DateTimeZone.UTC;
        }
        return null;
    }
}
