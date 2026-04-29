package com.hyphenate.chat;

import android.os.Parcelable;
import com.hyphenate.chat.adapter.message.EMAMessageBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class EMMessageBody extends EMBase<EMAMessageBody> implements Parcelable {
    /* JADX WARN: Multi-variable type inference failed */
    public int operationCount() {
        T t11 = this.emaObject;
        if (t11 != 0) {
            return ((EMAMessageBody) t11).operationCount();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long operationTime() {
        T t11 = this.emaObject;
        if (t11 != 0) {
            return ((EMAMessageBody) t11).operationTime();
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String operatorId() {
        T t11 = this.emaObject;
        return t11 != 0 ? ((EMAMessageBody) t11).operatorId() : "";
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
