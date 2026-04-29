package com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aivoiceui.C5947R;
import com.hjq.shape.view.ShapeImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MoreChooseView extends ShapeImageView {
    public MoreChooseView(Context context) {
        this(context, null);
    }

    public MoreChooseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    private void m21317a() {
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        getShapeDrawableBuilder().m170142m0(-788486).m170120b0(C5659d.m18810a(getContext(), 6.0f)).m170108R();
        setImageResource(C5947R.drawable.cxai_ic_more_file_choose);
    }

    public MoreChooseView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21317a();
    }
}
