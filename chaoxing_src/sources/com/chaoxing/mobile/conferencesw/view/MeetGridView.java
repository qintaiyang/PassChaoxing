package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.UserStatusData;
import com.chaoxing.mobile.conferencesw.view.MeetGridItemView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetGridView extends LinearLayout {

    /* renamed from: k */
    public static final String f38735k = "MeetGridView";

    /* renamed from: a */
    public List<UserStatusData> f38736a;

    /* renamed from: b */
    public List<MeetGridItemView> f38737b;

    /* renamed from: c */
    public MeetGridItemView f38738c;

    /* renamed from: d */
    public MeetGridItemView f38739d;

    /* renamed from: e */
    public MeetGridItemView f38740e;

    /* renamed from: f */
    public MeetGridItemView f38741f;

    /* renamed from: g */
    public LinearLayout f38742g;

    /* renamed from: h */
    public int f38743h;

    /* renamed from: i */
    public MeetGridItemView.InterfaceC11382c f38744i;

    /* renamed from: j */
    public MeetGridItemView.InterfaceC11383d f38745j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetGridView$a */
    public class C11384a implements MeetGridItemView.InterfaceC11382c {
        public C11384a() {
        }

        @Override // com.chaoxing.mobile.conferencesw.view.MeetGridItemView.InterfaceC11382c
        /* renamed from: a */
        public void mo43420a(UserStatusData statusData) {
            if (MeetGridView.this.f38744i != null) {
                MeetGridView.this.f38744i.mo43420a(statusData);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetGridView$b */
    public class C11385b implements MeetGridItemView.InterfaceC11383d {
        public C11385b() {
        }

        @Override // com.chaoxing.mobile.conferencesw.view.MeetGridItemView.InterfaceC11383d
        /* renamed from: H */
        public int mo43421H() {
            if (MeetGridView.this.f38745j != null) {
                return MeetGridView.this.f38745j.mo43421H();
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetGridView$c */
    public class C11386c implements MeetGridItemView.InterfaceC11382c {
        public C11386c() {
        }

        @Override // com.chaoxing.mobile.conferencesw.view.MeetGridItemView.InterfaceC11382c
        /* renamed from: a */
        public void mo43420a(UserStatusData statusData) {
            if (MeetGridView.this.f38744i != null) {
                MeetGridView.this.f38744i.mo43420a(statusData);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetGridView$d */
    public class C11387d implements MeetGridItemView.InterfaceC11383d {
        public C11387d() {
        }

        @Override // com.chaoxing.mobile.conferencesw.view.MeetGridItemView.InterfaceC11383d
        /* renamed from: H */
        public int mo43421H() {
            if (MeetGridView.this.f38745j != null) {
                return MeetGridView.this.f38745j.mo43421H();
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetGridView$e */
    public class C11388e implements MeetGridItemView.InterfaceC11382c {
        public C11388e() {
        }

        @Override // com.chaoxing.mobile.conferencesw.view.MeetGridItemView.InterfaceC11382c
        /* renamed from: a */
        public void mo43420a(UserStatusData statusData) {
            if (MeetGridView.this.f38744i != null) {
                MeetGridView.this.f38744i.mo43420a(statusData);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetGridView$f */
    public class C11389f implements MeetGridItemView.InterfaceC11383d {
        public C11389f() {
        }

        @Override // com.chaoxing.mobile.conferencesw.view.MeetGridItemView.InterfaceC11383d
        /* renamed from: H */
        public int mo43421H() {
            if (MeetGridView.this.f38745j != null) {
                return MeetGridView.this.f38745j.mo43421H();
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetGridView$g */
    public class C11390g implements MeetGridItemView.InterfaceC11382c {
        public C11390g() {
        }

        @Override // com.chaoxing.mobile.conferencesw.view.MeetGridItemView.InterfaceC11382c
        /* renamed from: a */
        public void mo43420a(UserStatusData statusData) {
            if (MeetGridView.this.f38744i != null) {
                MeetGridView.this.f38744i.mo43420a(statusData);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetGridView$h */
    public class C11391h implements MeetGridItemView.InterfaceC11383d {
        public C11391h() {
        }

        @Override // com.chaoxing.mobile.conferencesw.view.MeetGridItemView.InterfaceC11383d
        /* renamed from: H */
        public int mo43421H() {
            if (MeetGridView.this.f38745j != null) {
                return MeetGridView.this.f38745j.mo43421H();
            }
            return 0;
        }
    }

    public MeetGridView(Context context) {
        super(context);
        this.f38736a = new ArrayList();
        this.f38737b = new ArrayList();
        m43753e();
    }

    /* renamed from: d */
    public final MeetGridItemView m43752d(UserStatusData userStatusData) {
        for (MeetGridItemView meetGridItemView : this.f38737b) {
            if ((meetGridItemView.getStatusData() == null && userStatusData == null) || (meetGridItemView.getStatusData() != null && userStatusData != null && userStatusData.equals(meetGridItemView.getStatusData()))) {
                return meetGridItemView;
            }
        }
        return null;
    }

    /* renamed from: f */
    public void m43754f(List<UserStatusData> mlist, int position) {
        this.f38736a.clear();
        this.f38736a.addAll(mlist);
        this.f38743h = position;
        this.f38738c.setPage(position);
        this.f38739d.setPage(position);
        this.f38740e.setPage(position);
        this.f38741f.setPage(position);
        m43756h(this.f38736a);
    }

    /* renamed from: g */
    public final void m43755g(MeetGridItemView view1, MeetGridItemView view2, MeetGridItemView view3, MeetGridItemView view4) {
        view1.setListener(new C11384a());
        view1.setOnGetCurrentPageListener(new C11385b());
        view2.setListener(new C11386c());
        view2.setOnGetCurrentPageListener(new C11387d());
        view3.setListener(new C11388e());
        view3.setOnGetCurrentPageListener(new C11389f());
        view4.setListener(new C11390g());
        view4.setOnGetCurrentPageListener(new C11391h());
    }

    public void setListener(MeetGridItemView.InterfaceC11382c listener) {
        this.f38744i = listener;
    }

    public void setOnGetCurrentPageListener(MeetGridItemView.InterfaceC11383d onGetCurrentPageListener) {
        this.f38745j = onGetCurrentPageListener;
    }

    /* renamed from: c */
    public final void m43751c(UserStatusData statusData, MeetGridItemView itemView, int position) {
        itemView.setStatusData(statusData);
        if (itemView.getParent() != null) {
            ((ViewGroup) itemView.getParent()).removeView(itemView);
        }
        int childCount = getChildCount();
        if (position > childCount) {
            position = childCount;
        }
        addView(itemView, position);
    }

    /* renamed from: e */
    public final void m43753e() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.meeting_grid_fragment, this);
        this.f38742g = (LinearLayout) findViewById(C8207R.id.item);
        this.f38738c = new MeetGridItemView(getContext());
        this.f38739d = new MeetGridItemView(getContext());
        this.f38740e = new MeetGridItemView(getContext());
        this.f38741f = new MeetGridItemView(getContext());
        this.f38737b.add(this.f38738c);
        this.f38737b.add(this.f38739d);
        this.f38737b.add(this.f38740e);
        this.f38737b.add(this.f38741f);
        m43755g(this.f38738c, this.f38739d, this.f38740e, this.f38741f);
    }

    /* renamed from: h */
    public final void m43756h(List<UserStatusData> list) {
        int size = list.size();
        if (size <= 0) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        MeetGridItemView[] meetGridItemViewArr = new MeetGridItemView[list.size()];
        ArrayList arrayList = new ArrayList(this.f38737b);
        for (int i11 = 0; i11 < size; i11++) {
            MeetGridItemView meetGridItemViewM43752d = m43752d(list.get(i11));
            meetGridItemViewArr[i11] = meetGridItemViewM43752d;
            if (meetGridItemViewM43752d != null) {
                arrayList.remove(meetGridItemViewM43752d);
            }
        }
        for (int i12 = 0; i12 < size; i12++) {
            UserStatusData userStatusData = list.get(i12);
            MeetGridItemView meetGridItemView = meetGridItemViewArr[i12];
            if (meetGridItemView == null) {
                meetGridItemView = (MeetGridItemView) arrayList.remove(0);
            } else {
                if (i12 < getChildCount() && ((MeetGridItemView) getChildAt(i12)) == meetGridItemView) {
                    meetGridItemView.setStatusData(userStatusData);
                }
            }
            if (meetGridItemView != null) {
                C6335d.m22919d().mo22909i(f38735k, "MeetGridView------upadateDataView22222---------uid===" + userStatusData.mUid);
                m43751c(userStatusData, meetGridItemView, i12);
            }
        }
        if (size < getChildCount()) {
            for (int childCount = getChildCount() - 1; childCount >= size; childCount--) {
                removeViewAt(childCount);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        if (getChildCount() != 0) {
            Point point = new Point(0, this.f38742g.getPaddingTop());
            if (getChildCount() == 1) {
                View childAt = getChildAt(0);
                int i11 = point.x;
                childAt.layout(i11, point.y, childAt.getMeasuredWidth() + i11, point.y + childAt.getMeasuredHeight());
                return;
            }
            int i12 = 0;
            while (i12 < getChildCount()) {
                View childAt2 = getChildAt(i12);
                if (i12 % 2 == 0) {
                    point.x = 0;
                }
                int i13 = point.x;
                childAt2.layout(i13, point.y, childAt2.getMeasuredWidth() + i13, point.y + childAt2.getMeasuredHeight());
                point.x = (int) (point.x + childAt2.getMeasuredWidth() + C6514d.m23592a(getContext(), 2.0f));
                i12++;
                if (i12 % 2 == 0 && i12 / 2 > 0) {
                    point.y = (int) (point.y + childAt2.getMeasuredHeight() + C6514d.m23592a(getContext(), 2.0f));
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = (View.MeasureSpec.getSize(heightMeasureSpec) - this.f38742g.getPaddingTop()) - this.f38742g.getPaddingBottom();
        if (size > 0 && size2 > 0 && getChildCount() != 0) {
            if (getChildCount() == 1) {
                View childAt = getChildAt(0);
                if (this.f38743h == 1) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    return;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((int) ((size - C6514d.m23592a(getContext(), 2.0f)) / 2.0f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) ((size2 - C6514d.m23592a(getContext(), 2.0f)) / 2.0f), 1073741824));
                    return;
                }
            }
            if (getChildCount() > 1) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) ((size - C6514d.m23592a(getContext(), 2.0f)) / 2.0f), 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((int) ((size2 - C6514d.m23592a(getContext(), 2.0f)) / 2.0f), 1073741824);
                for (int i11 = 0; i11 < getChildCount(); i11++) {
                    getChildAt(i11).measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
            }
        }
    }

    public MeetGridView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f38736a = new ArrayList();
        this.f38737b = new ArrayList();
        m43753e();
    }
}
