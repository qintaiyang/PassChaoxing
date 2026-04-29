package com.chaoxing.mobile.main.p235ui;

import android.content.Intent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17113a {

    /* renamed from: a */
    public Intent f61062a;

    /* renamed from: b */
    public int f61063b;

    /* renamed from: c */
    public int f61064c;

    /* renamed from: d */
    public int f61065d = Integer.MIN_VALUE;

    /* renamed from: a */
    public int m66306a() {
        return this.f61063b;
    }

    /* renamed from: b */
    public int m66307b() {
        return this.f61064c;
    }

    /* renamed from: c */
    public Intent m66308c() {
        return this.f61062a;
    }

    /* renamed from: d */
    public int m66309d() {
        return this.f61065d;
    }

    /* renamed from: e */
    public void m66310e(int enterAnim) {
        this.f61063b = enterAnim;
    }

    /* renamed from: f */
    public void m66311f(int exitAnim) {
        this.f61064c = exitAnim;
    }

    /* renamed from: g */
    public void m66312g(Intent intent) {
        this.f61062a = intent;
    }

    /* renamed from: h */
    public void m66313h(int requestCode) {
        this.f61065d = requestCode;
    }

    public C17113a(Intent intent, int enterAnim, int exitAnim) {
        this.f61062a = intent;
        this.f61063b = enterAnim;
        this.f61064c = exitAnim;
    }
}
