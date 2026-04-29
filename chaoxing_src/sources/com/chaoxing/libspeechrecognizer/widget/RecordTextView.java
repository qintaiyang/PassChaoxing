package com.chaoxing.libspeechrecognizer.widget;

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
import androidx.annotation.Nullable;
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
public class RecordTextView extends EditText {

    /* renamed from: f */
    public static final int f26668f = 100;

    /* renamed from: a */
    public CharSequence f26669a;

    /* renamed from: b */
    public List<DynamicDrawableSpan> f26670b;

    /* renamed from: c */
    public int f26671c;

    /* renamed from: d */
    public boolean f26672d;

    /* renamed from: e */
    public Handler f26673e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libspeechrecognizer.widget.RecordTextView$a */
    public class HandlerC8193a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC8193a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (message.what == 100) {
                RecordTextView.this.m31437k();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libspeechrecognizer.widget.RecordTextView$b */
    public class C8194b extends DynamicDrawableSpan {

        /* renamed from: a */
        public final /* synthetic */ Drawable f26674a;

        public C8194b(Drawable drawable) {
            this.f26674a = drawable;
        }

        @Override // android.text.style.DynamicDrawableSpan
        public Drawable getDrawable() {
            return this.f26674a;
        }
    }

    public RecordTextView(Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public static boolean m31428f(Context context) {
        if (context == null) {
            return true;
        }
        return (context instanceof Activity) && ((Activity) context).isDestroyed();
    }

    /* renamed from: h */
    public void m31434h() {
        this.f26671c = 0;
    }

    public RecordTextView(Context context, @Nullable AttributeSet attributeSet) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super(context, attributeSet);
        this.f26670b = new ArrayList();
        this.f26671c = 0;
        this.f26673e = new HandlerC8193a();
        m31432e();
        m31429b();
    }

    /* renamed from: b */
    public void m31429b() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(this, Boolean.FALSE);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public final DynamicDrawableSpan m31431d(Drawable drawable) {
        return new C8194b(drawable);
    }

    /* renamed from: e */
    public final void m31432e() {
        this.f26670b.add(m31431d(m31430c(C8176R.drawable.voice_input_more_1)));
        this.f26670b.add(m31431d(m31430c(C8176R.drawable.voice_input_more_2)));
        this.f26670b.add(m31431d(m31430c(C8176R.drawable.voice_input_more_3)));
    }

    /* renamed from: g */
    public void m31433g() {
        int i11 = this.f26671c + 1;
        this.f26671c = i11;
        if (i11 >= this.f26670b.size()) {
            this.f26671c = 0;
        }
    }

    /* renamed from: i */
    public void m31435i(CharSequence charSequence, boolean z11) {
        this.f26669a = charSequence;
        this.f26672d = z11;
        if (!z11) {
            super.setText(charSequence);
            return;
        }
        m31434h();
        m31436j(charSequence);
        m31438l();
    }

    /* renamed from: j */
    public void m31436j(CharSequence charSequence) {
        SpannableString spannableStringValueOf = SpannableString.valueOf(((Object) charSequence) + C35212b.f133044f);
        spannableStringValueOf.setSpan(this.f26670b.get(this.f26671c), charSequence.length(), spannableStringValueOf.length(), 18);
        super.setText(spannableStringValueOf);
    }

    /* renamed from: l */
    public final void m31438l() {
        this.f26673e.removeMessages(100);
        this.f26673e.sendEmptyMessageDelayed(100, 800L);
    }

    /* renamed from: c */
    public final Drawable m31430c(int i11) throws Resources.NotFoundException {
        Drawable drawable = getContext().getResources().getDrawable(i11);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        return drawable;
    }

    /* renamed from: k */
    public final void m31437k() {
        if (!m31428f(getContext()) && this.f26672d) {
            m31433g();
            m31436j(this.f26669a);
            postInvalidate();
            this.f26673e.sendEmptyMessageDelayed(100, 800L);
        }
    }
}
