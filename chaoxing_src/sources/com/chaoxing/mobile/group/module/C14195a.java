package com.chaoxing.mobile.group.module;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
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
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.NoteGroup;
import com.chaoxing.study.contacts.C24133R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.module.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14195a {

    /* renamed from: a */
    public Context f48977a;

    /* renamed from: b */
    public List<NoteGroup> f48978b;

    /* renamed from: c */
    public int f48979c;

    /* renamed from: d */
    public c f48980d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.module.a$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48981a;

        public a(final PopupWindow val$pop) {
            this.f48981a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C14195a.this.f48980d != null) {
                C14195a.this.f48980d.mo54811a((NoteGroup) C14195a.this.f48978b.get(position));
                this.f48981a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.module.a$b */
    public class b extends BaseAdapter {
        public b() {
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return null;
        }

        public /* synthetic */ b(C14195a c14195a, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C14195a.this.f48978b.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.popupwindow_item_2, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(C8207R.id.tv_item);
            ImageView imageView = (ImageView) convertView.findViewById(C8207R.id.ivSelected);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            NoteGroup noteGroup = (NoteGroup) C14195a.this.f48978b.get(position);
            textView.setText(noteGroup.getName());
            if (noteGroup.getId() == C14195a.this.f48979c) {
                imageView.setVisibility(0);
                return convertView;
            }
            imageView.setVisibility(8);
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.module.a$c */
    public interface c {
        /* renamed from: a */
        void mo54811a(NoteGroup noteGroup);
    }

    /* renamed from: d */
    public PopupWindow m54826d(Context context, int selectId) {
        this.f48979c = selectId;
        View viewInflate = LayoutInflater.from(context).inflate(C24133R.layout.popupwindow_list, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 120.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new b(this, null));
        listView.setOnItemClickListener(new a(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: e */
    public final void m54827e() {
        this.f48978b = new ArrayList();
        Resources resources = this.f48977a.getResources();
        this.f48978b.add(new NoteGroup(1, resources.getString(C8207R.string.pcenter_notes_all_all)));
        this.f48978b.add(new NoteGroup(8, resources.getString(C8207R.string.pcenter_notes_all_particular)));
    }

    /* renamed from: f */
    public void m54828f(c listener) {
        this.f48980d = listener;
    }

    public C14195a(Context context) {
        this.f48977a = context;
        m54827e();
    }
}
