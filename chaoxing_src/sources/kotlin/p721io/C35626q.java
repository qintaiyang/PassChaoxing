package kotlin.p721io;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C35645f0;
import kotlin.sequences.InterfaceC36625m;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.io.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35626q implements InterfaceC36625m<String> {

    /* renamed from: a */
    @NotNull
    public final BufferedReader f133636a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.io.q$a */
    public static final class a implements Iterator<String>, InterfaceC39452a {

        /* renamed from: a */
        public String f133637a;

        /* renamed from: b */
        public boolean f133638b;

        public a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            if (this.f133637a == null && !this.f133638b) {
                String line = C35626q.this.f133636a.readLine();
                this.f133637a = line;
                if (line == null) {
                    this.f133638b = true;
                }
            }
            return this.f133637a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            if (hasNext()) {
                String str = this.f133637a;
                this.f133637a = null;
                C35645f0.m144273m(str);
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public C35626q(@NotNull BufferedReader reader) {
        C35645f0.m144276p(reader, "reader");
        this.f133636a = reader;
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<String> iterator() {
        return new a();
    }
}
