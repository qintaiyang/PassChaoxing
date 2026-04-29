package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.p2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18551p2 extends BaseAdapter {

    /* renamed from: a */
    public Context f67042a;

    /* renamed from: b */
    public boolean f67043b;

    /* renamed from: c */
    public ArrayList<File> f67044c;

    /* renamed from: d */
    public ArrayList<File> f67045d;

    /* renamed from: e */
    public int f67046e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.p2$a */
    public class a {

        /* renamed from: a */
        public CheckBox f67047a;

        /* renamed from: b */
        public ImageView f67048b;

        /* renamed from: c */
        public TextView f67049c;

        /* renamed from: d */
        public TextView f67050d;

        public a() {
        }
    }

    public C18551p2(ArrayList<File> list_file, Context context) {
        this.f67046e = 0;
        this.f67044c = list_file;
        this.f67042a = context;
    }

    /* renamed from: a */
    public String m72827a(long bytes) {
        long j11 = bytes / 1024;
        if (j11 <= 0) {
            return "" + bytes + NBSSpanMetricUnit.Byte;
        }
        long j12 = bytes / 1048576;
        if (j12 > 0) {
            return "" + j12 + C3734b.f7400h + (((bytes % 1048576) * 10) / 1048576) + NBSSpanMetricUnit.Megabytes;
        }
        return "" + j11 + C3734b.f7400h + (((bytes % 1024) * 10) / 1024) + NBSSpanMetricUnit.Kilobytes;
    }

    /* renamed from: b */
    public List<File> m72828b() {
        return this.f67044c;
    }

    /* renamed from: c */
    public ArrayList<File> m72829c() {
        return this.f67045d;
    }

    /* renamed from: d */
    public boolean m72830d(File file) {
        ArrayList<File> arrayList = this.f67045d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<File> it = this.f67045d.iterator();
            while (it.hasNext()) {
                if (it.next().getAbsolutePath().equals(file.getAbsolutePath())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: e */
    public void m72831e(ArrayList<File> list_file) {
        this.f67044c = list_file;
    }

    /* renamed from: f */
    public void m72832f(ArrayList<File> selected_file) {
        this.f67045d = selected_file;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<File> arrayList = this.f67044c;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        ArrayList<File> arrayList = this.f67044c;
        if (arrayList == null) {
            return null;
        }
        return arrayList.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        a aVar;
        if (convertView == null) {
            aVar = new a();
            viewInflate = LayoutInflater.from(this.f67042a).inflate(C8207R.layout.activity_voice_file_item, (ViewGroup) null);
            aVar.f67047a = (CheckBox) viewInflate.findViewById(C8207R.id.cb_selected);
            aVar.f67048b = (ImageView) viewInflate.findViewById(C8207R.id.ivImage);
            aVar.f67049c = (TextView) viewInflate.findViewById(C8207R.id.tv_name);
            aVar.f67050d = (TextView) viewInflate.findViewById(C8207R.id.tv_length);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        if (this.f67046e == 3) {
            aVar.f67048b.setBackgroundResource(C8207R.drawable.ic_video_file);
        } else {
            aVar.f67048b.setBackgroundResource(C8207R.drawable.ic_voice_note);
        }
        File file = this.f67044c.get(position);
        if (file != null) {
            String name = file.getName();
            if (name == null || TextUtils.isEmpty(name)) {
                aVar.f67049c.setText("未知");
            } else {
                aVar.f67049c.setText(name);
            }
            aVar.f67050d.setText(m72827a(file.length()));
        }
        if (this.f67046e == 3) {
            aVar.f67047a.setBackgroundDrawable(this.f67042a.getResources().getDrawable(C8207R.drawable.checkbox_group_one_member));
            if (m72830d(file)) {
                aVar.f67047a.setChecked(true);
                return viewInflate;
            }
            aVar.f67047a.setChecked(false);
            return viewInflate;
        }
        aVar.f67047a.setBackgroundDrawable(this.f67042a.getResources().getDrawable(C25727R.drawable.checkbox_group_member));
        if (m72830d(file)) {
            aVar.f67047a.setChecked(true);
            return viewInflate;
        }
        aVar.f67047a.setChecked(false);
        return viewInflate;
    }

    public C18551p2(ArrayList<File> list_file, Context context, int type) {
        this.f67044c = list_file;
        this.f67042a = context;
        this.f67046e = type;
    }
}
