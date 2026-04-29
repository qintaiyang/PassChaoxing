package p348t0;

import javax.annotation.Priority;
import javax.ws.rs.core.FeatureContext;
import org.glassfish.jersey.internal.spi.AutoDiscoverable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Priority(1999)
/* renamed from: t0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7229a implements AutoDiscoverable {

    /* renamed from: a */
    public static final String f22680a = "fastjson.auto.discoverable";

    /* renamed from: b */
    public static volatile boolean f22681b = true;

    static {
        try {
            f22681b = Boolean.parseBoolean(System.getProperty(f22680a, String.valueOf(f22681b)));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m24186a(FeatureContext featureContext) {
        if (!featureContext.getConfiguration().isRegistered(C7230b.class) && f22681b) {
            featureContext.register(C7230b.class);
        }
    }
}
