package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18985h0 {

    /* renamed from: a */
    public c f69514a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.h0$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69515a;

        public a(final PopupWindow val$pop) {
            this.f69515a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C18985h0.this.f69514a != null) {
                if (position == 0) {
                    C18985h0.this.f69514a.m74745a();
                    this.f69515a.dismiss();
                } else if (position == 1) {
                    C18985h0.this.f69514a.m74747c();
                    this.f69515a.dismiss();
                } else if (position == 2) {
                    C18985h0.this.f69514a.m74746b();
                    this.f69515a.dismiss();
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.h0$b */
    public class b extends BaseAdapter {
        public b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return 3;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return null;
        }

        public /* synthetic */ b(C18985h0 c18985h0, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C25727R.layout.note_popupwindow_item, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(C8207R.id.tv_item);
            if (position == 0) {
                textView.setText("编辑");
                textView.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_edit, 0, 0, 0);
                return convertView;
            }
            if (position == 1) {
                textView.setText("删除");
                textView.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_delete, 0, 0, 0);
                return convertView;
            }
            if (position == 2) {
                textView.setText("新建");
                textView.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_new, 0, 0, 0);
            }
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.h0$c */
    public interface c {
        /* renamed from: a */
        void m74745a();

        /* renamed from: b */
        void m74746b();

        /* renamed from: c */
        void m74747c();
    }

    /* renamed from: c */
    public void m74744c(c listener) {
        this.f69514a = listener;
    }

    /* renamed from: b */
    public PopupWindow m74743b(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 112.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new b(this, null));
        listView.setOnItemClickListener(new a(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }
}
