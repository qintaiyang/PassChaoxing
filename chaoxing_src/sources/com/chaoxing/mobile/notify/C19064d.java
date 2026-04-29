package com.chaoxing.mobile.notify;

import com.chaoxing.mobile.main.p235ui.MainTabChangeManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19064d {

    /* renamed from: c */
    public static volatile C19064d f69658c;

    /* renamed from: a */
    public int f69659a = 0;

    /* renamed from: b */
    public int f69660b = 0;

    /* renamed from: a */
    public static C19064d m74961a() {
        if (f69658c == null) {
            synchronized (C19064d.class) {
                try {
                    if (f69658c == null) {
                        f69658c = new C19064d();
                    }
                } finally {
                }
            }
        }
        return f69658c;
    }

    /* renamed from: b */
    public int m74962b() {
        return this.f69660b;
    }

    /* renamed from: d */
    public void m74964d(int openNotice) {
        this.f69659a = openNotice;
    }

    /* renamed from: e */
    public void m74965e(int position) {
        this.f69660b = position;
    }

    /* renamed from: c */
    public boolean m74963c() {
        if (MainTabChangeManager.m66106g().m66111e() && this.f69659a == 1) {
            return true;
        }
        return false;
    }
}
