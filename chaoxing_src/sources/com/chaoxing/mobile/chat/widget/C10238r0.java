package com.chaoxing.mobile.chat.widget;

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
/* renamed from: com.chaoxing.mobile.chat.widget.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10238r0 {

    /* renamed from: a */
    public c f34661a;

    /* renamed from: b */
    public View f34662b;

    /* renamed from: c */
    public int[] f34663c = {C8207R.string.chat_phone_call, C8207R.string.chat_phone_copy, C8207R.string.chat_phone_add_to_contact};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.r0$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f34664a;

        public a(final PopupWindow val$pop) {
            this.f34664a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            int iIntValue = ((Integer) parent.getItemAtPosition(position)).intValue();
            if (C10238r0.this.f34661a != null) {
                if (iIntValue == C8207R.string.chat_phone_call) {
                    C10238r0.this.f34661a.m39072b();
                } else if (iIntValue == C8207R.string.chat_phone_copy) {
                    C10238r0.this.f34661a.m39073c();
                } else if (iIntValue == C8207R.string.chat_phone_add_to_contact) {
                    C10238r0.this.f34661a.m39071a();
                }
            }
            this.f34664a.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.r0$b */
    public class b extends BaseAdapter {
        public b() {
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public /* synthetic */ b(C10238r0 c10238r0, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C10238r0.this.f34663c.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return Integer.valueOf(C10238r0.this.f34663c[position]);
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C25727R.layout.note_popupwindow_item, (ViewGroup) null);
            }
            ((TextView) convertView.findViewById(C8207R.id.tv_item)).setText(C10238r0.this.f34663c[position]);
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.r0$c */
    public interface c {
        /* renamed from: a */
        void m39071a();

        /* renamed from: b */
        void m39072b();

        /* renamed from: c */
        void m39073c();
    }

    /* renamed from: d */
    public void m39069d(int res) {
        this.f34662b.setBackgroundResource(res);
    }

    /* renamed from: e */
    public void m39070e(c listener) {
        this.f34661a = listener;
    }

    /* renamed from: c */
    public PopupWindow m39068c(Context context, String title) {
        this.f34662b = LayoutInflater.from(context).inflate(C8207R.layout.popup_message_phone, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(this.f34662b, (int) C6514d.m23592a(context, 180.0f), -2);
        ((TextView) this.f34662b.findViewById(C8207R.id.tvTitle)).setText(title);
        ListView listView = (ListView) this.f34662b.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new b(this, null));
        listView.setOnItemClickListener(new a(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }
}
