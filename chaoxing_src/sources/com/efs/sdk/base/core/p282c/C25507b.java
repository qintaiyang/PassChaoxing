package com.efs.sdk.base.core.p282c;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.secure.C25546a;
import com.efs.sdk.base.processor.action.ILogEncryptAction;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25507b implements ILogEncryptAction {
    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final int getDeVal() {
        return 2;
    }

    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final byte[] decrypt(String str, byte[] bArr) {
        try {
            return C25546a.m104402a(bArr, str);
        } catch (Exception e11) {
            Log.m104356e("efs.base", "aes decrypt error", e11);
            return null;
        }
    }

    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final byte[] encrypt(String str, byte[] bArr) {
        try {
            return C25546a.m104404b(bArr, str);
        } catch (Exception e11) {
            Log.m104356e("efs.base", "aes encrypt error", e11);
            return null;
        }
    }
}
