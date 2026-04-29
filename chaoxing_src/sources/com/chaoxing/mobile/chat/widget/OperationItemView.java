package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.chat.C8623i;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class OperationItemView extends RelativeLayout {

    /* renamed from: a */
    public ImageView f34240a;

    /* renamed from: b */
    public TextView f34241b;

    public OperationItemView(Context context) {
        super(context);
        m38823a();
    }

    /* renamed from: a */
    public final void m38823a() {
        setGravity(17);
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.view_operation_item, this);
        this.f34240a = (ImageView) viewInflate.findViewById(C25727R.id.iv_operation_item);
        this.f34241b = (TextView) viewInflate.findViewById(C25727R.id.tv_operation_item);
    }

    public void setOperationItem(C8623i operationItem) {
        this.f34240a.setImageResource(operationItem.m32542a());
        this.f34241b.setText(operationItem.m32543b());
        if (operationItem.m32543b() == C25727R.string.attach_mission_libarary) {
            this.f34241b.setTextColor(getResources().getColor(C25727R.color.chaoxing_blue));
        } else {
            this.f34241b.setTextColor(getResources().getColor(C25727R.color.color_666666));
        }
    }

    public OperationItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m38823a();
    }
}
