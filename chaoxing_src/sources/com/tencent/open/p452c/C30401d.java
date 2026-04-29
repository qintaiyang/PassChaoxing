package com.tencent.open.p452c;

import android.content.Context;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.tencent.open.log.SLog;
import com.tencent.open.web.security.C30430a;
import com.tencent.open.web.security.SecureJsInterface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.c.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30401d extends C30399b {

    /* renamed from: a */
    public static boolean f115712a;

    /* renamed from: b */
    private KeyEvent f115713b;

    /* renamed from: c */
    private C30430a f115714c;

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int unicodeChar;
        SLog.m123114d("openSDK_LOG.SecureWebView", "-->dispatchKeyEvent, is device support: " + f115712a);
        if (!f115712a) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyCode == 66) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyCode == 67) {
            C30430a.f115838b = true;
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getUnicodeChar() == 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!SecureJsInterface.isPWDEdit || (((unicodeChar = keyEvent.getUnicodeChar()) < 33 || unicodeChar > 95) && (unicodeChar < 97 || unicodeChar > 125))) {
            return super.dispatchKeyEvent(keyEvent);
        }
        KeyEvent keyEvent2 = new KeyEvent(0, 17);
        this.f115713b = keyEvent2;
        return super.dispatchKeyEvent(keyEvent2);
    }

    @Override // android.webkit.WebView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        SLog.m123118i("openSDK_LOG.SecureWebView", "-->create input connection, is edit: " + SecureJsInterface.isPWDEdit);
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        SLog.m123122v("openSDK_LOG.SecureWebView", "-->onCreateInputConnection, inputConn is " + inputConnectionOnCreateInputConnection);
        if (inputConnectionOnCreateInputConnection == null) {
            f115712a = false;
            return inputConnectionOnCreateInputConnection;
        }
        f115712a = true;
        C30430a c30430a = new C30430a(super.onCreateInputConnection(editorInfo), false);
        this.f115714c = c30430a;
        return c30430a;
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        int unicodeChar;
        SLog.m123114d("openSDK_LOG.SecureWebView", "-->onKeyDown, is device support: " + f115712a);
        if (!f115712a) {
            return super.onKeyDown(i11, keyEvent);
        }
        if (keyEvent.getAction() != 0) {
            return super.onKeyDown(i11, keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4) {
            return super.onKeyDown(i11, keyEvent);
        }
        if (keyCode == 66) {
            return super.onKeyDown(i11, keyEvent);
        }
        if (keyCode == 67) {
            C30430a.f115838b = true;
            return super.onKeyDown(i11, keyEvent);
        }
        if (keyEvent.getUnicodeChar() == 0) {
            return super.onKeyDown(i11, keyEvent);
        }
        if (!SecureJsInterface.isPWDEdit || (((unicodeChar = keyEvent.getUnicodeChar()) < 33 || unicodeChar > 95) && (unicodeChar < 97 || unicodeChar > 125))) {
            return super.onKeyDown(i11, keyEvent);
        }
        KeyEvent keyEvent2 = new KeyEvent(0, 17);
        this.f115713b = keyEvent2;
        return super.onKeyDown(keyEvent2.getKeyCode(), this.f115713b);
    }

    public C30401d(Context context) {
        super(context);
    }
}
