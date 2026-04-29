package com.chaoxing.mobile.webapp;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26119y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PanelTopItem extends RelativeLayout {

    /* renamed from: a */
    public ImageView f84436a;

    /* renamed from: b */
    public TextView f84437b;

    /* renamed from: c */
    public PannelTopBntInfo f84438c;

    /* renamed from: d */
    public Context f84439d;

    public PanelTopItem(Context context) {
        this(context, null);
    }

    public PanelTopItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f84439d = context;
        m91814a();
    }

    /* renamed from: a */
    public void m91814a() {
        LayoutInflater.from(this.f84439d).inflate(C8207R.layout.pw_common_editor_panel_top_item, this);
        this.f84436a = (ImageView) findViewById(C8207R.id.iv_Top_item);
        TextView textView = (TextView) findViewById(C8207R.id.tv_Top_item);
        this.f84437b = textView;
        textView.setVisibility(8);
    }

    public void setData(PannelTopBntInfo topBntInfo) {
        this.f84438c = topBntInfo;
        if (TextUtils.isEmpty(topBntInfo.getName())) {
            C26119y.m106942q(getContext(), topBntInfo.getLogo(), this.f84436a, 0);
            return;
        }
        if (TextUtils.equals(topBntInfo.getName(), CommonEditorBottomOptionsPanel.f84344V0)) {
            this.f84436a.setImageResource(C7662R.drawable.note_richtext_panel_open);
            return;
        }
        if (TextUtils.equals(topBntInfo.getName(), CommonEditorBottomOptionsPanel.f84345W0)) {
            this.f84436a.setImageResource(C7662R.drawable.note_richtext_pic_voice);
            return;
        }
        if (TextUtils.equals(topBntInfo.getName(), CommonEditorBottomOptionsPanel.f84346X0)) {
            this.f84436a.setImageResource(C7662R.drawable.note_richtext_pic_camera);
        } else if (TextUtils.equals(topBntInfo.getName(), CommonEditorBottomOptionsPanel.f84347Y0)) {
            this.f84436a.setImageResource(C7662R.drawable.note_font_select);
        } else if (TextUtils.equals(topBntInfo.getName(), CommonEditorBottomOptionsPanel.f84348Z0)) {
            this.f84436a.setImageResource(C7662R.drawable.note_style_select);
        }
    }
}
