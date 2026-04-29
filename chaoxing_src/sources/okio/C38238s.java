package okio;

import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.C35726e;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38238s {

    /* renamed from: a */
    public final boolean f141109a;

    /* renamed from: b */
    public final boolean f141110b;

    /* renamed from: c */
    @Nullable
    public final C38249x0 f141111c;

    /* renamed from: d */
    @Nullable
    public final Long f141112d;

    /* renamed from: e */
    @Nullable
    public final Long f141113e;

    /* renamed from: f */
    @Nullable
    public final Long f141114f;

    /* renamed from: g */
    @Nullable
    public final Long f141115g;

    /* renamed from: h */
    @NotNull
    public final Map<InterfaceC35725d<?>, Object> f141116h;

    public C38238s() {
        this(false, false, null, null, null, null, null, null, 255, null);
    }

    public C38238s(boolean z11, boolean z12, @Nullable C38249x0 c38249x0, @Nullable Long l11, @Nullable Long l12, @Nullable Long l13, @Nullable Long l14, @NotNull Map<InterfaceC35725d<?>, ? extends Object> extras) {
        C35645f0.m144276p(extras, "extras");
        this.f141109a = z11;
        this.f141110b = z12;
        this.f141111c = c38249x0;
        this.f141112d = l11;
        this.f141113e = l12;
        this.f141114f = l13;
        this.f141115g = l14;
        this.f141116h = C35391k1.m142605D0(extras);
    }

    /* renamed from: b */
    public static /* synthetic */ C38238s m157755b(C38238s c38238s, boolean z11, boolean z12, C38249x0 c38249x0, Long l11, Long l12, Long l13, Long l14, Map map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = c38238s.f141109a;
        }
        if ((i11 & 2) != 0) {
            z12 = c38238s.f141110b;
        }
        if ((i11 & 4) != 0) {
            c38249x0 = c38238s.f141111c;
        }
        if ((i11 & 8) != 0) {
            l11 = c38238s.f141112d;
        }
        if ((i11 & 16) != 0) {
            l12 = c38238s.f141113e;
        }
        if ((i11 & 32) != 0) {
            l13 = c38238s.f141114f;
        }
        if ((i11 & 64) != 0) {
            l14 = c38238s.f141115g;
        }
        if ((i11 & 128) != 0) {
            map = c38238s.f141116h;
        }
        Long l15 = l14;
        Map map2 = map;
        Long l16 = l12;
        Long l17 = l13;
        return c38238s.m157756a(z11, z12, c38249x0, l11, l16, l17, l15, map2);
    }

    @NotNull
    /* renamed from: a */
    public final C38238s m157756a(boolean z11, boolean z12, @Nullable C38249x0 c38249x0, @Nullable Long l11, @Nullable Long l12, @Nullable Long l13, @Nullable Long l14, @NotNull Map<InterfaceC35725d<?>, ? extends Object> extras) {
        C35645f0.m144276p(extras, "extras");
        return new C38238s(z11, z12, c38249x0, l11, l12, l13, l14, extras);
    }

    @Nullable
    /* renamed from: c */
    public final <T> T m157757c(@NotNull InterfaceC35725d<? extends T> type) {
        C35645f0.m144276p(type, "type");
        Object obj = this.f141116h.get(type);
        if (obj == null) {
            return null;
        }
        return (T) C35726e.m144813a(type, obj);
    }

    @Nullable
    /* renamed from: d */
    public final Long m157758d() {
        return this.f141113e;
    }

    @NotNull
    /* renamed from: e */
    public final Map<InterfaceC35725d<?>, Object> m157759e() {
        return this.f141116h;
    }

    @Nullable
    /* renamed from: f */
    public final Long m157760f() {
        return this.f141115g;
    }

    @Nullable
    /* renamed from: g */
    public final Long m157761g() {
        return this.f141114f;
    }

    @Nullable
    /* renamed from: h */
    public final Long m157762h() {
        return this.f141112d;
    }

    @Nullable
    /* renamed from: i */
    public final C38249x0 m157763i() {
        return this.f141111c;
    }

    /* renamed from: j */
    public final boolean m157764j() {
        return this.f141110b;
    }

    /* renamed from: k */
    public final boolean m157765k() {
        return this.f141109a;
    }

    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f141109a) {
            arrayList.add("isRegularFile");
        }
        if (this.f141110b) {
            arrayList.add("isDirectory");
        }
        if (this.f141112d != null) {
            arrayList.add("byteCount=" + this.f141112d);
        }
        if (this.f141113e != null) {
            arrayList.add("createdAt=" + this.f141113e);
        }
        if (this.f141114f != null) {
            arrayList.add("lastModifiedAt=" + this.f141114f);
        }
        if (this.f141115g != null) {
            arrayList.add("lastAccessedAt=" + this.f141115g);
        }
        if (!this.f141116h.isEmpty()) {
            arrayList.add("extras=" + this.f141116h);
        }
        return C35411r0.m143370r3(arrayList, ", ", "FileMetadata(", ")", 0, null, null, 56, null);
    }

    public /* synthetic */ C38238s(boolean z11, boolean z12, C38249x0 c38249x0, Long l11, Long l12, Long l13, Long l14, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? false : z12, (i11 & 4) != 0 ? null : c38249x0, (i11 & 8) != 0 ? null : l11, (i11 & 16) != 0 ? null : l12, (i11 & 32) != 0 ? null : l13, (i11 & 64) != 0 ? null : l14, (i11 & 128) != 0 ? C35391k1.m142667z() : map);
    }
}
