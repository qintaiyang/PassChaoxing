package p648i7;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableBody;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableHead;
import org.commonmark.ext.gfm.tables.TableRow;
import org.commonmark.node.Node;
import p617h7.AbstractC33592e;
import p617h7.C33590c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i7.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33870d implements InterfaceC33868b<TableBlock> {
    @Override // p648i7.InterfaceC33868b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<AbstractC33592e> mo136922a(@NonNull TableBlock tableBlock) {
        ArrayList arrayList = new ArrayList();
        for (Node firstChild = tableBlock.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            if ((firstChild instanceof TableHead) || (firstChild instanceof TableBody)) {
                arrayList.addAll(m136928e(firstChild));
            }
        }
        C33590c c33590c = new C33590c(tableBlock);
        c33590c.f128382e = m136926c(arrayList);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(c33590c);
        return arrayList2;
    }

    /* renamed from: c */
    public final List<C33590c.a> m136926c(List<TableRow> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (TableRow tableRow : list) {
            C33590c.a aVar = new C33590c.a();
            aVar.f128383a = 0;
            aVar.f128384b = tableRow;
            aVar.f128385c = m136927d(tableRow);
            arrayList.add(aVar);
        }
        return arrayList;
    }

    /* renamed from: d */
    public final List<TableCell> m136927d(TableRow tableRow) {
        ArrayList arrayList = new ArrayList();
        for (Node firstChild = tableRow.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            if (firstChild instanceof TableCell) {
                arrayList.add((TableCell) firstChild);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public final List<TableRow> m136928e(Node node) {
        ArrayList arrayList = new ArrayList();
        for (Node firstChild = node.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            if (firstChild instanceof TableRow) {
                arrayList.add((TableRow) firstChild);
            }
        }
        return arrayList;
    }
}
