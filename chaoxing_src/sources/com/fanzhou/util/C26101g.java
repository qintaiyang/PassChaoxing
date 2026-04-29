package com.fanzhou.util;

import android.R;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.view.View;
import com.chaoxing.core.C6759c;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26101g {

    /* renamed from: a */
    public static final Pattern f100208a = Pattern.compile("((http[s]{0,1}|ftp)://)?(((?:(?:25[0-5]|2[0-4]\\d|((1\\d{2})|([1-9]?\\d)))\\.){3}(?:25[0-5]|2[0-4]\\d|((1\\d{2})|([1-9]?\\d)))(:\\d+)?)|(([a-zA-Z0-9\\-]+\\.)+((hk)|(tw)|(cn\\.com)|(com\\.cn)|(com)|(top)|(cn)|(wang)|(net)|(org)|(co)|(cc)|(me)|(pw)|(la)|(asia)|(biz)|(mobi)|(name)|(info)|(tm)|(tv)|(tel)|(us)|(website)|(host)|(press)|(ren)))(:\\d+)?)(/[a-zA-Z0-9\\.\\-~!@#$%^&#$%^&amp;*+?:_/=&lt;&gt;()]*)?", 2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.util.g$a */
    public class a extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ d f100209a;

        /* renamed from: b */
        public final /* synthetic */ URLSpan f100210b;

        public a(final d val$onLinkClickedListener, final URLSpan val$urlSpan) {
            this.f100209a = val$onLinkClickedListener;
            this.f100210b = val$urlSpan;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            d dVar = this.f100209a;
            if (dVar != null) {
                dVar.mo54695b(this.f100210b.getURL());
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.util.g$b */
    public class b extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ d f100211a;

        /* renamed from: b */
        public final /* synthetic */ String f100212b;

        public b(final d val$onLinkClickedListener, final String val$link) {
            this.f100211a = val$onLinkClickedListener;
            this.f100212b = val$link;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (this.f100211a != null) {
                widget.setBackgroundColor(C6759c.m24570a().getResources().getColor(R.color.transparent));
                if (this.f100212b.startsWith("phone://")) {
                    this.f100211a.mo54696c(this.f100212b.substring(8));
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                } else {
                    if (this.f100212b.startsWith("email://")) {
                        this.f100211a.mo54694a(this.f100212b.substring(8));
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                    this.f100211a.mo54695b(this.f100212b);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.util.g$c */
    public class c extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ d f100213a;

        /* renamed from: b */
        public final /* synthetic */ URLSpan f100214b;

        public c(final d val$onLinkClickedListener, final URLSpan val$urlSpan) {
            this.f100213a = val$onLinkClickedListener;
            this.f100214b = val$urlSpan;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            d dVar;
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && (dVar = this.f100213a) != null) {
                dVar.mo54695b(this.f100214b.getURL());
            }
            widget.setTag(C25727R.id.tag_on_long_clicked, null);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.util.g$d */
    public interface d {
        /* renamed from: a */
        void mo54694a(String email);

        /* renamed from: b */
        void mo54695b(String link);

        /* renamed from: c */
        void mo54696c(String phone);
    }

    /* renamed from: b */
    public static SpannableStringBuilder m106624b(SpannableStringBuilder builder, d onLinkClickedListener) {
        return m106625c(builder, onLinkClickedListener, null);
    }

    /* renamed from: d */
    public static SpannableStringBuilder m106626d(SpannableStringBuilder builder, final d onLinkClickedListener, String patternStr) {
        if (builder == null) {
            return builder;
        }
        Pattern patternCompile = C26117w.m106867s(patternStr) ? f100208a : Pattern.compile(patternStr, 2);
        Linkify.addLinks(builder, Pattern.compile("(13|14|15|16|17|18)\\d{9}"), "phone://");
        Linkify.addLinks(builder, Pattern.compile("[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+"), "email://");
        Linkify.addLinks(builder, patternCompile, "http://");
        for (URLSpan uRLSpan : (URLSpan[]) builder.getSpans(0, builder.length(), URLSpan.class)) {
            if (uRLSpan != null) {
                int spanStart = builder.getSpanStart(uRLSpan);
                int spanEnd = builder.getSpanEnd(uRLSpan);
                if (spanStart >= 0 && spanEnd >= spanStart) {
                    String url = uRLSpan.getURL();
                    if (url.startsWith("http://https://")) {
                        url = url.substring(7);
                    }
                    builder.setSpan(new b(onLinkClickedListener, url), spanStart, spanEnd, 33);
                    builder.removeSpan(uRLSpan);
                }
            }
        }
        return builder;
    }

    /* renamed from: a */
    public static SpannableString m106623a(SpannableString builder, final d onLinkClickedListener, String patternStr) {
        Pattern patternCompile;
        if (C26117w.m106867s(patternStr)) {
            patternCompile = f100208a;
        } else {
            patternCompile = Pattern.compile(patternStr, 2);
        }
        Linkify.addLinks(builder, patternCompile, "http");
        for (URLSpan uRLSpan : (URLSpan[]) builder.getSpans(0, builder.length(), URLSpan.class)) {
            builder.setSpan(new c(onLinkClickedListener, uRLSpan), builder.getSpanStart(uRLSpan), builder.getSpanEnd(uRLSpan), 33);
            builder.removeSpan(uRLSpan);
        }
        return builder;
    }

    /* renamed from: c */
    public static SpannableStringBuilder m106625c(SpannableStringBuilder builder, final d onLinkClickedListener, String patternStr) {
        Pattern patternCompile;
        if (C26117w.m106867s(patternStr)) {
            patternCompile = f100208a;
        } else {
            patternCompile = Pattern.compile(patternStr, 2);
        }
        Linkify.addLinks(builder, patternCompile, "http");
        for (URLSpan uRLSpan : (URLSpan[]) builder.getSpans(0, builder.length(), URLSpan.class)) {
            builder.setSpan(new a(onLinkClickedListener, uRLSpan), builder.getSpanStart(uRLSpan), builder.getSpanEnd(uRLSpan), 33);
            builder.removeSpan(uRLSpan);
        }
        return builder;
    }
}
