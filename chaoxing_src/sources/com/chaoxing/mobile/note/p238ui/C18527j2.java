package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10881c;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.j2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18527j2 extends BaseAdapter {

    /* renamed from: d */
    public static Executor f66925d = C10881c.m41487g();

    /* renamed from: a */
    public Context f66926a;

    /* renamed from: b */
    public boolean f66927b;

    /* renamed from: c */
    public ArrayList<File> f66928c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.j2$a */
    public class a {

        /* renamed from: a */
        public ImageView f66929a;

        /* renamed from: b */
        public TextView f66930b;

        /* renamed from: c */
        public TextView f66931c;

        public a() {
        }
    }

    /* renamed from: a */
    public String m72760a(long bytes) {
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
    public List<File> m72761b() {
        return this.f66928c;
    }

    /* renamed from: c */
    public final void m72762c(ImageView ivCover, File video) {
        ComponentCallbacks2C5403c.m17354E(this.f66926a).mo17592t().mo17509k(Uri.fromFile(new File(video.getPath()))).m17547m1(ivCover);
    }

    /* renamed from: d */
    public void m72763d(ArrayList<File> list_file) {
        this.f66928c = list_file;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<File> arrayList = this.f66928c;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        ArrayList<File> arrayList = this.f66928c;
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
            viewInflate = LayoutInflater.from(this.f66926a).inflate(C8207R.layout.activity_video_file_item, (ViewGroup) null);
            aVar.f66929a = (ImageView) viewInflate.findViewById(C8207R.id.ivCover);
            aVar.f66930b = (TextView) viewInflate.findViewById(C8207R.id.tv_name);
            aVar.f66931c = (TextView) viewInflate.findViewById(C8207R.id.tv_length);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        File file = this.f66928c.get(position);
        if (file != null) {
            aVar.f66931c.setText(m72760a(file.length()));
            aVar.f66930b.setText(file.getName());
            aVar.f66929a.setImageResource(C8207R.drawable.ic_video_file);
            m72762c(aVar.f66929a, file);
        }
        return viewInflate;
    }

    public C18527j2(ArrayList<File> list_file, Context context) {
        this.f66928c = list_file;
        this.f66926a = context;
    }
}
