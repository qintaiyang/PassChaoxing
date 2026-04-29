package androidx.recyclerview.selection;

import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.recyclerview.selection.SelectionTracker;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class ResetManager<K> {
    private static final String TAG = "ResetManager";
    private final List<Resettable> mResetHandlers = new ArrayList();
    private final RecyclerView.OnItemTouchListener mInputListener = new RecyclerView.OnItemTouchListener() { // from class: androidx.recyclerview.selection.ResetManager.1
        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public boolean onInterceptTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            if (MotionEvents.isActionCancel(motionEvent)) {
                ResetManager.this.callResetHandlers();
                return false;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onRequestDisallowInterceptTouchEvent(boolean z11) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        }
    };
    private final SelectionTracker.SelectionObserver<K> mSelectionObserver = new SelectionTracker.SelectionObserver<K>() { // from class: androidx.recyclerview.selection.ResetManager.2
        @Override // androidx.recyclerview.selection.SelectionTracker.SelectionObserver
        public void onSelectionCleared() {
            ResetManager.this.callResetHandlers();
        }
    };

    public void addResetHandler(@NonNull Resettable resettable) {
        this.mResetHandlers.add(resettable);
    }

    public void callResetHandlers() {
        for (Resettable resettable : this.mResetHandlers) {
            if (resettable.isResetRequired()) {
                resettable.reset();
            }
        }
    }

    public RecyclerView.OnItemTouchListener getInputListener() {
        return this.mInputListener;
    }

    public SelectionTracker.SelectionObserver<K> getSelectionObserver() {
        return this.mSelectionObserver;
    }
}
