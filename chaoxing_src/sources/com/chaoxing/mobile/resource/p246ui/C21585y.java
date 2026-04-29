package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ViewSwipeListItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.ui.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21585y extends ArrayAdapter<Resource> {

    /* renamed from: a */
    public Context f79596a;

    /* renamed from: b */
    public List<Resource> f79597b;

    /* renamed from: c */
    public LayoutInflater f79598c;

    /* renamed from: d */
    public b f79599d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.y$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f79600a;

        public a(final Resource val$resource) {
            this.f79600a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C21585y.this.f79599d.mo85042k(this.f79600a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.y$b */
    public interface b {
        /* renamed from: k */
        void mo85042k(Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.y$c */
    public class c {

        /* renamed from: a */
        public TextView f79602a;

        /* renamed from: b */
        public ImageView f79603b;

        /* renamed from: c */
        public LinearLayout f79604c;

        /* renamed from: d */
        public LinearLayout f79605d;

        /* renamed from: e */
        public TextView f79606e;

        public c() {
        }
    }

    /* renamed from: d */
    public final void m85224d(c holder) {
        holder.f79604c.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f79604c.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f79605d.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f79605d.setLayoutParams(marginLayoutParams);
    }

    public C21585y(Context context, List<Resource> resSystemAppList) {
        super(context, C8207R.layout.item_system_app, resSystemAppList);
        this.f79596a = context;
        this.f79597b = resSystemAppList;
        this.f79598c = LayoutInflater.from(context);
    }

    /* renamed from: b */
    public void m85222b(b onOptionsClickedListener) {
        this.f79599d = onOptionsClickedListener;
    }

    /* renamed from: c */
    public final void m85223c(View convertView, c holder, final Resource resource) {
        holder.f79606e.setVisibility(0);
        holder.f79606e.setText(C8207R.string.move_resource);
        holder.f79606e.setBackgroundResource(C8207R.color.color_commen_move);
        m85225e(convertView, true);
        holder.f79606e.setOnClickListener(new a(resource));
        m85224d(holder);
    }

    /* renamed from: e */
    public final void m85225e(View view, boolean b11) {
        if (ViewSwipeListItem.class.isInstance(view)) {
            ((ViewSwipeListItem) view).setSlideable(b11);
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null) {
            convertView = this.f79598c.inflate(C8207R.layout.item_system_app, (ViewGroup) null);
            cVar = new c();
            cVar.f79605d = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            cVar.f79602a = (TextView) convertView.findViewById(C8207R.id.tvLabel);
            cVar.f79603b = (ImageView) convertView.findViewById(C8207R.id.ivLogo);
            cVar.f79604c = (LinearLayout) convertView.findViewById(C8207R.id.ll_options);
            cVar.f79606e = (TextView) convertView.findViewById(C8207R.id.tv_option1);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        Resource resource = (Resource) getItem(position);
        m85226f(cVar, resource);
        m85223c(convertView, cVar, resource);
        return convertView;
    }

    /* renamed from: f */
    public final void m85226f(c viewHolder, Resource resource) {
        Object objM82675A = ResourceClassBridge.m82675A(resource);
        if (objM82675A instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) objM82675A;
            viewHolder.f79602a.setText(appInfo.getName());
            if (C26117w.m106852d(appInfo.getAppId(), this.f79596a.getString(C8207R.string.site_id_res_book_mark))) {
                viewHolder.f79603b.setImageResource(C8207R.drawable.ic_resource_bookmark);
                return;
            }
            if (C26117w.m106852d(appInfo.getAppId(), this.f79596a.getString(C8207R.string.site_id_res_course))) {
                viewHolder.f79603b.setImageResource(C8207R.drawable.ic_resource_course);
            } else if (C26117w.m106852d(appInfo.getAppId(), this.f79596a.getString(C8207R.string.site_id_res_cloud))) {
                viewHolder.f79603b.setImageResource(C8207R.drawable.ic_resource_cloud);
            } else if (C26117w.m106852d(appInfo.getAppId(), this.f79596a.getString(C8207R.string.site_id_res_down))) {
                viewHolder.f79603b.setImageResource(C8207R.drawable.img_downloadcenter);
            }
        }
    }
}
