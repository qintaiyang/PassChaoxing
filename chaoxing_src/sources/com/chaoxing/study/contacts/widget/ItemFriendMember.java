package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.study.contacts.C24133R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ItemFriendMember extends LinearLayout {

    /* renamed from: a */
    public View f93258a;

    /* renamed from: b */
    public TextView f93259b;

    /* renamed from: c */
    public View f93260c;

    /* renamed from: d */
    public TextView f93261d;

    public ItemFriendMember(Context context) {
        super(context);
        m100279a();
    }

    public void setDiscription(String discription) {
        this.f93261d.setText(discription);
    }

    public void setLabel(String label) {
        this.f93259b.setText(label);
    }

    public ItemFriendMember(Context context, AttributeSet attrs) {
        super(context, attrs);
        m100279a();
    }

    /* renamed from: a */
    public void m100279a() {
        LayoutInflater.from(getContext()).inflate(C24133R.layout.item_add_friend_member, this);
        this.f93258a = findViewById(C24133R.id.add_member);
        this.f93259b = (TextView) findViewById(C24133R.id.tv_label);
        this.f93260c = findViewById(C24133R.id.v_line_next);
        this.f93261d = (TextView) findViewById(C24133R.id.tv_discription);
    }
}
