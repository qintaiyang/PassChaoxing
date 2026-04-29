package com.chaoxing.android.media.composer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.android.media.composer.C6438l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ComposerManager {

    /* renamed from: a */
    public final Context f19821a;

    /* renamed from: b */
    public final LifecycleOwner f19822b;

    /* renamed from: c */
    public final C6430d f19823c;

    /* renamed from: d */
    public AbstractC6427a f19824d;

    /* renamed from: b */
    public void m23368b(AbstractC6427a composer) {
        this.f19824d = composer;
        this.f19823c.m23379b(composer);
        this.f19823c.m23381d();
    }

    /* renamed from: c */
    public LifecycleOwner m23369c() {
        return this.f19822b;
    }

    /* renamed from: d */
    public C6438l.b m23370d(@NonNull Uri uri) {
        return new C6438l.b(this.f19821a, this).m23411j(uri);
    }

    @SuppressLint({"RestrictedApi"})
    public ComposerManager(@NonNull Context context, @Nullable LifecycleOwner lifecycleOwner, @NonNull final C6430d composerTracker) {
        this.f19821a = context.getApplicationContext();
        this.f19822b = lifecycleOwner;
        this.f19823c = composerTracker;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.android.media.composer.ComposerManager.1
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    if (event != Lifecycle.Event.ON_DESTROY || ComposerManager.this.f19824d == null) {
                        return;
                    }
                    if (ComposerManager.this.f19824d.mo23373c()) {
                        ComposerManager.this.f19824d.mo23371a();
                    }
                    composerTracker.m23380c(ComposerManager.this.f19824d);
                }
            });
        }
    }
}
