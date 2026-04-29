package p510da;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p510da.AbstractC32509a;
import p510da.C32511c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: da.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32512d {

    /* renamed from: c */
    public static volatile C32512d f125839c;

    /* renamed from: a */
    public C32511c.a f125840a;

    /* renamed from: b */
    public C32511c f125841b;

    /* renamed from: b */
    public static <T extends AbstractC32509a> T m132358b(@NonNull Class<T> cls) {
        return (T) C32511c.f125834c.m132361a(cls.getName());
    }

    /* renamed from: c */
    public static C32512d m132359c(@NonNull Application application) {
        if (f125839c == null) {
            synchronized (C32512d.class) {
                try {
                    if (f125839c == null) {
                        f125839c = new C32512d(application);
                    }
                } finally {
                }
            }
        }
        return f125839c;
    }

    /* renamed from: a */
    public <T extends AbstractC32509a> T m132360a(@NonNull Class<T> cls, @NonNull String str, @Nullable AbstractC32509a.b bVar) {
        C32511c c32511c = this.f125841b;
        if (bVar == null) {
            bVar = AbstractC32509a.f125828e;
        }
        return (T) c32511c.m132355a(cls, str, bVar);
    }

    public C32512d(@NonNull Application application) {
        this.f125840a = C32511c.b.m132357b(application);
        this.f125841b = new C32511c(this.f125840a, C32511c.f125834c);
    }
}
