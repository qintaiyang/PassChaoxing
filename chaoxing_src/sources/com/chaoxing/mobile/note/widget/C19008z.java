package com.chaoxing.mobile.note.widget;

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
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.study.contacts.C24133R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19008z {

    /* renamed from: a */
    public d f69604a;

    /* renamed from: b */
    public String f69605b;

    /* renamed from: c */
    public List<NoteBook> f69606c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.z$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69607a;

        public a(final PopupWindow val$pop) {
            this.f69607a = val$pop;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f69607a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.z$b */
    public class b implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69609a;

        public b(final PopupWindow val$pop) {
            this.f69609a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            NoteBook noteBook = (NoteBook) parent.getItemAtPosition(position);
            if (C19008z.this.f69605b.equals(noteBook.getCid())) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (C19008z.this.f69604a != null) {
                C19008z.this.f69604a.m74788a(noteBook);
            }
            this.f69609a.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.z$c */
    public class c extends BaseAdapter {
        public c() {
        }

        public /* synthetic */ c(C19008z c19008z, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C19008z.this.f69606c.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return C19008z.this.f69606c.get(position);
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
                eVar = C19008z.this.new e();
                eVar.f69614c = (TextView) convertView.findViewById(C8207R.id.tvUnitName);
                eVar.f69615d = (ImageView) convertView.findViewById(C8207R.id.ivSelect);
                eVar.f69613b = (ImageView) convertView.findViewById(C24133R.id.ivUnitDel);
                eVar.f69612a = convertView.findViewById(C24133R.id.itemView);
                convertView.setTag(eVar);
            } else {
                eVar = (e) convertView.getTag();
            }
            NoteBook noteBook = (NoteBook) C19008z.this.f69606c.get(position);
            eVar.f69614c.setText(noteBook.getName());
            if (C19008z.this.f69605b.equals(noteBook.getCid())) {
                eVar.f69614c.setTextColor(-16737793);
                eVar.f69615d.setVisibility(0);
                return convertView;
            }
            eVar.f69614c.setTextColor(-13421773);
            eVar.f69615d.setVisibility(8);
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.z$d */
    public interface d {
        /* renamed from: a */
        void m74788a(NoteBook noteBook);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.z$e */
    public class e {

        /* renamed from: a */
        public View f69612a;

        /* renamed from: b */
        public ImageView f69613b;

        /* renamed from: c */
        public TextView f69614c;

        /* renamed from: d */
        public ImageView f69615d;

        public e() {
        }
    }

    /* renamed from: e */
    public void m74787e(d listener) {
        this.f69604a = listener;
    }

    public C19008z(List<NoteBook> listNoteBook, String curItemCid) {
        this.f69605b = curItemCid;
        this.f69606c = listNoteBook;
    }

    /* renamed from: d */
    public PopupWindow m74786d(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C24133R.layout.unit_sub_listview, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        ListView listView = (ListView) viewInflate.findViewById(C24133R.id.lvUnit);
        viewInflate.findViewById(C8207R.id.pbWait).setVisibility(8);
        viewInflate.findViewById(C8207R.id.viewClick).setOnClickListener(new a(popupWindow));
        listView.setAdapter((ListAdapter) new c(this, null));
        listView.setOnItemClickListener(new b(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }
}
