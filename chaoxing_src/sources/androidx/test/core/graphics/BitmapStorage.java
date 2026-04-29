package androidx.test.core.graphics;

import android.graphics.Bitmap;
import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.platform.p025io.PlatformTestStorage;
import androidx.test.services.storage.TestStorage;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.p721io.C35493b;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "BitmapStorage")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class BitmapStorage {
    @ExperimentalTestApi
    public static final void writeToTestStorage(@NotNull Bitmap $this$writeToTestStorage, @NotNull String name) throws IOException {
        C35645f0.m144276p($this$writeToTestStorage, "<this>");
        C35645f0.m144276p(name, "name");
        writeToTestStorage($this$writeToTestStorage, new TestStorage(), name);
    }

    @ExperimentalTestApi
    public static final void writeToTestStorage(@NotNull Bitmap $this$writeToTestStorage, @NotNull PlatformTestStorage testStorage, @NotNull String name) throws IOException {
        C35645f0.m144276p($this$writeToTestStorage, "<this>");
        C35645f0.m144276p(testStorage, "testStorage");
        C35645f0.m144276p(name, "name");
        OutputStream outputStreamOpenOutputFile = testStorage.openOutputFile(name + ".png");
        try {
            if (!$this$writeToTestStorage.compress(Bitmap.CompressFormat.PNG, 0, outputStreamOpenOutputFile)) {
                throw new IOException("Failed to compress bitmap");
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35493b.m143717a(outputStreamOpenOutputFile, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C35493b.m143717a(outputStreamOpenOutputFile, th2);
                throw th3;
            }
        }
    }
}
