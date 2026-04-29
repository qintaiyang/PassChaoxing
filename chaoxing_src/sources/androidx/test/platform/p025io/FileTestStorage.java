package androidx.test.platform.p025io;

import android.os.Bundle;
import android.util.Log;
import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.platform.app.InstrumentationRegistry;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@ExperimentalTestApi
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class FileTestStorage implements PlatformTestStorage {
    private static final String TAG = "FileTestStorage";
    private final OutputDirCalculator outputDirCalculator = new OutputDirCalculator();

    @Override // androidx.test.platform.p025io.PlatformTestStorage
    public OutputStream openOutputFile(String pathname) throws IOException {
        File file = new File(pathname);
        if (!file.isAbsolute()) {
            file = new File(this.outputDirCalculator.getOutputDir(), pathname);
        }
        return new FileOutputStream(file);
    }

    @Override // androidx.test.platform.p025io.PlatformTestStorage
    public void addOutputProperties(Map<String, Serializable> properties) {
        Log.w(TAG, "Output properties is not supported.");
    }

    @Override // androidx.test.platform.p025io.PlatformTestStorage
    public Map<String, String> getInputArgs() {
        HashMap map = new HashMap();
        Bundle arguments = InstrumentationRegistry.getArguments();
        for (String str : arguments.keySet()) {
            map.put(str, arguments.getString(str));
        }
        return map;
    }

    @Override // androidx.test.platform.p025io.PlatformTestStorage
    public Map<String, Serializable> getOutputProperties() {
        Log.w(TAG, "Output properties is not supported.");
        return Collections.EMPTY_MAP;
    }

    @Override // androidx.test.platform.p025io.PlatformTestStorage
    public InputStream openInputFile(String pathname) throws IOException {
        File file = new File(pathname);
        return file.isAbsolute() ? new FileInputStream(file) : InstrumentationRegistry.getInstrumentation().getContext().getAssets().open(pathname);
    }

    @Override // androidx.test.platform.p025io.PlatformTestStorage
    public String getInputArg(String argName) {
        return InstrumentationRegistry.getArguments().getString(argName);
    }

    @Override // androidx.test.platform.p025io.PlatformTestStorage
    public InputStream openInternalInputFile(String pathname) throws IOException {
        return openInputFile(pathname);
    }

    @Override // androidx.test.platform.p025io.PlatformTestStorage
    public OutputStream openInternalOutputFile(String pathname) throws IOException {
        return openOutputFile(pathname);
    }

    @Override // androidx.test.platform.p025io.PlatformTestStorage
    public OutputStream openOutputFile(String pathname, boolean append) throws IOException {
        File file = new File(pathname);
        if (!file.isAbsolute()) {
            file = new File(this.outputDirCalculator.getOutputDir(), pathname);
        }
        return new FileOutputStream(file, append);
    }
}
