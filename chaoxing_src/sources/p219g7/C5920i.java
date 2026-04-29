package p219g7;

import android.text.TextUtils;
import android.view.View;
import com.alibaba.android.arouter.utils.C3209b;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5547b;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5550e;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5562q;
import java.util.List;
import je.a;
import z30.c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g7.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5920i implements c {
    /* renamed from: c */
    public static AiSearchTextResult m19970c(String str, List<AiSearchTextResult> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    for (AiSearchTextResult aiSearchTextResult : list) {
                        if (aiSearchTextResult.getIndex() == Integer.parseInt(str) && !TextUtils.isEmpty(aiSearchTextResult.getTitle())) {
                            return aiSearchTextResult;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: b */
    public boolean m19972b(String str, a aVar) {
        List list;
        return (aVar == null || (list = (List) aVar.d(C5922k.f18555a)) == null || m19970c(str, list) == null) ? false : true;
    }

    /* renamed from: a */
    public void m19971a(View view, String str, a aVar) {
        List list;
        AiSearchTextResult aiSearchTextResultM19970c;
        C5562q c5562qM18199b;
        if (aVar == null || (list = (List) aVar.d(C5922k.f18555a)) == null || (aiSearchTextResultM19970c = m19970c(str, list)) == null || (c5562qM18199b = C5550e.m18197c().m18199b(view.hashCode())) == null || !c5562qM18199b.m18314s()) {
            return;
        }
        int[] iArrM18312q = c5562qM18199b.m18312q();
        new C5547b(view.getContext(), aiSearchTextResultM19970c.getUrl(), aiSearchTextResultM19970c.getIndex() + C3209b.f5673h + aiSearchTextResultM19970c.getTitle(), aiSearchTextResultM19970c.getIcon()).m18174g(view, iArrM18312q[0], iArrM18312q[1]);
    }
}
