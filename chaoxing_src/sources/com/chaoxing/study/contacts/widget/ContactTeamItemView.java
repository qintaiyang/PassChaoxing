package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.study.contacts.C24133R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ContactTeamItemView extends LinearLayout {

    /* renamed from: a */
    public TextView f93113a;

    /* renamed from: b */
    public TextView f93114b;

    /* renamed from: c */
    public ImageView f93115c;

    public ContactTeamItemView(Context context) {
        this(context, null);
    }

    public ContactTeamItemView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m100208a();
    }

    /* renamed from: a */
    public final void m100208a() {
        LayoutInflater.from(getContext()).inflate(C24133R.layout.item_contact_dept_edit, this);
        this.f93113a = (TextView) findViewById(C24133R.id.tv_name);
        this.f93114b = (TextView) findViewById(C24133R.id.tv_self_create);
        this.f93115c = (ImageView) findViewById(C24133R.id.iv_sort);
    }
}
