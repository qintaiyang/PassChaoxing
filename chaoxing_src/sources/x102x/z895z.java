package x102x;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.iflytek.cloud.InitListener;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechRecognizer;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.p323ui.RecognizerDialogListener;
import com.iflytek.cloud.resource.Resource;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.taobao.accs.common.Constants;
import m90.C37701b;
import p000a.z743z;
import p000a.z963z;
import z102z.C41832e;
import z102z.C41837j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class z895z extends z743z implements View.OnClickListener {

    /* renamed from: d */
    public LinearLayout f149978d;

    /* renamed from: e */
    public z963z f149979e;

    /* renamed from: f */
    public RotateAnimation f149980f;

    /* renamed from: g */
    public SpeechRecognizer f149981g;

    /* renamed from: h */
    public RecognizerDialogListener f149982h;

    /* renamed from: i */
    public long f149983i;

    /* renamed from: j */
    public RecognizerListener f149984j;

    /* renamed from: k */
    public volatile int f149985k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x102x.z895z$a */
    public class C41278a implements RecognizerListener {
        public C41278a() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEndOfSpeech() {
            z895z.this.m167072s();
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onError(SpeechError speechError) {
            if (speechError == null || !((z743z) z895z.this).f1b) {
                z895z.this.m6c();
            } else {
                z895z.this.m167069i(speechError);
            }
            if (z895z.this.f149982h != null) {
                z895z.this.f149982h.onError(speechError);
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onResult(RecognizerResult recognizerResult, boolean z11) {
            if (z11) {
                z895z.this.m6c();
            }
            if (z895z.this.f149982h != null) {
                z895z.this.f149982h.onResult(recognizerResult, z11);
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onVolumeChanged(int i11, byte[] bArr) {
            if (z895z.this.f149985k != 1 || z895z.this.f149979e == null) {
                return;
            }
            z895z.this.f149979e.setVolume((i11 + 2) / 5);
            z895z.this.f149979e.invalidate();
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onBeginOfSpeech() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEvent(int i11, int i12, int i13, Bundle bundle) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: x102x.z895z$b */
    public class ViewOnClickListenerC41279b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f149987a;

        public ViewOnClickListenerC41279b(Context context) {
            this.f149987a = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            try {
                Uri uri = Uri.parse("http://www.xunfei.cn/?appid=" + C41837j.m169208d(C37701b.m154858b()));
                DebugLog.LogD(uri.toString());
                Intent intent = new Intent("android.intent.action.VIEW", uri);
                intent.addFlags(268435456);
                z895z.this.f149985k = 1;
                z895z.this.m167076x();
                z895z.this.f149981g.stopListening();
                z895z.this.m167071p();
                this.f149987a.getApplicationContext().startActivity(intent);
            } catch (Exception unused) {
                DebugLog.LogW("failed");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: x102x.z895z$c */
    public class C41280c extends ClickableSpan {

        /* renamed from: a */
        public String f149989a;

        public C41280c(String str) {
            this.f149989a = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            try {
                try {
                    Context context = view.getContext();
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.f149989a));
                    intent.addFlags(268435456);
                    intent.putExtra("com.android.browser.application_id", context.getPackageName());
                    context.startActivity(intent);
                } catch (Exception e11) {
                    DebugLog.LogE(e11);
                }
            } finally {
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
        }
    }

    @Override // p000a.z743z
    /* renamed from: a */
    public void mo4a() {
        if (this.f149981g.isListening()) {
            this.f149981g.cancel();
        }
        super.mo4a();
    }

    /* renamed from: h */
    public void m167068h(TextView textView, SpeechError speechError) {
        String parameter = this.f149981g.getParameter("view_tips_plain");
        boolean z11 = parameter == null || !(parameter.equalsIgnoreCase("false") || parameter.equalsIgnoreCase("0"));
        textView.setText(Html.fromHtml(speechError.getHtmlDescription(z11)));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.bringToFront();
        CharSequence text = textView.getText();
        if (text instanceof Spannable) {
            int length = text.length();
            Spannable spannable = (Spannable) textView.getText();
            URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, length, URLSpan.class);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
            spannableStringBuilder.clearSpans();
            for (URLSpan uRLSpan : uRLSpanArr) {
                spannableStringBuilder.setSpan(new C41280c(uRLSpan.getURL()), spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 34);
            }
            int length2 = speechError.getHtmlDescription(false).length();
            int length3 = speechError.getHtmlDescription(true).length();
            spannableStringBuilder.setSpan(new ForegroundColorSpan(p000a.z895z.m11a()[0]), 0, length2, 34);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(p000a.z895z.m13b()[0], true), 0, length2, 33);
            if (z11) {
                int i11 = length2 + 1;
                spannableStringBuilder.setSpan(new ForegroundColorSpan(p000a.z895z.m11a()[1]), i11, length3 - 3, 34);
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(p000a.z895z.m13b()[1], true), i11, length, 34);
            }
            textView.setText(spannableStringBuilder);
        }
    }

    /* renamed from: i */
    public final void m167069i(SpeechError speechError) {
        try {
            LinearLayout linearLayout = (LinearLayout) this.f149978d.findViewWithTag("error");
            m167068h((TextView) linearLayout.findViewWithTag("errtxt"), speechError);
            linearLayout.findViewWithTag("errview").setBackgroundDrawable(p000a.z895z.m12b(getContext(), "warning"));
            setTag(speechError);
            this.f149985k = 3;
            m167076x();
        } catch (Exception e11) {
            DebugLog.LogE(e11);
        }
    }

    /* renamed from: j */
    public void m167070j(String str, String str2) {
        this.f149981g.setParameter(str, str2);
    }

    /* renamed from: p */
    public final void m167071p() {
        if (this.f149979e == null) {
            this.f149979e = new z963z(getContext().getApplicationContext());
        }
        this.f149985k = 1;
        m167076x();
    }

    /* renamed from: s */
    public final void m167072s() {
        try {
            ((FrameLayout) this.f149978d.findViewWithTag("waiting")).findViewWithTag(Constants.KEY_CONTROL).startAnimation(this.f149980f);
            this.f149985k = 2;
            m167076x();
        } catch (Exception e11) {
            DebugLog.LogE(e11);
        }
    }

    public void setResultListener(RecognizerDialogListener recognizerDialogListener) {
        this.f149982h = recognizerDialogListener;
        setOnClickListener(this);
    }

    public void setTitle(CharSequence charSequence) {
        ((TextView) this.f149978d.findViewWithTag("title")).setText(charSequence);
    }

    /* renamed from: t */
    public void m167073t() {
        try {
            Context applicationContext = getContext().getApplicationContext();
            View viewM10a = p000a.z895z.m10a(applicationContext, "recognize", this);
            viewM10a.setBackground(p000a.z895z.m12b(applicationContext.getApplicationContext(), "voice_bg.9"));
            TextView textView = (TextView) viewM10a.findViewWithTag("textlink");
            if (textView != null) {
                TextPaint paint = textView.getPaint();
                if (paint != null) {
                    paint.setFlags(8);
                }
                textView.setText("语音识别能力由讯飞输入法提供");
                textView.setLinksClickable(true);
                textView.setOnClickListener(new ViewOnClickListenerC41279b(applicationContext));
            }
            this.f149978d = (LinearLayout) viewM10a.findViewWithTag("container");
            C41832e.m169174a(this);
            this.f149979e = new z963z(applicationContext.getApplicationContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
            layoutParams.bottomMargin = 20;
            this.f149978d.addView(this.f149979e, 1, layoutParams);
            ((FrameLayout) this.f149978d.findViewWithTag("waiting")).findViewWithTag(Constants.KEY_CONTROL).setBackgroundDrawable(p000a.z895z.m12b(getContext(), "waiting"));
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            this.f149980f = rotateAnimation;
            rotateAnimation.setRepeatCount(-1);
            this.f149980f.setInterpolator(new LinearInterpolator());
            this.f149980f.setDuration(700L);
        } catch (Exception e11) {
            DebugLog.LogE(e11);
        }
    }

    /* renamed from: v */
    public final void m167074v() {
        DebugLog.LogD("startRecognizing");
        long j11 = this.f149983i;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f149983i = jElapsedRealtime;
        if (jElapsedRealtime - j11 < 300) {
            return;
        }
        this.f149981g.setParameter("msc.skin", "default");
        int iStartListening = this.f149981g.startListening(this.f149984j);
        if (iStartListening != 0) {
            m167069i(new SpeechError(iStartListening));
        } else {
            m167071p();
        }
    }

    /* renamed from: w */
    public final void m167075w() {
        LinearLayout linearLayout = this.f149978d;
        if (linearLayout != null) {
            linearLayout.destroyDrawingCache();
            this.f149978d = null;
        }
        this.f149979e = null;
        System.gc();
    }

    /* renamed from: x */
    public final void m167076x() {
        FrameLayout frameLayout = (FrameLayout) this.f149978d.findViewWithTag("waiting");
        TextView textView = (TextView) this.f149978d.findViewWithTag("title");
        LinearLayout linearLayout = (LinearLayout) this.f149978d.findViewWithTag("error");
        TextView textView2 = (TextView) frameLayout.findViewWithTag("tips");
        if (this.f149985k == 1) {
            linearLayout.setVisibility(8);
            textView.setVisibility(0);
            frameLayout.setVisibility(8);
            textView.setText(Resource.getTitle(2));
            this.f149979e.setVolume(0);
            this.f149979e.invalidate();
            this.f149979e.setVisibility(0);
            return;
        }
        if (this.f149985k == 2) {
            textView.setVisibility(8);
            this.f149979e.setVisibility(8);
            frameLayout.setVisibility(0);
            textView2.setVisibility(0);
            textView2.setText(Resource.getTitle(3));
            return;
        }
        if (this.f149985k == 3) {
            textView.setVisibility(8);
            this.f149979e.setVisibility(8);
            frameLayout.setVisibility(8);
            linearLayout.setVisibility(0);
        }
    }

    public z895z(Context context, InitListener initListener) {
        super(context.getApplicationContext());
        this.f149979e = null;
        this.f149980f = null;
        this.f149983i = 0L;
        this.f149984j = new C41278a();
        this.f149981g = SpeechRecognizer.createRecognizer(context.getApplicationContext(), initListener);
        m167073t();
    }

    @Override // p000a.z743z
    /* renamed from: b */
    public boolean mo5b() {
        if (super.mo5b()) {
            m167075w();
            return this.f149981g.destroy();
        }
        return false;
    }

    @Override // p000a.z743z
    /* renamed from: e */
    public void mo8e() {
        super.mo8e();
        m167074v();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int i11 = this.f149985k;
        if (i11 != 1) {
            if (i11 == 3) {
                if (view.getTag() != null && ((SpeechError) view.getTag()).getErrorCode() == 20001) {
                    m7d();
                } else {
                    m167074v();
                }
            }
        } else {
            this.f149981g.stopListening();
            m167072s();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
