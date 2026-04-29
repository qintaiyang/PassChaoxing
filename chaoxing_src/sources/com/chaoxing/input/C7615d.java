package com.chaoxing.input;

import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.input.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7615d extends InputConnectionWrapper {

    /* renamed from: a */
    public a f24574a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.d$a */
    public interface a {
        /* renamed from: a */
        boolean mo28646a();
    }

    /* renamed from: a */
    public void m28649a(a aVar) {
        this.f24574a = aVar;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i11, int i12) {
        a aVar = this.f24574a;
        if (aVar != null && i11 == 1 && i12 == 0 && aVar.mo28646a()) {
            return true;
        }
        return super.deleteSurroundingText(i11, i12);
    }

    public C7615d(InputConnection inputConnection, boolean z11) {
        super(inputConnection, z11);
    }
}
