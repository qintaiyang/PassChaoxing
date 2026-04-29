package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.DepartmentBean;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.pickerview.TextPickerView;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DepartmentSelectLayout extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f74123a;

    /* renamed from: b */
    public InterfaceC20169a f74124b;

    /* renamed from: c */
    public List<DepartmentBean> f74125c;

    /* renamed from: d */
    public int f74126d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.DepartmentSelectLayout$a */
    public interface InterfaceC20169a {
        /* renamed from: a */
        void m79724a(int id2);
    }

    public DepartmentSelectLayout(Context context) {
        this(context, null);
    }

    public DepartmentSelectLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private List<String> getDepartmentList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.default_department));
        if (!C22766f.m91330a(this.f74125c)) {
            arrayList.clear();
            Iterator<DepartmentBean> it = this.f74125c.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getName());
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public final int m79720b(String name) {
        if (C22766f.m91330a(this.f74125c)) {
            return this.f74126d;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= this.f74125c.size()) {
                break;
            }
            DepartmentBean departmentBean = this.f74125c.get(i11);
            if (departmentBean.getName().equalsIgnoreCase(name)) {
                this.f74126d = departmentBean.getId();
                break;
            }
            i11++;
        }
        return this.f74126d;
    }

    /* renamed from: d */
    public DepartmentSelectLayout m79722d(List<DepartmentBean> list) {
        this.f74125c = list;
        this.f74123a.setText(list.get(0).getName());
        return this;
    }

    /* renamed from: e */
    public final void m79723e() {
        new TextPickerView.C23488a(getContext(), new TextPickerView.InterfaceC23489b() { // from class: com.chaoxing.mobile.office.widget.a0
            @Override // com.chaoxing.pickerview.TextPickerView.InterfaceC23489b
            /* renamed from: a */
            public final void mo79086a(String str, int i11) {
                DepartmentSelectLayout.m79719a(this.f74425a, str, i11);
            }
        }).m94310K(false).m94328c0(0).m94320U(2.0f).m94311L(false).m94312M(false).m94314O(getResources().getColor(C8207R.color.chaoxing_blue)).m94324Y(getResources().getColor(C8207R.color.chaoxing_blue)).m94309J(17).m94329d0(getDepartmentList()).m94308I().m94443t();
    }

    public int getDepartmentID() {
        return this.f74126d;
    }

    public void setDepartmentID(int id2) {
        this.f74126d = id2;
    }

    public void setOnDepartmentSelectListener(InterfaceC20169a onDepartmentSelectListener) {
        this.f74124b = onDepartmentSelectListener;
    }

    public void setText(String text) {
        this.f74123a.setText(text);
    }

    public DepartmentSelectLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f74125c = new ArrayList();
        m79721c();
    }

    /* renamed from: a */
    public static /* synthetic */ void m79719a(DepartmentSelectLayout departmentSelectLayout, String str, int i11) {
        departmentSelectLayout.getClass();
        if (!C26117w.m106865q(str)) {
            departmentSelectLayout.f74123a.setText(str);
            InterfaceC20169a interfaceC20169a = departmentSelectLayout.f74124b;
            if (interfaceC20169a != null) {
                interfaceC20169a.m79724a(departmentSelectLayout.m79720b(str));
            }
        }
    }

    /* renamed from: c */
    public final void m79721c() {
        View.inflate(getContext(), C8207R.layout.item_department_select, this);
        setGravity(16);
        TextView textView = (TextView) findViewById(C8207R.id.chooseDepartmentTv);
        this.f74123a = textView;
        textView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f74123a) {
            m79723e();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
