package com.panoramagl.transitions;

import com.panoramagl.listeners.PLListenerManagerBase;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLTransitionListenerManager extends PLListenerManagerBase<PLTransitionListener> implements PLITransitionListenerManager {
    @Override // com.panoramagl.listeners.PLRemovableListener
    public boolean isRemovableListener() {
        return false;
    }

    @Override // com.panoramagl.transitions.PLTransitionListener
    public void didBeginTransition(PLITransition pLITransition) {
        List<PLTransitionListener> listeners = getListeners();
        int size = listeners.size();
        for (int i11 = 0; i11 < size; i11++) {
            listeners.get(i11).didBeginTransition(pLITransition);
        }
    }

    @Override // com.panoramagl.transitions.PLTransitionListener
    public void didEndTransition(PLITransition pLITransition) {
        List<PLTransitionListener> listeners = getListeners();
        int size = listeners.size();
        int i11 = 0;
        while (i11 < size) {
            PLTransitionListener pLTransitionListener = listeners.get(i11);
            pLTransitionListener.didEndTransition(pLITransition);
            if (pLTransitionListener.isRemovableListener()) {
                remove(pLTransitionListener);
                size--;
                i11--;
            }
            i11++;
        }
    }

    @Override // com.panoramagl.transitions.PLTransitionListener
    public void didProcessTransition(PLITransition pLITransition, int i11) {
        List<PLTransitionListener> listeners = getListeners();
        int size = listeners.size();
        for (int i12 = 0; i12 < size; i12++) {
            listeners.get(i12).didProcessTransition(pLITransition, i11);
        }
    }

    @Override // com.panoramagl.transitions.PLTransitionListener
    public void didStopTransition(PLITransition pLITransition, int i11) {
        List<PLTransitionListener> listeners = getListeners();
        int size = listeners.size();
        int i12 = 0;
        while (i12 < size) {
            PLTransitionListener pLTransitionListener = listeners.get(i12);
            pLTransitionListener.didStopTransition(pLITransition, i11);
            if (pLTransitionListener.isRemovableListener()) {
                remove(pLTransitionListener);
                size--;
                i12--;
            }
            i12++;
        }
    }
}
