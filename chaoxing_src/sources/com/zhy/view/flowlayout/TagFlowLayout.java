package com.zhy.view.flowlayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.zhy.view.flowlayout.AbstractC32285a;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TagFlowLayout extends FlowLayout implements AbstractC32285a.a {

    /* renamed from: o */
    public static final String f124553o = "TagFlowLayout";

    /* renamed from: p */
    public static final String f124554p = "key_choose_pos";

    /* renamed from: q */
    public static final String f124555q = "key_default";

    /* renamed from: j */
    public AbstractC32285a f124556j;

    /* renamed from: k */
    public int f124557k;

    /* renamed from: l */
    public Set<Integer> f124558l;

    /* renamed from: m */
    public InterfaceC32283b f124559m;

    /* renamed from: n */
    public InterfaceC32284c f124560n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.zhy.view.flowlayout.TagFlowLayout$a */
    public class ViewOnClickListenerC32282a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TagView f124561a;

        /* renamed from: b */
        public final /* synthetic */ int f124562b;

        public ViewOnClickListenerC32282a(TagView tagView, int i11) {
            this.f124561a = tagView;
            this.f124562b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            TagFlowLayout.this.m131598e(this.f124561a, this.f124562b);
            if (TagFlowLayout.this.f124560n != null) {
                TagFlowLayout.this.f124560n.mo54135a(this.f124561a, this.f124562b, TagFlowLayout.this);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.zhy.view.flowlayout.TagFlowLayout$b */
    public interface InterfaceC32283b {
        /* renamed from: a */
        void mo54133a(Set<Integer> set);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.zhy.view.flowlayout.TagFlowLayout$c */
    public interface InterfaceC32284c {
        /* renamed from: a */
        boolean mo54135a(View view, int i11, FlowLayout flowLayout);
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f124557k = -1;
        this.f124558l = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C32281R.styleable.TagFlowLayout);
        this.f124557k = typedArrayObtainStyledAttributes.getInt(C32281R.styleable.TagFlowLayout_max_select, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: f */
    public final void m131599f(int i11, TagView tagView) {
        tagView.setChecked(true);
        this.f124556j.m131605f(i11, tagView.getTagView());
    }

    /* renamed from: g */
    public final void m131600g(int i11, TagView tagView) {
        tagView.setChecked(false);
        this.f124556j.m131610k(i11, tagView.getTagView());
    }

    public AbstractC32285a getAdapter() {
        return this.f124556j;
    }

    public Set<Integer> getSelectedList() {
        return new HashSet(this.f124558l);
    }

    @Override // com.zhy.view.flowlayout.AbstractC32285a.a
    public void onChanged() {
        this.f124558l.clear();
        m131597c();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) throws NumberFormatException {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        String string = bundle.getString(f124554p);
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split("\\|")) {
                int i11 = Integer.parseInt(str);
                this.f124558l.add(Integer.valueOf(i11));
                TagView tagView = (TagView) getChildAt(i11);
                if (tagView != null) {
                    m131599f(i11, tagView);
                }
            }
        }
        super.onRestoreInstanceState(bundle.getParcelable(f124555q));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(f124555q, super.onSaveInstanceState());
        String strSubstring = "";
        if (this.f124558l.size() > 0) {
            Iterator<Integer> it = this.f124558l.iterator();
            while (it.hasNext()) {
                strSubstring = strSubstring + it.next().intValue() + "|";
            }
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        bundle.putString(f124554p, strSubstring);
        return bundle;
    }

    public void setAdapter(AbstractC32285a abstractC32285a) {
        this.f124556j = abstractC32285a;
        abstractC32285a.m131606g(this);
        this.f124558l.clear();
        m131597c();
    }

    public void setMaxSelectCount(int i11) {
        if (this.f124558l.size() > i11) {
            Log.w(f124553o, "you has already select more than " + i11 + " views , so it will be clear .");
            this.f124558l.clear();
        }
        this.f124557k = i11;
    }

    public void setOnSelectListener(InterfaceC32283b interfaceC32283b) {
        this.f124559m = interfaceC32283b;
    }

    public void setOnTagClickListener(InterfaceC32284c interfaceC32284c) {
        this.f124560n = interfaceC32284c;
    }

    /* renamed from: d */
    public static int m131596d(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: c */
    public final void m131597c() {
        removeAllViews();
        AbstractC32285a abstractC32285a = this.f124556j;
        HashSet<Integer> hashSetM131603c = abstractC32285a.m131603c();
        for (int i11 = 0; i11 < abstractC32285a.m131601a(); i11++) {
            View viewMo53768d = abstractC32285a.mo53768d(this, i11, abstractC32285a.m131602b(i11));
            TagView tagView = new TagView(getContext());
            viewMo53768d.setDuplicateParentStateEnabled(true);
            if (viewMo53768d.getLayoutParams() != null) {
                tagView.setLayoutParams(viewMo53768d.getLayoutParams());
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                marginLayoutParams.setMargins(m131596d(getContext(), 5.0f), m131596d(getContext(), 5.0f), m131596d(getContext(), 5.0f), m131596d(getContext(), 5.0f));
                tagView.setLayoutParams(marginLayoutParams);
            }
            viewMo53768d.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            tagView.addView(viewMo53768d);
            addView(tagView);
            if (hashSetM131603c.contains(Integer.valueOf(i11))) {
                m131599f(i11, tagView);
            }
            if (this.f124556j.m131607h(i11, abstractC32285a.m131602b(i11))) {
                m131599f(i11, tagView);
            }
            viewMo53768d.setClickable(false);
            tagView.setOnClickListener(new ViewOnClickListenerC32282a(tagView, i11));
        }
        this.f124558l.addAll(hashSetM131603c);
    }

    /* renamed from: e */
    public final void m131598e(TagView tagView, int i11) {
        if (!tagView.isChecked()) {
            if (this.f124557k == 1 && this.f124558l.size() == 1) {
                Integer next = this.f124558l.iterator().next();
                m131600g(next.intValue(), (TagView) getChildAt(next.intValue()));
                m131599f(i11, tagView);
                this.f124558l.remove(next);
                this.f124558l.add(Integer.valueOf(i11));
            } else if (this.f124557k <= 0 || this.f124558l.size() < this.f124557k) {
                m131599f(i11, tagView);
                this.f124558l.add(Integer.valueOf(i11));
            } else {
                return;
            }
        } else {
            m131600g(i11, tagView);
            this.f124558l.remove(Integer.valueOf(i11));
        }
        InterfaceC32283b interfaceC32283b = this.f124559m;
        if (interfaceC32283b != null) {
            interfaceC32283b.mo54133a(new HashSet(this.f124558l));
        }
    }

    @Override // com.zhy.view.flowlayout.FlowLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            TagView tagView = (TagView) getChildAt(i13);
            if (tagView.getVisibility() != 8 && tagView.getTagView().getVisibility() == 8) {
                tagView.setVisibility(8);
            }
        }
        super.onMeasure(i11, i12);
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TagFlowLayout(Context context) {
        this(context, null);
    }
}
