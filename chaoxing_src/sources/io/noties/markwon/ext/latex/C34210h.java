package io.noties.markwon.ext.latex;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.utils.C3734b;
import g40.AbstractC33245i;
import java.util.regex.Pattern;
import org.commonmark.node.Node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.ext.latex.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34210h extends AbstractC33245i {

    /* renamed from: g */
    public static final Pattern f129644g = Pattern.compile("(\\${2})([\\s\\S]+?)(\\${2})|(\\$)([\\s\\S]+?)(\\$)");

    @Override // g40.AbstractC33245i
    @Nullable
    /* renamed from: e */
    public Node mo134917e() {
        String strSubstring;
        String strM134926d = m134926d(f129644g);
        if (TextUtils.isEmpty(strM134926d)) {
            return null;
        }
        if (strM134926d.startsWith(C3734b.f7395c) && strM134926d.endsWith(C3734b.f7395c)) {
            strSubstring = strM134926d.substring(2, strM134926d.length() - 2);
        } else if (!strM134926d.startsWith("$") || !strM134926d.endsWith("$")) {
            strSubstring = null;
        } else {
            if (strM134926d.startsWith(C3734b.f7395c) || strM134926d.endsWith(C3734b.f7395c)) {
                return null;
            }
            int iLastIndexOf = this.f127667c.lastIndexOf(strM134926d);
            if (iLastIndexOf > 0 && this.f127667c.charAt(iLastIndexOf - 1) == '$') {
                return null;
            }
            strSubstring = strM134926d.substring(1, strM134926d.length() - 1);
        }
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        C34211i c34211i = new C34211i();
        c34211i.m137515b(strSubstring);
        return c34211i;
    }

    @Override // g40.AbstractC33245i
    /* renamed from: o */
    public char mo134918o() {
        return '$';
    }
}
