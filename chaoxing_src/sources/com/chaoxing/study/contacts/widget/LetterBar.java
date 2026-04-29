package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RadioGroup;
import com.chaoxing.android.util.C6514d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LetterBar extends RadioGroup {

    /* renamed from: a */
    public List<String> f93266a;

    /* renamed from: b */
    public View.OnClickListener f93267b;

    public LetterBar(Context context) {
        super(context);
        m100281a();
    }

    /* renamed from: a */
    public void m100281a() {
        setOrientation(1);
        setGravity(17);
    }

    /* renamed from: b */
    public final void m100282b() {
        if (this.f93266a == null) {
            this.f93266a = new ArrayList();
            for (int i11 = 0; i11 < 26; i11++) {
                this.f93266a.add(((char) (i11 + 65)) + "");
            }
        }
        removeAllViews();
        RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams((int) C6514d.m23592a(getContext(), 24.0f), -2);
        layoutParams.gravity = 17;
        Iterator<String> it = this.f93266a.iterator();
        while (it.hasNext()) {
            View letterRadio = new LetterRadio(getContext(), it.next());
            letterRadio.setOnClickListener(this.f93267b);
            addView(letterRadio, layoutParams);
        }
    }

    public void setClickListener(View.OnClickListener clickListener) {
        this.f93267b = clickListener;
    }

    public void setListLetter(List<String> listLetter) {
        this.f93266a = listLetter;
        m100282b();
    }

    public LetterBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        m100281a();
    }
}
