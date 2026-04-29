package com.chaoxing.aivoiceui.p176ui.chat.adapter.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5279k;
import com.chaoxing.aicore.platform.robot.C5326a;
import com.chaoxing.aivoiceui.C5421R;
import java.util.List;
import p363u5.AbstractC7384m;
import p363u5.C7389r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMessageSourceView extends RelativeLayout {

    /* renamed from: a */
    public TextView f16343a;

    public AiMessageSourceView(Context context) {
        this(context, null);
    }

    public AiMessageSourceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AiMessageSourceView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17822a();
    }

    private void setSourceByOtherPlatform(AbstractC7384m abstractC7384m) {
        List<AiSearchTextResult> listM16115d = C5279k.m16115d(abstractC7384m);
        if (listM16115d == null || listM16115d.isEmpty()) {
            String strM16350b = C5326a.m16350b(abstractC7384m);
            if (!TextUtils.isEmpty(strM16350b)) {
                this.f16343a.setText(String.format(getContext().getString(C5421R.string.cxai_from_robot_source), strM16350b));
                setVisibility(0);
            } else if (!TextUtils.isEmpty(abstractC7384m.m24696h())) {
                this.f16343a.setText(String.format(getContext().getString(C5421R.string.cxai_from_robot), abstractC7384m.m24696h()));
                setVisibility(0);
            }
        }
    }

    private void setSourceByStarPlatform(AbstractC7384m abstractC7384m) {
        if (!TextUtils.isEmpty(abstractC7384m.m24696h())) {
            this.f16343a.setText(String.format(getContext().getString(C5421R.string.cxai_from_robot), abstractC7384m.m24696h()));
            setVisibility(0);
        } else if (abstractC7384m instanceof C7389r) {
            C7389r c7389r = (C7389r) abstractC7384m;
            if (c7389r.m24749w0() != null && c7389r.m24749w0().getSourceType() == 1) {
                this.f16343a.setText(getContext().getString(C5421R.string.cxai_content_generated_by_ai));
                setVisibility(0);
            }
        }
    }

    /* renamed from: a */
    public final void m17822a() {
        this.f16343a = (TextView) View.inflate(getContext(), C5421R.layout.cxai_view_message_source, this).findViewById(C5421R.id.tv_source);
    }

    public void setData(AbstractC7384m abstractC7384m) {
        if (abstractC7384m.m24717s() != null && !abstractC7384m.m24717s().m16224f()) {
            return;
        }
        if (abstractC7384m.m24710o() == AiPlatform.star) {
            setSourceByStarPlatform(abstractC7384m);
        } else {
            setSourceByOtherPlatform(abstractC7384m);
        }
    }
}
