package com.hyphenate.chat.adapter;

import com.hyphenate.chat.EMCursorResult;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAReactionManager extends EMABase {
    private final Set<EMAReactionManagerListener> mListeners = new HashSet();

    public native void nativeAddListener(EMAReactionManagerListener eMAReactionManagerListener);

    public native void nativeAddReaction(String str, String str2, EMAError eMAError);

    public native void nativeClearListeners();

    public native EMCursorResult<EMAMessageReaction> nativeGetReactionDetail(String str, String str2, String str3, int i11, EMAError eMAError);

    public native Map<String, List<EMAMessageReaction>> nativeGetReactionList(List<String> list, String str, String str2, EMAError eMAError);

    public native void nativeRemoveListener(EMAReactionManagerListener eMAReactionManagerListener);

    public native void nativeRemoveReaction(String str, String str2, EMAError eMAError);

    public void addListener(EMAReactionManagerListener eMAReactionManagerListener) {
        this.mListeners.add(eMAReactionManagerListener);
        nativeAddListener(eMAReactionManagerListener);
    }

    public void clearListeners() {
        this.mListeners.clear();
        nativeClearListeners();
    }

    public void removeListener(EMAReactionManagerListener eMAReactionManagerListener) {
        this.mListeners.remove(eMAReactionManagerListener);
        nativeRemoveListener(eMAReactionManagerListener);
    }

    public void addReaction(String str, String str2, EMAError eMAError) {
        nativeAddReaction(str, str2, eMAError);
    }

    public EMCursorResult<EMAMessageReaction> getReactionDetail(String str, String str2, String str3, int i11, EMAError eMAError) {
        return nativeGetReactionDetail(str, str2, str3, i11, eMAError);
    }

    public Map<String, List<EMAMessageReaction>> getReactionList(List<String> list, String str, String str2, EMAError eMAError) {
        return nativeGetReactionList(list, str, str2, eMAError);
    }

    public void removeReaction(String str, String str2, EMAError eMAError) {
        nativeRemoveReaction(str, str2, eMAError);
    }
}
