package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.DragEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.ConversationAdapter;
import com.fanzhou.widget.TabButton;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TabNumberView extends RelativeLayout {

    /* renamed from: a */
    public TabButton f34281a;

    /* renamed from: b */
    public TabButton f34282b;

    /* renamed from: c */
    public TextView f34283c;

    /* renamed from: d */
    public InterfaceC10173c f34284d;

    /* renamed from: e */
    public ViewOnTouchListenerC10240s0 f34285e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.TabNumberView$a */
    public class C10171a extends ViewOnTouchListenerC10240s0 {
        public C10171a(Context context) {
            super(context);
        }

        @Override // com.chaoxing.mobile.chat.widget.ViewOnTouchListenerC10240s0, com.chaoxing.mobile.chat.widget.MsgCountView.InterfaceC10166d
        /* renamed from: a */
        public void mo35764a(ConversationInfo conversationInfo) {
            super.mo35764a(conversationInfo);
            if (TabNumberView.this.f34284d != null) {
                TabNumberView.this.f34284d.mo38851a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.TabNumberView$b */
    public class ViewOnDragListenerC10172b implements View.OnDragListener {
        public ViewOnDragListenerC10172b() {
        }

        @Override // android.view.View.OnDragListener
        public boolean onDrag(View v11, DragEvent event) {
            int action = event.getAction();
            if (action != 2) {
                C6335d.m22919d().mo22905d(ConversationAdapter.f30857o, "action:" + action + "; x=" + event.getX() + ";y=" + event.getY());
            }
            switch (action) {
                case 1:
                    if (!event.getClipDescription().hasMimeType("text/plain")) {
                        return false;
                    }
                    v11.setVisibility(8);
                    return true;
                case 3:
                    v11.setVisibility(0);
                    v11.setOnDragListener(null);
                case 2:
                    return true;
                case 4:
                    if (TabNumberView.this.f34284d != null) {
                        TabNumberView.this.f34284d.mo38851a();
                    }
                    v11.setOnDragListener(null);
                    return true;
                case 5:
                case 6:
                    return true;
                default:
                    return false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.TabNumberView$c */
    public interface InterfaceC10173c {
        /* renamed from: a */
        void mo38851a();
    }

    public TabNumberView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f34285e = new C10171a(getContext());
    }

    private void setOnDragListener(View view) {
        view.setOnDragListener(new ViewOnDragListenerC10172b());
    }

    public TabButton getTabButton() {
        return this.f34281a;
    }

    public TabButton getTabButtonNoText() {
        return this.f34282b;
    }

    public void setOnDragViewListener(InterfaceC10173c onDragViewListener) {
        this.f34284d = onDragViewListener;
        this.f34283c.setOnTouchListener(null);
        if (onDragViewListener != null) {
            this.f34283c.setOnTouchListener(this.f34285e);
        }
    }

    public TabNumberView(Context context) {
        super(context);
        this.f34285e = new C10171a(getContext());
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f34281a = (TabButton) C6783l.m24761k(this, C8207R.id.tabButton);
        this.f34283c = (TextView) C6783l.m24761k(this, C8207R.id.tv_unread_count);
        this.f34282b = (TabButton) C6783l.m24761k(this, C8207R.id.tabButtonNoText);
    }

    public void setNumText(String numText) {
        if (!TextUtils.isEmpty(numText) && !"0".equals(numText)) {
            this.f34283c.setVisibility(0);
            this.f34283c.setText(new SpannableStringBuilder(numText));
        } else {
            this.f34283c.setVisibility(8);
        }
    }
}
