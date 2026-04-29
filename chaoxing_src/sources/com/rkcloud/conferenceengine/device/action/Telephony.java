package com.rkcloud.conferenceengine.device.action;

import androidx.collection.C0990a;
import androidx.core.app.NotificationCompat;
import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Telephony extends Action {

    /* renamed from: a */
    public final String f113506a;

    /* renamed from: b */
    public final String f113507b;

    /* renamed from: c */
    public final long f113508c;

    public /* synthetic */ Telephony(String str, String str2, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? NotificationCompat.CATEGORY_CALL : str2, (i11 & 4) != 0 ? System.currentTimeMillis() : j11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Telephony)) {
            return false;
        }
        Telephony telephony = (Telephony) obj;
        return C35645f0.m144267g(this.f113506a, telephony.f113506a) && C35645f0.m144267g(this.f113507b, telephony.f113507b) && this.f113508c == telephony.f113508c;
    }

    /* renamed from: a */
    public final String m121148a() {
        return this.f113506a;
    }

    /* renamed from: b */
    public final String m121149b() {
        return this.f113507b;
    }

    /* renamed from: c */
    public final long m121150c() {
        return this.f113508c;
    }

    public int hashCode() {
        return (((this.f113506a.hashCode() * 31) + this.f113507b.hashCode()) * 31) + C0990a.m1535a(this.f113508c);
    }

    public String toString() {
        return "Telephony(state=" + this.f113506a + ", subtype=" + this.f113507b + ", timestamp=" + this.f113508c + ")";
    }

    public final Telephony copy(@InterfaceC30153g(name = "state") String state, @InterfaceC30153g(name = "subtype") String subtype, @InterfaceC30153g(name = "timestamp") long j11) {
        C35645f0.m144276p(state, "state");
        C35645f0.m144276p(subtype, "subtype");
        return new Telephony(state, subtype, j11);
    }

    public Telephony(@InterfaceC30153g(name = "state") String state, @InterfaceC30153g(name = "subtype") String subtype, @InterfaceC30153g(name = "timestamp") long j11) {
        C35645f0.m144276p(state, "state");
        C35645f0.m144276p(subtype, "subtype");
        this.f113506a = state;
        this.f113507b = subtype;
        this.f113508c = j11;
    }
}
