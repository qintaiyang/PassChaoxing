package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMAMessageReaction;
import com.hyphenate.chat.adapter.EMAMessageReactionChange;
import com.hyphenate.chat.adapter.EMAMessageReactionOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMMessageReactionChange extends EMBase<EMAMessageReactionChange> {
    /* JADX WARN: Multi-variable type inference failed */
    public String getMessageId() {
        return ((EMAMessageReactionChange) this.emaObject).getMessageId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<EMMessageReaction> getMessageReactionList() {
        List<EMAMessageReaction> messageReactionList = ((EMAMessageReactionChange) this.emaObject).getMessageReactionList();
        ArrayList arrayList = new ArrayList(messageReactionList.size());
        Iterator<EMAMessageReaction> it = messageReactionList.iterator();
        while (it.hasNext()) {
            arrayList.add(new EMMessageReaction(it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<EMMessageReactionOperation> getOperations() {
        List<EMAMessageReactionOperation> operations = ((EMAMessageReactionChange) this.emaObject).getOperations();
        ArrayList arrayList = new ArrayList();
        if (operations != null && !operations.isEmpty()) {
            for (int i11 = 0; i11 < operations.size(); i11++) {
                arrayList.add(new EMMessageReactionOperation(operations.get(i11)));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMMessageReactionChange(EMAMessageReactionChange eMAMessageReactionChange) {
        this.emaObject = eMAMessageReactionChange;
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getConversionID() {
        if (EMClient.getInstance().getCurrentUser().equals(((EMAMessageReactionChange) this.emaObject).getTo())) {
            return ((EMAMessageReactionChange) this.emaObject).getFrom();
        }
        return ((EMAMessageReactionChange) this.emaObject).getTo();
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }
}
