package com.chaoxing.study.contacts.widget;

import android.content.Context;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LetterRadio extends AppCompatTextView {

    /* renamed from: a */
    public String f93268a;

    /* renamed from: e */
    private void m100283e() {
        setGravity(17);
        setPadding((int) C6514d.m23592a(getContext(), 6.0f), (int) C6514d.m23592a(getContext(), 4.0f), (int) C6514d.m23592a(getContext(), 6.0f), (int) C6514d.m23592a(getContext(), 4.0f));
        setTextSize(2, 11.0f);
        setText(this.f93268a);
        setTextColor(-16737793);
    }

    public String getLetter() {
        return this.f93268a;
    }

    public LetterRadio(Context context, String letter) {
        super(context);
        this.f93268a = letter;
        m100283e();
    }
}
