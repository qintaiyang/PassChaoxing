package com.chaoxing.aivoiceui.p209ui.chat.input;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.chaoxing.aivoiceui.p209ui.chat.input.AiEditText;
import com.chaoxing.android.log.C6335d;
import org.greenrobot.eventbus.EventBus;
import p061c7.C3145b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiEditText extends AppCompatEditText {

    /* renamed from: a */
    public boolean f18081a;

    /* renamed from: b */
    public final Runnable f18082b;

    public AiEditText(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public static /* synthetic */ void m21090c(AiEditText aiEditText) {
        aiEditText.setCursorVisible(true);
        if (aiEditText.hasFocus()) {
            return;
        }
        C6335d.m22919d().m23008u().mo22905d("AiInputLayout", "requestFocus");
        aiEditText.requestFocus();
    }

    public AiEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m21091d() {
        setOnTouchListener(new View.OnTouchListener() { // from class: p7.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f141917a.m21092e(view, motionEvent);
            }
        });
    }

    /* renamed from: f */
    public void m21093f(long j11) {
        removeCallbacks(this.f18082b);
        postDelayed(this.f18082b, j11);
    }

    public void setKeyboardState(boolean z11) {
        this.f18081a = z11;
    }

    public AiEditText(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18082b = new Runnable() { // from class: p7.a
            @Override // java.lang.Runnable
            public final void run() {
                AiEditText.m21090c(this.f141916a);
            }
        };
        m21091d();
    }

    /* renamed from: e */
    public final boolean m21092e(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (!this.f18081a) {
                EventBus.getDefault().post(new C3145b());
                return false;
            }
            return false;
        }
        if (motionEvent.getAction() == 1) {
            m21093f(200L);
            return false;
        }
        return false;
    }

    public String getContent() {
        Editable text = getText();
        if (text != null) {
            return text.toString();
        }
        return "";
    }
}
