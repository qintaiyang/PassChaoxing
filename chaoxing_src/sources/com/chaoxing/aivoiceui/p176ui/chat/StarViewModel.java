package com.chaoxing.aivoiceui.p176ui.chat;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.platform.star.session.C5345c;
import com.chaoxing.aicore.request.agent.ppt.C5374c;
import com.chaoxing.aicore.request.agent.ppt.C5375d;
import java.util.List;
import p248j6.C6084a;
import p363u5.AbstractC7384m;
import p363u5.C7387p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class StarViewModel extends AndroidViewModel {
    /* renamed from: c */
    public void m17593c(List<AbstractC7384m> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (AbstractC7384m abstractC7384m : list) {
            if (abstractC7384m instanceof C7387p) {
                m17594d((C7387p) abstractC7384m);
            } else if (abstractC7384m instanceof ImageGalleryMessage) {
                m17592b((ImageGalleryMessage) abstractC7384m);
            }
        }
    }

    public StarViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: a */
    public String m17591a(AbstractC7384m abstractC7384m, String str) {
        MessageExtra messageExtraM24698i = abstractC7384m.m24698i();
        if (messageExtraM24698i != null) {
            if (messageExtraM24698i.getSessionStatus() == 1 && messageExtraM24698i.getSessionEndStatus() == -1) {
                return messageExtraM24698i.getSessionName();
            }
            if (messageExtraM24698i.getSessionEndStatus() > 1 && TextUtils.equals(messageExtraM24698i.getSessionName(), str) && C5345c.m16413j().isEmpty()) {
                return "";
            }
        }
        return str;
    }

    /* renamed from: b */
    public final void m17592b(ImageGalleryMessage imageGalleryMessage) {
        ImageGalleryMessage imageGalleryMessageM20434o = C6084a.m20430n().m20434o(imageGalleryMessage.m24700j());
        if (imageGalleryMessageM20434o != null) {
            imageGalleryMessage.m16182B0(imageGalleryMessageM20434o.m16187y0());
            imageGalleryMessage.m16188z0(imageGalleryMessageM20434o.m16185w0());
            MessageCenter.m16064q().m16069E(imageGalleryMessage, new MessageSetting());
        }
    }

    /* renamed from: d */
    public final void m17594d(C7387p c7387p) {
        if (c7387p.m24731A0().getCreateState() != 0) {
            return;
        }
        if (TextUtils.isEmpty(c7387p.m24731A0().getPptId())) {
            C7387p c7387pM16645k = C5374c.m16645k(c7387p.m24700j());
            if (c7387pM16645k != null) {
                m17595e(c7387p, c7387pM16645k);
                return;
            } else {
                C5374c.m16653s(c7387p);
                return;
            }
        }
        if (!TextUtils.isEmpty(c7387p.m24731A0().getExportTaskKey()) && !C5374c.m16646l(c7387p.m24731A0().getTaskKeyTime())) {
            C7387p c7387pM16664i = C5375d.m16659g().m16664i(c7387p.m24731A0().getId());
            if (c7387pM16664i == null) {
                C5375d.m16659g().m16661d(c7387p.m24731A0().getId(), c7387p);
                return;
            } else {
                m17595e(c7387p, c7387pM16664i);
                return;
            }
        }
        C7387p c7387pM16645k2 = C5374c.m16645k(c7387p.m24700j());
        if (c7387pM16645k2 != null) {
            m17595e(c7387p, c7387pM16645k2);
        } else {
            C5374c.m16650p(c7387p);
        }
    }

    /* renamed from: e */
    public final void m17595e(C7387p c7387p, C7387p c7387p2) {
        c7387p.m24734D0(c7387p2.m24737x0());
        MessageCenter.m16064q().m16069E(c7387p, new MessageSetting());
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
