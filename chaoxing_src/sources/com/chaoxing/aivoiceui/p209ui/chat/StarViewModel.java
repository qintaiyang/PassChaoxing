package com.chaoxing.aivoiceui.p209ui.chat;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.platform.star.session.C5871c;
import com.chaoxing.aicore.request.agent.ppt.C5900c;
import com.chaoxing.aicore.request.agent.ppt.C5901d;
import java.util.List;
import p675j6.C35078a;
import p978u5.AbstractC40454m;
import p978u5.C40457p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class StarViewModel extends AndroidViewModel {
    /* renamed from: c */
    public void m20852c(List<AbstractC40454m> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (AbstractC40454m abstractC40454m : list) {
            if (abstractC40454m instanceof C40457p) {
                m20853d((C40457p) abstractC40454m);
            } else if (abstractC40454m instanceof ImageGalleryMessage) {
                m20851b((ImageGalleryMessage) abstractC40454m);
            }
        }
    }

    public StarViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: a */
    public String m20850a(AbstractC40454m abstractC40454m, String str) {
        MessageExtra messageExtraM164476i = abstractC40454m.m164476i();
        if (messageExtraM164476i != null) {
            if (messageExtraM164476i.getSessionStatus() == 1 && messageExtraM164476i.getSessionEndStatus() == -1) {
                return messageExtraM164476i.getSessionName();
            }
            if (messageExtraM164476i.getSessionEndStatus() > 1 && TextUtils.equals(messageExtraM164476i.getSessionName(), str) && C5871c.m19673j().isEmpty()) {
                return "";
            }
        }
        return str;
    }

    /* renamed from: b */
    public final void m20851b(ImageGalleryMessage imageGalleryMessage) {
        ImageGalleryMessage imageGalleryMessageM139138o = C35078a.m139134n().m139138o(imageGalleryMessage.m164478j());
        if (imageGalleryMessageM139138o != null) {
            imageGalleryMessage.m19442B0(imageGalleryMessageM139138o.m19447y0());
            imageGalleryMessage.m19448z0(imageGalleryMessageM139138o.m19445w0());
            MessageCenter.m19324q().m19329E(imageGalleryMessage, new MessageSetting());
        }
    }

    /* renamed from: d */
    public final void m20853d(C40457p c40457p) {
        if (c40457p.m164509A0().getCreateState() != 0) {
            return;
        }
        if (TextUtils.isEmpty(c40457p.m164509A0().getPptId())) {
            C40457p c40457pM19904k = C5900c.m19904k(c40457p.m164478j());
            if (c40457pM19904k != null) {
                m20854e(c40457p, c40457pM19904k);
                return;
            } else {
                C5900c.m19912s(c40457p);
                return;
            }
        }
        if (!TextUtils.isEmpty(c40457p.m164509A0().getExportTaskKey()) && !C5900c.m19905l(c40457p.m164509A0().getTaskKeyTime())) {
            C40457p c40457pM19923i = C5901d.m19918g().m19923i(c40457p.m164509A0().getId());
            if (c40457pM19923i == null) {
                C5901d.m19918g().m19920d(c40457p.m164509A0().getId(), c40457p);
                return;
            } else {
                m20854e(c40457p, c40457pM19923i);
                return;
            }
        }
        C40457p c40457pM19904k2 = C5900c.m19904k(c40457p.m164478j());
        if (c40457pM19904k2 != null) {
            m20854e(c40457p, c40457pM19904k2);
        } else {
            C5900c.m19909p(c40457p);
        }
    }

    /* renamed from: e */
    public final void m20854e(C40457p c40457p, C40457p c40457p2) {
        c40457p.m164512D0(c40457p2.m164515x0());
        MessageCenter.m19324q().m19329E(c40457p, new MessageSetting());
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
