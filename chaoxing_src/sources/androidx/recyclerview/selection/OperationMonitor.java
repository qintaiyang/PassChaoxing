package androidx.recyclerview.selection;

import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class OperationMonitor {
    private static final String TAG = "OperationMonitor";
    private final List<OnChangeListener> mListeners = new ArrayList();
    private final Resettable mResettable = new Resettable() { // from class: androidx.recyclerview.selection.OperationMonitor.1
        @Override // androidx.recyclerview.selection.Resettable
        public boolean isResetRequired() {
            return OperationMonitor.this.isResetRequired();
        }

        @Override // androidx.recyclerview.selection.Resettable
        public void reset() {
            OperationMonitor.this.reset();
        }
    };
    private int mNumOps = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnChangeListener {
        void onChanged();
    }

    public void checkStarted(boolean z11) {
        if (z11) {
            Preconditions.checkState(this.mNumOps > 0);
        } else {
            Preconditions.checkState(this.mNumOps == 0);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public synchronized boolean isResetRequired() {
        return isStarted();
    }

    public synchronized boolean isStarted() {
        return this.mNumOps > 0;
    }

    @MainThread
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public synchronized void reset() {
        try {
            if (this.mNumOps > 0) {
                Log.w(TAG, "Resetting OperationMonitor with " + this.mNumOps + " active operations.");
            }
            this.mNumOps = 0;
            notifyStateChanged();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @MainThread
    public synchronized void start() {
        int i11 = this.mNumOps + 1;
        this.mNumOps = i11;
        if (i11 == 1) {
            notifyStateChanged();
        }
    }

    @MainThread
    public synchronized void stop() {
        int i11 = this.mNumOps;
        if (i11 == 0) {
            return;
        }
        int i12 = i11 - 1;
        this.mNumOps = i12;
        if (i12 == 0) {
            notifyStateChanged();
        }
    }

    private void notifyStateChanged() {
        Iterator<OnChangeListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().onChanged();
        }
    }

    public void addListener(@NonNull OnChangeListener onChangeListener) {
        Preconditions.checkArgument(onChangeListener != null);
        this.mListeners.add(onChangeListener);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Resettable asResettable() {
        return this.mResettable;
    }

    public void removeListener(@NonNull OnChangeListener onChangeListener) {
        Preconditions.checkArgument(onChangeListener != null);
        this.mListeners.remove(onChangeListener);
    }
}
