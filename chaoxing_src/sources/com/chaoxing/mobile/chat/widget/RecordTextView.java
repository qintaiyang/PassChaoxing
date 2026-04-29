package com.chaoxing.mobile.chat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableString;
import android.text.style.DynamicDrawableSpan;
import android.util.AttributeSet;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.libspeechrecognizer.C8176R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import junit.framework.C35212b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RecordTextView extends AppCompatTextView {

    /* renamed from: f */
    public static final int f34242f = 100;

    /* renamed from: a */
    public CharSequence f34243a;

    /* renamed from: b */
    public List<DynamicDrawableSpan> f34244b;

    /* renamed from: c */
    public int f34245c;

    /* renamed from: d */
    public boolean f34246d;

    /* renamed from: e */
    public Handler f34247e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.RecordTextView$a */
    public class HandlerC10167a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC10167a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 100) {
                RecordTextView.this.m38828p();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.RecordTextView$b */
    public class C10168b extends DynamicDrawableSpan {

        /* renamed from: a */
        public final /* synthetic */ Drawable f34248a;

        public C10168b(final Drawable val$drawable) {
            this.f34248a = val$drawable;
        }

        @Override // android.text.style.DynamicDrawableSpan
        public Drawable getDrawable() {
            return this.f34248a;
        }
    }

    public RecordTextView(Context context) {
        this(context, null);
    }

    /* renamed from: j */
    public static boolean m38827j(Context context) {
        if (context == null) {
            return true;
        }
        return (context instanceof Activity) && ((Activity) context).isDestroyed();
    }

    /* renamed from: m */
    public void m38833m() {
        this.f34245c = 0;
    }

    public RecordTextView(Context context, @Nullable AttributeSet attrs) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super(context, attrs);
        this.f34244b = new ArrayList();
        this.f34245c = 0;
        this.f34247e = new HandlerC10167a();
        m38826i();
        m38829f();
    }

    /* renamed from: i */
    private void m38826i() {
        this.f34244b.add(m38830h(m38825g(C8176R.drawable.voice_input_more_1)));
        this.f34244b.add(m38830h(m38825g(C8176R.drawable.voice_input_more_2)));
        this.f34244b.add(m38830h(m38825g(C8176R.drawable.voice_input_more_3)));
    }

    /* renamed from: f */
    public void m38829f() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(this, Boolean.FALSE);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h */
    public final DynamicDrawableSpan m38830h(Drawable drawable) {
        return new C10168b(drawable);
    }

    /* renamed from: k */
    public void m38831k() {
        int i11 = this.f34245c + 1;
        this.f34245c = i11;
        if (i11 >= this.f34244b.size()) {
            this.f34245c = 0;
        }
    }

    /* renamed from: n */
    public void m38834n(CharSequence text, boolean showPoint) {
        this.f34243a = text;
        this.f34246d = showPoint;
        if (!showPoint) {
            super.setTextKeepState(text);
            m38832l(this);
        } else {
            m38833m();
            m38835o(text);
            m38836q();
        }
    }

    /* renamed from: o */
    public void m38835o(CharSequence text) {
        SpannableString spannableStringValueOf = SpannableString.valueOf(((Object) text) + C35212b.f133044f);
        spannableStringValueOf.setSpan(this.f34244b.get(this.f34245c), text.length(), spannableStringValueOf.length(), 18);
        super.setTextKeepState(spannableStringValueOf);
        m38832l(this);
    }

    /* renamed from: q */
    public final void m38836q() {
        this.f34247e.removeMessages(100);
        this.f34247e.sendEmptyMessageDelayed(100, 800L);
    }

    /* renamed from: g */
    private Drawable m38825g(int resId) throws Resources.NotFoundException {
        Drawable drawable = getContext().getResources().getDrawable(resId);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        return drawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m38828p() {
        if (!m38827j(getContext()) && this.f34246d) {
            m38831k();
            m38835o(this.f34243a);
            this.f34247e.sendEmptyMessageDelayed(100, 800L);
        }
    }

    /* renamed from: l */
    public final void m38832l(TextView textView) {
        int lineCount = textView.getLineCount() * textView.getLineHeight();
        if (lineCount > textView.getHeight()) {
            textView.scrollTo(0, lineCount - textView.getHeight());
        }
    }
}
