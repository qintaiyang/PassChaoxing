package com.chaoxing.mobile.conferencesw;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.u1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11356u1 extends ContentObserver {

    /* renamed from: i */
    public static final String f38539i = "VolumeObserver";

    /* renamed from: a */
    public final Context f38540a;

    /* renamed from: b */
    public final AudioManager f38541b;

    /* renamed from: c */
    public final String f38542c;

    /* renamed from: d */
    public final String f38543d;

    /* renamed from: e */
    public final Handler f38544e;

    /* renamed from: f */
    public b f38545f;

    /* renamed from: g */
    public int f38546g;

    /* renamed from: h */
    public int f38547h;

    @Override // android.database.ContentObserver
    public void onChange(boolean selfChange, @Nullable Uri uri) {
        super.onChange(selfChange, uri);
        if (this.f38544e == null || uri == null) {
            return;
        }
        if (uri.toString().equals("content://settings/system/accelerometer_rotation")) {
            this.f38544e.sendEmptyMessageDelayed(1014, 200L);
            return;
        }
        if (this.f38545f == null) {
            this.f38545f = new b();
        }
        this.f38544e.postDelayed(this.f38545f, 200L);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.u1$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                int streamVolume = C11356u1.this.f38541b.getStreamVolume(3);
                if (streamVolume == 0) {
                    i11 = 1;
                } else {
                    i11 = (streamVolume * C11356u1.this.f38546g) / C11356u1.this.f38547h;
                }
                C11356u1.this.f38541b.setStreamVolume(0, i11, 0);
            } catch (Exception e11) {
                C6335d.m22919d().mo22955z(C11356u1.f38539i, e11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: c */
    public void m43631c() {
        try {
            this.f38540a.getContentResolver().registerContentObserver(Uri.parse("content://settings/system/volume_music_speaker"), true, this);
            this.f38540a.getContentResolver().registerContentObserver(Uri.parse("content://settings/system/accelerometer_rotation"), true, this);
        } catch (Exception e11) {
            C6335d.m22919d().mo22955z(f38539i, e11);
        }
    }

    /* renamed from: d */
    public void m43632d() {
        b bVar;
        try {
            this.f38540a.getContentResolver().unregisterContentObserver(this);
            Handler handler = this.f38544e;
            if (handler == null || (bVar = this.f38545f) == null) {
                return;
            }
            handler.removeCallbacks(bVar);
        } catch (Exception e11) {
            C6335d.m22919d().mo22955z(f38539i, e11);
        }
    }

    public C11356u1(Handler handler, Context context) {
        super(handler);
        this.f38542c = "content://settings/system/volume_music_speaker";
        this.f38543d = "content://settings/system/accelerometer_rotation";
        this.f38546g = 0;
        this.f38547h = 0;
        this.f38544e = handler;
        this.f38540a = context;
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        this.f38541b = audioManager;
        try {
            this.f38546g = audioManager.getStreamMaxVolume(0);
            this.f38547h = audioManager.getStreamMaxVolume(3);
        } catch (Exception e11) {
            C6335d.m22919d().mo22955z(f38539i, e11);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean selfChange) {
        super.onChange(selfChange);
    }
}
