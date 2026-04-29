package p229h7;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.List;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableRow;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h7.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5991c extends AbstractC5993e {

    /* renamed from: e */
    public List<a> f18684e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h7.c$a */
    public static class a {

        /* renamed from: a */
        public int f18685a;

        /* renamed from: b */
        public TableRow f18686b;

        /* renamed from: c */
        public List<TableCell> f18687c;
    }

    public C5991c(TableBlock tableBlock) {
        this.f18688a = tableBlock;
    }

    @Override // p229h7.AbstractC5993e
    /* renamed from: d */
    public boolean mo20169d(@NonNull AbstractC5993e abstractC5993e) {
        return TextUtils.equals(getClass().getSimpleName(), abstractC5993e.getClass().getSimpleName());
    }
}
