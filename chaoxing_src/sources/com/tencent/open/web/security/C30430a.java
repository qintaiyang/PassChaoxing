package com.tencent.open.web.security;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.tencent.open.log.SLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.web.security.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30430a extends InputConnectionWrapper {

    /* renamed from: a */
    public static String f115837a;

    /* renamed from: b */
    public static boolean f115838b;

    /* renamed from: c */
    public static boolean f115839c;

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i11) {
        f115839c = true;
        f115837a = charSequence.toString();
        SLog.m123122v("openSDK_LOG.CaptureInputConnection", "-->commitText: " + charSequence.toString());
        return super.commitText(charSequence, i11);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i11) {
        f115839c = true;
        f115837a = charSequence.toString();
        SLog.m123122v("openSDK_LOG.CaptureInputConnection", "-->setComposingText: " + charSequence.toString());
        return super.setComposingText(charSequence, i11);
    }

    public C30430a(InputConnection inputConnection, boolean z11) {
        super(inputConnection, z11);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            SLog.m123118i("openSDK_LOG.CaptureInputConnection", "sendKeyEvent");
            f115837a = String.valueOf((char) keyEvent.getUnicodeChar());
            f115839c = true;
            SLog.m123114d("openSDK_LOG.CaptureInputConnection", "s: " + f115837a);
        }
        SLog.m123114d("openSDK_LOG.CaptureInputConnection", "-->sendKeyEvent: " + f115837a);
        return super.sendKeyEvent(keyEvent);
    }
}
