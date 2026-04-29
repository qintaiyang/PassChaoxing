package p666iy;

import android.app.Application;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import org.threeten.p836bp.zone.ZoneRulesInitializer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iy.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C34989a {

    /* renamed from: a */
    public static final AtomicBoolean f132405a = new AtomicBoolean();

    /* renamed from: b */
    public static void m138954b(Context context) {
        m138955c(context, "org/threeten/bp/TZDB.dat");
    }

    /* renamed from: c */
    public static void m138955c(Context context, String str) {
        if (f132405a.getAndSet(true)) {
            return;
        }
        ZoneRulesInitializer.setInitializer(new C34990b(context, str));
    }

    public C34989a() {
        throw new AssertionError();
    }

    /* renamed from: a */
    public static void m138953a(Application application) {
        m138954b(application);
    }
}
