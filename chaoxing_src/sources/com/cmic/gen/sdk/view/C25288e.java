package com.cmic.gen.sdk.view;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.cmic.gen.sdk.auth.GenAuthnHelper;
import com.cmic.gen.sdk.p279e.C25244c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.view.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25288e {

    /* renamed from: a */
    private static ArrayList<WeakReference<Activity>> f96229a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m103452b(GenAuthThemeConfig genAuthThemeConfig, String str, String str2) {
        if (genAuthThemeConfig.getClauseClickListener() != null) {
            genAuthThemeConfig.getClauseClickListener().onClauseClick(str, str2);
        }
    }

    /* renamed from: a */
    public static SpannableString m103448a(final Context context, String str, final String str2, final String str3, final DialogC25287d dialogC25287d, final ArrayList<DialogC25287d> arrayList, final ArrayList<String> arrayList2) {
        int iIndexOf;
        C25244c.m103188b("getClauseSpannableString", str);
        SpannableString spannableString = new SpannableString(str);
        try {
            final GenAuthThemeConfig authThemeConfig = GenAuthnHelper.getInstance(context).getAuthThemeConfig();
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.cmic.gen.sdk.view.e.1
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    C25288e.m103452b(authThemeConfig, str2, str3);
                    DialogC25287d dialogC25287d2 = dialogC25287d;
                    if (dialogC25287d2 != null && !dialogC25287d2.isShowing()) {
                        dialogC25287d.show();
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(false);
                    try {
                        textPaint.setColor(GenAuthnHelper.getInstance(context).getAuthThemeConfig().getClauseColor());
                    } catch (Exception unused) {
                        textPaint.setColor(-16007674);
                    }
                }
            };
            ClickableSpan clickableSpan2 = arrayList.size() >= 1 ? new ClickableSpan() { // from class: com.cmic.gen.sdk.view.e.2
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    C25288e.m103452b(authThemeConfig, (String) arrayList2.get(0), authThemeConfig.getClauseUrl());
                    if (arrayList.get(0) != null && !((DialogC25287d) arrayList.get(0)).isShowing()) {
                        ((DialogC25287d) arrayList.get(0)).show();
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(false);
                    try {
                        textPaint.setColor(GenAuthnHelper.getInstance(context).getAuthThemeConfig().getClauseColor());
                    } catch (Exception unused) {
                        textPaint.setColor(-16007674);
                    }
                }
            } : null;
            ClickableSpan clickableSpan3 = arrayList.size() >= 2 ? new ClickableSpan() { // from class: com.cmic.gen.sdk.view.e.3
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    C25288e.m103452b(authThemeConfig, (String) arrayList2.get(1), authThemeConfig.getClauseUrl2());
                    if (arrayList.get(1) != null && !((DialogC25287d) arrayList.get(1)).isShowing()) {
                        ((DialogC25287d) arrayList.get(1)).show();
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(false);
                    try {
                        textPaint.setColor(GenAuthnHelper.getInstance(context).getAuthThemeConfig().getClauseColor());
                    } catch (Exception unused) {
                        textPaint.setColor(-16007674);
                    }
                }
            } : null;
            ClickableSpan clickableSpan4 = arrayList.size() >= 3 ? new ClickableSpan() { // from class: com.cmic.gen.sdk.view.e.4
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    C25288e.m103452b(authThemeConfig, (String) arrayList2.get(2), authThemeConfig.getClauseUrl3());
                    if (arrayList.get(2) != null && !((DialogC25287d) arrayList.get(2)).isShowing()) {
                        ((DialogC25287d) arrayList.get(2)).show();
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(false);
                    try {
                        textPaint.setColor(GenAuthnHelper.getInstance(context).getAuthThemeConfig().getClauseColor());
                    } catch (Exception unused) {
                        textPaint.setColor(-16007674);
                    }
                }
            } : null;
            ClickableSpan clickableSpan5 = arrayList.size() == 4 ? new ClickableSpan() { // from class: com.cmic.gen.sdk.view.e.5
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    C25288e.m103452b(authThemeConfig, (String) arrayList2.get(3), authThemeConfig.getClauseUrl4());
                    if (arrayList.get(3) != null && !((DialogC25287d) arrayList.get(3)).isShowing()) {
                        ((DialogC25287d) arrayList.get(3)).show();
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(false);
                    try {
                        textPaint.setColor(GenAuthnHelper.getInstance(context).getAuthThemeConfig().getClauseColor());
                    } catch (Exception unused) {
                        textPaint.setColor(-16007674);
                    }
                }
            } : null;
            GenAuthnHelper.getInstance(context).getAuthThemeConfig();
            int iIndexOf2 = str.indexOf(str2);
            spannableString.setSpan(clickableSpan, iIndexOf2, str2.length() + iIndexOf2, 34);
            if (arrayList.size() >= 1) {
                String str4 = arrayList2.get(0);
                iIndexOf = str.indexOf(str4);
                spannableString.setSpan(clickableSpan2, iIndexOf, str4.length() + iIndexOf, 34);
            } else {
                iIndexOf = 0;
            }
            if (arrayList.size() >= 2) {
                int length = iIndexOf + arrayList2.get(0).length();
                String str5 = arrayList2.get(1);
                iIndexOf = str.indexOf(str5, length);
                spannableString.setSpan(clickableSpan3, iIndexOf, str5.length() + iIndexOf, 34);
            }
            if (arrayList.size() >= 3) {
                int length2 = arrayList2.get(1).length() + iIndexOf;
                String str6 = arrayList2.get(2);
                int iIndexOf3 = str.indexOf(str6, length2);
                spannableString.setSpan(clickableSpan4, iIndexOf3, str6.length() + iIndexOf3, 34);
            }
            if (arrayList.size() == 4) {
                int length3 = iIndexOf + arrayList2.get(2).length();
                String str7 = arrayList2.get(3);
                int iIndexOf4 = str.indexOf(str7, length3);
                spannableString.setSpan(clickableSpan5, iIndexOf4, str7.length() + iIndexOf4, 34);
            }
            return spannableString;
        } catch (Exception e11) {
            e11.printStackTrace();
            return spannableString;
        }
    }

    /* renamed from: b */
    public static int m103451b(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        return displayMetrics.heightPixels;
    }

    /* renamed from: a */
    public static RelativeLayout m103449a(Context context, View view, int i11, int i12, String str, View.OnClickListener onClickListener) {
        GenAuthThemeConfig authThemeConfig = GenAuthnHelper.getInstance(context).getAuthThemeConfig();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, view != null ? -2 : m103447a(context, 49.0f));
        layoutParams.addRule(10, -1);
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.setId(i11);
        TextView textView = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13, -1);
        textView.setLayoutParams(layoutParams2);
        textView.setTextColor(authThemeConfig.getNavTextColor());
        textView.setTextSize(2, authThemeConfig.getNavTextSize());
        textView.setText(str);
        textView.setId(3355443);
        if (view != null) {
            relativeLayout.addView(view);
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).addView(textView);
                return relativeLayout;
            }
            relativeLayout.addView(textView);
            return relativeLayout;
        }
        relativeLayout.addView(textView);
        ImageButton imageButton = new ImageButton(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(m103447a(context, authThemeConfig.getNavReturnImgWidth()), m103447a(context, authThemeConfig.getNavReturnImgHeight()));
        layoutParams3.addRule(9, -1);
        layoutParams3.addRule(15, -1);
        layoutParams3.setMargins(m103447a(context, 12.0f), 0, 0, 0);
        imageButton.setLayoutParams(layoutParams3);
        imageButton.setId(i12);
        imageButton.setOnClickListener(onClickListener);
        imageButton.setBackgroundColor(0);
        relativeLayout.addView(imageButton);
        try {
            relativeLayout.setBackgroundColor(GenAuthnHelper.getInstance(context).getAuthThemeConfig().getNavColor());
        } catch (Exception unused) {
            relativeLayout.setBackgroundColor(-16742704);
        }
        imageButton.setImageResource(C25286c.m103438b(context, "umcsdk_return_bg"));
        return relativeLayout;
    }

    /* renamed from: a */
    public static int m103447a(Context context, float f11) {
        if (f11 < 0.0f) {
            return (int) f11;
        }
        try {
            return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
        } catch (Exception unused) {
            return (int) f11;
        }
    }

    /* renamed from: a */
    public static int m103446a(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        return displayMetrics.widthPixels;
    }
}
