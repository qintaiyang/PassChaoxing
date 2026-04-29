package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMATranslateResult;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMTranslationResult extends EMBase<EMATranslateResult> {
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.EMATranslateResult] */
    public EMTranslationResult(String str) {
        this.emaObject = new EMATranslateResult(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String conversationId() {
        return ((EMATranslateResult) this.emaObject).conversationId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String msgId() {
        return ((EMATranslateResult) this.emaObject).msgId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setConversationId(String str) {
        ((EMATranslateResult) this.emaObject).setConversationId(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setShowTranslation(boolean z11) {
        ((EMATranslateResult) this.emaObject).setShowTranslation(z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTranslateCount(int i11) {
        ((EMATranslateResult) this.emaObject).setTranslateTime(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTranslatedText(String str) {
        ((EMATranslateResult) this.emaObject).setTranslations(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean showTranslation() {
        return ((EMATranslateResult) this.emaObject).showTranslation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int translateCount() {
        return ((EMATranslateResult) this.emaObject).translateTime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String translatedText() {
        return ((EMATranslateResult) this.emaObject).translations();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMTranslationResult(EMATranslateResult eMATranslateResult) {
        this.emaObject = eMATranslateResult;
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }
}
