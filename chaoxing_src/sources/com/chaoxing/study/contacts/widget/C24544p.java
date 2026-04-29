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
/* renamed from: com.chaoxing.study.contacts.widget.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24544p {

    /* renamed from: a */
    public f f93423a;

    /* renamed from: b */
    public int[] f93424b = C24174g.f90973b;

    /* renamed from: c */
    public int f93425c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.p$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f93426a;

        public a(final PopupWindow val$pop) {
            this.f93426a = val$pop;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f93426a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.p$b */
    public class b implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f93428a;

        public b(final PopupWindow val$pop) {
            this.f93428a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C24544p.this.f93425c == position) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (C24544p.this.f93423a != null) {
                C24544p.this.f93423a.mo99124a(position);
            }
            this.f93428a.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.p$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f93430a;

        public c(final PopupWindow val$pop) {
            this.f93430a = val$pop;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f93430a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.p$d */
    public class d implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f93432a;

        public d(final PopupWindow val$pop) {
            this.f93432a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C24544p.this.f93425c == position) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (C24544p.this.f93423a != null) {
                C24544p.this.f93423a.mo99124a(position);
            }
            this.f93432a.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.p$e */
    public class e extends BaseAdapter {
        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return null;
        }

        public e() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C24544p.this.f93424b.length;
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            g gVar;
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C24133R.layout.unit_sub_list_item, (ViewGroup) null);
                gVar = C24544p.this.new g();
                gVar.f93437c = (TextView) convertView.findViewById(C24133R.id.tvUnitName);
                gVar.f93438d = (ImageView) convertView.findViewById(C24133R.id.ivSelect);
                gVar.f93436b = (ImageView) convertView.findViewById(C24133R.id.ivUnitDel);
                gVar.f93435a = convertView.findViewById(C24133R.id.itemView);
                convertView.setTag(gVar);
            } else {
                gVar = (g) convertView.getTag();
            }
            gVar.f93437c.setText(C24544p.this.f93424b[position]);
            if (position == C24544p.this.f93425c) {
                gVar.f93438d.setVisibility(0);
                return convertView;
            }
            gVar.f93438d.setVisibility(8);
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.p$f */
    public interface f {
        /* renamed from: a */
        void mo99124a(int sortItem);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.p$g */
    public class g {

        /* renamed from: a */
        public View f93435a;

        /* renamed from: b */
        public ImageView f93436b;

        /* renamed from: c */
        public TextView f93437c;

        /* renamed from: d */
        public ImageView f93438d;

        public g() {
        }
    }

    /* renamed from: c */
    public int[] m100371c(final View anchorView, final View contentView) {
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

    /* renamed from: f */
    public void m100374f(f listener) {
        this.f93423a = listener;
    }

    public C24544p(int curItem) {
        this.f93425c = curItem;
    }

    /* renamed from: d */
    public PopupWindow m100372d(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C24133R.layout.friends_sort_popwindow, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        viewInflate.findViewById(C24133R.id.rlContainer).setOnClickListener(new a(popupWindow));
        ListView listView = (ListView) viewInflate.findViewById(C24133R.id.lvUnit);
        listView.setAdapter((ListAdapter) new e());
        listView.setOnItemClickListener(new b(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: e */
    public PopupWindow m100373e(Context context, int height) {
        View viewInflate = LayoutInflater.from(context).inflate(C24133R.layout.friends_sort_popwindow, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, height);
        viewInflate.findViewById(C24133R.id.rlContainer).setOnClickListener(new c(popupWindow));
        ListView listView = (ListView) viewInflate.findViewById(C24133R.id.lvUnit);
        listView.setAdapter((ListAdapter) new e());
        listView.setOnItemClickListener(new d(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }
}
