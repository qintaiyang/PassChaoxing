package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.ConversationAdapter;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.e2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9878e2 extends ConversationAdapter {
    public C9878e2(Context context, List<ConversationInfo> list_conversation) {
        super(context, list_conversation);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = super.getView(position, convertView, parent);
        ((ConversationAdapter.C9214h) view.getTag()).f30950x.setVisibility(0);
        return view;
    }
}
