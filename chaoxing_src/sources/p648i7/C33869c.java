package p648i7;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import org.commonmark.node.Image;
import org.commonmark.node.Node;
import org.commonmark.node.Paragraph;
import org.commonmark.node.SoftLineBreak;
import p617h7.AbstractC33592e;
import p617h7.C33589b;
import p617h7.C33591d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i7.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33869c implements InterfaceC33868b<Paragraph> {
    @Override // p648i7.InterfaceC33868b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<AbstractC33592e> mo136922a(@NonNull Paragraph paragraph) {
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (Node firstChild = paragraph.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            if (firstChild instanceof Image) {
                arrayList.add(new C33589b((Image) firstChild));
                z11 = true;
            } else if (!(firstChild instanceof SoftLineBreak)) {
                arrayList.add(new C33591d(firstChild));
            }
        }
        if (z11) {
            return arrayList;
        }
        arrayList.clear();
        arrayList.add(new C33591d(paragraph));
        return arrayList;
    }
}
