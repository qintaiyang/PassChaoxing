package j30;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.chaoxing.reminder.C23932R;
import com.yancy.imageselector.ImageConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k30.C35248b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j30.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C35037b extends BaseAdapter {

    /* renamed from: j */
    public static final String f132509j = "ImageAdapter";

    /* renamed from: k */
    public static final int f132510k = 0;

    /* renamed from: l */
    public static final int f132511l = 1;

    /* renamed from: a */
    public Context f132512a;

    /* renamed from: b */
    public LayoutInflater f132513b;

    /* renamed from: c */
    public List<C35248b> f132514c;

    /* renamed from: g */
    public int f132518g;

    /* renamed from: i */
    public ImageConfig f132520i;

    /* renamed from: d */
    public boolean f132515d = true;

    /* renamed from: e */
    public boolean f132516e = true;

    /* renamed from: f */
    public List<C35248b> f132517f = new ArrayList();

    /* renamed from: h */
    public AbsListView.LayoutParams f132519h = new AbsListView.LayoutParams(-1, -1);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j30.b$a */
    public class a {

        /* renamed from: a */
        public ImageView f132521a;

        /* renamed from: b */
        public View f132522b;

        /* renamed from: c */
        public ImageView f132523c;

        public a(View view) {
            this.f132521a = (ImageView) view.findViewById(C23932R.id.photo_image);
            this.f132522b = view.findViewById(C23932R.id.photo_mask);
            this.f132523c = (ImageView) view.findViewById(C23932R.id.photo_check);
            view.setTag(this);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    /* renamed from: a */
    public final C35248b m139055a(String str) {
        List<C35248b> list = this.f132514c;
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (C35248b c35248b : this.f132514c) {
            if (c35248b.f133149a.equalsIgnoreCase(str)) {
                return c35248b;
            }
        }
        return null;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C35248b getItem(int i11) {
        if (!this.f132515d) {
            return this.f132514c.get(i11);
        }
        if (i11 == 0) {
            return null;
        }
        return this.f132514c.get(i11 - 1);
    }

    /* renamed from: c */
    public boolean m139057c() {
        return this.f132515d;
    }

    /* renamed from: d */
    public void m139058d(C35248b c35248b) {
        if (this.f132517f.contains(c35248b)) {
            this.f132517f.remove(c35248b);
        } else {
            this.f132517f.add(c35248b);
        }
        notifyDataSetChanged();
    }

    /* renamed from: f */
    public void m139060f(int i11) {
        if (this.f132518g == i11) {
            return;
        }
        this.f132518g = i11;
        int i12 = this.f132518g;
        this.f132519h = new AbsListView.LayoutParams(i12, i12);
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public void m139061g(boolean z11) {
        if (this.f132515d == z11) {
            return;
        }
        this.f132515d = z11;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f132515d ? this.f132514c.size() + 1 : this.f132514c.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i11) {
        return (this.f132515d && i11 == 0) ? 0 : 1;
    }

    /* renamed from: h */
    public void m139062h(boolean z11) {
        this.f132516e = z11;
    }

    public C35037b(Context context, List<C35248b> list, ImageConfig imageConfig) {
        this.f132513b = LayoutInflater.from(context);
        this.f132512a = context;
        this.f132514c = list;
        this.f132520i = imageConfig;
    }

    /* renamed from: e */
    public void m139059e(ArrayList<String> arrayList) {
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            C35248b c35248bM139055a = m139055a(it.next());
            if (c35248bM139055a != null) {
                this.f132517f.add(c35248bM139055a);
            }
        }
        if (this.f132517f.size() > 0) {
            notifyDataSetChanged();
        }
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        a aVar;
        int itemViewType = getItemViewType(i11);
        if (itemViewType == 0) {
            view = this.f132513b.inflate(C23932R.layout.imageselector_item_camera, viewGroup, false);
            view.setTag(null);
        } else if (itemViewType == 1) {
            if (view == null) {
                view = this.f132513b.inflate(C23932R.layout.imageselector_item_image, viewGroup, false);
                aVar = new a(view);
            } else {
                a aVar2 = (a) view.getTag();
                if (aVar2 == null) {
                    view = this.f132513b.inflate(C23932R.layout.imageselector_item_image, viewGroup, false);
                    aVar = new a(view);
                } else {
                    aVar = aVar2;
                }
            }
            if (this.f132516e) {
                aVar.f132523c.setVisibility(0);
                if (this.f132517f.contains(getItem(i11))) {
                    aVar.f132523c.setImageResource(C23932R.mipmap.imageselector_select_checked);
                    aVar.f132522b.setVisibility(0);
                } else {
                    aVar.f132523c.setImageResource(C23932R.mipmap.imageselector_select_uncheck);
                    aVar.f132522b.setVisibility(8);
                }
            } else {
                aVar.f132523c.setVisibility(8);
            }
            if (this.f132518g > 0) {
                this.f132520i.m131267d().displayImage(this.f132512a, getItem(i11).f133149a, aVar.f132521a);
            }
        }
        if (((AbsListView.LayoutParams) view.getLayoutParams()).height != this.f132518g) {
            view.setLayoutParams(this.f132519h);
        }
        return view;
    }
}
