package j30;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.reminder.C23932R;
import com.yancy.imageselector.ImageConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k30.C35247a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j30.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C35036a extends BaseAdapter {

    /* renamed from: f */
    public static final String f132498f = "FolderAdapter";

    /* renamed from: a */
    public Context f132499a;

    /* renamed from: b */
    public LayoutInflater f132500b;

    /* renamed from: c */
    public List<C35247a> f132501c = new ArrayList();

    /* renamed from: d */
    public int f132502d = 0;

    /* renamed from: e */
    public ImageConfig f132503e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j30.a$a */
    public class a {

        /* renamed from: a */
        public ImageView f132504a;

        /* renamed from: b */
        public TextView f132505b;

        /* renamed from: c */
        public TextView f132506c;

        /* renamed from: d */
        public ImageView f132507d;

        public a(View view) {
            this.f132504a = (ImageView) view.findViewById(C23932R.id.folder_image);
            this.f132505b = (TextView) view.findViewById(C23932R.id.folder_name_text);
            this.f132506c = (TextView) view.findViewById(C23932R.id.image_num_text);
            this.f132507d = (ImageView) view.findViewById(C23932R.id.indicator);
            view.setTag(this);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = this.f132500b.inflate(C23932R.layout.imageselector_item_folder, viewGroup, false);
            aVar = new a(view);
        } else {
            aVar = (a) view.getTag();
        }
        if (aVar != null) {
            if (i11 == 0) {
                aVar.f132505b.setText(C23932R.string.all_folder);
                aVar.f132506c.setText("" + m139052d() + ((Object) this.f132499a.getResources().getText(C23932R.string.sheet)));
                if (this.f132501c.size() > 0) {
                    this.f132503e.m131267d().displayImage(this.f132499a, this.f132501c.get(0).f133147c.f133149a, aVar.f132504a);
                }
            } else {
                C35247a item = getItem(i11);
                aVar.f132505b.setText(item.f133145a);
                aVar.f132506c.setText("" + item.f133148d.size() + ((Object) this.f132499a.getResources().getText(C23932R.string.sheet)));
                this.f132503e.m131267d().displayImage(this.f132499a, item.f133147c.f133149a, aVar.f132504a);
            }
            if (this.f132502d == i11) {
                aVar.f132507d.setVisibility(0);
                return view;
            }
            aVar.f132507d.setVisibility(4);
        }
        return view;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C35247a getItem(int i11) {
        if (i11 == 0) {
            return null;
        }
        return this.f132501c.get(i11 - 1);
    }

    /* renamed from: c */
    public int m139051c() {
        return this.f132502d;
    }

    /* renamed from: d */
    public final int m139052d() {
        List<C35247a> list = this.f132501c;
        int size = 0;
        if (list != null && list.size() > 0) {
            Iterator<C35247a> it = this.f132501c.iterator();
            while (it.hasNext()) {
                size += it.next().f133148d.size();
            }
        }
        return size;
    }

    /* renamed from: e */
    public void m139053e(List<C35247a> list) {
        if (list == null || list.size() <= 0) {
            this.f132501c.clear();
        } else {
            this.f132501c.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: f */
    public void m139054f(int i11) {
        if (this.f132502d == i11) {
            return;
        }
        this.f132502d = i11;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f132501c.size() + 1;
    }

    public C35036a(Context context, ImageConfig imageConfig) {
        this.f132500b = LayoutInflater.from(context);
        this.f132499a = context;
        this.f132503e = imageConfig;
    }
}
