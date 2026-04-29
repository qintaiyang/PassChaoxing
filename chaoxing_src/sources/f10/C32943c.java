package f10;

import kotlin.jvm.internal.C35645f0;
import org.webrtc.MediaSource;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f10.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C32943c {

    /* renamed from: a */
    public final String f126938a;

    /* renamed from: b */
    public final MediaSource f126939b;

    /* renamed from: c */
    public final MediaStreamTrack f126940c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C32943c)) {
            return false;
        }
        C32943c c32943c = (C32943c) obj;
        return C35645f0.m144267g(this.f126938a, c32943c.f126938a) && C35645f0.m144267g(this.f126939b, c32943c.f126939b) && C35645f0.m144267g(this.f126940c, c32943c.f126940c);
    }

    /* renamed from: a */
    public final void m133977a() {
        this.f126939b.dispose();
        this.f126940c.dispose();
    }

    /* renamed from: b */
    public final MediaSource m133978b() {
        return this.f126939b;
    }

    /* renamed from: c */
    public final MediaStreamTrack m133979c() {
        return this.f126940c;
    }

    public int hashCode() {
        return (((this.f126938a.hashCode() * 31) + this.f126939b.hashCode()) * 31) + this.f126940c.hashCode();
    }

    public String toString() {
        return "Media(userId=" + this.f126938a + ", source=" + this.f126939b + ", track=" + this.f126940c + ")";
    }

    public C32943c(String userId, MediaSource source, MediaStreamTrack track) {
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(track, "track");
        this.f126938a = userId;
        this.f126939b = source;
        this.f126940c = track;
    }
}
