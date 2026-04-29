package com.chaoxing.aivoiceui.p209ui.chat.adapter.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5805k;
import com.chaoxing.aicore.platform.robot.C5852a;
import com.chaoxing.aivoiceui.C5947R;
import java.util.List;
import p978u5.AbstractC40454m;
import p978u5.C40459r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMessageSourceView extends RelativeLayout {

    /* renamed from: a */
    public TextView f18070a;

    public AiMessageSourceView(Context context) {
        this(context, null);
    }

    public AiMessageSourceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AiMessageSourceView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21073a();
    }

    private void setSourceByOtherPlatform(AbstractC40454m abstractC40454m) {
        List<AiSearchTextResult> listM19375d = C5805k.m19375d(abstractC40454m);
        if (listM19375d == null || listM19375d.isEmpty()) {
            String strM19610b = C5852a.m19610b(abstractC40454m);
            if (!TextUtils.isEmpty(strM19610b)) {
                this.f18070a.setText(String.format(getContext().getString(C5947R.string.cxai_from_robot_source), strM19610b));
                setVisibility(0);
            } else if (!TextUtils.isEmpty(abstractC40454m.m164474h())) {
                this.f18070a.setText(String.format(getContext().getString(C5947R.string.cxai_from_robot), abstractC40454m.m164474h()));
                setVisibility(0);
            }
        }
    }

    private void setSourceByStarPlatform(AbstractC40454m abstractC40454m) {
        if (!TextUtils.isEmpty(abstractC40454m.m164474h())) {
            this.f18070a.setText(String.format(getContext().getString(C5947R.string.cxai_from_robot), abstractC40454m.m164474h()));
            setVisibility(0);
        } else if (abstractC40454m instanceof C40459r) {
            C40459r c40459r = (C40459r) abstractC40454m;
            if (c40459r.m164527w0() != null && c40459r.m164527w0().getSourceType() == 1) {
                this.f18070a.setText(getContext().getString(C5947R.string.cxai_content_generated_by_ai));
                setVisibility(0);
            }
        }
    }

    /* renamed from: a */
    public final void m21073a() {
        this.f18070a = (TextView) View.inflate(getContext(), C5947R.layout.cxai_view_message_source, this).findViewById(C5947R.id.tv_source);
    }

    public void setData(AbstractC40454m abstractC40454m) {
        if (abstractC40454m.m164495s() != null && !abstractC40454m.m164495s().m19484f()) {
            return;
        }
        if (abstractC40454m.m164488o() == AiPlatform.star) {
            setSourceByStarPlatform(abstractC40454m);
        } else {
            setSourceByOtherPlatform(abstractC40454m);
        }
    }
}
