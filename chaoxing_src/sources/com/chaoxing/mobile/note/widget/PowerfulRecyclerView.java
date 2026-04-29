package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PowerfulRecyclerView extends RecyclerView {

    /* renamed from: a */
    public Context f68874a;

    /* renamed from: b */
    public int f68875b;

    /* renamed from: c */
    public int f68876c;

    /* renamed from: d */
    public Drawable f68877d;

    /* renamed from: e */
    public boolean f68878e;

    /* renamed from: f */
    public int f68879f;

    /* renamed from: g */
    public int f68880g;

    /* renamed from: h */
    public int f68881h;

    /* renamed from: i */
    public int f68882i;

    /* renamed from: j */
    public RecyclerView.LayoutManager f68883j;

    /* renamed from: k */
    public DividerDecoration f68884k;

    /* renamed from: l */
    public Drawable f68885l;

    /* renamed from: m */
    public boolean f68886m;

    public PowerfulRecyclerView(Context context) {
        this(context, null);
    }

    public PowerfulRecyclerView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public boolean m74440a() {
        return this.f68886m;
    }

    /* renamed from: b */
    public final void m74441b() {
        Drawable drawable = this.f68877d;
        if (drawable == null) {
            this.f68884k = new DividerDecoration(this.f68874a, this.f68880g, this.f68875b, this.f68876c, this.f68881h, this.f68882i);
        } else {
            this.f68884k = new DividerDecoration(this.f68874a, this.f68880g, drawable, this.f68876c, this.f68881h, this.f68882i);
        }
        addItemDecoration(this.f68884k);
    }

    /* renamed from: c */
    public final void m74442c() {
        if (this.f68878e) {
            this.f68883j = new StaggeredGridLayoutManager(this.f68879f, this.f68880g);
        } else {
            int i11 = this.f68880g;
            if (i11 == 1) {
                this.f68883j = new GridLayoutManager(this.f68874a, this.f68879f);
            } else {
                this.f68883j = new GridLayoutManager(this.f68874a, this.f68879f, i11, false);
            }
        }
        setLayoutManager(this.f68883j);
    }

    public void setHasMoreData(boolean hasMoreData) {
        this.f68886m = hasMoreData;
    }

    public PowerfulRecyclerView(Context context, @Nullable AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f68876c = 1;
        this.f68879f = 1;
        this.f68880g = 1;
        this.f68886m = true;
        this.f68874a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C8207R.styleable.PowerfulRecyclerView);
        this.f68875b = typedArrayObtainStyledAttributes.getColor(C8207R.styleable.PowerfulRecyclerView_dividerColor, Color.parseColor("#ffd8d8d8"));
        this.f68876c = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.PowerfulRecyclerView_dividerSize, (int) C6514d.m23592a(context, 0.0f));
        this.f68877d = typedArrayObtainStyledAttributes.getDrawable(C8207R.styleable.PowerfulRecyclerView_dividerDrawable);
        this.f68878e = typedArrayObtainStyledAttributes.getBoolean(C8207R.styleable.PowerfulRecyclerView_useStaggerLayout, this.f68878e);
        this.f68879f = typedArrayObtainStyledAttributes.getInt(C8207R.styleable.PowerfulRecyclerView_numColumns, this.f68879f);
        this.f68880g = typedArrayObtainStyledAttributes.getInt(C8207R.styleable.PowerfulRecyclerView_rvOrientation, this.f68880g);
        this.f68881h = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.PowerfulRecyclerView_dividerMarginLeft, 0);
        this.f68882i = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.PowerfulRecyclerView_dividerMarginRight, 0);
        typedArrayObtainStyledAttributes.recycle();
        m74442c();
        if (this.f68876c > 0) {
            m74441b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        return super.dispatchTouchEvent(ev2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e11) {
        return super.onInterceptTouchEvent(e11);
    }
}
