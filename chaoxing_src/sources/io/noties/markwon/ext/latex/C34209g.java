package io.noties.markwon.ext.latex;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import g40.AbstractC33245i;
import java.util.regex.Pattern;
import org.commonmark.node.Node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.ext.latex.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34209g extends AbstractC33245i {

    /* renamed from: g */
    public static final Pattern f129643g = Pattern.compile("(\\\\\\(([\\s\\S]+?)\\\\\\))|(\\\\\\[([\\s\\S]+?)\\\\])");

    @Override // g40.AbstractC33245i
    @Nullable
    /* renamed from: e */
    public Node mo134917e() {
        String strM134926d = m134926d(f129643g);
        if (TextUtils.isEmpty(strM134926d)) {
            return null;
        }
        String strSubstring = strM134926d.substring(2, strM134926d.length() - 2);
        C34211i c34211i = new C34211i();
        c34211i.m137515b(strSubstring);
        return c34211i;
    }

    @Override // g40.AbstractC33245i
    /* renamed from: o */
    public char mo134918o() {
        return '\\';
    }
}
