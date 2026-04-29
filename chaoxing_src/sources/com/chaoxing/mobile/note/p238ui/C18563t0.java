package com.chaoxing.mobile.note.p238ui;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.note.Note;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18563t0 extends BaseAdapter {

    /* renamed from: a */
    public List<Note> f67239a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.t0$a */
    public class a {

        /* renamed from: a */
        public TextView f67240a;

        /* renamed from: b */
        public TextView f67241b;

        public a(View view) {
            this.f67240a = (TextView) view.findViewById(C8207R.id.tvTitle);
            this.f67241b = (TextView) view.findViewById(C8207R.id.tvContent);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Note getItem(int position) {
        return this.f67239a.get(position);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<Note> list = this.f67239a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_note_html, (ViewGroup) null);
            aVar = new a(convertView);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        m72948c(getItem(position), aVar);
        return convertView;
    }

    public C18563t0(List<Note> dataList) {
        this.f67239a = dataList;
    }

    /* renamed from: c */
    public final void m72948c(Note noteData, a holder) {
        EditorData editorData = noteData.getEditorData();
        String title = editorData.getTitle();
        if (TextUtils.isEmpty(title)) {
            title = "无标题";
        }
        holder.f67240a.setText(title);
        holder.f67241b.setText(editorData.getDescribe());
    }
}
