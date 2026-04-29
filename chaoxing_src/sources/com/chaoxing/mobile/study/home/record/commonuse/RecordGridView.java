package com.chaoxing.mobile.study.home.record.commonuse;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.yanzhenjie.recyclerview.SwipeRecyclerView2;
import java.util.List;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import p605go.C33374a;
import p605go.InterfaceC33375b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordGridView extends RelativeLayout implements InterfaceC37622d, InterfaceC37621c {

    /* renamed from: d */
    public static final int f83615d = 4;

    /* renamed from: a */
    public SwipeRecyclerView2 f83616a;

    /* renamed from: b */
    public C33374a f83617b;

    /* renamed from: c */
    public InterfaceC33375b f83618c;

    public RecordGridView(Context context) {
        this(context, null);
    }

    public RecordGridView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    private void m90590b() {
        SwipeRecyclerView2 swipeRecyclerView2 = new SwipeRecyclerView2(getContext());
        this.f83616a = swipeRecyclerView2;
        swipeRecyclerView2.setNestedScrollingEnabled(false);
        this.f83616a.setOverScrollMode(2);
        this.f83616a.setVerticalScrollBarEnabled(false);
        this.f83616a.setHorizontalScrollBarEnabled(false);
        addView(this.f83616a, new ViewGroup.LayoutParams(-1, -2));
        this.f83616a.setLayoutManager(new GridLayoutManager(getContext(), 4));
        this.f83616a.setOnItemClickListener(this);
        this.f83616a.setOnItemLongClickListener(this);
        C33374a c33374a = new C33374a();
        this.f83617b = c33374a;
        this.f83616a.setAdapter(c33374a);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
        ResourceLog resourceLogM135234o = this.f83617b.m135234o(adapterPosition);
        InterfaceC33375b interfaceC33375b = this.f83618c;
        if (interfaceC33375b != null) {
            interfaceC33375b.mo89231b(resourceLogM135234o);
        }
    }

    @Override // m30.InterfaceC37622d
    /* renamed from: m */
    public void mo23858m(View view, int adapterPosition) {
        ResourceLog resourceLogM135234o = this.f83617b.m135234o(adapterPosition);
        InterfaceC33375b interfaceC33375b = this.f83618c;
        if (interfaceC33375b != null) {
            interfaceC33375b.mo89230a(resourceLogM135234o);
        }
    }

    public void setData(List<ResourceLog> recordList) {
        this.f83617b.m135235p(recordList);
    }

    public void setRecordGridCallback(InterfaceC33375b recordGridCallback) {
        this.f83618c = recordGridCallback;
    }

    public RecordGridView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m90590b();
    }
}
