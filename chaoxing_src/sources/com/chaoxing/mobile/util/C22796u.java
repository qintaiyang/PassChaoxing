package com.chaoxing.mobile.util;

import android.content.Context;
import android.content.ContextWrapper;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.fanzhou.util.C26117w;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22796u {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static CharSequence m91474a(Context context, CharSequence text) {
        return (context == 0 || text == null || C26117w.m106867s(text.toString())) ? "" : context instanceof InterfaceC10884f ? m91476c(text, ((InterfaceC10884f) context).mo31697D5()) : text;
    }

    /* renamed from: b */
    public static CharSequence m91475b(TextView textView, CharSequence text) {
        return textView == null ? "" : m91474a(textView.getContext(), text);
    }

    /* renamed from: c */
    public static SpannableStringBuilder m91476c(CharSequence text, String target) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        if (!C26117w.m106867s(target)) {
            Matcher matcher = Pattern.compile(Pattern.quote(target)).matcher(text);
            while (matcher.find()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-16737793), matcher.start(), matcher.end(), 33);
            }
        }
        return spannableStringBuilder;
    }

    /* renamed from: d */
    public static SpannableStringBuilder m91477d(CharSequence text, String[] strings) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        if (strings != null && strings.length > 0) {
            for (String str : strings) {
                Matcher matcher = Pattern.compile(Pattern.quote(str)).matcher(text);
                while (matcher.find()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(-16737793), matcher.start(), matcher.end(), 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    /* renamed from: e */
    public static void m91478e(TextView textView, CharSequence text) {
        if (textView == null || text == null || C26117w.m106867s(text.toString().trim())) {
            textView.setText("");
        } else {
            m91479f(textView, text);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m91479f(TextView textView, CharSequence text) {
        InterfaceC10884f interfaceC10884f;
        if (textView == null || text == null || C26117w.m106867s(text.toString())) {
            textView.setText("");
            return;
        }
        Object context = textView.getContext();
        if (context instanceof InterfaceC10884f) {
            interfaceC10884f = (InterfaceC10884f) context;
        } else if (context instanceof ContextWrapper) {
            Object baseContext = ((ContextWrapper) context).getBaseContext();
            interfaceC10884f = baseContext instanceof InterfaceC10884f ? (InterfaceC10884f) baseContext : null;
        }
        if (interfaceC10884f != null) {
            textView.setText(m91476c(text, interfaceC10884f.mo31697D5()));
        } else {
            textView.setText(text);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m91480g(TextView textView, CharSequence text) {
        InterfaceC10884f interfaceC10884f;
        if (textView == null || text == null || C26117w.m106867s(text.toString())) {
            textView.setText("");
            return;
        }
        Object context = textView.getContext();
        if (context instanceof InterfaceC10884f) {
            interfaceC10884f = (InterfaceC10884f) context;
        } else if (context instanceof ContextWrapper) {
            Object baseContext = ((ContextWrapper) context).getBaseContext();
            interfaceC10884f = baseContext instanceof InterfaceC10884f ? (InterfaceC10884f) baseContext : null;
        }
        if (interfaceC10884f == null) {
            textView.setText(text);
        } else {
            String strMo31697D5 = interfaceC10884f.mo31697D5();
            textView.setText(strMo31697D5.contains(",") ? m91477d(text, strMo31697D5.split(",")) : m91476c(text, strMo31697D5));
        }
    }
}
