package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.study.contacts.C24133R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ItemPersonMember extends LinearLayout {

    /* renamed from: a */
    public View f93262a;

    /* renamed from: b */
    public TextView f93263b;

    /* renamed from: c */
    public View f93264c;

    /* renamed from: d */
    public ImageView f93265d;

    public ItemPersonMember(Context context) {
        super(context);
        m100280a();
    }

    public void setLabel(String label) {
        this.f93263b.setText(label);
    }

    public ItemPersonMember(Context context, AttributeSet attrs) {
        super(context, attrs);
        m100280a();
    }

    /* renamed from: a */
    public void m100280a() {
        LayoutInflater.from(getContext()).inflate(C24133R.layout.item_add_person_member, this);
        this.f93262a = findViewById(C24133R.id.add_member);
        this.f93263b = (TextView) findViewById(C24133R.id.tv_label);
        this.f93264c = findViewById(C24133R.id.v_line_next);
        this.f93265d = (ImageView) findViewById(C24133R.id.iv_icon);
        this.f93264c.setVisibility(8);
    }
}
