package p952t0;

import com.rongkecloud.sdkbase.ResponseCode;
import javax.annotation.Priority;
import javax.ws.rs.core.FeatureContext;
import org.glassfish.jersey.internal.spi.AutoDiscoverable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Priority(ResponseCode.BANNED_USER)
/* renamed from: t0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40113a implements AutoDiscoverable {

    /* renamed from: a */
    public static final String f146210a = "fastjson.auto.discoverable";

    /* renamed from: b */
    public static volatile boolean f146211b = true;

    static {
        try {
            f146211b = Boolean.parseBoolean(System.getProperty(f146210a, String.valueOf(f146211b)));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m163069a(FeatureContext featureContext) {
        if (!featureContext.getConfiguration().isRegistered(C40114b.class) && f146211b) {
            featureContext.register(C40114b.class);
        }
    }
}
