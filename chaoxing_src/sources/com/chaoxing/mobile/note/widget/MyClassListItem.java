package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.MicroCourse;
import com.chaoxing.mobile.util.C22785o0;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyClassListItem extends LinearLayout {

    /* renamed from: a */
    public Context f68451a;

    /* renamed from: b */
    public LayoutInflater f68452b;

    /* renamed from: c */
    public CheckBox f68453c;

    /* renamed from: d */
    public CircleImageView f68454d;

    /* renamed from: e */
    public TextView f68455e;

    /* renamed from: f */
    public TextView f68456f;

    /* renamed from: g */
    public boolean f68457g;

    /* renamed from: h */
    public View f68458h;

    public MyClassListItem(Context context) {
        super(context);
        m74195a(context);
    }

    /* renamed from: a */
    public final void m74195a(Context context) {
        this.f68451a = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f68452b = layoutInflaterFrom;
        layoutInflaterFrom.inflate(C8207R.layout.item_microcourse, this);
        this.f68453c = (CheckBox) findViewById(C8207R.id.cb_selected);
        this.f68454d = (CircleImageView) findViewById(C8207R.id.ivAvatar);
        this.f68455e = (TextView) findViewById(C8207R.id.title);
        this.f68456f = (TextView) findViewById(C8207R.id.tvTime);
        this.f68458h = findViewById(C8207R.id.viewline1);
    }

    public void setChoiceModel(boolean choiceModel) {
        this.f68457g = choiceModel;
    }

    public void setData(MicroCourse microCourse) {
        this.f68455e.setText(microCourse.getTitle());
        this.f68456f.setText(C22785o0.m91435b(microCourse.getInsertTime()));
        m74196b(microCourse.getCover());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68458h.getLayoutParams();
        if (this.f68457g) {
            marginLayoutParams.leftMargin = (int) C6514d.m23592a(this.f68451a, 104.0f);
        } else {
            marginLayoutParams.leftMargin = (int) C6514d.m23592a(this.f68451a, 65.0f);
        }
    }

    public MyClassListItem(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m74195a(context);
    }

    /* renamed from: b */
    public final void m74196b(String imageUrl) {
        C26119y.m106942q(getContext(), imageUrl, this.f68454d, C25727R.drawable.icon_user_head_portrait);
    }

    public MyClassListItem(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m74195a(context);
    }

    /* renamed from: c */
    public final void m74197c() {
    }
}
