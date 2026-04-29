package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ImInviteCodeInfo;
import com.chaoxing.mobile.chat.widget.DialogC10223k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.widget.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DialogC10230n0 extends DialogC10223k {

    /* renamed from: i */
    public TextView f34643i;

    @Override // com.chaoxing.mobile.chat.widget.DialogC10223k
    @LayoutRes
    /* renamed from: k */
    public int mo39057k() {
        return C8207R.layout.dialog_group_chat_qrcode_view;
    }

    public DialogC10230n0(Context context) {
        super(context);
    }

    @Override // com.chaoxing.mobile.chat.widget.DialogC10223k
    /* renamed from: l */
    public void mo39058l(ImInviteCodeInfo imInviteCodeInfo, DialogC10223k.e listener) {
        super.mo39058l(imInviteCodeInfo, listener);
        if (imInviteCodeInfo != null) {
            this.f34643i.setText(imInviteCodeInfo.getExpireTimeText());
        }
    }

    @Override // com.chaoxing.mobile.chat.widget.DialogC10223k
    /* renamed from: n */
    public void mo39060n() {
        super.mo39060n();
        this.f34643i = (TextView) findViewById(C8207R.id.tvQRCodeInstructions);
    }
}
