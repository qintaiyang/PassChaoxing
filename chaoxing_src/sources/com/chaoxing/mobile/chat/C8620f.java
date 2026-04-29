package com.chaoxing.mobile.chat;

import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8620f extends InputConnectionWrapper {

    /* renamed from: a */
    public a f28193a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.f$a */
    public interface a {
        /* renamed from: a */
        boolean mo32539a();
    }

    /* renamed from: a */
    public void m32538a(a backspaceListener) {
        this.f28193a = backspaceListener;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int beforeLength, int afterLength) {
        a aVar = this.f28193a;
        if (aVar != null && beforeLength == 1 && afterLength == 0 && aVar.mo32539a()) {
            return true;
        }
        return super.deleteSurroundingText(beforeLength, afterLength);
    }

    public C8620f(InputConnection target, boolean mutable) {
        super(target, mutable);
    }
}
