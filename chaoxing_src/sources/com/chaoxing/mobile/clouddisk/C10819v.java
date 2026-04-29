package com.chaoxing.mobile.clouddisk;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.chaoxing.bookshelf.imports.ImportFileInfo;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.text.DecimalFormat;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10819v extends BaseAdapter {

    /* renamed from: f */
    public static final DecimalFormat f36489f = new DecimalFormat("#,##0.00");

    /* renamed from: a */
    public Context f36490a;

    /* renamed from: b */
    public List<ImportFileInfo> f36491b;

    /* renamed from: c */
    public LayoutInflater f36492c;

    /* renamed from: d */
    public Set<ImportFileInfo> f36493d = new HashSet();

    /* renamed from: e */
    public b f36494e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.v$a */
    public class a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ ImportFileInfo f36495a;

        public a(final ImportFileInfo val$file) {
            this.f36495a = val$file;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            C10819v.this.f36494e.mo41191a(isChecked, this.f36495a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.v$b */
    public interface b {
        /* renamed from: a */
        void mo41191a(boolean selected, ImportFileInfo file);

        /* renamed from: b */
        boolean mo41192b(ImportFileInfo file);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.v$c */
    public class c {

        /* renamed from: a */
        public RoundedImageView f36497a;

        /* renamed from: b */
        public ImageView f36498b;

        /* renamed from: c */
        public TextView f36499c;

        /* renamed from: d */
        public TextView f36500d;

        /* renamed from: e */
        public CheckBox f36501e;

        public c() {
        }
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        c cVar;
        if (convertView == null) {
            cVar = new c();
            viewInflate = this.f36492c.inflate(C8207R.layout.sd_card_file_item, (ViewGroup) null);
            cVar.f36497a = (RoundedImageView) viewInflate.findViewById(C8207R.id.icon_file);
            cVar.f36498b = (ImageView) viewInflate.findViewById(C8207R.id.folder_icon);
            cVar.f36499c = (TextView) viewInflate.findViewById(C8207R.id.tv_name);
            cVar.f36500d = (TextView) viewInflate.findViewById(C8207R.id.tv_right_arrow);
            cVar.f36501e = (CheckBox) viewInflate.findViewById(C8207R.id.cb_selector);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = convertView;
            cVar = (c) convertView.getTag();
        }
        ImportFileInfo importFileInfo = this.f36491b.get(position);
        cVar.f36499c.setText(importFileInfo.getName());
        cVar.f36501e.setOnCheckedChangeListener(null);
        cVar.f36501e.setChecked(this.f36494e.mo41192b(importFileInfo));
        cVar.f36501e.setEnabled(true);
        cVar.f36501e.setCompoundDrawablesRelativeWithIntrinsicBounds(C25727R.drawable.checkbox_group_member, 0, 0, 0);
        cVar.f36501e.setOnCheckedChangeListener(new a(importFileInfo));
        if (importFileInfo.isDirectory()) {
            cVar.f36497a.setVisibility(8);
            cVar.f36498b.setVisibility(0);
            cVar.f36498b.setImageResource(C25727R.drawable.ic_folder_private);
            cVar.f36500d.setVisibility(0);
            cVar.f36501e.setVisibility(8);
            return viewInflate;
        }
        cVar.f36498b.setVisibility(8);
        cVar.f36497a.setVisibility(0);
        int iM39446G = C10355f0.m39446G(this.f36490a, importFileInfo);
        if (iM39446G == C8207R.drawable.ic_picture_file) {
            C26119y.m106957z(this.f36490a, importFileInfo.getAbsolutePath(), cVar.f36497a, iM39446G, iM39446G, 100, 100);
        } else {
            cVar.f36497a.setImageResource(iM39446G);
        }
        cVar.f36500d.setVisibility(8);
        cVar.f36501e.setVisibility(0);
        return viewInflate;
    }

    /* renamed from: b */
    public final String m41189b(long btyes) {
        String[] strArr = {NBSSpanMetricUnit.Byte, "K", "M", "G", ExifInterface.GPS_DIRECTION_TRUE};
        float f11 = btyes;
        int i11 = 0;
        while (i11 < 4 && f11 >= 1024.0f) {
            f11 /= 1024.0f;
            i11++;
        }
        return f36489f.format(f11) + strArr[i11];
    }

    /* renamed from: c */
    public void m41190c(b onItemSelectedListener) {
        this.f36494e = onItemSelectedListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f36491b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f36491b.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    public C10819v(Context context, List<ImportFileInfo> files) {
        this.f36490a = context;
        this.f36491b = files;
        this.f36492c = LayoutInflater.from(context);
    }
}
