package androidx.test.platform.p025io;

import androidx.test.annotation.ExperimentalTestApi;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@ExperimentalTestApi
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface PlatformTestStorage {
    void addOutputProperties(Map<String, Serializable> properties);

    String getInputArg(String argName);

    Map<String, String> getInputArgs();

    Map<String, Serializable> getOutputProperties();

    InputStream openInputFile(String pathname) throws IOException;

    InputStream openInternalInputFile(String pathname) throws IOException;

    OutputStream openInternalOutputFile(String pathname) throws IOException;

    OutputStream openOutputFile(String pathname) throws IOException;

    OutputStream openOutputFile(String pathname, boolean append) throws IOException;
}
