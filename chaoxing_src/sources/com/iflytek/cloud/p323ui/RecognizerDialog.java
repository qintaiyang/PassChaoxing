package com.iflytek.cloud.p323ui;

import android.content.Context;
import com.iflytek.cloud.InitListener;
import com.iflytek.cloud.resource.Resource;
import java.util.Locale;
import p000a.z986z;
import x102x.z895z;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RecognizerDialog extends z986z {
    public void setListener(RecognizerDialogListener recognizerDialogListener) {
        ((z895z) this.f15a).setResultListener(recognizerDialogListener);
    }

    public void setParameter(String str, String str2) {
        ((z895z) this.f15a).m167070j(str, str2);
    }

    public RecognizerDialog(Context context, InitListener initListener) {
        super(context);
        this.f15a = new z895z(context, initListener);
    }

    @Override // p000a.z986z, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    public void setUILanguage(Locale locale) {
        Resource.setUILanguage(locale);
    }

    @Override // p000a.z986z, android.app.Dialog
    public void show() {
        super.show();
    }
}
