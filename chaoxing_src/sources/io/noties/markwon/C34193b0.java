package io.noties.markwon;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C34193b0 implements Appendable, CharSequence {

    /* renamed from: a */
    public final StringBuilder f129586a;

    /* renamed from: b */
    public final Deque<a> f129587b;

    public C34193b0() {
        this("");
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.b0$a */
    public static class a {

        /* renamed from: a */
        public final Object f129588a;

        /* renamed from: b */
        public int f129589b;

        /* renamed from: c */
        public int f129590c;

        /* renamed from: d */
        public final int f129591d;

        public a(@NonNull Object obj, int i11, int i12, int i13) {
            this.f129588a = obj;
            this.f129589b = i11;
            this.f129590c = i12;
            this.f129591d = i13;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.b0$b */
    public static class b extends SpannableStringBuilder {
        public b(CharSequence charSequence) {
            super(charSequence);
        }
    }

    public C34193b0(@NonNull CharSequence charSequence) {
        this.f129587b = new ArrayDeque(8);
        this.f129586a = new StringBuilder(charSequence);
        m137415g(0, charSequence);
    }

    @VisibleForTesting
    /* renamed from: i */
    public static boolean m137406i(int i11, int i12, int i13) {
        return i13 > i12 && i12 >= 0 && i13 <= i11;
    }

    /* renamed from: o */
    public static void m137407o(@NonNull C34193b0 c34193b0, @Nullable Object obj, int i11, int i12) {
        if (obj == null || !m137406i(c34193b0.length(), i11, i12)) {
            return;
        }
        m137408p(c34193b0, obj, i11, i12);
    }

    /* renamed from: p */
    public static void m137408p(@NonNull C34193b0 c34193b0, @Nullable Object obj, int i11, int i12) {
        if (obj != null) {
            if (!obj.getClass().isArray()) {
                c34193b0.m137421n(obj, i11, i12, 33);
                return;
            }
            for (Object obj2 : (Object[]) obj) {
                m137408p(c34193b0, obj2, i11, i12);
            }
        }
    }

    @Override // java.lang.Appendable
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C34193b0 append(char c11) {
        this.f129586a.append(c11);
        return this;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i11) {
        return this.f129586a.charAt(i11);
    }

    public void clear() {
        this.f129586a.setLength(0);
        this.f129587b.clear();
    }

    @NonNull
    /* renamed from: f */
    public C34193b0 m137414f(@NonNull String str) {
        this.f129586a.append(str);
        return this;
    }

    /* renamed from: g */
    public final void m137415g(int i11, @Nullable CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            boolean z11 = spanned instanceof b;
            Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
            int length = spans != null ? spans.length : 0;
            if (length > 0) {
                if (!z11) {
                    for (int i12 = 0; i12 < length; i12++) {
                        Object obj = spans[i12];
                        m137421n(obj, spanned.getSpanStart(obj) + i11, spanned.getSpanEnd(obj) + i11, spanned.getSpanFlags(obj));
                    }
                    return;
                }
                for (int i13 = length - 1; i13 >= 0; i13--) {
                    Object obj2 = spans[i13];
                    m137421n(obj2, spanned.getSpanStart(obj2) + i11, spanned.getSpanEnd(obj2) + i11, spanned.getSpanFlags(obj2));
                }
            }
        }
    }

    /* renamed from: j */
    public char m137417j() {
        return this.f129586a.charAt(length() - 1);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f129586a.length();
    }

    @NonNull
    /* renamed from: m */
    public C34193b0 m137420m(@NonNull Object obj, int i11, int i12) {
        return m137421n(obj, i11, i12, 33);
    }

    @NonNull
    /* renamed from: n */
    public C34193b0 m137421n(@NonNull Object obj, int i11, int i12, int i13) {
        this.f129587b.push(new a(obj, i11, i12, i13));
        return this;
    }

    @NonNull
    /* renamed from: q */
    public SpannableStringBuilder m137422q() {
        b bVar = new b(this.f129586a);
        for (a aVar : this.f129587b) {
            bVar.setSpan(aVar.f129588a, aVar.f129589b, aVar.f129590c, aVar.f129591d);
        }
        return bVar;
    }

    @Override // java.lang.CharSequence
    @NonNull
    public String toString() {
        return this.f129586a.toString();
    }

    @Override // java.lang.Appendable
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C34193b0 append(@NonNull CharSequence charSequence) {
        m137415g(length(), charSequence);
        this.f129586a.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    @NonNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C34193b0 append(CharSequence charSequence, int i11, int i12) {
        CharSequence charSequenceSubSequence = charSequence.subSequence(i11, i12);
        m137415g(length(), charSequenceSubSequence);
        this.f129586a.append(charSequenceSubSequence);
        return this;
    }

    @NonNull
    /* renamed from: d */
    public C34193b0 m137412d(@NonNull CharSequence charSequence, @NonNull Object obj) {
        int length = length();
        append(charSequence);
        m137419l(obj, length);
        return this;
    }

    @NonNull
    /* renamed from: e */
    public C34193b0 m137413e(@NonNull CharSequence charSequence, @NonNull Object obj, int i11) {
        int length = length();
        append(charSequence);
        m137421n(obj, length, length(), i11);
        return this;
    }

    @NonNull
    /* renamed from: h */
    public List<a> m137416h(int i11, int i12) {
        int i13;
        int length = length();
        if (!m137406i(length, i11, i12)) {
            return Collections.EMPTY_LIST;
        }
        if (i11 == 0 && length == i12) {
            ArrayList arrayList = new ArrayList(this.f129587b);
            Collections.reverse(arrayList);
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(0);
        Iterator<a> itDescendingIterator = this.f129587b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            a next = itDescendingIterator.next();
            int i14 = next.f129589b;
            if ((i14 >= i11 && i14 < i12) || (((i13 = next.f129590c) <= i12 && i13 > i11) || (i14 < i11 && i13 > i12))) {
                arrayList2.add(next);
            }
        }
        return Collections.unmodifiableList(arrayList2);
    }

    @NonNull
    /* renamed from: k */
    public CharSequence m137418k(int i11) {
        a next;
        int i12;
        int length = length();
        b bVar = new b(this.f129586a.subSequence(i11, length));
        Iterator<a> it = this.f129587b.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            int i13 = next.f129589b;
            if (i13 >= i11 && (i12 = next.f129590c) <= length) {
                bVar.setSpan(next.f129588a, i13 - i11, i12 - i11, 33);
                it.remove();
            }
        }
        this.f129586a.replace(i11, length, "");
        return bVar;
    }

    @NonNull
    /* renamed from: l */
    public C34193b0 m137419l(@NonNull Object obj, int i11) {
        return m137420m(obj, i11, length());
    }

    @NonNull
    /* renamed from: r */
    public CharSequence m137423r() {
        return m137422q();
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i11, int i12) {
        List<a> listM137416h = m137416h(i11, i12);
        if (listM137416h.isEmpty()) {
            return this.f129586a.subSequence(i11, i12);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f129586a.subSequence(i11, i12));
        int length = spannableStringBuilder.length();
        for (a aVar : listM137416h) {
            int iMax = Math.max(0, aVar.f129589b - i11);
            spannableStringBuilder.setSpan(aVar.f129588a, iMax, Math.min(length, (aVar.f129590c - aVar.f129589b) + iMax), aVar.f129591d);
        }
        return spannableStringBuilder;
    }
}
