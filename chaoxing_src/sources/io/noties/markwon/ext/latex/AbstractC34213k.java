package io.noties.markwon.ext.latex;

import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import ru.noties.jlatexmath.C39617a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.ext.latex.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC34213k {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.latex.k$a */
    public interface a {
        @NonNull
        /* renamed from: a */
        Drawable m137570a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.latex.k$b */
    public static class b {

        /* renamed from: a */
        public final float f129667a;

        /* renamed from: b */
        public final float f129668b;

        /* renamed from: c */
        public final float f129669c;

        /* renamed from: d */
        public a f129670d;

        /* renamed from: e */
        public a f129671e;

        /* renamed from: f */
        public a f129672f;

        /* renamed from: g */
        public boolean f129673g = true;

        /* renamed from: h */
        public int f129674h = 1;

        /* renamed from: i */
        public d f129675i;

        /* renamed from: j */
        public d f129676j;

        /* renamed from: k */
        public d f129677k;

        /* renamed from: l */
        public int f129678l;

        /* renamed from: m */
        public int f129679m;

        /* renamed from: n */
        public int f129680n;

        @NonNull
        /* renamed from: o */
        public b m137585o(@Nullable a aVar) {
            this.f129670d = aVar;
            this.f129671e = aVar;
            this.f129672f = aVar;
            return this;
        }

        @NonNull
        /* renamed from: p */
        public b m137586p(@Nullable a aVar) {
            this.f129672f = aVar;
            return this;
        }

        @NonNull
        /* renamed from: q */
        public b m137587q(boolean z11) {
            this.f129673g = z11;
            return this;
        }

        @NonNull
        /* renamed from: r */
        public b m137588r(@C39617a.a int i11) {
            this.f129674h = i11;
            return this;
        }

        @NonNull
        /* renamed from: s */
        public b m137589s(@Nullable d dVar) {
            this.f129677k = dVar;
            return this;
        }

        @NonNull
        /* renamed from: t */
        public b m137590t(@ColorInt int i11) {
            this.f129680n = i11;
            return this;
        }

        @NonNull
        /* renamed from: u */
        public AbstractC34213k m137591u() {
            return new c(this);
        }

        @NonNull
        /* renamed from: v */
        public b m137592v(@Nullable a aVar) {
            this.f129671e = aVar;
            return this;
        }

        @NonNull
        /* renamed from: w */
        public b m137593w(@Nullable d dVar) {
            this.f129676j = dVar;
            return this;
        }

        @NonNull
        /* renamed from: x */
        public b m137594x(@ColorInt int i11) {
            this.f129679m = i11;
            return this;
        }

        @NonNull
        /* renamed from: y */
        public b m137595y(@Nullable d dVar) {
            this.f129675i = dVar;
            this.f129676j = dVar;
            this.f129677k = dVar;
            return this;
        }

        @NonNull
        /* renamed from: z */
        public b m137596z(@ColorInt int i11) {
            this.f129678l = i11;
            return this;
        }

        public b(float f11, float f12, float f13) {
            this.f129667a = f11;
            this.f129668b = f12;
            this.f129669c = f13;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.latex.k$c */
    public static class c extends AbstractC34213k {

        /* renamed from: a */
        public final float f129681a;

        /* renamed from: b */
        public final float f129682b;

        /* renamed from: c */
        public final float f129683c;

        /* renamed from: d */
        public final a f129684d;

        /* renamed from: e */
        public final a f129685e;

        /* renamed from: f */
        public final a f129686f;

        /* renamed from: g */
        public final boolean f129687g;

        /* renamed from: h */
        public int f129688h;

        /* renamed from: i */
        public final d f129689i;

        /* renamed from: j */
        public final d f129690j;

        /* renamed from: k */
        public final d f129691k;

        /* renamed from: l */
        public final int f129692l;

        /* renamed from: m */
        public final int f129693m;

        /* renamed from: n */
        public final int f129694n;

        @Override // io.noties.markwon.ext.latex.AbstractC34213k
        @Nullable
        /* renamed from: a */
        public a mo137560a() {
            a aVar = this.f129686f;
            return aVar != null ? aVar : this.f129684d;
        }

        @Override // io.noties.markwon.ext.latex.AbstractC34213k
        /* renamed from: b */
        public boolean mo137561b() {
            return this.f129687g;
        }

        @Override // io.noties.markwon.ext.latex.AbstractC34213k
        /* renamed from: c */
        public int mo137562c() {
            return this.f129688h;
        }

        @Override // io.noties.markwon.ext.latex.AbstractC34213k
        @Nullable
        /* renamed from: d */
        public d mo137563d() {
            d dVar = this.f129691k;
            return dVar != null ? dVar : this.f129689i;
        }

        @Override // io.noties.markwon.ext.latex.AbstractC34213k
        /* renamed from: e */
        public int mo137564e() {
            int i11 = this.f129694n;
            return i11 != 0 ? i11 : this.f129692l;
        }

        @Override // io.noties.markwon.ext.latex.AbstractC34213k
        /* renamed from: f */
        public float mo137565f() {
            float f11 = this.f129683c;
            return f11 > 0.0f ? f11 : this.f129681a;
        }

        @Override // io.noties.markwon.ext.latex.AbstractC34213k
        @Nullable
        /* renamed from: k */
        public a mo137566k() {
            a aVar = this.f129685e;
            return aVar != null ? aVar : this.f129684d;
        }

        @Override // io.noties.markwon.ext.latex.AbstractC34213k
        @Nullable
        /* renamed from: l */
        public d mo137567l() {
            d dVar = this.f129690j;
            return dVar != null ? dVar : this.f129689i;
        }

        @Override // io.noties.markwon.ext.latex.AbstractC34213k
        /* renamed from: m */
        public int mo137568m() {
            int i11 = this.f129693m;
            return i11 != 0 ? i11 : this.f129692l;
        }

        @Override // io.noties.markwon.ext.latex.AbstractC34213k
        /* renamed from: n */
        public float mo137569n() {
            float f11 = this.f129682b;
            return f11 > 0.0f ? f11 : this.f129681a;
        }

        public c(@NonNull b bVar) {
            this.f129681a = bVar.f129667a;
            this.f129682b = bVar.f129668b;
            this.f129683c = bVar.f129669c;
            this.f129684d = bVar.f129670d;
            this.f129685e = bVar.f129671e;
            this.f129686f = bVar.f129672f;
            this.f129687g = bVar.f129673g;
            this.f129688h = bVar.f129674h;
            this.f129689i = bVar.f129675i;
            this.f129690j = bVar.f129676j;
            this.f129691k = bVar.f129677k;
            this.f129692l = bVar.f129678l;
            this.f129693m = bVar.f129679m;
            this.f129694n = bVar.f129680n;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.latex.k$d */
    public static class d {

        /* renamed from: a */
        public final int f129695a;

        /* renamed from: b */
        public final int f129696b;

        /* renamed from: c */
        public final int f129697c;

        /* renamed from: d */
        public final int f129698d;

        @NonNull
        /* renamed from: a */
        public static d m137597a(int i11) {
            return new d(i11, i11, i11, i11);
        }

        @NonNull
        /* renamed from: b */
        public static d m137598b(int i11, int i12, int i13, int i14) {
            return new d(i11, i12, i13, i14);
        }

        @NonNull
        /* renamed from: c */
        public static d m137599c(int i11, int i12) {
            return new d(i12, i11, i12, i11);
        }

        @NonNull
        public String toString() {
            return "Padding{left=" + this.f129695a + ", top=" + this.f129696b + ", right=" + this.f129697c + ", bottom=" + this.f129698d + '}';
        }

        public d(int i11, int i12, int i13, int i14) {
            this.f129695a = i11;
            this.f129696b = i12;
            this.f129697c = i13;
            this.f129698d = i14;
        }
    }

    @Nullable
    /* renamed from: a */
    public abstract a mo137560a();

    /* renamed from: b */
    public abstract boolean mo137561b();

    @C39617a.a
    /* renamed from: c */
    public abstract int mo137562c();

    @Nullable
    /* renamed from: d */
    public abstract d mo137563d();

    @ColorInt
    /* renamed from: e */
    public abstract int mo137564e();

    @Px
    /* renamed from: f */
    public abstract float mo137565f();

    @Nullable
    /* renamed from: k */
    public abstract a mo137566k();

    @Nullable
    /* renamed from: l */
    public abstract d mo137567l();

    @ColorInt
    /* renamed from: m */
    public abstract int mo137568m();

    @Px
    /* renamed from: n */
    public abstract float mo137569n();

    @NonNull
    /* renamed from: g */
    public static b m137556g(@Px float f11) {
        return new b(f11, 0.0f, 0.0f);
    }

    @NonNull
    /* renamed from: h */
    public static b m137557h(@Px float f11, @Px float f12) {
        return new b(0.0f, f11, f12);
    }

    @NonNull
    /* renamed from: i */
    public static AbstractC34213k m137558i(@Px float f11) {
        return m137556g(f11).m137591u();
    }

    @NonNull
    /* renamed from: j */
    public static AbstractC34213k m137559j(@Px float f11, @Px float f12) {
        return m137557h(f11, f12).m137591u();
    }
}
