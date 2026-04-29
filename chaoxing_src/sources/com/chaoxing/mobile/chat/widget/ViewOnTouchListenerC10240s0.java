package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.widget.MsgCountView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.widget.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewOnTouchListenerC10240s0 implements View.OnTouchListener, MsgCountView.InterfaceC10166d {

    /* renamed from: a */
    public WindowManager f34669a;

    /* renamed from: b */
    public WindowManager.LayoutParams f34670b;

    /* renamed from: c */
    public MsgCountView f34671c;

    /* renamed from: d */
    public View f34672d;

    /* renamed from: a */
    public void mo35764a(ConversationInfo conversationInfo) {
        if (this.f34671c.getParent() != null) {
            this.f34669a.removeView(this.f34671c);
        }
    }

    @Override // com.chaoxing.mobile.chat.widget.MsgCountView.InterfaceC10166d
    public void reset() {
        if (this.f34671c.getParent() != null) {
            this.f34669a.removeView(this.f34671c);
        }
        this.f34672d.setVisibility(0);
    }

    public ViewOnTouchListenerC10240s0(Context context) {
        this.f34671c = new MsgCountView(context);
        this.f34669a = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f34670b = layoutParams;
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.format = -3;
        this.f34671c.setOnCountViewChangeListener(this);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent event) {
        if (event.getAction() == 0) {
            this.f34672d = v11;
            v11.setVisibility(4);
            v11.getLocationOnScreen(new int[2]);
            this.f34671c.m38821k(r2[0] + (v11.getWidth() / 2), r2[1] + (v11.getHeight() / 2), ((TextView) v11).getText().toString(), (ConversationInfo) v11.getTag(), v11.getWidth(), v11.getHeight());
            if (this.f34671c.getParent() != null) {
                this.f34669a.removeView(this.f34671c);
            }
            this.f34669a.addView(this.f34671c, this.f34670b);
        }
        v11.getParent().requestDisallowInterceptTouchEvent(true);
        this.f34671c.onTouchEvent(event);
        return true;
    }
}
