package com.chaoxing.mobile.course.p225ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.ClazzGroupPlan;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClazzGroupManagerItemNewView extends LinearLayout {

    /* renamed from: a */
    public LinearLayout f40959a;

    /* renamed from: b */
    public CheckBox f40960b;

    /* renamed from: c */
    public TextView f40961c;

    /* renamed from: d */
    public TextView f40962d;

    /* renamed from: e */
    public TextView f40963e;

    /* renamed from: f */
    public TextView f40964f;

    /* renamed from: g */
    public TextView f40965g;

    /* renamed from: h */
    public TextView f40966h;

    /* renamed from: i */
    public ImageView f40967i;

    /* renamed from: j */
    public ImageView f40968j;

    /* renamed from: k */
    public TextView f40969k;

    /* renamed from: l */
    public ClazzGroupPlan f40970l;

    /* renamed from: m */
    public Context f40971m;

    public ClazzGroupManagerItemNewView(Context context) {
        this(context, null);
    }

    public ClazzGroupManagerItemNewView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f40971m = context;
    }

    public ClazzGroupPlan getGroupPlanInfo() {
        return this.f40970l;
    }

    public void setGroupPlanInfo(ClazzGroupPlan clazzGroupPlan) {
        this.f40970l = clazzGroupPlan;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f40959a = (LinearLayout) findViewById(C8207R.id.itemContainer);
        this.f40960b = (CheckBox) findViewById(C8207R.id.cb_selected);
        this.f40961c = (TextView) findViewById(C8207R.id.tv_name);
        this.f40962d = (TextView) findViewById(C8207R.id.tv_default);
        this.f40966h = (TextView) findViewById(C8207R.id.tvCount);
        this.f40963e = (TextView) findViewById(C8207R.id.tvDelete);
        this.f40964f = (TextView) findViewById(C8207R.id.tvRename);
        this.f40965g = (TextView) findViewById(C8207R.id.tv_set_default_plan);
        this.f40967i = (ImageView) findViewById(C8207R.id.iv_sort);
        this.f40968j = (ImageView) findViewById(C8207R.id.ivRightArrow);
        this.f40969k = (TextView) findViewById(C8207R.id.tv_more_editpx);
    }
}
