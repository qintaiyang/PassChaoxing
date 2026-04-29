package com.chaoxing.mobile.resource;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.ExcellentCourse;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.attention.model.SharedData;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.group.p230ui.ContainerFragmentActivity;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.resource.p246ui.HisSubscripeDataFragment;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: A */
    public static final int f76784A = 1024;

    /* renamed from: B */
    public static final int f76785B = 2048;

    /* renamed from: C */
    public static final int f76786C = 4096;

    /* renamed from: D */
    public static final int f76787D = 8192;

    /* renamed from: k */
    public static final int f76788k = 1;

    /* renamed from: l */
    public static final int f76789l = 2;

    /* renamed from: m */
    public static final int f76790m = 4;

    /* renamed from: n */
    public static final int f76791n = 8;

    /* renamed from: o */
    public static final int f76792o = 16;

    /* renamed from: p */
    public static final int f76793p = 32;

    /* renamed from: q */
    public static final int f76794q = 64;

    /* renamed from: r */
    public static final int f76795r = 128;

    /* renamed from: s */
    public static final int f76796s = 256;

    /* renamed from: t */
    public static final int f76797t = 512;

    /* renamed from: u */
    public static final int f76798u = 29;

    /* renamed from: v */
    public static final int f76799v = 30;

    /* renamed from: w */
    public static final int f76800w = 416;

    /* renamed from: x */
    public static final int f76801x = 672;

    /* renamed from: y */
    public static final int f76802y = 448;

    /* renamed from: z */
    public static final int f76803z = 704;

    /* renamed from: a */
    public Context f76804a;

    /* renamed from: b */
    public List<Resource> f76805b;

    /* renamed from: c */
    public List<String> f76806c;

    /* renamed from: d */
    public List<Resource> f76807d;

    /* renamed from: e */
    public List<SharedData> f76808e;

    /* renamed from: f */
    public List<TalentData> f76809f;

    /* renamed from: g */
    public InterfaceC20933m f76810g;

    /* renamed from: h */
    public int f76811h;

    /* renamed from: i */
    public int f76812i;

    /* renamed from: j */
    public C24207u f76813j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$a */
    public class ViewOnClickListenerC20921a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SharedData f76814a;

        public ViewOnClickListenerC20921a(final SharedData val$data) {
            this.f76814a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(ResourceAdapter.this.f76804a, (Class<?>) ContainerFragmentActivity.class);
            intent.putExtra("class", HisSubscripeDataFragment.class.getName());
            Bundle bundle = new Bundle();
            bundle.putString("uid", this.f76814a.getUid() + "");
            bundle.putString("puid", this.f76814a.getPuid() + "");
            bundle.putString("name", this.f76814a.getUname());
            intent.putExtra("data", bundle);
            v11.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$b */
    public class ViewOnClickListenerC20922b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TalentData f76816a;

        public ViewOnClickListenerC20922b(final TalentData val$studyRoom) {
            this.f76816a = val$studyRoom;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            view.getContext().startActivity(C24702w.m101055b(view.getContext(), this.f76816a.getPuid(), this.f76816a.getTid()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$c */
    public class ViewOnLongClickListenerC20923c implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76818a;

        public ViewOnLongClickListenerC20923c(final Resource val$folder) {
            this.f76818a = val$folder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ResourceAdapter.this.f76810g != null) {
                ResourceAdapter.this.f76810g.mo82644f(this.f76818a);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$d */
    public class ViewOnClickListenerC20924d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76820a;

        public ViewOnClickListenerC20924d(final Resource val$resource) {
            this.f76820a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResourceAdapter.this.f76810g != null && this.f76820a.getParent() != null) {
                ResourceAdapter.this.f76810g.mo82643e(this.f76820a.getParent());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$e */
    public class ViewOnClickListenerC20925e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76822a;

        public ViewOnClickListenerC20925e(final Resource val$resource) {
            this.f76822a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResourceAdapter.this.f76810g != null) {
                ResourceAdapter.this.f76810g.mo82640b(this.f76822a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$f */
    public class ViewOnLongClickListenerC20926f implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76824a;

        public ViewOnLongClickListenerC20926f(final Resource val$resource) {
            this.f76824a = val$resource;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ResourceAdapter.this.f76810g != null) {
                ResourceAdapter.this.f76810g.mo82644f(this.f76824a);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$g */
    public class ViewOnClickListenerC20927g implements View.OnClickListener {
        public ViewOnClickListenerC20927g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResourceAdapter.this.f76812i = 0;
            if (ResourceAdapter.this.f76810g != null) {
                ResourceAdapter.this.f76810g.mo82646h();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$h */
    public class ViewOnClickListenerC20928h implements View.OnClickListener {
        public ViewOnClickListenerC20928h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResourceAdapter.this.f76812i = 1;
            if (ResourceAdapter.this.f76810g != null) {
                ResourceAdapter.this.f76810g.mo82646h();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$i */
    public class ViewOnClickListenerC20929i implements View.OnClickListener {
        public ViewOnClickListenerC20929i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResourceAdapter.this.f76812i = 2;
            if (ResourceAdapter.this.f76810g != null) {
                ResourceAdapter.this.f76810g.mo82646h();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$j */
    public class ViewOnClickListenerC20930j implements View.OnClickListener {
        public ViewOnClickListenerC20930j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResourceAdapter.this.f76810g != null) {
                ResourceAdapter.this.f76810g.mo82647i();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$k */
    public class ViewOnClickListenerC20931k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76830a;

        public ViewOnClickListenerC20931k(final Resource val$resource) {
            this.f76830a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResourceAdapter.this.f76810g != null) {
                ResourceAdapter.this.f76810g.mo82639a(this.f76830a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$m */
    public interface InterfaceC20933m {
        /* renamed from: a */
        void mo82639a(Resource resource);

        /* renamed from: b */
        void mo82640b(Resource resource);

        /* renamed from: c */
        void mo82641c(Resource resource);

        /* renamed from: d */
        int mo82642d(TalentData studyRoom);

        /* renamed from: e */
        void mo82643e(Resource resource);

        /* renamed from: f */
        void mo82644f(Resource resource);

        /* renamed from: g */
        int mo82645g(Resource resource);

        /* renamed from: h */
        void mo82646h();

        /* renamed from: i */
        void mo82647i();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$l */
    public static class C20932l extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f76832a;

        /* renamed from: b */
        public ImageView f76833b;

        /* renamed from: c */
        public TextView f76834c;

        /* renamed from: d */
        public View f76835d;

        /* renamed from: e */
        public TextView f76836e;

        /* renamed from: f */
        public TextView f76837f;

        /* renamed from: g */
        public TextView f76838g;

        public C20932l(View itemView) {
            super(itemView);
            this.f76832a = itemView;
            this.f76833b = (ImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f76834c = (TextView) this.f76832a.findViewById(C8207R.id.tv_name);
            this.f76835d = this.f76832a.findViewById(C8207R.id.tags);
            this.f76836e = (TextView) this.f76832a.findViewById(C8207R.id.tv_content);
            this.f76837f = (TextView) this.f76832a.findViewById(C8207R.id.tv_tag_top_sign);
            this.f76838g = (TextView) this.f76832a.findViewById(C8207R.id.tv_count);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$n */
    public static class C20934n extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f76839a;

        /* renamed from: b */
        public View f76840b;

        /* renamed from: c */
        public TextView f76841c;

        /* renamed from: d */
        public View f76842d;

        /* renamed from: e */
        public View f76843e;

        /* renamed from: f */
        public TextView f76844f;

        /* renamed from: g */
        public View f76845g;

        /* renamed from: h */
        public View f76846h;

        /* renamed from: i */
        public TextView f76847i;

        /* renamed from: j */
        public View f76848j;

        /* renamed from: k */
        public Button f76849k;

        public C20934n(View itemView) {
            super(itemView);
            this.f76839a = itemView;
            this.f76840b = itemView.findViewById(C8207R.id.label);
            this.f76841c = (TextView) this.f76839a.findViewById(C8207R.id.tv_label);
            this.f76842d = this.f76839a.findViewById(C8207R.id.line);
            this.f76843e = this.f76839a.findViewById(C8207R.id.label2);
            this.f76844f = (TextView) this.f76839a.findViewById(C8207R.id.tv_label2);
            this.f76845g = this.f76839a.findViewById(C8207R.id.line2);
            this.f76846h = this.f76839a.findViewById(C8207R.id.label3);
            this.f76847i = (TextView) this.f76839a.findViewById(C8207R.id.tv_label3);
            this.f76848j = this.f76839a.findViewById(C8207R.id.line3);
            this.f76849k = (Button) this.f76839a.findViewById(C8207R.id.btn_more);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$o */
    public static class C20935o extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f76850a;

        /* renamed from: b */
        public RoundedImageView f76851b;

        /* renamed from: c */
        public TextView f76852c;

        /* renamed from: d */
        public TextView f76853d;

        /* renamed from: e */
        public TextView f76854e;

        /* renamed from: f */
        public TextView f76855f;

        public C20935o(View itemView) {
            super(itemView);
            this.f76850a = itemView;
            this.f76851b = (RoundedImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f76852c = (TextView) this.f76850a.findViewById(C8207R.id.tv_title);
            this.f76853d = (TextView) this.f76850a.findViewById(C8207R.id.tv_operation);
            this.f76854e = (TextView) this.f76850a.findViewById(C8207R.id.tv_date);
            this.f76855f = (TextView) this.f76850a.findViewById(C8207R.id.tv_content);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$p */
    public static class C20936p extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f76856a;

        /* renamed from: b */
        public RoundedImageView f76857b;

        /* renamed from: c */
        public TextView f76858c;

        /* renamed from: d */
        public TextView f76859d;

        /* renamed from: e */
        public TextView f76860e;

        public C20936p(View itemView) {
            super(itemView);
            this.f76856a = itemView;
            this.f76857b = (RoundedImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f76858c = (TextView) this.f76856a.findViewById(C8207R.id.tv_title);
            this.f76859d = (TextView) this.f76856a.findViewById(C8207R.id.tv_content);
            this.f76860e = (TextView) this.f76856a.findViewById(C8207R.id.tv_collection);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$q */
    public static class C20937q extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f76861a;

        /* renamed from: b */
        public RoundedImageView f76862b;

        /* renamed from: c */
        public TextView f76863c;

        /* renamed from: d */
        public TextView f76864d;

        public C20937q(View itemView) {
            super(itemView);
            this.f76861a = itemView;
            this.f76862b = (RoundedImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f76863c = (TextView) this.f76861a.findViewById(C8207R.id.tv_title);
            this.f76864d = (TextView) this.f76861a.findViewById(C8207R.id.tv_count);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceAdapter$r */
    public static class C20938r extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f76865a;

        /* renamed from: b */
        public RoundedImageView f76866b;

        /* renamed from: c */
        public TextView f76867c;

        /* renamed from: d */
        public View f76868d;

        /* renamed from: e */
        public TextView f76869e;

        /* renamed from: f */
        public TextView f76870f;

        /* renamed from: g */
        public TextView f76871g;

        /* renamed from: h */
        public View f76872h;

        /* renamed from: i */
        public TextView f76873i;

        /* renamed from: j */
        public TextView f76874j;

        public C20938r(View itemView) {
            super(itemView);
            this.f76865a = itemView;
            this.f76866b = (RoundedImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f76867c = (TextView) this.f76865a.findViewById(C8207R.id.tv_title);
            this.f76868d = this.f76865a.findViewById(C8207R.id.tags);
            this.f76869e = (TextView) this.f76865a.findViewById(C8207R.id.tv_tag_self);
            this.f76870f = (TextView) this.f76865a.findViewById(C8207R.id.tv_tag_top_sign);
            this.f76871g = (TextView) this.f76865a.findViewById(C8207R.id.tv_content);
            this.f76872h = this.f76865a.findViewById(C8207R.id.side_content);
            this.f76873i = (TextView) this.f76865a.findViewById(C8207R.id.tv_related);
            this.f76874j = (TextView) this.f76865a.findViewById(C8207R.id.tv_folder);
        }
    }

    /* renamed from: q */
    private int m82611q(AppInfo app) {
        return C26117w.m106852d(app.getAppId(), "tushu") ? C8207R.drawable.home_icon_bookshelf : C26117w.m106852d(app.getAppId(), this.f76804a.getString(C8207R.string.site_id_res_book_mark)) ? C8207R.drawable.ic_resource_bookmark : C26117w.m106852d(app.getAppId(), this.f76804a.getString(C8207R.string.site_id_res_course)) ? C8207R.drawable.ic_resource_course : C26117w.m106852d(app.getAppId(), this.f76804a.getString(C8207R.string.site_id_res_cloud)) ? C8207R.drawable.ic_resource_cloud : C26117w.m106852d(app.getAppId(), this.f76804a.getString(C8207R.string.site_id_res_down)) ? C8207R.drawable.img_downloadcenter : (C26117w.m106852d(app.getCataId(), "0") || C26117w.m106852d(app.getCataId(), "100000009") || C26117w.m106852d(app.getCataId(), "100000003")) ? C8207R.drawable.home_icon_default : C25727R.drawable.ic_resource_default;
    }

    /* renamed from: t */
    private void m82612t(ImageView ivIcon, int iconID) {
        ComponentCallbacks2C5403c.m17354E(this.f76804a).mo17512p(Integer.valueOf(iconID)).m17547m1(ivIcon);
    }

    /* renamed from: A */
    public void m82613A(int from) {
        this.f76811h = from;
    }

    /* renamed from: B */
    public final void m82614B(C20938r holder, Resource resource, ResMicroCourse microCourse) {
        C26119y.m106942q(this.f76804a, microCourse.getCover(), holder.f76866b, C25727R.drawable.ic_resource_default);
        holder.f76867c.setText(microCourse.getTitle());
        holder.f76867c.setVisibility(0);
        try {
            if (microCourse.getInsertTime() > 0) {
                holder.f76871g.setText(C22785o0.m91435b(microCourse.getInsertTime()));
                holder.f76871g.setVisibility(0);
            } else {
                holder.f76871g.setVisibility(8);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        holder.f76871g.setVisibility(0);
    }

    /* renamed from: C */
    public final void m82615C(C20938r holder, Resource resource, NoteBook notebook) {
        m82612t(holder.f76866b, C8207R.drawable.ic_resource_note_folder);
        holder.f76867c.setText(notebook.getName());
        holder.f76867c.setVisibility(0);
        if (notebook.getOpenedState() == 1 || notebook.getOpenedState() == 2) {
            holder.f76871g.setText("部分共享");
        } else if (notebook.getOpenedState() == 3) {
            holder.f76871g.setText("公开");
        } else {
            holder.f76871g.setText("私有");
        }
        holder.f76871g.setVisibility(0);
    }

    /* renamed from: D */
    public final void m82616D(C20938r holder, Resource resource, ResNotice resNotice) {
        C26119y.m106942q(this.f76804a, resNotice.getLogo(), holder.f76866b, C25727R.drawable.ic_resource_default);
        String title = resNotice.getTitle();
        if (C33960f.m137127c(title)) {
            if (resNotice.getSourceType() == 0) {
                title = "未命名的通知";
            } else if (resNotice.getSourceType() == 1000) {
                title = "未命名的站内信涵";
            }
        }
        holder.f76867c.setText(title);
        holder.f76867c.setVisibility(0);
        holder.f76871g.setText(resNotice.getCreaterName());
        holder.f76871g.setVisibility(0);
    }

    /* renamed from: E */
    public void m82617E(InterfaceC20933m onItemOperationCallbacks) {
        this.f76810g = onItemOperationCallbacks;
    }

    /* renamed from: F */
    public final void m82618F(C20934n holder) {
        holder.f76840b.setOnClickListener(new ViewOnClickListenerC20927g());
        holder.f76843e.setOnClickListener(new ViewOnClickListenerC20928h());
        holder.f76846h.setOnClickListener(new ViewOnClickListenerC20929i());
        holder.f76849k.setOnClickListener(new ViewOnClickListenerC20930j());
        int i11 = this.f76812i;
        if (i11 == 0) {
            holder.f76841c.setTextColor(-16737793);
            holder.f76842d.setVisibility(0);
            holder.f76844f.setTextColor(-10066330);
            holder.f76845g.setVisibility(8);
            holder.f76847i.setTextColor(-10066330);
            holder.f76848j.setVisibility(8);
            return;
        }
        if (i11 == 1) {
            holder.f76841c.setTextColor(-10066330);
            holder.f76842d.setVisibility(8);
            holder.f76844f.setTextColor(-16737793);
            holder.f76845g.setVisibility(0);
            holder.f76847i.setTextColor(-10066330);
            holder.f76848j.setVisibility(8);
            return;
        }
        if (i11 == 2) {
            holder.f76841c.setTextColor(-10066330);
            holder.f76842d.setVisibility(8);
            holder.f76844f.setTextColor(-10066330);
            holder.f76845g.setVisibility(8);
            holder.f76847i.setTextColor(-16737793);
            holder.f76848j.setVisibility(0);
        }
    }

    /* renamed from: G */
    public final void m82619G(C20935o holder, final SharedData data) {
        holder.f76852c.setText(this.f76813j.m98815b0(data.getUid() + "", data.getUname()));
        holder.f76853d.setText(data.getActionStr());
        holder.f76854e.setText(C22785o0.m91434a(data.getInsertTime()));
        holder.f76855f.setText(data.getTitle());
        C26119y.m106942q(this.f76804a, ImageUrlBuilder.m98169l(data.getCover()).m98180k(120).m98171b(), holder.f76851b, C25727R.drawable.ic_resource_default);
        holder.f76852c.setOnClickListener(new ViewOnClickListenerC20921a(data));
    }

    /* renamed from: I */
    public final void m82621I(C20937q holder, final TalentData studyRoom) {
        holder.f76863c.setText(this.f76813j.m98813Z(studyRoom.getPuid(), studyRoom.getName()));
        InterfaceC20933m interfaceC20933m = this.f76810g;
        int iMo82642d = interfaceC20933m != null ? interfaceC20933m.mo82642d(studyRoom) : 0;
        holder.f76864d.setText(iMo82642d + "");
        C26119y.m106942q(this.f76804a, ImageUrlBuilder.m98169l(studyRoom.getPic()).m98180k(120).m98171b(), holder.f76862b, C25727R.drawable.ic_resource_default);
        holder.f76862b.setOnClickListener(new ViewOnClickListenerC20922b(studyRoom));
    }

    /* renamed from: J */
    public final void m82622J(C20938r holder, Resource resource, Region region) {
        C26119y.m106942q(this.f76804a, ImageUrlBuilder.m98169l(region.getAppLogo()).m98180k(120).m98171b(), holder.f76866b, C25727R.drawable.ic_resource_default);
        holder.f76867c.setVisibility(0);
        holder.f76867c.setText(region.getName());
        if (C26117w.m106852d(region.getCreatorId(), AccountManager.m97946E().m97969F().getPuid())) {
            holder.f76869e.setVisibility(0);
        }
    }

    /* renamed from: K */
    public final void m82623K(C20938r holder, Resource resource, ResLive resLive) {
        m82612t(holder.f76866b, C8207R.drawable.ic_resource_live);
        String title = resLive.getTitle();
        if (C26117w.m106867s(title)) {
            title = "直播";
        }
        holder.f76867c.setText(title);
        holder.f76867c.setVisibility(0);
        String subTitle = resLive.getSubTitle();
        if (C26117w.m106867s(subTitle)) {
            holder.f76871g.setVisibility(8);
        } else {
            holder.f76871g.setText(subTitle);
            holder.f76871g.setVisibility(0);
        }
    }

    /* renamed from: L */
    public final void m82624L(C20938r holder, Resource resource, ResNote resNote) {
        m82612t(holder.f76866b, C8207R.drawable.ic_resource_note_40dp);
        holder.f76867c.setText(resNote.getTitle());
        holder.f76867c.setVisibility(0);
        holder.f76871g.setText(resNote.getCreaterName());
        holder.f76871g.setVisibility(0);
    }

    /* renamed from: M */
    public final void m82625M(C20938r holder, Resource resource, ResTopic resTopic) {
        m82612t(holder.f76866b, C25727R.drawable.ic_resource_topic_40dp);
        holder.f76867c.setText(resTopic.getTitle());
        holder.f76867c.setVisibility(0);
        holder.f76871g.setText(resTopic.getCreaterName());
        holder.f76871g.setVisibility(0);
    }

    /* renamed from: N */
    public final void m82626N(C20938r holder, Resource resource, ResVideo video) {
        holder.f76867c.setText(video.getTitle());
        holder.f76867c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        holder.f76867c.setVisibility(0);
        holder.f76871g.setText(video.getCreator());
        holder.f76871g.setVisibility(0);
        C26119y.m106942q(this.f76804a, ImageUrlBuilder.m98169l(video.getImgUrl()).m98180k(120).m98171b(), holder.f76866b, C25727R.drawable.ic_resource_default);
    }

    /* renamed from: O */
    public final void m82627O(C20938r holder, Resource resource, ResWeb resWeb) {
        String resContent;
        holder.f76867c.setText(resWeb.getResTitle());
        holder.f76867c.setVisibility(0);
        SourceConfig sourceConfig = resWeb.getSourceConfig();
        if (sourceConfig != null) {
            resContent = sourceConfig.getSourceDetail();
            if (resContent == null) {
                String str = "";
                if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000001")) {
                    if (C26117w.m106865q(sourceConfig.getAuthor())) {
                        resContent = "";
                    } else {
                        resContent = "" + sourceConfig.getAuthor();
                    }
                    if (!C26117w.m106865q(sourceConfig.getMagname())) {
                        if (!C26117w.m106865q(resContent)) {
                            resContent = resContent + C3734b.f7400h;
                        }
                        resContent = resContent + sourceConfig.getMagname();
                    }
                } else if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000006")) {
                    if (!C26117w.m106865q(sourceConfig.getAuthor())) {
                        str = "" + sourceConfig.getAuthor() + C3734b.f7400h;
                    }
                    if (!C26117w.m106865q(sourceConfig.getMagname())) {
                        str = str + sourceConfig.getMagname() + ",";
                    }
                    if (!C26117w.m106865q(sourceConfig.getYear())) {
                        str = str + sourceConfig.getYear();
                    }
                    if (C26117w.m106865q(sourceConfig.getIssue())) {
                        resContent = str;
                    } else {
                        resContent = str + "(" + sourceConfig.getIssue() + ")";
                    }
                    if (!C26117w.m106865q(sourceConfig.getPage())) {
                        if (!C26117w.m106865q(resContent)) {
                            resContent = resContent + Constants.COLON_SEPARATOR;
                        }
                        resContent = resContent + sourceConfig.getPage() + C3734b.f7400h;
                    }
                } else {
                    resContent = "";
                }
            }
        } else {
            resContent = null;
        }
        if (C33960f.m137127c(resContent)) {
            resContent = resWeb.getResContent();
        }
        if (!C26117w.m106865q(resContent)) {
            holder.f76871g.setText(resContent);
            holder.f76871g.setVisibility(0);
        }
        C26119y.m106942q(this.f76804a, ImageUrlBuilder.m98169l(resWeb.getResLogo()).m98180k(120).m98171b(), holder.f76866b, C8207R.drawable.ic_resource_web_link);
    }

    /* renamed from: P */
    public final void m82628P(C20938r holder, final Resource resource) {
        String folderName;
        long cfid;
        holder.f76867c.setVisibility(8);
        holder.f76867c.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        holder.f76869e.setVisibility(8);
        if (resource.getTopsign() == 1) {
            holder.f76870f.setVisibility(0);
        } else {
            holder.f76870f.setVisibility(8);
        }
        holder.f76871g.setVisibility(8);
        Object contents = resource.getContents();
        if (contents instanceof AppInfo) {
            m82633u(holder, resource, (AppInfo) contents);
        } else if (contents instanceof RssChannelInfo) {
            m82634v(holder, resource, (RssChannelInfo) contents);
        } else if (contents instanceof Clazz) {
            m82635w(holder, resource, (Clazz) contents);
        } else if (contents instanceof Course) {
            m82636x(holder, resource, (Course) contents);
        } else if (contents instanceof FolderInfo) {
            m82629Q(holder, resource, (FolderInfo) contents);
        } else if (contents instanceof ResVideo) {
            m82626N(holder, resource, (ResVideo) contents);
        } else if (contents instanceof ResWeb) {
            m82627O(holder, resource, (ResWeb) contents);
        } else if (contents instanceof Region) {
            m82622J(holder, resource, (Region) contents);
        } else if (contents instanceof YunPan) {
            m82630R(holder, resource, (YunPan) contents);
        } else if (contents instanceof ResTopic) {
            m82625M(holder, resource, (ResTopic) contents);
        } else if (contents instanceof ResNote) {
            m82624L(holder, resource, (ResNote) contents);
        } else if (contents instanceof NoteBook) {
            m82615C(holder, resource, (NoteBook) contents);
        } else if (contents instanceof ResMicroCourse) {
            m82614B(holder, resource, (ResMicroCourse) contents);
        } else if (contents instanceof ResNotice) {
            m82616D(holder, resource, (ResNotice) contents);
        } else if (contents instanceof ExcellentCourse) {
            m82637y(holder, resource, (ExcellentCourse) contents);
        } else if (contents instanceof ResLive) {
            m82623K(holder, resource, (ResLive) contents);
        } else {
            m82612t(holder.f76866b, C25727R.drawable.ic_resource_default);
            holder.f76867c.setText("该版本暂不支持查看");
            holder.f76867c.setVisibility(0);
        }
        if (this.f76811h == 1) {
            holder.f76873i.setVisibility(8);
            if (resource.getParent() != null) {
                FolderInfo folderInfo = (FolderInfo) resource.getParent().getContents();
                cfid = folderInfo.getCfid();
                folderName = folderInfo.getFolderName();
            } else {
                folderName = null;
                cfid = -1;
            }
            if (folderName != null) {
                holder.f76874j.setText(folderName);
                if (cfid == -1) {
                    holder.f76874j.setTextColor(-6710887);
                    holder.f76874j.setOnClickListener(null);
                } else {
                    holder.f76874j.setTextColor(-16737793);
                    holder.f76874j.setOnClickListener(new ViewOnClickListenerC20924d(resource));
                }
                holder.f76874j.setVisibility(0);
            } else {
                holder.f76874j.setVisibility(8);
            }
        } else {
            holder.f76874j.setVisibility(8);
            if (C26117w.m106852d(resource.getCataid(), "100000001")) {
                holder.f76873i.setVisibility(0);
                holder.f76873i.setOnClickListener(new ViewOnClickListenerC20925e(resource));
            } else {
                holder.f76873i.setVisibility(8);
            }
        }
        holder.f76865a.setOnLongClickListener(new ViewOnLongClickListenerC20926f(resource));
    }

    /* renamed from: Q */
    public final void m82629Q(C20938r holder, Resource resource, FolderInfo folder) {
        holder.f76867c.setText(folder.getFolderName());
        holder.f76867c.setVisibility(0);
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            C26119y.m106942q(this.f76804a, ImageUrlBuilder.m98169l(folder.getLogopath()).m98180k(120).m98171b(), holder.f76866b, C25727R.drawable.ic_resource_default);
        }
    }

    /* renamed from: R */
    public final void m82630R(C20938r holder, Resource resource, YunPan yunPan) {
        int iM39444F = C10355f0.m39444F(this.f76804a, yunPan);
        String thumbnail = yunPan.getThumbnail();
        String strM39434A = "";
        if ((C10355f0.m39467Z(yunPan) || C10355f0.m39515x0(yunPan)) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        C26119y.m106942q(this.f76804a, strM39434A, holder.f76866b, iM39444F);
        holder.f76867c.setText(yunPan.getName());
        holder.f76867c.setVisibility(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int size;
        int size2 = this.f76805b.size() + (!this.f76806c.isEmpty() ? 1 : 0);
        int i11 = this.f76812i;
        if (i11 == 0) {
            size = this.f76807d.size();
        } else if (i11 == 1) {
            size = this.f76808e.size();
        } else {
            if (i11 != 2) {
                return size2;
            }
            size = this.f76809f.size();
        }
        return size2 + size;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getItemViewType(int i11) {
        boolean z11;
        if (i11 >= this.f76805b.size()) {
            if (i11 < this.f76805b.size() + (!this.f76806c.isEmpty() ? 1 : 0)) {
                return 1024;
            }
            int i12 = this.f76812i;
            if (i12 == 0) {
                return 2048;
            }
            if (i12 == 1) {
                return 4096;
            }
            return i12 == 2 ? 8192 : 29;
        }
        Resource resource = this.f76805b.get(i11);
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            return resource.getTopsign() == 1 ? 30 : 29;
        }
        boolean z12 = resource.getTopsign() == 1;
        Object contents = resource.getContents();
        if (contents instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) contents;
            z11 = appInfo.getOtherConfigs() != null && C26117w.m106852d(appInfo.getOtherConfigs().m31654a(), AccountManager.m97946E().m97969F().getPuid());
        }
        if (z12) {
            if (z11) {
                return 704;
            }
            return f76802y;
        }
        if (z11) {
            return f76801x;
        }
        return 416;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return (viewType == 29 || viewType == 30) ? new C20932l(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_resource_adapter_folder, parent, false)) : (viewType == 416 || viewType == 672 || viewType == 448 || viewType == 704) ? new C20938r(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_resource_adapter, parent, false)) : viewType == 1024 ? new C20934n(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.resource_list_recommend_bar, parent, false)) : viewType == 2048 ? new C20936p(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_resource_adapter_recommend_resource, parent, false)) : viewType == 4096 ? new C20935o(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_resource_adapter_recommend_collections, parent, false)) : new C20937q(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_resource_adapter_recommend_study_room, parent, false));
    }

    /* renamed from: r */
    public int m82631r() {
        return this.f76812i;
    }

    /* renamed from: s */
    public String m82632s(Resource resource) {
        if ((!"100000020".equals(resource.getCataid()) && !"100000021".equals(resource.getCataid())) || C26117w.m106867s(resource.getContent())) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(resource.getContent()).optJSONArray("imgs");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                return jSONArrayOptJSONArray.optString(0);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: w */
    public final void m82635w(C20938r holder, Resource resource, Clazz clazz) {
        holder.f76867c.setText(clazz.course.name);
        holder.f76867c.setVisibility(0);
        String str = clazz.course.teacherfactor;
        if (!C26117w.m106867s(str)) {
            holder.f76871g.setText(str);
            holder.f76871g.setVisibility(0);
        }
        C26119y.m106942q(this.f76804a, ImageUrlBuilder.m98169l(clazz.course.imageurl).m98180k(120).m98171b(), holder.f76866b, C25727R.drawable.ic_resource_default);
    }

    /* renamed from: x */
    public final void m82636x(C20938r holder, Resource resource, Course course) {
        holder.f76867c.setText(course.name);
        holder.f76867c.setVisibility(0);
        holder.f76871g.setText(course.teacherfactor);
        holder.f76871g.setVisibility(0);
        if (C26117w.m106852d(course.createrid, AccountManager.m97946E().m97969F().getPuid())) {
            holder.f76869e.setVisibility(0);
        }
        C26119y.m106942q(this.f76804a, ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b(), holder.f76866b, C25727R.drawable.ic_resource_default);
    }

    /* renamed from: y */
    public final void m82637y(C20938r holder, Resource resource, ExcellentCourse course) {
        C26119y.m106942q(this.f76804a, course.getImageurl(), holder.f76866b, C25727R.drawable.ic_resource_default);
        holder.f76867c.setText(course.getName());
        holder.f76867c.setVisibility(0);
        holder.f76871g.setText(course.getTeacherfactor());
        holder.f76871g.setVisibility(0);
    }

    /* renamed from: z */
    public final void m82638z(C20932l holder, final Resource folder) {
        String string;
        holder.f76834c.setText(((FolderInfo) folder.getContents()).getFolderName());
        if (folder.getTopsign() == 1) {
            holder.f76837f.setVisibility(0);
        } else {
            holder.f76837f.setVisibility(8);
        }
        int iM85249s = C21586v.m85249s(folder);
        holder.f76838g.setText(iM85249s + "");
        int shareType = ((FolderInfo) folder.getContents()).getShareType();
        int i11 = C25727R.drawable.ic_folder_private;
        if (shareType == 0) {
            string = this.f76804a.getString(C8207R.string.note_SharewithPublic);
            i11 = C25727R.drawable.ic_cloud_share_folder;
        } else if (shareType == 2) {
            string = this.f76804a.getString(C8207R.string.bookCollections_Private);
            i11 = C25727R.drawable.ic_folder_private;
        } else if (shareType == 3) {
            string = this.f76804a.getString(C8207R.string.note_SharewithFriends);
            i11 = C25727R.drawable.ic_cloud_share_folder;
        } else {
            string = null;
        }
        m82612t(holder.f76833b, i11);
        holder.f76836e.setText(string);
        holder.f76832a.setOnLongClickListener(new ViewOnLongClickListenerC20923c(folder));
    }

    public ResourceAdapter(Context context, List<Resource> resourceList, List<String> placeholder, List<Resource> recommendList, List<SharedData> recommendList2, List<TalentData> recommendList3) {
        this.f76806c = new ArrayList();
        this.f76807d = new ArrayList();
        this.f76808e = new ArrayList();
        new ArrayList();
        this.f76812i = 0;
        this.f76804a = context;
        this.f76805b = resourceList;
        this.f76806c = placeholder;
        this.f76807d = recommendList;
        this.f76808e = recommendList2;
        this.f76809f = recommendList3;
        this.f76813j = C24207u.m98746M(context);
    }

    /* renamed from: H */
    public final void m82620H(C20936p holder, final Resource resource) {
        int iMo82645g;
        String str;
        Object contents = resource.getContents();
        if (contents instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) contents;
            C26119y.m106942q(this.f76804a, ImageUrlBuilder.m98169l(appInfo.getLogoUrl()).m98180k(120).m98171b(), holder.f76857b, m82611q(appInfo));
            holder.f76858c.setText(appInfo.getName());
            InterfaceC20933m interfaceC20933m = this.f76810g;
            if (interfaceC20933m != null) {
                iMo82645g = interfaceC20933m.mo82645g(resource);
            } else {
                iMo82645g = 0;
            }
            if (!C26117w.m106867s(appInfo.getAuthor())) {
                str = appInfo.getAuthor() + " ";
            } else {
                str = "";
            }
            holder.f76859d.setText(str + this.f76804a.getString(C8207R.string.bookCollections_favor) + iMo82645g);
            holder.f76860e.setText(this.f76804a.getString(C8207R.string.bookCollections_add_favor));
            holder.f76860e.setTextColor(-16737793);
            holder.f76860e.setBackgroundResource(C8207R.drawable.border_radius_blue);
            holder.f76860e.setOnClickListener(new ViewOnClickListenerC20931k(resource));
        }
    }

    public Object getItem(int i11) {
        int itemViewType = getItemViewType(i11);
        if (itemViewType != 29 && itemViewType != 30 && itemViewType != 416 && itemViewType != 448 && itemViewType != 672 && itemViewType != 704) {
            if (itemViewType != 1024) {
                if (itemViewType != 2048) {
                    if (itemViewType != 4096) {
                        if (itemViewType == 8192) {
                            return this.f76809f.get((i11 - this.f76805b.size()) - (!this.f76806c.isEmpty() ? 1 : 0));
                        }
                        return null;
                    }
                    return this.f76808e.get((i11 - this.f76805b.size()) - (!this.f76806c.isEmpty() ? 1 : 0));
                }
                return this.f76807d.get((i11 - this.f76805b.size()) - (!this.f76806c.isEmpty() ? 1 : 0));
            }
            return null;
        }
        return this.f76805b.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C20932l) {
            m82638z((C20932l) holder, (Resource) getItem(position));
            return;
        }
        if (holder instanceof C20938r) {
            m82628P((C20938r) holder, (Resource) getItem(position));
            return;
        }
        if (holder instanceof C20934n) {
            m82618F((C20934n) holder);
            return;
        }
        if (holder instanceof C20936p) {
            m82620H((C20936p) holder, (Resource) getItem(position));
        } else if (holder instanceof C20935o) {
            m82619G((C20935o) holder, (SharedData) getItem(position));
        } else if (holder instanceof C20937q) {
            m82621I((C20937q) holder, (TalentData) getItem(position));
        }
    }

    /* renamed from: u */
    public final void m82633u(C20938r holder, final Resource resource, AppInfo app) {
        C26119y.m106942q(this.f76804a, ImageUrlBuilder.m98169l(app.getLogoUrl()).m98180k(120).m98171b(), holder.f76866b, m82611q(app));
        if (!C26117w.m106867s(app.getName())) {
            holder.f76867c.setText(app.getName());
            holder.f76867c.setVisibility(0);
        }
        if (C26117w.m106852d(app.getCataId(), "100000001")) {
            String author = app.getAuthor();
            if (!C26117w.m106867s(author)) {
                holder.f76871g.setText(author);
                holder.f76871g.setVisibility(0);
            }
            if (app.getOtherConfigs() != null && C26117w.m106852d(app.getOtherConfigs().m31654a(), AccountManager.m97946E().m97969F().getPuid())) {
                holder.f76869e.setVisibility(0);
                return;
            }
            return;
        }
        if (C26117w.m106852d(app.getCataId(), "100000006")) {
            String unit = app.getUnit();
            if (!C26117w.m106867s(unit)) {
                holder.f76871g.setText(unit);
                holder.f76871g.setVisibility(0);
            }
        }
    }

    /* renamed from: v */
    public final void m82634v(C20938r holder, Resource resource, RssChannelInfo channel) {
        holder.f76867c.setText(channel.getChannel());
        holder.f76867c.setVisibility(0);
        String logoUrl = channel.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = channel.getImgUrl();
        }
        String strM98171b = ImageUrlBuilder.m98169l(logoUrl).m98180k(120).m98171b();
        if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            holder.f76867c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f76871g.setText(channel.getVideoOwner());
            holder.f76871g.setVisibility(0);
            C26119y.m106942q(this.f76804a, strM98171b, holder.f76866b, C25727R.drawable.ic_resource_default);
            return;
        }
        if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            holder.f76867c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f76871g.setText("共" + channel.getEpisode() + "集");
            holder.f76871g.setVisibility(0);
            C26119y.m106942q(this.f76804a, strM98171b, holder.f76866b, C8207R.drawable.iv_audio_nomal);
            return;
        }
        C26119y.m106942q(this.f76804a, strM98171b, holder.f76866b, C25727R.drawable.ic_resource_default);
    }
}
