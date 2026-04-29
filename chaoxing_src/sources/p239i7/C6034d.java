package p239i7;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableBody;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableHead;
import org.commonmark.ext.gfm.tables.TableRow;
import org.commonmark.node.Node;
import p229h7.AbstractC5993e;
import p229h7.C5991c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i7.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6034d implements InterfaceC6032b<TableBlock> {
    @Override // p239i7.InterfaceC6032b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<AbstractC5993e> mo20334a(@NonNull TableBlock tableBlock) {
        ArrayList arrayList = new ArrayList();
        for (Node firstChild = tableBlock.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            if ((firstChild instanceof TableHead) || (firstChild instanceof TableBody)) {
                arrayList.addAll(m20340e(firstChild));
            }
        }
        C5991c c5991c = new C5991c(tableBlock);
        c5991c.f18684e = m20338c(arrayList);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(c5991c);
        return arrayList2;
    }

    /* renamed from: c */
    public final List<C5991c.a> m20338c(List<TableRow> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (TableRow tableRow : list) {
            C5991c.a aVar = new C5991c.a();
            aVar.f18685a = 0;
            aVar.f18686b = tableRow;
            aVar.f18687c = m20339d(tableRow);
            arrayList.add(aVar);
        }
        return arrayList;
    }

    /* renamed from: d */
    public final List<TableCell> m20339d(TableRow tableRow) {
        ArrayList arrayList = new ArrayList();
        for (TableCell firstChild = tableRow.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            if (firstChild instanceof TableCell) {
                arrayList.add(firstChild);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public final List<TableRow> m20340e(Node node) {
        ArrayList arrayList = new ArrayList();
        for (TableRow firstChild = node.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            if (firstChild instanceof TableRow) {
                arrayList.add(firstChild);
            }
        }
        return arrayList;
    }
}
