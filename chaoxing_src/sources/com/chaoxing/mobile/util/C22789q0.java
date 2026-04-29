package com.chaoxing.mobile.util;

import android.R;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22789q0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.util.q0$a */
    public class a extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ b f84198a;

        /* renamed from: b */
        public final /* synthetic */ Context f84199b;

        /* renamed from: c */
        public final /* synthetic */ String f84200c;

        /* renamed from: d */
        public final /* synthetic */ HashMap f84201d;

        /* renamed from: e */
        public final /* synthetic */ int f84202e;

        public a(final b val$clickListener, final Context val$context, final String val$link, final HashMap val$postFields, final int val$linkColor) {
            this.f84198a = val$clickListener;
            this.f84199b = val$context;
            this.f84200c = val$link;
            this.f84201d = val$postFields;
            this.f84202e = val$linkColor;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(this.f84202e);
            ds2.setUnderlineText(true);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            b bVar = this.f84198a;
            if (bVar != null && bVar.f84204b) {
                C6335d.m22919d().mo22935D("onLongClicking return");
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            widget.setBackgroundColor(this.f84199b.getResources().getColor(R.color.transparent));
            if (this.f84200c.startsWith("phone://")) {
                String strSubstring = this.f84200c.substring(8);
                b bVar2 = this.f84198a;
                if (bVar2 != null) {
                    if (bVar2.f84203a) {
                        bVar2.f84203a = false;
                    } else {
                        bVar2.mo38479c(strSubstring);
                    }
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            }
            if (this.f84200c.startsWith("email://")) {
                String strSubstring2 = this.f84200c.substring(8);
                b bVar3 = this.f84198a;
                if (bVar3 != null) {
                    if (bVar3.f84203a) {
                        bVar3.f84203a = false;
                    } else {
                        bVar3.mo38478b(strSubstring2);
                    }
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            }
            b bVar4 = this.f84198a;
            if (bVar4 != null) {
                if (bVar4.f84203a) {
                    bVar4.f84203a = false;
                } else {
                    C22799v0.m91525g(this.f84199b, this.f84200c, bVar4.mo38477a(), this.f84201d);
                }
                this.f84198a.mo38480d(this.f84200c);
            } else {
                C22799v0.m91525g(this.f84199b, this.f84200c, false, this.f84201d);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: a */
    public static SpannableStringBuilder m91448a(final Context context, CharSequence charSequence) {
        return m91449b(context, charSequence, null, -16737793);
    }

    /* renamed from: b */
    public static SpannableStringBuilder m91449b(final Context context, CharSequence charSequence, final b clickListener, int linkColor) {
        return m91450c(context, charSequence, clickListener, linkColor, null);
    }

    /* renamed from: d */
    public static void m91451d(final Context context, TextView textView, CharSequence charSequence) {
        m91452e(context, textView, charSequence, null);
    }

    /* renamed from: g */
    public static void m91454g(final Context context, TextView textView, CharSequence charSequence, b clickListener, int linkColor) {
        m91455h(context, textView, charSequence, clickListener, linkColor, null);
    }

    /* renamed from: c */
    public static SpannableStringBuilder m91450c(final Context context, CharSequence charSequence, final b clickListener, int linkColor, HashMap<String, String> postFields) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, charSequence.length(), URLSpan.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
            String url = uRLSpan.getURL();
            if (url.startsWith("http://https://")) {
                url = url.substring(7);
            }
            spannableStringBuilder.setSpan(new a(clickListener, context, url, postFields, linkColor), spanStart, spanEnd, 33);
            spannableStringBuilder.removeSpan(uRLSpan);
        }
        return spannableStringBuilder;
    }

    /* renamed from: e */
    public static void m91452e(final Context context, TextView textView, CharSequence charSequence, b clickListener) {
        textView.setText(charSequence);
        textView.setLinksClickable(true);
        C22806z.m91573c(textView);
        textView.setText(m91449b(context, textView.getText(), clickListener, -16737793));
    }

    /* renamed from: f */
    public static void m91453f(final Context context, TextView textView, CharSequence charSequence, b clickListener) {
        m91455h(context, textView, charSequence, clickListener, -16737793, null);
    }

    /* renamed from: h */
    public static void m91455h(final Context context, TextView textView, CharSequence charSequence, b clickListener, int linkColor, HashMap<String, String> postFields) {
        textView.setText(charSequence);
        textView.setLinksClickable(true);
        C22806z.m91574d(textView);
        textView.setText(m91450c(context, textView.getText(), clickListener, linkColor, postFields));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.q0$b */
    public static class b {

        /* renamed from: a */
        public boolean f84203a = false;

        /* renamed from: b */
        public boolean f84204b = false;

        /* renamed from: a */
        public boolean mo38477a() {
            return false;
        }

        /* renamed from: b */
        public void mo38478b(String email) {
        }

        /* renamed from: c */
        public void mo38479c(String phone) {
        }

        /* renamed from: d */
        public void mo38480d(String url) {
        }
    }
}
