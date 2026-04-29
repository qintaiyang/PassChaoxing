package androidx.test.internal.runner.listener;

import android.app.Instrumentation;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.test.internal.runner.coverage.InstrumentationCoverageReporter;
import androidx.test.platform.p025io.PlatformTestStorage;
import androidx.test.platform.p025io.PlatformTestStorageRegistry;
import java.io.PrintStream;
import org.junit.runner.Result;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class CoverageListener extends InstrumentationRunListener {
    private static final String REPORT_KEY_COVERAGE_PATH = "coverageFilePath";
    private final String coverageFilePath;
    private InstrumentationCoverageReporter coverageReporter;
    private PlatformTestStorage runnerIO;

    public CoverageListener(@Nullable String customCoverageFilePath) {
        this(customCoverageFilePath, PlatformTestStorageRegistry.getInstance());
    }

    public CoverageListener(@Nullable String customCoverageFilePath, PlatformTestStorage runnerIO) {
        this.coverageFilePath = customCoverageFilePath;
        this.runnerIO = runnerIO;
    }

    @Override // androidx.test.internal.runner.listener.InstrumentationRunListener
    public void instrumentationRunFinished(PrintStream streamResult, Bundle resultBundle, Result junitResults) {
        resultBundle.putString(REPORT_KEY_COVERAGE_PATH, this.coverageReporter.generateCoverageReport(this.coverageFilePath, streamResult));
    }

    @Override // androidx.test.internal.runner.listener.InstrumentationRunListener
    public void setInstrumentation(Instrumentation instr) {
        super.setInstrumentation(instr);
        this.coverageReporter = new InstrumentationCoverageReporter(getInstrumentation(), this.runnerIO);
    }

    @VisibleForTesting
    public CoverageListener(@Nullable String customCoverageFilePath, InstrumentationCoverageReporter coverageReporter) {
        this.coverageFilePath = customCoverageFilePath;
        this.coverageReporter = coverageReporter;
    }
}
