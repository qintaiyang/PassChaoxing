package com.chaoxing.libspeechrecognizer;

import android.content.Context;
import com.chaoxing.libspeechrecognizer.widget.DialogC8195a;
import com.chaoxing.libspeechrecognizer.widget.RecordPanelView;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libspeechrecognizer.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8185i {
    /* renamed from: a */
    public static DialogC8195a m31384a(Context context, File file, long j11, InterfaceC8181e interfaceC8181e) {
        DialogC8195a dialogC8195a = new DialogC8195a(context);
        RecordPanelView recordPanelViewM31442d = dialogC8195a.m31442d();
        recordPanelViewM31442d.setAudioRecordFile(file);
        recordPanelViewM31442d.setMaxRecrodTime(j11);
        dialogC8195a.m31443e(interfaceC8181e);
        dialogC8195a.show();
        return dialogC8195a;
    }
}
