package com.chaoxing.bookshelf.imports;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.text.DecimalFormat;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.imports.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6647e extends BaseAdapter {

    /* renamed from: e */
    public static final String f20626e = "System.out";

    /* renamed from: f */
    public static final DecimalFormat f20627f = new DecimalFormat("#,##0.00");

    /* renamed from: a */
    public Context f20628a;

    /* renamed from: b */
    public List<ImportFileInfo> f20629b;

    /* renamed from: c */
    public LayoutInflater f20630c;

    /* renamed from: d */
    public Set<ImportFileInfo> f20631d = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.e$a */
    public final class a {

        /* renamed from: a */
        public CheckBox f20632a;

        /* renamed from: b */
        public ImageView f20633b;

        /* renamed from: c */
        public TextView f20634c;

        /* renamed from: d */
        public ImageView f20635d;

        /* renamed from: e */
        public TextView f20636e;

        public a() {
        }
    }

    /* renamed from: a */
    public final String m24110a(long btyes) {
        String[] strArr = {NBSSpanMetricUnit.Byte, "K", "M", "G", ExifInterface.GPS_DIRECTION_TRUE};
        float f11 = btyes;
        int i11 = 0;
        while (i11 < 4 && f11 >= 1024.0f) {
            f11 /= 1024.0f;
            i11++;
        }
        return f20627f.format(f11) + strArr[i11];
    }

    /* renamed from: b */
    public void m24111b() {
        this.f20631d.clear();
    }

    /* renamed from: c */
    public int m24112c() {
        return this.f20631d.size();
    }

    /* renamed from: d */
    public Set<ImportFileInfo> m24113d() {
        return this.f20631d;
    }

    /* renamed from: e */
    public void m24114e(ImportFileInfo file) {
        if (this.f20631d.contains(file)) {
            this.f20631d.remove(file);
        } else {
            this.f20631d.add(file);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f20629b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f20629b.get(position);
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
            viewInflate = this.f20630c.inflate(C25727R.layout.add_book_local_item, (ViewGroup) null);
            aVar.f20632a = (CheckBox) viewInflate.findViewById(C25727R.id.cbSelector);
            aVar.f20633b = (ImageView) viewInflate.findViewById(C25727R.id.ivIcon);
            aVar.f20634c = (TextView) viewInflate.findViewById(C25727R.id.tvFileName);
            aVar.f20635d = (ImageView) viewInflate.findViewById(C25727R.id.ivRightArrow);
            aVar.f20636e = (TextView) viewInflate.findViewById(C25727R.id.tvState);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        List<ImportFileInfo> list = this.f20629b;
        if (list != null && list.get(position) != null) {
            ImportFileInfo importFileInfo = this.f20629b.get(position);
            aVar.f20634c.setText(importFileInfo.getName());
            if (importFileInfo.isDirectory()) {
                aVar.f20632a.setVisibility(4);
                aVar.f20635d.setVisibility(0);
                aVar.f20633b.setImageResource(C25727R.drawable.folder_icon);
                aVar.f20636e.setVisibility(4);
                return viewInflate;
            }
            aVar.f20635d.setVisibility(4);
            aVar.f20633b.setImageResource(C25727R.drawable.file_icon);
            if (this.f20631d.contains(importFileInfo)) {
                aVar.f20632a.setChecked(true);
            } else {
                aVar.f20632a.setChecked(false);
            }
            if (importFileInfo.isImported()) {
                aVar.f20636e.setVisibility(0);
                aVar.f20632a.setVisibility(4);
                return viewInflate;
            }
            aVar.f20636e.setVisibility(4);
            aVar.f20632a.setVisibility(0);
        }
        return viewInflate;
    }

    public C6647e(Context context, List<ImportFileInfo> files) {
        this.f20628a = context;
        this.f20629b = files;
        this.f20630c = LayoutInflater.from(context);
    }
}
