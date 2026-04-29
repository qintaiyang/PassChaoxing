package com.chaoxing.aivoiceui.p176ui.chat.input;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.chaoxing.aivoiceui.p176ui.chat.input.AiEditText;
import com.chaoxing.android.log.d;
import org.greenrobot.eventbus.EventBus;
import p031c7.C2681b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiEditText extends AppCompatEditText {

    /* renamed from: a */
    public boolean f16354a;

    /* renamed from: b */
    public final Runnable f16355b;

    public AiEditText(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public static /* synthetic */ void m17839c(AiEditText aiEditText) {
        aiEditText.setCursorVisible(true);
        if (aiEditText.hasFocus()) {
            return;
        }
        d.d().u().d("AiInputLayout", "requestFocus");
        aiEditText.requestFocus();
    }

    public AiEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m17840d() {
        setOnTouchListener(new View.OnTouchListener() { // from class: p7.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f20002a.m17841e(view, motionEvent);
            }
        });
    }

    /* renamed from: f */
    public void m17842f(long j9) {
        removeCallbacks(this.f16355b);
        postDelayed(this.f16355b, j9);
    }

    public void setKeyboardState(boolean z9) {
        this.f16354a = z9;
    }

    public AiEditText(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16355b = new Runnable() { // from class: p7.a
            @Override // java.lang.Runnable
            public final void run() {
                AiEditText.m17839c(this.f20001a);
            }
        };
        m17840d();
    }

    /* renamed from: e */
    public final boolean m17841e(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (!this.f16354a) {
                EventBus.getDefault().post(new C2681b());
                return false;
            }
            return false;
        }
        if (motionEvent.getAction() == 1) {
            m17842f(200L);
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
