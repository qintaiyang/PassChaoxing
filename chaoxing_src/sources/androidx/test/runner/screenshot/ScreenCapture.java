package androidx.test.runner.screenshot;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.test.internal.util.Checks;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ScreenCapture {
    private static final Bitmap.CompressFormat DEFAULT_FORMAT = Bitmap.CompressFormat.PNG;
    private final Bitmap bitmap;
    private ScreenCaptureProcessor defaultProcessor;
    private String filename;
    private Bitmap.CompressFormat format;
    private Set<ScreenCaptureProcessor> processorSet;

    public ScreenCapture(Bitmap bitmap) {
        this.defaultProcessor = new BasicScreenCaptureProcessor();
        this.processorSet = new HashSet();
        this.bitmap = bitmap;
        this.format = DEFAULT_FORMAT;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof ScreenCapture)) {
            return false;
        }
        ScreenCapture screenCapture = (ScreenCapture) obj;
        boolean zSameAs = this.bitmap == null ? screenCapture.getBitmap() == null : getBitmap().sameAs(screenCapture.getBitmap());
        String str = this.filename;
        boolean zEquals = str == null ? screenCapture.getName() == null : str.equals(screenCapture.getName());
        Bitmap.CompressFormat compressFormat = this.format;
        return zSameAs && zEquals && (compressFormat == null ? screenCapture.getFormat() == null : compressFormat.equals(screenCapture.getFormat())) && this.processorSet.containsAll(screenCapture.getProcessors()) && screenCapture.getProcessors().containsAll(this.processorSet);
    }

    public void process() throws IOException {
        process(this.processorSet);
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public Bitmap.CompressFormat getFormat() {
        return this.format;
    }

    public String getName() {
        return this.filename;
    }

    public Set<ScreenCaptureProcessor> getProcessors() {
        return this.processorSet;
    }

    public int hashCode() {
        Bitmap bitmap = this.bitmap;
        int iHashCode = bitmap != null ? bitmap.hashCode() + 37 : 1;
        Bitmap.CompressFormat compressFormat = this.format;
        if (compressFormat != null) {
            iHashCode = (iHashCode * 37) + compressFormat.hashCode();
        }
        String str = this.filename;
        if (str != null) {
            iHashCode = (iHashCode * 37) + str.hashCode();
        }
        return !this.processorSet.isEmpty() ? (iHashCode * 37) + this.processorSet.hashCode() : iHashCode;
    }

    public void process(@NonNull Set<ScreenCaptureProcessor> processorSet) throws IOException {
        Checks.checkNotNull(processorSet);
        if (processorSet.isEmpty()) {
            this.defaultProcessor.process(this);
            return;
        }
        Iterator<ScreenCaptureProcessor> it = processorSet.iterator();
        while (it.hasNext()) {
            it.next().process(this);
        }
    }

    public ScreenCapture setFormat(Bitmap.CompressFormat format) {
        this.format = format;
        return this;
    }

    public ScreenCapture setName(String filename) {
        this.filename = filename;
        return this;
    }

    public ScreenCapture setProcessors(@NonNull Set<ScreenCaptureProcessor> processorSet) {
        this.processorSet = (Set) Checks.checkNotNull(processorSet);
        return this;
    }

    public ScreenCapture(Bitmap bitmap, ScreenCaptureProcessor defaultProcessor) {
        this.defaultProcessor = new BasicScreenCaptureProcessor();
        this.processorSet = new HashSet();
        this.bitmap = bitmap;
        this.format = DEFAULT_FORMAT;
        this.defaultProcessor = defaultProcessor;
    }
}
