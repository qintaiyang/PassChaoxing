package p599g7;

import android.text.TextUtils;
import android.view.View;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6073b;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6076e;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6088q;
import java.util.List;
import je.C35139a;
import z30.InterfaceC41868c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g7.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33270i implements InterfaceC41868c {
    /* renamed from: c */
    public static AiSearchTextResult m135047c(String str, List<AiSearchTextResult> list) {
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

    @Override // z30.InterfaceC41868c
    /* renamed from: b */
    public boolean mo135049b(String str, C35139a c35139a) {
        List list;
        return (c35139a == null || (list = (List) c35139a.mo137821d(C33272k.f127732a)) == null || m135047c(str, list) == null) ? false : true;
    }

    @Override // z30.InterfaceC41868c
    /* renamed from: a */
    public void mo135048a(View view, String str, C35139a c35139a) {
        List list;
        AiSearchTextResult aiSearchTextResultM135047c;
        C6088q c6088qM21448b;
        if (c35139a == null || (list = (List) c35139a.mo137821d(C33272k.f127732a)) == null || (aiSearchTextResultM135047c = m135047c(str, list)) == null || (c6088qM21448b = C6076e.m21446c().m21448b(view.hashCode())) == null || !c6088qM21448b.m21563s()) {
            return;
        }
        int[] iArrM21561q = c6088qM21448b.m21561q();
        new C6073b(view.getContext(), aiSearchTextResultM135047c.getUrl(), aiSearchTextResultM135047c.getIndex() + C3734b.f7400h + aiSearchTextResultM135047c.getTitle(), aiSearchTextResultM135047c.getIcon()).m21423g(view, iArrM21561q[0], iArrM21561q[1]);
    }
}
