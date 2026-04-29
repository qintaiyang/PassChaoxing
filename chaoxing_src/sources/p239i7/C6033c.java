package p239i7;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import org.commonmark.node.Image;
import org.commonmark.node.Paragraph;
import org.commonmark.node.SoftLineBreak;
import p229h7.AbstractC5993e;
import p229h7.C5990b;
import p229h7.C5992d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i7.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6033c implements InterfaceC6032b<Paragraph> {
    @Override // p239i7.InterfaceC6032b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<AbstractC5993e> mo20334a(@NonNull Paragraph paragraph) {
        ArrayList arrayList = new ArrayList();
        boolean z9 = false;
        for (Image firstChild = paragraph.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            if (firstChild instanceof Image) {
                arrayList.add(new C5990b(firstChild));
                z9 = true;
            } else if (!(firstChild instanceof SoftLineBreak)) {
                arrayList.add(new C5992d(firstChild));
            }
        }
        if (z9) {
            return arrayList;
        }
        arrayList.clear();
        arrayList.add(new C5992d(paragraph));
        return arrayList;
    }
}
