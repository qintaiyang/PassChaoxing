package com.chaoxing.input.ime.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.input.C7611R;
import java.io.IOException;
import p1067wz.C41253b;
import p1152zc.C41923d;
import p682jd.C35138d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class KeyButton extends RelativeLayout {

    /* renamed from: a */
    public View f24662a;

    /* renamed from: b */
    public TextView f24663b;

    /* renamed from: c */
    public ImageView f24664c;

    /* renamed from: d */
    public C41253b f24665d;

    /* renamed from: e */
    public int f24666e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.ime.widget.KeyButton$a */
    public static class ViewOnTouchListenerC7634a implements View.OnTouchListener, Handler.Callback {

        /* renamed from: d */
        public static final long f24667d = 300;

        /* renamed from: e */
        public static final int f24668e = 1;

        /* renamed from: f */
        public static final int f24669f = 2;

        /* renamed from: a */
        public long f24670a;

        /* renamed from: b */
        public final long f24671b;

        /* renamed from: c */
        public final Handler f24672c = new Handler(Looper.getMainLooper(), this);

        /* renamed from: a */
        public final boolean m28730a(float f11, float f12, View view) {
            return f11 >= 0.0f && f11 < ((float) view.getWidth()) && f12 >= 0.0f && f12 < ((float) view.getHeight());
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            int i11 = message.what;
            if (i11 == 1) {
                View view = (View) message.obj;
                view.performClick();
                if (view.isPressed()) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = message.what;
                    messageObtain.obj = message.obj;
                    this.f24672c.sendMessageDelayed(messageObtain, this.f24671b);
                }
            } else if (i11 == 2) {
                View view2 = (View) message.obj;
                if (!view2.performLongClick()) {
                    Message messageObtain2 = Message.obtain();
                    messageObtain2.what = 1;
                    messageObtain2.obj = view2;
                    this.f24672c.sendMessage(messageObtain2);
                }
            }
            return true;
        }

        public ViewOnTouchListenerC7634a(long j11) {
            this.f24671b = j11;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2 || !m28730a(x11, y11, view)) {
                        view.setPressed(false);
                    }
                } else {
                    this.f24672c.removeMessages(2);
                    view.setPressed(false);
                    if (m28730a(x11, y11, view) && System.currentTimeMillis() - this.f24670a < 300) {
                        view.performClick();
                    }
                }
            } else {
                this.f24670a = System.currentTimeMillis();
                view.setPressed(true);
                Message messageObtain = Message.obtain();
                messageObtain.obj = view;
                messageObtain.what = 2;
                this.f24672c.sendMessageDelayed(messageObtain, 300L);
            }
            return true;
        }
    }

    public KeyButton(Context context) {
        this(context, null);
    }

    public KeyButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m28727b() {
        this.f24662a.setVisibility(8);
        this.f24663b.setVisibility(8);
        this.f24664c.setVisibility(8);
    }

    /* renamed from: c */
    public void m28728c(C41253b c41253b, float f11) throws IOException {
        this.f24665d = c41253b;
        this.f24666e = (int) f11;
        if (c41253b == null) {
            setVisibility(8);
            return;
        }
        m28727b();
        setLabel(c41253b);
        setIcon(c41253b);
        setRepeatableKey(c41253b);
        setButtonBackground(c41253b);
        setVisibility(0);
    }

    /* renamed from: d */
    public void m28729d() {
        setIcon(this.f24665d);
    }

    public C41253b getKey() {
        return this.f24665d;
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        if (this.f24666e > 0) {
            this.f24662a.setVisibility(isPressed() ? 0 : 8);
        }
        super.refreshDrawableState();
    }

    public KeyButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m28726a();
    }

    private void setButtonBackground(C41253b c41253b) throws IOException {
        Drawable drawableM169613a;
        if (!TextUtils.isEmpty(c41253b.m166885q())) {
            drawableM169613a = C41923d.m169614b(c41253b.m166885q());
        } else {
            drawableM169613a = C41923d.m169613a(c41253b.m166865a());
        }
        if (this.f24666e > 0) {
            this.f24662a.setBackground(C35138d.m139334e(c41253b.m166840A().floatValue()).m139338b(c41253b.m166881l()));
            setBackground(C35138d.m139334e(c41253b.m166840A().floatValue()).m139340d(drawableM169613a, null));
        } else {
            this.f24662a.setBackground(null);
            setBackground(C35138d.m139334e(c41253b.m166840A().floatValue()).m139340d(drawableM169613a, C41923d.m169613a(c41253b.m166881l())));
        }
    }

    private void setIcon(C41253b c41253b) {
        String strM166883n = c41253b.m166883n();
        if (!TextUtils.isEmpty(strM166883n)) {
            this.f24664c.setImageDrawable(C41923d.m169614b(strM166883n));
            this.f24664c.setVisibility(0);
        }
    }

    private void setLabel(C41253b c41253b) {
        if (!TextUtils.isEmpty(c41253b.m166891w())) {
            this.f24663b.setText(c41253b.m166891w());
            this.f24663b.setTextSize(0, c41253b.m166890v().intValue());
            this.f24663b.setVisibility(0);
        }
    }

    private void setRepeatableKey(C41253b c41253b) {
        ViewOnTouchListenerC7634a viewOnTouchListenerC7634a;
        if (c41253b.m166867b() != null) {
            if (c41253b.m166867b().m166835q()) {
                viewOnTouchListenerC7634a = new ViewOnTouchListenerC7634a(10L);
            } else {
                viewOnTouchListenerC7634a = null;
            }
            setOnTouchListener(viewOnTouchListenerC7634a);
        }
    }

    /* renamed from: a */
    public final void m28726a() {
        View.inflate(getContext(), C7611R.layout.cinput_view_keyboard_key_button, this);
        this.f24662a = findViewById(C7611R.id.view_bottom);
        this.f24663b = (TextView) findViewById(C7611R.id.tv_key);
        this.f24664c = (ImageView) findViewById(C7611R.id.iv_key);
    }
}
