package com.chaoxing.android.media.composer;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import ca.C3168a;
import com.chaoxing.android.media.MediaMetadata;
import com.chaoxing.android.media.composer.C6438l;
import com.daasuu.mp4compose.Rotation;
import com.daasuu.mp4compose.composer.C25386h;
import java.io.File;
import p878q9.C39258a;
import p878q9.C39261d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.media.composer.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6438l extends AbstractC6427a {

    /* renamed from: t */
    public static final int f19842t = 540;

    /* renamed from: u */
    public static final int f19843u = 720;

    /* renamed from: v */
    public static final int f19844v = 1080;

    /* renamed from: w */
    public static final Handler f19845w = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public final ComposerManager f19846b;

    /* renamed from: c */
    public final Context f19847c;

    /* renamed from: d */
    public final Uri f19848d;

    /* renamed from: e */
    public File f19849e;

    /* renamed from: f */
    public int f19850f;

    /* renamed from: g */
    public int f19851g;

    /* renamed from: h */
    public int f19852h;

    /* renamed from: i */
    public int f19853i;

    /* renamed from: j */
    public final boolean f19854j;

    /* renamed from: k */
    public final boolean f19855k;

    /* renamed from: l */
    public final boolean f19856l;

    /* renamed from: m */
    public final int f19857m;

    /* renamed from: n */
    public final c f19858n;

    /* renamed from: o */
    public InterfaceC6428b f19859o;

    /* renamed from: p */
    public C25386h f19860p;

    /* renamed from: q */
    public boolean f19861q;

    /* renamed from: r */
    public boolean f19862r;

    /* renamed from: s */
    public C25386h.c f19863s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.composer.l$a */
    public class a implements C25386h.c {
        public a() {
        }

        /* renamed from: b */
        public static /* synthetic */ void m23395b(a aVar) {
            C6438l.this.f19861q = false;
            C6438l.this.f19859o.mo23377a(C6438l.this);
            if ((C6438l.this.f19846b.m23369c() == null || C6438l.this.f19846b.m23369c().getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) && C6438l.this.f19858n != null) {
                C6438l.this.f19858n.onCanceled();
            }
        }

        /* renamed from: d */
        public static /* synthetic */ void m23396d(a aVar, Exception exc) {
            C6438l.this.f19861q = false;
            C6438l.this.f19859o.mo23377a(C6438l.this);
            if ((C6438l.this.f19846b.m23369c() == null || C6438l.this.f19846b.m23369c().getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) && C6438l.this.f19858n != null) {
                C6438l.this.f19858n.mo23415c(exc);
            }
        }

        /* renamed from: e */
        public static /* synthetic */ void m23397e(a aVar, double d11) {
            if ((C6438l.this.f19846b.m23369c() == null || C6438l.this.f19846b.m23369c().getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) && C6438l.this.f19858n != null) {
                C6438l.this.f19858n.onProgress(d11);
            }
        }

        /* renamed from: f */
        public static /* synthetic */ void m23398f(a aVar) {
            C6438l.this.f19861q = false;
            C6438l.this.f19859o.mo23377a(C6438l.this);
            if ((C6438l.this.f19846b.m23369c() == null || C6438l.this.f19846b.m23369c().getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) && C6438l.this.f19858n != null) {
                C6438l.this.f19858n.mo23414b(C6438l.this.f19849e);
            }
        }

        /* renamed from: g */
        public static /* synthetic */ void m23399g(a aVar, long j11) {
            if ((C6438l.this.f19846b.m23369c() == null || C6438l.this.f19846b.m23369c().getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) && C6438l.this.f19858n != null) {
                C6438l.this.f19858n.mo23413a(j11);
            }
        }

        @Override // com.daasuu.mp4compose.composer.C25386h.c
        /* renamed from: a */
        public void mo23400a(final long timeUs) {
            C6438l.f19845w.post(new Runnable() { // from class: com.chaoxing.android.media.composer.k
                @Override // java.lang.Runnable
                public final void run() {
                    C6438l.a.m23399g(this.f19840a, timeUs);
                }
            });
        }

        @Override // com.daasuu.mp4compose.composer.C25386h.c
        /* renamed from: c */
        public void mo23401c(final Exception exception) {
            C6438l.f19845w.post(new Runnable() { // from class: com.chaoxing.android.media.composer.h
                @Override // java.lang.Runnable
                public final void run() {
                    C6438l.a.m23396d(this.f19836a, exception);
                }
            });
        }

        @Override // com.daasuu.mp4compose.composer.C25386h.c
        public void onCanceled() {
            C6438l.f19845w.post(new Runnable() { // from class: com.chaoxing.android.media.composer.i
                @Override // java.lang.Runnable
                public final void run() {
                    C6438l.a.m23395b(this.f19838a);
                }
            });
        }

        @Override // com.daasuu.mp4compose.composer.C25386h.c
        public void onCompleted() {
            C6438l.f19845w.post(new Runnable() { // from class: com.chaoxing.android.media.composer.j
                @Override // java.lang.Runnable
                public final void run() {
                    C6438l.a.m23398f(this.f19839a);
                }
            });
        }

        @Override // com.daasuu.mp4compose.composer.C25386h.c
        public void onProgress(final double progress) {
            C6438l.f19845w.post(new Runnable() { // from class: com.chaoxing.android.media.composer.g
                @Override // java.lang.Runnable
                public final void run() {
                    C6438l.a.m23397e(this.f19834a, progress);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.composer.l$b */
    public static class b {

        /* renamed from: a */
        public Context f19865a;

        /* renamed from: b */
        public ComposerManager f19866b;

        /* renamed from: c */
        public Uri f19867c;

        /* renamed from: d */
        public File f19868d;

        /* renamed from: e */
        public int f19869e;

        /* renamed from: f */
        public int f19870f;

        /* renamed from: g */
        public int f19871g;

        /* renamed from: h */
        public int f19872h;

        /* renamed from: i */
        public boolean f19873i;

        /* renamed from: j */
        public boolean f19874j;

        /* renamed from: k */
        public boolean f19875k;

        /* renamed from: l */
        public int f19876l;

        /* renamed from: m */
        public c f19877m;

        /* renamed from: a */
        public b m23402a(int acceptSize) {
            this.f19871g = acceptSize;
            return this;
        }

        /* renamed from: b */
        public b m23403b(boolean flipHorizontal) {
            this.f19875k = flipHorizontal;
            return this;
        }

        /* renamed from: c */
        public b m23404c(boolean flipVertical) {
            this.f19874j = flipVertical;
            return this;
        }

        /* renamed from: d */
        public b m23405d(c composeListener) {
            this.f19877m = composeListener;
            return this;
        }

        /* renamed from: e */
        public b m23406e(boolean mute) {
            this.f19873i = mute;
            return this;
        }

        /* renamed from: f */
        public b m23407f(File file) {
            this.f19868d = file;
            return this;
        }

        /* renamed from: g */
        public b m23408g(int rotate) {
            this.f19876l = rotate;
            return this;
        }

        /* renamed from: h */
        public b m23409h(int width, int height) {
            this.f19869e = width;
            this.f19870f = height;
            return this;
        }

        /* renamed from: i */
        public C6438l m23410i() {
            return new C6438l(this, null);
        }

        /* renamed from: j */
        public b m23411j(@NonNull Uri uri) {
            this.f19867c = uri;
            return this;
        }

        /* renamed from: k */
        public b m23412k(int videoBitrate) {
            this.f19872h = videoBitrate;
            return this;
        }

        public b(@NonNull Context context, @Nullable ComposerManager composerManager) {
            this.f19865a = context.getApplicationContext();
            this.f19866b = composerManager;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.composer.l$c */
    public interface c {
        /* renamed from: a */
        void mo23413a(long timeUs);

        /* renamed from: b */
        void mo23414b(@NonNull File outputFile);

        /* renamed from: c */
        void mo23415c(@Nullable Exception exception);

        void onCanceled();

        void onProgress(double progress);
    }

    public /* synthetic */ C6438l(b bVar, a aVar) {
        this(bVar);
    }

    public C6438l(b builder) {
        this.f19863s = new a();
        ComposerManager composerManager = builder.f19866b;
        this.f19846b = composerManager;
        this.f19847c = builder.f19865a.getApplicationContext();
        this.f19848d = builder.f19867c;
        this.f19849e = builder.f19868d;
        this.f19850f = builder.f19869e;
        this.f19851g = builder.f19870f;
        this.f19852h = builder.f19872h;
        this.f19853i = builder.f19871g;
        this.f19854j = builder.f19873i;
        this.f19855k = builder.f19874j;
        this.f19856l = builder.f19875k;
        this.f19857m = builder.f19876l;
        this.f19858n = builder.f19877m;
        composerManager.m23368b(this);
    }

    /* renamed from: g */
    public static /* synthetic */ void m23386g(C6438l c6438l) {
        if (c6438l.f19861q) {
            c6438l.m23394o();
        }
    }

    @Override // com.chaoxing.android.media.composer.AbstractC6427a
    /* renamed from: a */
    public void mo23371a() {
        if (this.f19862r) {
            return;
        }
        this.f19862r = true;
        C25386h c25386h = this.f19860p;
        if (c25386h != null) {
            c25386h.m103791K();
        } else {
            this.f19863s.onCanceled();
        }
    }

    @Override // com.chaoxing.android.media.composer.AbstractC6427a
    /* renamed from: c */
    public boolean mo23373c() {
        return this.f19861q;
    }

    @Override // com.chaoxing.android.media.composer.AbstractC6427a
    /* renamed from: d */
    public void mo23374d(@NonNull InterfaceC6428b callback) {
        this.f19859o = callback;
    }

    @Override // com.chaoxing.android.media.composer.AbstractC6427a
    /* renamed from: f */
    public void mo23376f() {
        synchronized (C6438l.class) {
            try {
                if (!this.f19862r && !this.f19861q) {
                    this.f19861q = true;
                    new Thread(new Runnable() { // from class: com.chaoxing.android.media.composer.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            C6438l.m23386g(this.f19833a);
                        }
                    }).start();
                }
            } finally {
            }
        }
    }

    /* renamed from: n */
    public final void m23393n() {
        if (this.f19849e == null) {
            this.f19849e = new File(C39258a.m159705g(this.f19847c, C6431e.f19831a, new String[0]).getDirectory(), C39261d.m159734k("mp4"));
        }
        if (this.f19850f == 0 || this.f19851g == 0 || this.f19852h == 0) {
            MediaMetadata mediaMetadataExtract = MediaMetadata.extract(this.f19847c, this.f19848d);
            if (this.f19850f == 0 || this.f19851g == 0) {
                int i11 = this.f19853i;
                if (i11 <= 0) {
                    i11 = 540;
                }
                this.f19853i = i11;
                Size sizeM5385d = C3168a.m5385d(mediaMetadataExtract.videoWidth, mediaMetadataExtract.videoHeight, i11);
                this.f19850f = sizeM5385d.getWidth();
                this.f19851g = sizeM5385d.getHeight();
                this.f19852h = 0;
            }
            if (this.f19852h == 0) {
                this.f19852h = C3168a.m5383b(mediaMetadataExtract.videoWidth, mediaMetadataExtract.videoHeight, mediaMetadataExtract.bitrate, this.f19850f, this.f19851g);
            }
        }
    }

    /* renamed from: o */
    public final void m23394o() {
        try {
            m23393n();
            this.f19860p = new C25386h(this.f19848d, this.f19849e.getPath(), this.f19847c).m103807a0(this.f19850f, this.f19851g).m103811e0(this.f19852h).m103803W(this.f19854j).m103797Q(this.f19855k).m103796P(this.f19856l).m103805Y(Rotation.fromInt(this.f19857m)).m103801U(this.f19863s).m103808b0();
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f19863s.mo23401c(e11);
        }
    }
}
