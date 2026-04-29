package p898qu;

import android.net.Uri;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qu.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39326c {

    /* renamed from: a */
    public String f142992a;

    /* renamed from: b */
    public String f142993b;

    /* renamed from: c */
    public String f142994c;

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (!(o11 instanceof C39326c)) {
            return false;
        }
        C39326c c39326c = (C39326c) o11;
        return Objects.equals(this.f142993b, c39326c.f142993b) && Objects.equals(this.f142994c, c39326c.f142994c);
    }

    /* renamed from: a */
    public String m160057a() {
        return this.f142993b;
    }

    /* renamed from: b */
    public String m160058b() {
        return this.f142994c;
    }

    /* renamed from: c */
    public void m160059c(String host) {
        this.f142993b = host;
    }

    /* renamed from: d */
    public void m160060d(String path) {
        this.f142994c = path;
    }

    public C39326c(String url) {
        this.f142992a = url;
        Uri uri = Uri.parse(url);
        this.f142993b = uri.getHost();
        this.f142994c = uri.getPath();
    }
}
