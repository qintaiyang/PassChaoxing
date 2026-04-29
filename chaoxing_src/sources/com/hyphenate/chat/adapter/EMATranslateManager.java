package com.hyphenate.chat.adapter;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMATranslateManager extends EMABase {
    public native EMATranslateResult nativeGetTranslationResultByMsgId(String str);

    public native List<EMATranslateResult> nativeLoadTranslateResults(int i11);

    public native boolean nativeRemoveAllTranslations();

    public native boolean nativeRemoveTranslationsByConversationId(String str);

    public native boolean nativeRemoveTranslationsByMsgId(List<String> list);

    public native boolean nativeUpdateTranslation(EMATranslateResult eMATranslateResult);

    public EMATranslateResult getTranslationResultByMsgId(String str) {
        return nativeGetTranslationResultByMsgId(str);
    }

    public List<EMATranslateResult> loadTranslateResults(int i11) {
        return nativeLoadTranslateResults(i11);
    }

    public boolean removeAllTranslations() {
        return nativeRemoveAllTranslations();
    }

    public boolean removeTranslationsByConversationId(String str) {
        return nativeRemoveTranslationsByConversationId(str);
    }

    public boolean removeTranslationsByMsgId(List<String> list) {
        return nativeRemoveTranslationsByMsgId(list);
    }

    public boolean updateTranslation(EMATranslateResult eMATranslateResult) {
        return nativeUpdateTranslation(eMATranslateResult);
    }
}
