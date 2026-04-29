package org.hamcrest;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.text.C36700v0;
import org.hamcrest.internal.ArrayIterator;
import org.hamcrest.internal.SelfDescribingValueIterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class BaseDescription implements Description {
    private void toJavaSyntax(String str) {
        append(C36700v0.f136558b);
        for (int i11 = 0; i11 < str.length(); i11++) {
            toJavaSyntax(str.charAt(i11));
        }
        append(C36700v0.f136558b);
    }

    public abstract void append(char c11);

    public void append(String str) {
        for (int i11 = 0; i11 < str.length(); i11++) {
            append(str.charAt(i11));
        }
    }

    @Override // org.hamcrest.Description
    public Description appendList(String str, String str2, String str3, Iterable<? extends SelfDescribing> iterable) {
        return appendList(str, str2, str3, iterable.iterator());
    }

    @Override // org.hamcrest.Description
    public <T> Description appendValueList(String str, String str2, String str3, T... tArr) {
        return appendValueList(str, str2, str3, Arrays.asList(tArr));
    }

    private Description appendList(String str, String str2, String str3, Iterator<? extends SelfDescribing> it) {
        append(str);
        boolean z11 = false;
        while (it.hasNext()) {
            if (z11) {
                append(str2);
            }
            appendDescriptionOf(it.next());
            z11 = true;
        }
        append(str3);
        return this;
    }

    @Override // org.hamcrest.Description
    public Description appendValue(Object obj) {
        if (obj == null) {
            append("null");
            return this;
        }
        if (obj instanceof String) {
            toJavaSyntax((String) obj);
            return this;
        }
        if (obj instanceof Character) {
            append(C36700v0.f136558b);
            toJavaSyntax(((Character) obj).charValue());
            append(C36700v0.f136558b);
            return this;
        }
        if (obj instanceof Short) {
            append(C36700v0.f136561e);
            append(descriptionOf(obj));
            append("s>");
            return this;
        }
        if (obj instanceof Long) {
            append(C36700v0.f136561e);
            append(descriptionOf(obj));
            append("L>");
            return this;
        }
        if (obj instanceof Float) {
            append(C36700v0.f136561e);
            append(descriptionOf(obj));
            append("F>");
            return this;
        }
        if (obj.getClass().isArray()) {
            appendValueList("[", ", ", "]", new ArrayIterator(obj));
            return this;
        }
        append(C36700v0.f136561e);
        append(descriptionOf(obj));
        append(C36700v0.f136562f);
        return this;
    }

    @Override // org.hamcrest.Description
    public <T> Description appendValueList(String str, String str2, String str3, Iterable<T> iterable) {
        return appendValueList(str, str2, str3, iterable.iterator());
    }

    private <T> Description appendValueList(String str, String str2, String str3, Iterator<T> it) {
        return appendList(str, str2, str3, new SelfDescribingValueIterator(it));
    }

    private String descriptionOf(Object obj) {
        try {
            return String.valueOf(obj);
        } catch (Exception unused) {
            return obj.getClass().getName() + "@" + Integer.toHexString(obj.hashCode());
        }
    }

    @Override // org.hamcrest.Description
    public Description appendDescriptionOf(SelfDescribing selfDescribing) {
        selfDescribing.describeTo(this);
        return this;
    }

    @Override // org.hamcrest.Description
    public Description appendText(String str) {
        append(str);
        return this;
    }

    private void toJavaSyntax(char c11) {
        if (c11 == '\t') {
            append("\\t");
            return;
        }
        if (c11 == '\n') {
            append("\\n");
            return;
        }
        if (c11 == '\r') {
            append("\\r");
        } else if (c11 != '\"') {
            append(c11);
        } else {
            append("\\\"");
        }
    }
}
