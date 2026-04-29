package androidx.test.internal.runner.coverage;

import android.app.Instrumentation;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.test.platform.p025io.PlatformTestStorage;
import androidx.test.services.storage.TestStorage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class InstrumentationCoverageReporter {
    private static final String DEFAULT_COVERAGE_FILE_NAME = "coverage.ec";
    private static final String EMMA_RUNTIME_CLASS = "com.vladium.emma.rt.RT";
    private static final String TAG = "InstrumentationCoverageReporter";
    private final Instrumentation instrumentation;
    private final PlatformTestStorage testStorage;

    private void reportEmmaError(PrintStream writer, Exception e11) {
        reportEmmaError(writer, "", e11);
    }

    private String dumpCoverageToFile(String coverageFilePath, PrintStream instrumentationResultWriter) {
        if (coverageFilePath == null) {
            Log.d(TAG, "No coverage file path was specified. Dumps to the default file path.");
            coverageFilePath = this.instrumentation.getTargetContext().getFilesDir().getAbsolutePath() + File.separator + DEFAULT_COVERAGE_FILE_NAME;
        }
        if (!generateCoverageInternal(coverageFilePath, instrumentationResultWriter)) {
            Log.w(TAG, "Failed to generate the coverage data file. Please refer to the instrumentation result for more info.");
        }
        return coverageFilePath;
    }

    private String dumpCoverageToTestStorage(String coverageFilePath, PrintStream instrumentationResultWriter) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (coverageFilePath == null) {
            Log.d(TAG, "No coverage file path was specified. Dumps to the default coverage file using test storage.");
            coverageFilePath = DEFAULT_COVERAGE_FILE_NAME;
        }
        String str = this.instrumentation.getTargetContext().getFilesDir().getAbsolutePath() + File.separator + DEFAULT_COVERAGE_FILE_NAME;
        if (!generateCoverageInternal(str, instrumentationResultWriter)) {
            Log.w(TAG, "Failed to generate the coverage data file. Please refer to the instrumentation result for more info.");
        }
        try {
            Log.d(TAG, "Test service is available. Moving the coverage data file to be managed by the storage service.");
            moveFileToTestStorage(str, coverageFilePath);
            return coverageFilePath;
        } catch (IOException e11) {
            reportEmmaError(instrumentationResultWriter, e11);
            return null;
        }
    }

    private void moveFileToTestStorage(String srcFilePath, String destFilePath) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        File file = new File(srcFilePath);
        if (!file.exists()) {
            return;
        }
        String str = TAG;
        Log.d(str, String.format("Moving coverage file [%s] to the internal test storage [%s].", srcFilePath, destFilePath));
        OutputStream outputStreamOpenInternalOutputFile = this.testStorage.openInternalOutputFile(destFilePath);
        try {
            FileChannel channel = new FileInputStream(srcFilePath).getChannel();
            try {
                WritableByteChannel writableByteChannelNewChannel = Channels.newChannel(outputStreamOpenInternalOutputFile);
                try {
                    channel.transferTo(0L, channel.size(), writableByteChannelNewChannel);
                    if (writableByteChannelNewChannel != null) {
                        writableByteChannelNewChannel.close();
                    }
                    channel.close();
                    if (outputStreamOpenInternalOutputFile != null) {
                        outputStreamOpenInternalOutputFile.close();
                    }
                    if (file.delete()) {
                        return;
                    }
                    Log.e(str, String.format("Failed to delete original coverage file [%s]", file.getAbsolutePath()));
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    private void reportEmmaError(PrintStream writer, String hint, Exception e11) {
        String str = "Failed to generate Emma/JaCoCo coverage. " + hint;
        Log.e(TAG, str, e11);
        writer.format("\nError: %s", str);
    }

    @VisibleForTesting
    public boolean generateCoverageInternal(String coverageFilePath, PrintStream instrumentationResultWriter) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls;
        File file = new File(coverageFilePath);
        try {
            try {
                try {
                    cls = Class.forName(EMMA_RUNTIME_CLASS, true, this.instrumentation.getTargetContext().getClassLoader());
                } catch (ClassNotFoundException e11) {
                    reportEmmaError(instrumentationResultWriter, "Is Emma/JaCoCo jar on classpath?", e11);
                    return false;
                }
            } catch (ClassNotFoundException unused) {
                cls = Class.forName(EMMA_RUNTIME_CLASS, true, this.instrumentation.getContext().getClassLoader());
                Log.w(TAG, "Generating coverage for alternate test context.");
                instrumentationResultWriter.format("\nWarning: %s", "Generating coverage for alternate test context.");
            }
            Class<?> cls2 = Boolean.TYPE;
            Method method = cls.getMethod("dumpCoverageData", file.getClass(), cls2, cls2);
            Boolean bool = Boolean.FALSE;
            method.invoke(null, file, bool, bool);
            return true;
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException e12) {
            reportEmmaError(instrumentationResultWriter, e12);
            return false;
        }
    }

    public String generateCoverageReport(@Nullable String coverageFilePath, PrintStream instrumentationResultWriter) {
        String strDumpCoverageToTestStorage = this.testStorage instanceof TestStorage ? dumpCoverageToTestStorage(coverageFilePath, instrumentationResultWriter) : dumpCoverageToFile(coverageFilePath, instrumentationResultWriter);
        Log.d(TAG, "Coverage file was generated to " + strDumpCoverageToTestStorage);
        instrumentationResultWriter.format("\nGenerated code coverage data to %s", strDumpCoverageToTestStorage);
        return strDumpCoverageToTestStorage;
    }

    public InstrumentationCoverageReporter(Instrumentation instrumentation, PlatformTestStorage testStorage) {
        this.instrumentation = instrumentation;
        this.testStorage = testStorage;
    }
}
