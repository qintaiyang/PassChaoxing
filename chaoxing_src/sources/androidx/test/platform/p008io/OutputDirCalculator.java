package androidx.test.platform.p008io;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import androidx.annotation.RestrictTo;
import androidx.test.platform.app.InstrumentationRegistry;
import java.io.File;
import kotlin.f0;
import kotlin.h0;
import org.jetbrains.annotations.NotNull;
import q50.a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class OutputDirCalculator {

    @NotNull
    private final f0 outputDir$delegate = h0.c(new a<File>() { // from class: androidx.test.platform.io.OutputDirCalculator$outputDir$2
        @NotNull
        /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final File m26725invoke() {
            return this.this$0.calculateOutputDir();
        }

        {
            super(0);
        }
    });

    @NotNull
    public final File getOutputDir() {
        return (File) this.outputDir$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File calculateOutputDir() {
        Context targetContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        String string = InstrumentationRegistry.getArguments().getString("additionalTestOutputDir");
        if (string != null) {
            return new File(string);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            File[] externalMediaDirs = targetContext.getExternalMediaDirs();
            kotlin.jvm.internal.f0.o(externalMediaDirs, "context.externalMediaDirs");
            for (File file : externalMediaDirs) {
                if (kotlin.jvm.internal.f0.g(Environment.getExternalStorageState(file), "mounted")) {
                    kotlin.jvm.internal.f0.o(file, "mediaDir");
                    return file;
                }
            }
        }
        if (targetContext.getExternalCacheDir() != null) {
            File externalCacheDir = targetContext.getExternalCacheDir();
            kotlin.jvm.internal.f0.m(externalCacheDir);
            return externalCacheDir;
        }
        File cacheDir = targetContext.getCacheDir();
        kotlin.jvm.internal.f0.o(cacheDir, "context.cacheDir");
        return cacheDir;
    }
}
