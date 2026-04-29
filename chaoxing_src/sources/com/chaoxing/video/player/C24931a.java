package com.chaoxing.video.player;

import android.content.Context;
import android.media.AudioManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.player.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24931a {

    /* renamed from: e */
    public static final int f94952e = 0;

    /* renamed from: f */
    public static final int f94953f = 1;

    /* renamed from: g */
    public static final int f94954g = 2;

    /* renamed from: a */
    public AudioManager f94955a;

    /* renamed from: b */
    public InterfaceC24937g f94956b;

    /* renamed from: c */
    public int f94957c = 0;

    /* renamed from: d */
    public AudioManager.OnAudioFocusChangeListener f94958d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.a$a */
    public class a implements AudioManager.OnAudioFocusChangeListener {
        public a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            C24931a c24931a = C24931a.this;
            if (c24931a.f94956b == null) {
                return;
            }
            if (focusChange == -3) {
                c24931a.f94957c = 1;
                C24931a.this.f94956b.m102074b();
            } else if (focusChange == -2 || focusChange == -1) {
                c24931a.f94957c = 0;
                C24931a.this.f94956b.m102074b();
            } else {
                if (focusChange != 1) {
                    return;
                }
                c24931a.f94957c = 2;
                C24931a.this.f94956b.m102073a();
            }
        }
    }

    /* renamed from: a */
    public boolean m102057a() {
        return 1 == this.f94955a.abandonAudioFocus(this.f94958d);
    }

    /* renamed from: c */
    public int m102058c() {
        return this.f94957c;
    }

    /* renamed from: d */
    public void m102059d() {
        if (this.f94957c == 2 && m102057a()) {
            this.f94957c = 0;
        }
    }

    /* renamed from: e */
    public boolean m102060e() {
        return 1 == this.f94955a.requestAudioFocus(this.f94958d, 3, 1);
    }

    /* renamed from: f */
    public void m102061f() {
        if (this.f94957c == 2 || !m102060e()) {
            return;
        }
        this.f94957c = 2;
    }

    public C24931a(Context ctx, InterfaceC24937g focusable) {
        this.f94958d = null;
        this.f94955a = (AudioManager) ctx.getSystemService("audio");
        this.f94958d = new a();
        this.f94956b = focusable;
    }
}
