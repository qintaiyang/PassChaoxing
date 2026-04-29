package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.study.contacts.C24133R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ContactVerifyPwdInputView extends LinearLayout {

    /* renamed from: c */
    public static final int f93123c = 6;

    /* renamed from: d */
    public static final int f93124d = 1;

    /* renamed from: a */
    public StringBuilder f93125a;

    /* renamed from: b */
    public TextView[] f93126b;

    public ContactVerifyPwdInputView(Context context) {
        super(context);
        this.f93125a = new StringBuilder();
        this.f93126b = new TextView[6];
        m100220d();
    }

    /* renamed from: a */
    public void m100217a(String text) {
        int length = this.f93125a.length();
        if (length == 6) {
            return;
        }
        this.f93125a.append(text);
        this.f93126b[length].setText("●");
    }

    /* renamed from: b */
    public void m100218b() {
        this.f93125a = new StringBuilder();
        for (TextView textView : this.f93126b) {
            textView.setText("");
        }
    }

    /* renamed from: c */
    public void m100219c() {
        int length = this.f93125a.length();
        if (length == 0) {
            return;
        }
        this.f93126b[length - 1].setText("");
        this.f93125a.deleteCharAt(r0.length() - 1);
    }

    /* renamed from: d */
    public final void m100220d() {
        setBackgroundResource(C24133R.drawable.border_verify_pwd_input_view_contact);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, (int) C6514d.m23592a(getContext(), 40.0f));
        layoutParams.weight = 1.0f;
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(1, (int) C6514d.m23592a(getContext(), 40.0f));
        for (int i11 = 0; i11 < 6; i11++) {
            TextView textView = new TextView(getContext());
            textView.setGravity(17);
            textView.setTextSize(16.0f);
            textView.setTextColor(-13421773);
            addView(textView, layoutParams);
            this.f93126b[i11] = textView;
            if (i11 < 5) {
                View view = new View(getContext());
                view.setBackgroundColor(-5000269);
                addView(view, layoutParams2);
            }
        }
    }

    public String getInputText() {
        return this.f93125a.toString();
    }

    public ContactVerifyPwdInputView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f93125a = new StringBuilder();
        this.f93126b = new TextView[6];
        m100220d();
    }
}
