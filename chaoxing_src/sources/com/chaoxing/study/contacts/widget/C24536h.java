package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24174g;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.widget.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24536h {

    /* renamed from: a */
    public d f93371a;

    /* renamed from: b */
    public int[] f93372b = C24174g.f90972a;

    /* renamed from: c */
    public int f93373c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.h$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f93374a;

        public a(final PopupWindow val$pop) {
            this.f93374a = val$pop;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f93374a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.h$b */
    public class b implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f93376a;

        public b(final PopupWindow val$pop) {
            this.f93376a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C24536h.this.f93373c == position) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (C24536h.this.f93371a != null) {
                C24536h.this.f93371a.mo99444a(position);
            }
            this.f93376a.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.h$c */
    public class c extends BaseAdapter {
        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return null;
        }

        public c() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C24536h.this.f93372b.length;
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            e eVar;
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C24133R.layout.unit_sub_list_item, (ViewGroup) null);
                eVar = C24536h.this.new e();
                eVar.f93381c = (TextView) convertView.findViewById(C24133R.id.tvUnitName);
                eVar.f93382d = (ImageView) convertView.findViewById(C24133R.id.ivSelect);
                eVar.f93380b = (ImageView) convertView.findViewById(C24133R.id.ivUnitDel);
                eVar.f93379a = convertView.findViewById(C24133R.id.itemView);
                convertView.setTag(eVar);
            } else {
                eVar = (e) convertView.getTag();
            }
            eVar.f93381c.setText(C24536h.this.f93372b[position]);
            if (position == C24536h.this.f93373c) {
                eVar.f93381c.setTextColor(-16737793);
                eVar.f93382d.setVisibility(0);
                return convertView;
            }
            eVar.f93381c.setTextColor(-13421773);
            eVar.f93382d.setVisibility(8);
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.h$d */
    public interface d {
        /* renamed from: a */
        void mo99444a(int sortItem);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.h$e */
    public class e {

        /* renamed from: a */
        public View f93379a;

        /* renamed from: b */
        public ImageView f93380b;

        /* renamed from: c */
        public TextView f93381c;

        /* renamed from: d */
        public ImageView f93382d;

        public e() {
        }
    }

    /* renamed from: c */
    public int[] m100331c(final View anchorView, final View contentView) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        anchorView.getLocationOnScreen(iArr2);
        int height = anchorView.getHeight();
        int height2 = C6515e.m23597b(C6515e.m23600e(anchorView.getContext())).getHeight();
        int width = C6515e.m23597b(C6515e.m23600e(anchorView.getContext())).getWidth();
        contentView.measure(0, 0);
        int measuredHeight = contentView.getMeasuredHeight();
        int measuredWidth = contentView.getMeasuredWidth();
        int i11 = iArr2[1];
        if ((height2 - i11) - height < measuredHeight) {
            iArr[0] = width - measuredWidth;
            iArr[1] = i11 - measuredHeight;
            return iArr;
        }
        iArr[0] = width - measuredWidth;
        iArr[1] = i11 + height;
        return iArr;
    }

    /* renamed from: e */
    public void m100333e(d listener) {
        this.f93371a = listener;
    }

    public C24536h(int curItem) {
        this.f93373c = curItem;
    }

    /* renamed from: d */
    public PopupWindow m100332d(Context context, int height) {
        View viewInflate = LayoutInflater.from(context).inflate(C24133R.layout.unit_sub_listview, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, height);
        ListView listView = (ListView) viewInflate.findViewById(C24133R.id.lvUnit);
        viewInflate.findViewById(C24133R.id.pbWait).setVisibility(8);
        viewInflate.findViewById(C24133R.id.viewClick).setOnClickListener(new a(popupWindow));
        listView.setAdapter((ListAdapter) new c());
        listView.setOnItemClickListener(new b(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }
}
