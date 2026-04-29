package p617h7;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.List;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableRow;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h7.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33590c extends AbstractC33592e {

    /* renamed from: e */
    public List<a> f128382e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h7.c$a */
    public static class a {

        /* renamed from: a */
        public int f128383a;

        /* renamed from: b */
        public TableRow f128384b;

        /* renamed from: c */
        public List<TableCell> f128385c;
    }

    public C33590c(TableBlock tableBlock) {
        this.f128386a = tableBlock;
    }

    @Override // p617h7.AbstractC33592e
    /* renamed from: d */
    public boolean mo135887d(@NonNull AbstractC33592e abstractC33592e) {
        return TextUtils.equals(getClass().getSimpleName(), abstractC33592e.getClass().getSimpleName());
    }
}
