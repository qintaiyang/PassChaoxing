package p348t0;

import java.util.Map;
import javax.ws.rs.RuntimeType;
import javax.ws.rs.core.Configuration;
import javax.ws.rs.core.Feature;
import javax.ws.rs.core.FeatureContext;
import javax.ws.rs.ext.MessageBodyReader;
import javax.ws.rs.ext.MessageBodyWriter;
import org.glassfish.jersey.CommonProperties;
import org.glassfish.jersey.internal.util.PropertiesHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7230b implements Feature {

    /* renamed from: a */
    public static final String f22682a = C7230b.class.getSimpleName();

    /* renamed from: a */
    public boolean m24187a(FeatureContext featureContext) {
        Configuration configuration;
        Map properties;
        RuntimeType runtimeType;
        String str;
        try {
            configuration = featureContext.getConfiguration();
            properties = configuration.getProperties();
            runtimeType = configuration.getRuntimeType();
            str = f22682a;
        } catch (NoSuchMethodError unused) {
        }
        if (!str.equalsIgnoreCase((String) CommonProperties.getValue(properties, runtimeType, "jersey.config.jsonFeature", str, String.class))) {
            return false;
        }
        featureContext.property(PropertiesHelper.getPropertyNameForRuntime("jersey.config.jsonFeature", configuration.getRuntimeType()), str);
        if (!configuration.isRegistered(C7231c.class)) {
            featureContext.register(C7231c.class, new Class[]{MessageBodyReader.class, MessageBodyWriter.class});
        }
        return true;
    }
}
