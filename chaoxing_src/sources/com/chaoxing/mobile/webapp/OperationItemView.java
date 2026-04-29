package com.chaoxing.mobile.webapp;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OperationItemView extends RelativeLayout {

    /* renamed from: a */
    public ImageView f84434a;

    /* renamed from: b */
    public TextView f84435b;

    public OperationItemView(Context context) {
        super(context);
        m91813b();
    }

    /* renamed from: b */
    public final void m91813b() {
        setGravity(17);
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.view_operation_item, this);
        this.f84434a = (ImageView) viewInflate.findViewById(C25727R.id.iv_operation_item);
        this.f84435b = (TextView) viewInflate.findViewById(C25727R.id.tv_operation_item);
    }

    public OperationItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m91813b();
    }

    /* renamed from: a */
    public static final int m91812a(Context context, String name) {
        return context.getResources().getIdentifier(name, "drawable", context.getPackageName());
    }

    public void setOperationItem(BottomTool bottomTool) {
        String logo = bottomTool.getInfo().getLogo();
        if (logo.contains("http")) {
            C26119y.m106940p(getContext(), logo, this.f84434a);
        } else {
            this.f84434a.setImageResource(m91812a(getContext(), logo));
        }
        this.f84435b.setText(bottomTool.getInfo().getTitle());
    }
}
