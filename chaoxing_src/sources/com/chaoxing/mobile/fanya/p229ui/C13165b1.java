package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.FilterItemBean;
import com.chaoxing.mobile.fanya.FilterLabelBean;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.ui.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13165b1 extends BaseAdapter {

    /* renamed from: a */
    public Context f45143a;

    /* renamed from: b */
    public List<FilterLabelBean> f45144b;

    /* renamed from: c */
    public b f45145c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.b1$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ FilterLabelBean f45146a;

        /* renamed from: b */
        public final /* synthetic */ C13230x0 f45147b;

        public a(final FilterLabelBean val$label, final C13230x0 val$adapter) {
            this.f45146a = val$label;
            this.f45147b = val$adapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long l11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            if (this.f45146a.getFilterList().get(i11).getFilterType() == 4) {
                if (C13165b1.this.f45145c != null) {
                    C13165b1.this.f45145c.mo50787a();
                }
            } else {
                if (i11 == 0) {
                    this.f45146a.getFilterList().get(i11).setChecked(true);
                } else {
                    this.f45146a.getFilterList().get(i11).setChecked(!this.f45146a.getFilterList().get(i11).isChecked());
                }
                if (this.f45146a.getType() == 2) {
                    for (int i12 = 0; i12 < this.f45146a.getFilterList().size(); i12++) {
                        if (i12 != i11) {
                            this.f45146a.getFilterList().get(i12).setChecked(false);
                        }
                    }
                } else if (this.f45146a.getType() == 1) {
                    if (i11 == 0) {
                        for (FilterItemBean filterItemBean : this.f45146a.getFilterList()) {
                            if (Objects.equals(filterItemBean.getCourseId(), "-1")) {
                                filterItemBean.setChecked(filterItemBean.isChecked());
                            } else {
                                filterItemBean.setChecked(false);
                            }
                        }
                    } else if (this.f45146a.getFilterList().get(0) != null && Objects.equals(this.f45146a.getFilterList().get(0).getCourseId(), "-1")) {
                        this.f45146a.getFilterList().get(0).setChecked(false);
                    }
                } else if (this.f45146a.getType() == 0) {
                    if (i11 == 0) {
                        for (FilterItemBean filterItemBean2 : this.f45146a.getFilterList()) {
                            if (filterItemBean2.getActiveType() == -1) {
                                filterItemBean2.setChecked(filterItemBean2.isChecked());
                            } else {
                                filterItemBean2.setChecked(false);
                            }
                        }
                    } else if (this.f45146a.getFilterList().get(0) != null && this.f45146a.getFilterList().get(0).getActiveType() == -1) {
                        this.f45146a.getFilterList().get(0).setChecked(false);
                    }
                }
                this.f45147b.m50862a(this.f45146a.isFold(), this.f45146a.getFilterList());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.b1$b */
    public interface b {
        /* renamed from: a */
        void mo50787a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.b1$c */
    public static class c {

        /* renamed from: a */
        public TextView f45149a;

        /* renamed from: b */
        public AutoGridView f45150b;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        return null;
    }

    /* renamed from: b */
    public void m50786b(b onMoreClickLister) {
        this.f45145c = onMoreClickLister;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f45144b.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f45143a).inflate(C8207R.layout.label_item, (ViewGroup) null);
            cVar = new c();
            cVar.f45149a = (TextView) convertView.findViewById(C8207R.id.label_name);
            cVar.f45150b = (AutoGridView) convertView.findViewById(C8207R.id.grid_view);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        FilterLabelBean filterLabelBean = this.f45144b.get(position);
        cVar.f45149a.setText(filterLabelBean.getName());
        C13230x0 c13230x0 = new C13230x0(this.f45143a);
        cVar.f45150b.setAdapter((ListAdapter) c13230x0);
        c13230x0.m50862a(filterLabelBean.isFold(), filterLabelBean.getFilterList());
        cVar.f45150b.setOnItemClickListener(new a(filterLabelBean, c13230x0));
        return convertView;
    }

    public C13165b1(Context context, List<FilterLabelBean> list) {
        this.f45143a = context;
        this.f45144b = list;
    }
}
