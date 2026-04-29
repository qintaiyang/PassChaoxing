package androidx.test.platform.p025io;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import androidx.annotation.RestrictTo;
import androidx.test.platform.app.InstrumentationRegistry;
import java.io.File;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class OutputDirCalculator {

    @NotNull
    private final InterfaceC35477f0 outputDir$delegate = C35485h0.m143661c(new InterfaceC39199a<File>() { // from class: androidx.test.platform.io.OutputDirCalculator$outputDir$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final File invoke() {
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
            C35645f0.m144275o(externalMediaDirs, "context.externalMediaDirs");
            for (File mediaDir : externalMediaDirs) {
                if (C35645f0.m144267g(Environment.getExternalStorageState(mediaDir), "mounted")) {
                    C35645f0.m144275o(mediaDir, "mediaDir");
                    return mediaDir;
                }
            }
        }
        if (targetContext.getExternalCacheDir() != null) {
            File externalCacheDir = targetContext.getExternalCacheDir();
            C35645f0.m144273m(externalCacheDir);
            return externalCacheDir;
        }
        File cacheDir = targetContext.getCacheDir();
        C35645f0.m144275o(cacheDir, "context.cacheDir");
        return cacheDir;
    }
}
