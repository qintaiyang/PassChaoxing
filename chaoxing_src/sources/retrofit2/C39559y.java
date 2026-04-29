package retrofit2;

import android.os.Build;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import retrofit2.C39517a0;
import retrofit2.C39528c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39559y {

    /* renamed from: a */
    @Nullable
    public static final Executor f143559a;

    /* renamed from: b */
    public static final C39517a0 f143560b;

    /* renamed from: c */
    public static final C39528c f143561c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            f143559a = null;
            f143560b = new C39517a0();
            f143561c = new C39528c();
        } else {
            if (!property.equals("Dalvik")) {
                f143559a = null;
                f143560b = new C39517a0.b();
                f143561c = new C39528c.a();
                return;
            }
            f143559a = new ExecutorC39516a();
            if (Build.VERSION.SDK_INT >= 24) {
                f143560b = new C39517a0.a();
                f143561c = new C39528c.a();
            } else {
                f143560b = new C39517a0();
                f143561c = new C39528c();
            }
        }
    }
}
