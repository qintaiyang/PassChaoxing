package com.chaoxing.mobile.util;

import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.widget.TextView;
import com.fanzhou.util.C26117w;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22806z {

    /* renamed from: a */
    public static final String f84259a = "((http[s]{0,1}|ftp)://)?(((?:(?:25[0-5]|2[0-4]\\d|((1\\d{2})|([1-9]?\\d)))\\.){3}(?:25[0-5]|2[0-4]\\d|((1\\d{2})|([1-9]?\\d)))(:\\d+)?)|(([a-zA-Z0-9\\-]+\\.)+((hk)|(tw)|(cn\\.com)|(com\\.cn)|(com)|(top)|(cn)|(wang)|(net)|(org)|(co)|(cc)|(me)|(pw)|(la)|(asia)|(biz)|(mobi)|(name)|(info)|(tm)|(tv)|(tel)|(us)|(website)|(host)|(press)|(ren)|(im)|(vip)))(:\\d+)?)(/[a-zA-Z0-9\\.\\-~!@#$%^&#$%^&amp;*+?:_/=&lt;&gt;()]*)?";

    /* renamed from: a */
    public static /* synthetic */ boolean m91571a(CharSequence charSequence, int i11, int i12) {
        int i13 = i12 - i11;
        return i13 >= 6 && i13 <= 15;
    }

    /* renamed from: c */
    public static void m91573c(TextView textView) {
        if (textView == null) {
            return;
        }
        Linkify.addLinks(textView, Pattern.compile(f84259a), "http://");
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: d */
    public static void m91574d(TextView textView) {
        if (textView == null) {
            return;
        }
        Linkify.addLinks(textView, Pattern.compile("[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+"), "email://");
        Linkify.addLinks(textView, Pattern.compile(f84259a), "http://");
        Linkify.addLinks(textView, Pattern.compile("[0-9](([0-9]*[/-]?)*)[0-9]"), "phone://", new Linkify.MatchFilter() { // from class: com.chaoxing.mobile.util.y
            @Override // android.text.util.Linkify.MatchFilter
            public final boolean acceptMatch(CharSequence charSequence, int i11, int i12) {
                return C22806z.m91571a(charSequence, i11, i12);
            }
        }, (Linkify.TransformFilter) null);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: b */
    public static boolean m91572b(String url) {
        if (C26117w.m106867s(url)) {
            return false;
        }
        return Pattern.compile(f84259a).matcher(url).find();
    }
}
