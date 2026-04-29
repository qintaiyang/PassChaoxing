package retrofit2;

import android.os.Build;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import retrofit2.C6791a0;
import retrofit2.C6802c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6833y {

    /* renamed from: a */
    @Nullable
    public static final Executor f20573a;

    /* renamed from: b */
    public static final C6791a0 f20574b;

    /* renamed from: c */
    public static final C6802c f20575c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            f20573a = null;
            f20574b = new C6791a0();
            f20575c = new C6802c();
        } else {
            if (!property.equals("Dalvik")) {
                f20573a = null;
                f20574b = new C6791a0.b();
                f20575c = new C6802c.a();
                return;
            }
            f20573a = new ExecutorC6790a();
            if (Build.VERSION.SDK_INT >= 24) {
                f20574b = new C6791a0.a();
                f20575c = new C6802c.a();
            } else {
                f20574b = new C6791a0();
                f20575c = new C6802c();
            }
        }
    }
}
