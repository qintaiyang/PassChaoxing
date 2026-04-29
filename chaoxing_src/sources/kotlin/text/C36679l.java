package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.text.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36679l implements Iterator<String>, InterfaceC39452a {

    /* renamed from: f */
    @NotNull
    public static final a f136505f = new a(null);

    /* renamed from: g */
    @Deprecated
    public static final int f136506g = 0;

    /* renamed from: h */
    @Deprecated
    public static final int f136507h = 1;

    /* renamed from: i */
    @Deprecated
    public static final int f136508i = 2;

    /* renamed from: a */
    @NotNull
    public final CharSequence f136509a;

    /* renamed from: b */
    public int f136510b;

    /* renamed from: c */
    public int f136511c;

    /* renamed from: d */
    public int f136512d;

    /* renamed from: e */
    public int f136513e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.text.l$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C36679l(@NotNull CharSequence string) {
        C35645f0.m144276p(string, "string");
        this.f136509a = string;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i11;
        int i12;
        int i13 = this.f136510b;
        if (i13 != 0) {
            return i13 == 1;
        }
        if (this.f136513e < 0) {
            this.f136510b = 2;
            return false;
        }
        int length = this.f136509a.length();
        int length2 = this.f136509a.length();
        for (int i14 = this.f136511c; i14 < length2; i14++) {
            char cCharAt = this.f136509a.charAt(i14);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i11 = (cCharAt == '\r' && (i12 = i14 + 1) < this.f136509a.length() && this.f136509a.charAt(i12) == '\n') ? 2 : 1;
                length = i14;
                this.f136510b = 1;
                this.f136513e = i11;
                this.f136512d = length;
                return true;
            }
        }
        i11 = -1;
        this.f136510b = 1;
        this.f136513e = i11;
        this.f136512d = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (hasNext()) {
            this.f136510b = 0;
            int i11 = this.f136512d;
            int i12 = this.f136511c;
            this.f136511c = this.f136513e + i11;
            return this.f136509a.subSequence(i12, i11).toString();
        }
        throw new NoSuchElementException();
    }
}
