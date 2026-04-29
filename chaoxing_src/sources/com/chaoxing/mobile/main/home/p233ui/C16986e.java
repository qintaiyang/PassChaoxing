package com.chaoxing.mobile.main.home.p233ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p1135yv.C41778e;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.home.ui.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16986e extends BaseAdapter {

    /* renamed from: a */
    public List<IResourceInfo> f60457a;

    /* renamed from: b */
    public LayoutInflater f60458b;

    /* renamed from: e */
    public int f60461e;

    /* renamed from: f */
    public d f60462f;

    /* renamed from: g */
    public e f60463g;

    /* renamed from: i */
    public Context f60465i;

    /* renamed from: c */
    public C25836a f60459c = C25836a.m105597h();

    /* renamed from: d */
    public boolean f60460d = false;

    /* renamed from: h */
    public Set<IResourceInfo> f60464h = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.home.ui.e$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ IResourceInfo f60466a;

        /* renamed from: b */
        public final /* synthetic */ int f60467b;

        public a(final IResourceInfo val$resourceInfo, final int val$position) {
            this.f60466a = val$resourceInfo;
            this.f60467b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C16986e c16986e = C16986e.this;
            if (c16986e.f60460d) {
                if (!this.f60466a.canCancelSub()) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                if (C16986e.this.f60464h.contains(this.f60466a)) {
                    C16986e.this.f60464h.remove(this.f60466a);
                } else {
                    C16986e.this.f60464h.add(this.f60466a);
                }
                if (C16986e.this.f60463g != null) {
                    C16986e.this.f60463g.mo65836v4(C16986e.this.f60464h.size());
                }
                C16986e.this.notifyDataSetChanged();
            } else {
                c16986e.f60462f.mo65833i1(this.f60467b, false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.e$b */
    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int action = event.getAction();
            f fVar = (f) v11.getTag();
            if (action == 0) {
                fVar.f60473b.setVisibility(0);
            } else if (action == 1 || action == 3) {
                fVar.f60473b.setVisibility(8);
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.e$c */
    public class c extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f60470a;

        public c(final String val$finalCoverPath) {
            this.f60470a = val$finalCoverPath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            C26119y.m106935m0(loadedImage, this.f60470a);
            C16986e.this.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.e$d */
    public interface d {
        /* renamed from: i1 */
        void mo65833i1(int position, boolean isControl);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.e$e */
    public interface e {
        /* renamed from: v4 */
        void mo65836v4(int num);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.e$f */
    public class f {

        /* renamed from: a */
        public ImageView f60472a;

        /* renamed from: b */
        public ImageView f60473b;

        /* renamed from: c */
        public TextView f60474c;

        /* renamed from: d */
        public TextView f60475d;

        /* renamed from: e */
        public ImageView f60476e;

        /* renamed from: f */
        public RelativeLayout f60477f;

        /* renamed from: g */
        public LinearLayout f60478g;

        /* renamed from: h */
        public ImageView f60479h;

        /* renamed from: i */
        public View f60480i;

        /* renamed from: j */
        public RelativeLayout f60481j;

        public f() {
        }
    }

    /* renamed from: c */
    public void m65857c(int order1, int order2) {
        List<IResourceInfo> list = this.f60457a;
        list.add(order2, list.remove(order1));
        notifyDataSetChanged();
    }

    /* renamed from: d */
    public Set<IResourceInfo> m65858d() {
        return this.f60464h;
    }

    /* renamed from: e */
    public void mo65842e(View convertView, f viewHolder) {
        viewHolder.f60472a = (ImageView) convertView.findViewById(C8207R.id.ivCover);
        viewHolder.f60474c = (TextView) convertView.findViewById(C8207R.id.tvTitle);
        viewHolder.f60476e = (ImageView) convertView.findViewById(C8207R.id.edit_selected);
        viewHolder.f60473b = (ImageView) convertView.findViewById(C8207R.id.ivCoverTop);
        viewHolder.f60477f = (RelativeLayout) convertView.findViewById(C8207R.id.selectedBg);
        viewHolder.f60478g = (LinearLayout) convertView.findViewById(C8207R.id.llTitle);
        viewHolder.f60475d = (TextView) convertView.findViewById(C8207R.id.tvEpisode);
        viewHolder.f60481j = (RelativeLayout) convertView.findViewById(C8207R.id.rlContainer);
    }

    /* renamed from: f */
    public boolean m65859f() {
        return this.f60460d;
    }

    /* renamed from: g */
    public Bitmap mo65853g(IResourceInfo resourceInfo) throws Resources.NotFoundException {
        String strReplace;
        String strM4694c;
        int dimensionPixelSize = this.f60465i.getResources().getDimensionPixelSize(C8207R.dimen.home_image_size_width);
        int dimensionPixelSize2 = this.f60465i.getResources().getDimensionPixelSize(C8207R.dimen.home_image_size_height);
        C41778e c41778e = new C41778e(dimensionPixelSize, dimensionPixelSize2);
        if (resourceInfo instanceof RssChannelInfo) {
            String imgUrl = ((RssChannelInfo) resourceInfo).getImgUrl();
            strM4694c = C3030c.m4694c(imgUrl);
            strReplace = imgUrl;
        } else {
            strReplace = "";
            if (resourceInfo instanceof AppInfo) {
                AppInfo appInfo = (AppInfo) resourceInfo;
                String strM4694c2 = C3030c.m4694c(appInfo.getLogoUrl());
                strReplace = appInfo.getLogoUrl().replace("{WIDTH}", "" + dimensionPixelSize).replace("{HEIGHT}", "" + dimensionPixelSize2);
                strM4694c = strM4694c2;
            } else {
                strM4694c = "";
            }
        }
        Bitmap bitmapM105612q = this.f60459c.m105612q(strM4694c);
        if (bitmapM105612q == null) {
            this.f60459c.m105606k(strReplace, c41778e, null, new c(strM4694c), null);
        }
        return bitmapM105612q;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f60457a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f60457a.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        f fVar;
        if (convertView == null) {
            convertView = this.f60458b.inflate(this.f60461e, (ViewGroup) null);
            fVar = new f();
            mo65842e(convertView, fVar);
            convertView.setTag(fVar);
        } else {
            fVar = (f) convertView.getTag();
        }
        IResourceInfo iResourceInfo = this.f60457a.get(position);
        if (iResourceInfo == null) {
            fVar.f60476e.setVisibility(8);
            mo65843h(fVar);
            if (this.f60460d) {
                convertView.setVisibility(4);
            } else {
                convertView.setVisibility(0);
            }
        } else {
            RelativeLayout relativeLayout = fVar.f60481j;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            mo65851j(fVar, mo65853g(iResourceInfo));
            mo65844k(fVar, iResourceInfo);
            if (this.f60460d) {
                fVar.f60477f.setVisibility(0);
                if (iResourceInfo.canCancelSub()) {
                    fVar.f60476e.setVisibility(0);
                } else {
                    fVar.f60476e.setVisibility(8);
                }
                if (this.f60464h.contains(iResourceInfo)) {
                    fVar.f60476e.setSelected(true);
                } else {
                    fVar.f60476e.setSelected(false);
                }
            } else {
                fVar.f60476e.setVisibility(8);
                fVar.f60477f.setVisibility(8);
            }
        }
        convertView.setOnClickListener(new a(iResourceInfo, position));
        mo65845n(fVar, position);
        mo65846o(convertView);
        return convertView;
    }

    /* renamed from: i */
    public void m65860i(boolean editMode) {
        this.f60460d = editMode;
        if (!editMode) {
            this.f60464h.clear();
        }
        e eVar = this.f60463g;
        if (eVar != null) {
            eVar.mo65836v4(this.f60464h.size());
        }
        notifyDataSetChanged();
    }

    /* renamed from: k */
    public void mo65844k(f viewHolder, final IResourceInfo resourceInfo) {
        viewHolder.f60474c.setText(resourceInfo instanceof RssChannelInfo ? ((RssChannelInfo) resourceInfo).getChannel() : resourceInfo instanceof AppInfo ? ((AppInfo) resourceInfo).getName() : "");
    }

    /* renamed from: l */
    public void m65861l(d onItemClickListener) {
        this.f60462f = onItemClickListener;
    }

    /* renamed from: m */
    public void m65862m(e onUpdateSelectedNumListener) {
        this.f60463g = onUpdateSelectedNumListener;
    }

    /* renamed from: o */
    public void mo65846o(View convertView) {
        convertView.setOnTouchListener(new b());
    }

    public C16986e(Context context, List<IResourceInfo> channelList, int itemLayoutRes) {
        this.f60465i = context;
        this.f60457a = channelList;
        this.f60458b = LayoutInflater.from(context);
        this.f60461e = itemLayoutRes;
    }

    /* renamed from: h */
    public void mo65843h(f viewHolder) {
    }

    /* renamed from: j */
    public void mo65851j(f viewHolder, Bitmap bmp) {
    }

    /* renamed from: n */
    public void mo65845n(f viewHolder, int position) {
    }
}
