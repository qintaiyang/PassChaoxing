package com.chaoxing.input;

import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.input.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7620i implements InterfaceC7613b {

    /* renamed from: a */
    public boolean f24579a;

    /* renamed from: b */
    public InterfaceC7614c f24580b;

    /* renamed from: d */
    public void m28657d() {
        InterfaceC7614c interfaceC7614c = this.f24580b;
        if (interfaceC7614c != null) {
            interfaceC7614c.mo28645a(CInput.m28633f().m28644e());
        }
    }

    @Override // com.chaoxing.input.InterfaceC7613b
    public InputConnection getInputConnection() {
        InterfaceC7614c interfaceC7614c = this.f24580b;
        if (interfaceC7614c != null) {
            return interfaceC7614c.getInputConnection();
        }
        return null;
    }

    @Override // com.chaoxing.input.InterfaceC7613b
    public boolean isActive() {
        return this.f24579a;
    }

    public C7620i(final AppCompatActivity appCompatActivity, InterfaceC7614c interfaceC7614c) {
        appCompatActivity.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.input.h
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                C7620i.m28656c(this.f24577a, appCompatActivity, lifecycleOwner, event);
            }
        });
        this.f24580b = interfaceC7614c;
    }

    /* renamed from: c */
    public static /* synthetic */ void m28656c(C7620i c7620i, AppCompatActivity appCompatActivity, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        c7620i.getClass();
        if (event == Lifecycle.Event.ON_RESUME) {
            C7636j.m28743l().m28749h(appCompatActivity, c7620i);
            c7620i.f24579a = true;
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            c7620i.f24579a = false;
            c7620i.m28657d();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            C7636j.m28743l().m28745B(appCompatActivity);
        }
    }

    @Override // com.chaoxing.input.InterfaceC7613b
    /* renamed from: a */
    public void mo28647a(View view) {
        C7636j.m28743l().m28744A(view);
    }

    @Override // com.chaoxing.input.InterfaceC7613b
    /* renamed from: b */
    public void mo28648b() {
        C7636j.m28743l().m28754n();
    }

    /* renamed from: e */
    public void m28658e(String str) {
        InputConnection inputConnection = getInputConnection();
        if (inputConnection != null) {
            inputConnection.finishComposingText();
            inputConnection.commitText(str, 1);
        }
    }

    /* renamed from: f */
    public void m28659f(int i11, int i12) {
        m28661h(i11, i12);
    }

    /* renamed from: g */
    public final boolean m28660g(Long l11, int i11, int i12) {
        InputConnection inputConnection = getInputConnection();
        if (inputConnection == null) {
            return false;
        }
        return inputConnection.sendKeyEvent(new KeyEvent(l11.longValue(), l11.longValue(), 0, i11, 0, i12, -1, 0, 6, 257));
    }

    /* renamed from: h */
    public boolean m28661h(int i11, int i12) {
        InputConnection inputConnection = getInputConnection();
        if (inputConnection == null) {
            return false;
        }
        inputConnection.clearMetaKeyStates(487679);
        m28660g(Long.valueOf(SystemClock.uptimeMillis()), i11, i12);
        return true;
    }

    /* renamed from: i */
    public final boolean m28662i(Long l11, int i11, int i12) {
        InputConnection inputConnection = getInputConnection();
        if (inputConnection == null) {
            return false;
        }
        return inputConnection.sendKeyEvent(new KeyEvent(l11.longValue(), SystemClock.uptimeMillis(), 1, i11, 0, i12, -1, 0, 6, 257));
    }
}
