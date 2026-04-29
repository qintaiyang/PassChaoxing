package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.chaoxing.mobile.C8207R;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FloatWisdomView extends LinearLayout {

    /* renamed from: a */
    public float f34131a;

    /* renamed from: b */
    public float f34132b;

    /* renamed from: c */
    public float f34133c;

    /* renamed from: d */
    public float f34134d;

    /* renamed from: e */
    public float f34135e;

    /* renamed from: f */
    public float f34136f;

    /* renamed from: g */
    public View.OnClickListener f34137g;

    /* renamed from: h */
    public WindowManager f34138h;

    /* renamed from: i */
    public ImageView f34139i;

    /* renamed from: j */
    public WindowManager.LayoutParams f34140j;

    /* renamed from: b */
    public final void m38752b() {
        WindowManager.LayoutParams layoutParams = this.f34140j;
        if (layoutParams != null) {
            layoutParams.x = (int) (this.f34133c - this.f34131a);
            layoutParams.y = (int) (this.f34134d - this.f34132b);
            this.f34138h.updateViewLayout(this, layoutParams);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        View.OnClickListener onClickListener;
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        this.f34133c = event.getRawX();
        this.f34134d = event.getRawY() - i11;
        int action = event.getAction();
        if (action == 0) {
            this.f34131a = event.getX();
            this.f34132b = event.getY();
            this.f34135e = this.f34133c;
            this.f34136f = this.f34134d;
        } else if (action == 1) {
            m38752b();
            this.f34132b = 0.0f;
            this.f34131a = 0.0f;
            if (Math.abs(this.f34133c - this.f34135e) < 5.0f && Math.abs(this.f34134d - this.f34136f) < 5.0f && (onClickListener = this.f34137g) != null) {
                onClickListener.onClick(this);
            }
        } else if (action == 2) {
            m38752b();
        }
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l11) {
        this.f34137g = l11;
    }

    public void setWindowManagerParams(WindowManager.LayoutParams windowManagerParams) {
        this.f34140j = windowManagerParams;
    }

    public FloatWisdomView(Context context) {
        super(context);
        this.f34138h = (WindowManager) getContext().getApplicationContext().getSystemService("window");
        LayoutInflater.from(context).inflate(C8207R.layout.float_view_online_course, (ViewGroup) this, true);
        this.f34139i = (ImageView) findViewById(C8207R.id.f26737iv);
        m38751a();
    }

    /* renamed from: a */
    public final void m38751a() {
        if (SocializeProtocolConstants.PROTOCOL_KEY_EN.equalsIgnoreCase(getResources().getConfiguration().locale.getLanguage())) {
            this.f34139i.setImageResource(C8207R.drawable.screen_mirring_en);
        } else {
            this.f34139i.setImageResource(C8207R.drawable.screen_mirring);
        }
    }
}
