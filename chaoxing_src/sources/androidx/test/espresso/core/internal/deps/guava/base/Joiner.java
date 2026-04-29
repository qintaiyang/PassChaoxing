package androidx.test.espresso.core.internal.deps.guava.base;

import java.io.IOException;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class Joiner {
    private final String separator;

    public Appendable appendTo(Appendable appendable, Iterator it) throws IOException {
        Preconditions.checkNotNull(appendable);
        if (it.hasNext()) {
            appendable.append(toString(it.next()));
            while (it.hasNext()) {
                appendable.append(this.separator);
                appendable.append(toString(it.next()));
            }
        }
        return appendable;
    }

    public final String join(Iterable iterable) {
        return join(iterable.iterator());
    }

    /* renamed from: on */
    public static Joiner m2172on(String str) {
        return new Joiner(str);
    }

    public final String join(Iterator it) {
        return appendTo(new StringBuilder(), it).toString();
    }

    private Joiner(String str) {
        this.separator = (String) Preconditions.checkNotNull(str);
    }

    public CharSequence toString(Object obj) {
        obj.getClass();
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    public final StringBuilder appendTo(StringBuilder sb2, Iterator it) {
        try {
            appendTo((Appendable) sb2, it);
            return sb2;
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }
}
