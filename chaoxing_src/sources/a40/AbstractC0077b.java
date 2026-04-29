package a40;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a40.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC0077b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a40.b$b */
    public static class b extends AbstractC0077b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: a40.b$b$a */
        public static class a implements Iterable<C0078c> {

            /* renamed from: a */
            public final String f241a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: a40.b$b$a$a, reason: collision with other inner class name */
            public class C42000a implements Iterator<C0078c> {

                /* renamed from: a */
                public final C0078c f242a;

                /* renamed from: b */
                public final StringBuilder f243b;

                /* renamed from: c */
                public final int f244c;

                /* renamed from: d */
                public int f245d;

                public C42000a() {
                    this.f242a = new C0078c();
                    this.f243b = new StringBuilder();
                    this.f244c = a.this.f241a.length();
                }

                /* renamed from: a */
                public final boolean m275a() {
                    return m276b(this.f242a.m279a(), this.f242a.m282d());
                }

                /* renamed from: d */
                public final void m278d() {
                    this.f242a.m281c("", "");
                    this.f243b.setLength(0);
                    String strTrim = null;
                    String strTrim2 = null;
                    boolean z11 = false;
                    for (int i11 = this.f245d; i11 < this.f244c; i11++) {
                        char cCharAt = a.this.f241a.charAt(i11);
                        if (strTrim == null) {
                            if (':' == cCharAt) {
                                if (this.f243b.length() > 0) {
                                    strTrim = this.f243b.toString().trim();
                                }
                                this.f243b.setLength(0);
                            } else if (';' == cCharAt) {
                                this.f243b.setLength(0);
                            } else if (Character.isWhitespace(cCharAt)) {
                                if (this.f243b.length() > 0) {
                                    z11 = true;
                                }
                            } else if (z11) {
                                this.f243b.setLength(0);
                                this.f243b.append(cCharAt);
                                z11 = false;
                            } else {
                                this.f243b.append(cCharAt);
                            }
                        } else if (strTrim2 != null) {
                            continue;
                        } else if (Character.isWhitespace(cCharAt)) {
                            if (this.f243b.length() > 0) {
                                this.f243b.append(cCharAt);
                            }
                        } else if (';' == cCharAt) {
                            strTrim2 = this.f243b.toString().trim();
                            this.f243b.setLength(0);
                            if (m276b(strTrim, strTrim2)) {
                                this.f245d = i11 + 1;
                                this.f242a.m281c(strTrim, strTrim2);
                                return;
                            }
                        } else {
                            this.f243b.append(cCharAt);
                        }
                    }
                    if (strTrim == null || this.f243b.length() <= 0) {
                        return;
                    }
                    this.f242a.m281c(strTrim, this.f243b.toString().trim());
                    this.f245d = this.f244c;
                }

                /* renamed from: b */
                public final boolean m276b(@Nullable String str, @Nullable String str2) {
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        return true;
                    }
                    return false;
                }

                @Override // java.util.Iterator
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public C0078c next() {
                    if (m275a()) {
                        return this.f242a;
                    }
                    throw new NoSuchElementException();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    m278d();
                    return m275a();
                }
            }

            @Override // java.lang.Iterable
            @NonNull
            public Iterator<C0078c> iterator() {
                return new C42000a();
            }

            public a(@NonNull String str) {
                this.f241a = str;
            }
        }

        @Override // a40.AbstractC0077b
        @NonNull
        /* renamed from: b */
        public Iterable<C0078c> mo273b(@NonNull String str) {
            return new a(str);
        }
    }

    @NonNull
    /* renamed from: b */
    public abstract Iterable<C0078c> mo273b(@NonNull String str);

    @NonNull
    /* renamed from: a */
    public static AbstractC0077b m272a() {
        return new b();
    }
}
