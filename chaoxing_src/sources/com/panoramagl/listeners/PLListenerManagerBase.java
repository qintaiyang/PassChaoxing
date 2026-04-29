package com.panoramagl.listeners;

import com.panoramagl.PLObjectBase;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLListenerManagerBase<T> extends PLObjectBase implements PLIListenerManager<T> {
    private List<T> mListeners;

    @Override // com.panoramagl.listeners.PLIListenerManager
    public boolean add(T t11) {
        if (t11 == null) {
            return false;
        }
        synchronized (this.mListeners) {
            this.mListeners.add(t11);
        }
        return true;
    }

    public void finalize() throws Throwable {
        this.mListeners.clear();
        this.mListeners = null;
        super.finalize();
    }

    public List<T> getListeners() {
        return this.mListeners;
    }

    @Override // com.panoramagl.PLObjectBase
    public void initializeValues() {
        this.mListeners = new ArrayList(3);
    }

    @Override // com.panoramagl.listeners.PLIListenerManager
    public boolean insert(T t11, int i11) {
        if (t11 == null || i11 < 0 || i11 > this.mListeners.size()) {
            return false;
        }
        this.mListeners.add(i11, t11);
        return true;
    }

    @Override // com.panoramagl.listeners.PLIListenerManager
    public int length() {
        return this.mListeners.size();
    }

    @Override // com.panoramagl.listeners.PLIListenerManager
    public boolean remove(T t11) {
        if (t11 == null || !this.mListeners.contains(t11)) {
            return false;
        }
        synchronized (this.mListeners) {
            this.mListeners.remove(t11);
        }
        return true;
    }

    @Override // com.panoramagl.listeners.PLIListenerManager
    public boolean removeAll() {
        if (this.mListeners.size() <= 0) {
            return false;
        }
        synchronized (this.mListeners) {
            this.mListeners.clear();
        }
        return true;
    }
}
