package okio.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.C38249x0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.internal.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38215i {

    /* renamed from: a */
    @NotNull
    public final C38249x0 f141046a;

    /* renamed from: b */
    public final boolean f141047b;

    /* renamed from: c */
    @NotNull
    public final String f141048c;

    /* renamed from: d */
    public final long f141049d;

    /* renamed from: e */
    public final long f141050e;

    /* renamed from: f */
    public final long f141051f;

    /* renamed from: g */
    public final int f141052g;

    /* renamed from: h */
    @Nullable
    public final Long f141053h;

    /* renamed from: i */
    public final long f141054i;

    /* renamed from: j */
    @NotNull
    public final List<C38249x0> f141055j;

    public C38215i(@NotNull C38249x0 canonicalPath, boolean z11, @NotNull String comment, long j11, long j12, long j13, int i11, @Nullable Long l11, long j14) {
        C35645f0.m144276p(canonicalPath, "canonicalPath");
        C35645f0.m144276p(comment, "comment");
        this.f141046a = canonicalPath;
        this.f141047b = z11;
        this.f141048c = comment;
        this.f141049d = j11;
        this.f141050e = j12;
        this.f141051f = j13;
        this.f141052g = i11;
        this.f141053h = l11;
        this.f141054i = j14;
        this.f141055j = new ArrayList();
    }

    @NotNull
    /* renamed from: a */
    public final C38249x0 m157593a() {
        return this.f141046a;
    }

    @NotNull
    /* renamed from: b */
    public final List<C38249x0> m157594b() {
        return this.f141055j;
    }

    @NotNull
    /* renamed from: c */
    public final String m157595c() {
        return this.f141048c;
    }

    /* renamed from: d */
    public final long m157596d() {
        return this.f141050e;
    }

    /* renamed from: e */
    public final int m157597e() {
        return this.f141052g;
    }

    /* renamed from: f */
    public final long m157598f() {
        return this.f141049d;
    }

    @Nullable
    /* renamed from: g */
    public final Long m157599g() {
        return this.f141053h;
    }

    /* renamed from: h */
    public final long m157600h() {
        return this.f141054i;
    }

    /* renamed from: i */
    public final long m157601i() {
        return this.f141051f;
    }

    /* renamed from: j */
    public final boolean m157602j() {
        return this.f141047b;
    }

    public /* synthetic */ C38215i(C38249x0 c38249x0, boolean z11, String str, long j11, long j12, long j13, int i11, Long l11, long j14, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(c38249x0, (i12 & 2) != 0 ? false : z11, (i12 & 4) != 0 ? "" : str, (i12 & 8) != 0 ? -1L : j11, (i12 & 16) != 0 ? -1L : j12, (i12 & 32) != 0 ? -1L : j13, (i12 & 64) != 0 ? -1 : i11, (i12 & 128) != 0 ? null : l11, (i12 & 256) != 0 ? -1L : j14);
    }
}
