package com.chaoxing.mobile.resource;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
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
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceBatchEditorAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: d */
    public static final int f76875d = 1;

    /* renamed from: e */
    public static final int f76876e = 2;

    /* renamed from: a */
    public Context f76877a;

    /* renamed from: b */
    public List<Resource> f76878b;

    /* renamed from: c */
    public InterfaceC20947i f76879c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceBatchEditorAdapter$a */
    public class C20939a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76880a;

        public C20939a(final Resource val$folder) {
            this.f76880a = val$folder;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (ResourceBatchEditorAdapter.this.f76879c != null) {
                ResourceBatchEditorAdapter.this.f76879c.mo82674c(this.f76880a, isChecked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceBatchEditorAdapter$b */
    public class ViewOnTouchListenerC20940b implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ C20946h f76882a;

        public ViewOnTouchListenerC20940b(final C20946h val$holder) {
            this.f76882a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getActionMasked() == 0 && ResourceBatchEditorAdapter.this.f76879c != null) {
                ResourceBatchEditorAdapter.this.f76879c.mo82673b(this.f76882a);
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceBatchEditorAdapter$c */
    public class ViewOnLongClickListenerC20941c implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ C20946h f76884a;

        public ViewOnLongClickListenerC20941c(final C20946h val$holder) {
            this.f76884a = val$holder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ResourceBatchEditorAdapter.this.f76879c != null) {
                ResourceBatchEditorAdapter.this.f76879c.mo82673b(this.f76884a);
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceBatchEditorAdapter$d */
    public class C20942d implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76886a;

        public C20942d(final Resource val$resource) {
            this.f76886a = val$resource;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (ResourceBatchEditorAdapter.this.f76879c != null) {
                ResourceBatchEditorAdapter.this.f76879c.mo82674c(this.f76886a, isChecked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceBatchEditorAdapter$e */
    public class ViewOnTouchListenerC20943e implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ C20948j f76888a;

        public ViewOnTouchListenerC20943e(final C20948j val$holder) {
            this.f76888a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getActionMasked() == 0 && ResourceBatchEditorAdapter.this.f76879c != null) {
                ResourceBatchEditorAdapter.this.f76879c.mo82673b(this.f76888a);
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceBatchEditorAdapter$f */
    public class ViewOnLongClickListenerC20944f implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ C20948j f76890a;

        public ViewOnLongClickListenerC20944f(final C20948j val$holder) {
            this.f76890a = val$holder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ResourceBatchEditorAdapter.this.f76879c != null) {
                ResourceBatchEditorAdapter.this.f76879c.mo82673b(this.f76890a);
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceBatchEditorAdapter$g */
    public class ViewOnLongClickListenerC20945g implements View.OnLongClickListener {
        public ViewOnLongClickListenerC20945g() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceBatchEditorAdapter$i */
    public interface InterfaceC20947i {
        /* renamed from: a */
        boolean mo82672a(Resource resource);

        /* renamed from: b */
        void mo82673b(RecyclerView.ViewHolder viewHolder);

        /* renamed from: c */
        void mo82674c(Resource resource, boolean isChecked);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType == 1 ? new C20946h(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_resource_batch_editor_folder_adapter, parent, false)) : new C20948j(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_resource_batch_editor_adapter, parent, false));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceBatchEditorAdapter$h */
    public static class C20946h extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f76893a;

        /* renamed from: b */
        public CheckBox f76894b;

        /* renamed from: c */
        public ImageView f76895c;

        /* renamed from: d */
        public TextView f76896d;

        /* renamed from: e */
        public View f76897e;

        /* renamed from: f */
        public TextView f76898f;

        /* renamed from: g */
        public TextView f76899g;

        /* renamed from: h */
        public ImageView f76900h;

        public C20946h(View itemView) {
            super(itemView);
            this.f76893a = itemView;
            this.f76894b = (CheckBox) itemView.findViewById(C8207R.id.cb_select);
            this.f76895c = (ImageView) this.f76893a.findViewById(C8207R.id.iv_icon);
            this.f76896d = (TextView) this.f76893a.findViewById(C8207R.id.tv_name);
            this.f76897e = this.f76893a.findViewById(C8207R.id.tags);
            this.f76898f = (TextView) this.f76893a.findViewById(C8207R.id.tv_content);
            this.f76899g = (TextView) this.f76893a.findViewById(C8207R.id.tv_tag_top_sign);
            this.f76900h = (ImageView) this.f76893a.findViewById(C8207R.id.iv_sort);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceBatchEditorAdapter$j */
    public static class C20948j extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f76901a;

        /* renamed from: b */
        public CheckBox f76902b;

        /* renamed from: c */
        public RoundedImageView f76903c;

        /* renamed from: d */
        public TextView f76904d;

        /* renamed from: e */
        public View f76905e;

        /* renamed from: f */
        public TextView f76906f;

        /* renamed from: g */
        public TextView f76907g;

        /* renamed from: h */
        public TextView f76908h;

        /* renamed from: i */
        public ImageView f76909i;

        public C20948j(View itemView) {
            super(itemView);
            this.f76901a = itemView;
            this.f76902b = (CheckBox) itemView.findViewById(C8207R.id.cb_select);
            this.f76903c = (RoundedImageView) this.f76901a.findViewById(C8207R.id.iv_icon);
            this.f76904d = (TextView) this.f76901a.findViewById(C8207R.id.tv_title);
            this.f76905e = this.f76901a.findViewById(C8207R.id.tags);
            this.f76906f = (TextView) this.f76901a.findViewById(C8207R.id.tv_tag_self);
            this.f76907g = (TextView) this.f76901a.findViewById(C8207R.id.tv_tag_top_sign);
            this.f76908h = (TextView) this.f76901a.findViewById(C8207R.id.tv_content);
            this.f76909i = (ImageView) this.f76901a.findViewById(C8207R.id.iv_sort);
        }
    }

    /* renamed from: o */
    private int m82649o(AppInfo app) {
        return C26117w.m106852d(app.getAppId(), "tushu") ? C8207R.drawable.home_icon_bookshelf : C26117w.m106852d(app.getAppId(), this.f76877a.getString(C8207R.string.site_id_res_book_mark)) ? C8207R.drawable.ic_resource_bookmark : C26117w.m106852d(app.getAppId(), this.f76877a.getString(C8207R.string.site_id_res_course)) ? C8207R.drawable.ic_resource_course : C26117w.m106852d(app.getAppId(), this.f76877a.getString(C8207R.string.site_id_res_cloud)) ? C8207R.drawable.ic_resource_cloud : C26117w.m106852d(app.getAppId(), this.f76877a.getString(C8207R.string.site_id_res_down)) ? C8207R.drawable.img_downloadcenter : (C26117w.m106852d(app.getCataId(), "0") || C26117w.m106852d(app.getCataId(), "100000009") || C26117w.m106852d(app.getCataId(), "100000003")) ? C8207R.drawable.home_icon_default : C25727R.drawable.ic_resource_default;
    }

    /* renamed from: r */
    private void m82650r(ImageView ivIcon, int iconID) {
        ComponentCallbacks2C5403c.m17354E(this.f76877a).mo17512p(Integer.valueOf(iconID)).m17547m1(ivIcon);
    }

    /* renamed from: A */
    public final void m82651A(C20948j holder, Resource resource, ResNotice resNotice) {
        C26119y.m106942q(this.f76877a, resNotice.getLogo(), holder.f76903c, C25727R.drawable.ic_resource_default);
        holder.f76904d.setText(resNotice.getTitle());
        holder.f76904d.setVisibility(0);
        holder.f76908h.setText(resNotice.getCreaterName());
        holder.f76908h.setVisibility(0);
    }

    /* renamed from: B */
    public void m82652B(InterfaceC20947i onItemOperationListener) {
        this.f76879c = onItemOperationListener;
    }

    /* renamed from: C */
    public final void m82653C(C20948j holder, Resource resource, Region region) {
        C26119y.m106942q(this.f76877a, ImageUrlBuilder.m98169l(region.getAppLogo()).m98180k(120).m98171b(), holder.f76903c, C25727R.drawable.ic_resource_default);
        holder.f76904d.setVisibility(0);
        holder.f76904d.setText(region.getName());
        if (C26117w.m106852d(region.getCreatorId(), AccountManager.m97946E().m97969F().getPuid())) {
            holder.f76906f.setVisibility(0);
        }
    }

    /* renamed from: D */
    public final void m82654D(C20948j holder, Resource resource, ResLive resLive) {
        C26119y.m106942q(this.f76877a, resLive.getLogo(), holder.f76903c, C25727R.drawable.ic_resource_default);
        String title = resLive.getTitle();
        if (C26117w.m106867s(title)) {
            title = "直播";
        }
        holder.f76904d.setText(title);
        holder.f76904d.setVisibility(0);
        String subTitle = resLive.getSubTitle();
        if (C26117w.m106867s(subTitle)) {
            holder.f76908h.setVisibility(8);
        } else {
            holder.f76908h.setText(subTitle);
            holder.f76908h.setVisibility(0);
        }
    }

    /* renamed from: E */
    public final void m82655E(C20948j holder, Resource resource, ResNote resNote) {
        m82650r(holder.f76903c, C8207R.drawable.ic_resource_note_40dp);
        holder.f76904d.setText(resNote.getTitle());
        holder.f76904d.setVisibility(0);
    }

    /* renamed from: F */
    public final void m82656F(C20948j holder, Resource resource, ResTopic resTopic) {
        m82650r(holder.f76903c, C25727R.drawable.ic_resource_topic_40dp);
        holder.f76904d.setText(resTopic.getTitle());
        holder.f76904d.setVisibility(0);
    }

    /* renamed from: G */
    public final void m82657G(C20948j holder, Resource resource, ResVideo video) {
        holder.f76904d.setText(video.getTitle());
        holder.f76904d.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        holder.f76904d.setVisibility(0);
        holder.f76908h.setText(video.getCreator());
        holder.f76908h.setVisibility(0);
        C26119y.m106942q(this.f76877a, ImageUrlBuilder.m98169l(video.getImgUrl()).m98180k(120).m98171b(), holder.f76903c, C25727R.drawable.ic_resource_default);
    }

    /* renamed from: H */
    public final void m82658H(C20948j holder, Resource resource, ResWeb resWeb) {
        holder.f76904d.setText(resWeb.getResTitle());
        holder.f76904d.setVisibility(0);
        SourceConfig sourceConfig = resWeb.getSourceConfig();
        String resContent = "";
        if (sourceConfig != null) {
            String sourceDetail = sourceConfig.getSourceDetail();
            if (sourceDetail != null) {
                resContent = sourceDetail;
            } else if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000001")) {
                if (!C26117w.m106865q(sourceConfig.getAuthor())) {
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
                    resContent = "" + sourceConfig.getAuthor() + C3734b.f7400h;
                }
                if (!C26117w.m106865q(sourceConfig.getMagname())) {
                    resContent = resContent + sourceConfig.getMagname() + ",";
                }
                if (!C26117w.m106865q(sourceConfig.getYear())) {
                    resContent = resContent + sourceConfig.getYear();
                }
                if (!C26117w.m106865q(sourceConfig.getIssue())) {
                    resContent = resContent + "(" + sourceConfig.getIssue() + ")";
                }
                if (!C26117w.m106865q(sourceConfig.getPage())) {
                    if (!C26117w.m106865q(resContent)) {
                        resContent = resContent + Constants.COLON_SEPARATOR;
                    }
                    resContent = resContent + sourceConfig.getPage() + C3734b.f7400h;
                }
            }
        }
        if (C33960f.m137127c(resContent)) {
            resContent = resWeb.getResContent();
        }
        if (!C26117w.m106865q(resContent)) {
            holder.f76908h.setText(resContent);
            holder.f76908h.setVisibility(0);
        }
        C26119y.m106942q(this.f76877a, ImageUrlBuilder.m98169l(resWeb.getResLogo()).m98180k(120).m98171b(), holder.f76903c, C8207R.drawable.ic_resource_web_link);
    }

    /* renamed from: I */
    public final void m82659I(final C20948j holder, final Resource resource) {
        holder.f76902b.setOnCheckedChangeListener(null);
        InterfaceC20947i interfaceC20947i = this.f76879c;
        holder.f76902b.setChecked(interfaceC20947i != null ? interfaceC20947i.mo82672a(resource) : false);
        holder.f76902b.setOnCheckedChangeListener(new C20942d(resource));
        holder.f76909i.setOnTouchListener(new ViewOnTouchListenerC20943e(holder));
        holder.f76901a.setOnLongClickListener(new ViewOnLongClickListenerC20944f(holder));
        holder.f76904d.setVisibility(8);
        holder.f76904d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        holder.f76906f.setVisibility(8);
        if (resource.getTopsign() == 1) {
            holder.f76907g.setVisibility(0);
        } else {
            holder.f76907g.setVisibility(8);
        }
        holder.f76908h.setVisibility(8);
        Object contents = resource.getContents();
        if (contents instanceof AppInfo) {
            m82664s(holder, resource, (AppInfo) contents);
        } else if (contents instanceof RssChannelInfo) {
            m82665t(holder, resource, (RssChannelInfo) contents);
        } else if (contents instanceof Clazz) {
            m82666u(holder, resource, (Clazz) contents);
        } else if (contents instanceof Course) {
            m82667v(holder, resource, (Course) contents);
        } else if (contents instanceof FolderInfo) {
            m82660J(holder, resource, (FolderInfo) contents);
        } else if (contents instanceof ResVideo) {
            m82657G(holder, resource, (ResVideo) contents);
        } else if (contents instanceof ResWeb) {
            m82658H(holder, resource, (ResWeb) contents);
        } else if (contents instanceof Region) {
            m82653C(holder, resource, (Region) contents);
        } else if (contents instanceof YunPan) {
            m82661K(holder, resource, (YunPan) contents);
        } else if (contents instanceof ResTopic) {
            m82656F(holder, resource, (ResTopic) contents);
        } else if (contents instanceof ResNote) {
            m82655E(holder, resource, (ResNote) contents);
        } else if (contents instanceof NoteBook) {
            m82671z(holder, resource, (NoteBook) contents);
        } else if (contents instanceof ResNotice) {
            m82651A(holder, resource, (ResNotice) contents);
        } else if (contents instanceof ResMicroCourse) {
            m82670y(holder, resource, (ResMicroCourse) contents);
        } else if (contents instanceof ExcellentCourse) {
            m82668w(holder, resource, (ExcellentCourse) contents);
        } else if (contents instanceof ResLive) {
            m82654D(holder, resource, (ResLive) contents);
        } else {
            holder.f76904d.setText("该版本暂不支持查看");
            holder.f76904d.setVisibility(0);
        }
        holder.f76901a.setOnLongClickListener(new ViewOnLongClickListenerC20945g());
    }

    /* renamed from: J */
    public final void m82660J(C20948j holder, Resource resource, FolderInfo folder) {
        holder.f76904d.setText(folder.getFolderName());
        holder.f76904d.setVisibility(0);
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            C26119y.m106942q(this.f76877a, ImageUrlBuilder.m98169l(folder.getLogopath()).m98180k(120).m98171b(), holder.f76903c, C25727R.drawable.ic_resource_default);
        }
    }

    /* renamed from: K */
    public final void m82661K(C20948j holder, Resource resource, YunPan yunPan) {
        int iM39444F = C10355f0.m39444F(this.f76877a, yunPan);
        String thumbnail = yunPan.getThumbnail();
        String strM39434A = "";
        if (C10355f0.m39467Z(yunPan) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        C26119y.m106942q(this.f76877a, strM39434A, holder.f76903c, iM39444F);
        holder.f76904d.setText(yunPan.getName());
        holder.f76904d.setVisibility(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f76878b.size();
    }

    /* renamed from: p */
    public Resource m82662p(int position) {
        return this.f76878b.get(position);
    }

    /* renamed from: q */
    public String m82663q(Resource resource) {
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

    /* renamed from: u */
    public final void m82666u(C20948j holder, Resource resource, Clazz clazz) {
        holder.f76904d.setText(clazz.course.name);
        holder.f76904d.setVisibility(0);
        String str = clazz.course.teacherfactor;
        if (!C26117w.m106867s(str)) {
            holder.f76908h.setText(str);
            holder.f76908h.setVisibility(0);
        }
        C26119y.m106942q(this.f76877a, ImageUrlBuilder.m98169l(clazz.course.imageurl).m98180k(120).m98171b(), holder.f76903c, C25727R.drawable.ic_resource_default);
    }

    /* renamed from: v */
    public final void m82667v(C20948j holder, Resource resource, Course course) {
        holder.f76904d.setText(course.name);
        holder.f76904d.setVisibility(0);
        holder.f76908h.setText(course.teacherfactor);
        holder.f76908h.setVisibility(0);
        if (C26117w.m106852d(course.createrid, AccountManager.m97946E().m97969F().getPuid())) {
            holder.f76906f.setVisibility(0);
        }
        C26119y.m106942q(this.f76877a, ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b(), holder.f76903c, C25727R.drawable.ic_resource_default);
    }

    /* renamed from: w */
    public final void m82668w(C20948j holder, Resource resource, ExcellentCourse course) {
        C26119y.m106942q(this.f76877a, course.getImageurl(), holder.f76903c, C25727R.drawable.ic_resource_default);
        holder.f76904d.setText(course.getName());
        holder.f76904d.setVisibility(0);
        holder.f76908h.setText(course.getTeacherfactor());
        holder.f76908h.setVisibility(0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: x */
    public final void m82669x(final C20946h holder, final Resource folder) {
        String string = null;
        holder.f76894b.setOnCheckedChangeListener(null);
        InterfaceC20947i interfaceC20947i = this.f76879c;
        holder.f76894b.setChecked(interfaceC20947i != null ? interfaceC20947i.mo82672a(folder) : false);
        holder.f76894b.setOnCheckedChangeListener(new C20939a(folder));
        holder.f76900h.setOnTouchListener(new ViewOnTouchListenerC20940b(holder));
        holder.f76893a.setOnLongClickListener(new ViewOnLongClickListenerC20941c(holder));
        holder.f76896d.setText(((FolderInfo) folder.getContents()).getFolderName());
        if (folder.getTopsign() == 1) {
            holder.f76899g.setVisibility(0);
        } else {
            holder.f76899g.setVisibility(8);
        }
        int shareType = ((FolderInfo) folder.getContents()).getShareType();
        int i11 = C25727R.drawable.ic_folder_private;
        if (shareType == 0) {
            string = this.f76877a.getString(C8207R.string.note_SharewithPublic);
            i11 = C25727R.drawable.ic_cloud_share_folder;
        } else if (shareType == 2) {
            string = this.f76877a.getString(C8207R.string.bookCollections_Private);
            i11 = C25727R.drawable.ic_folder_private;
        } else if (shareType == 3) {
            string = this.f76877a.getString(C8207R.string.note_SharewithFriends);
            i11 = C25727R.drawable.ic_cloud_share_folder;
        }
        m82650r(holder.f76895c, i11);
        holder.f76898f.setText(string);
    }

    /* renamed from: y */
    public final void m82670y(C20948j holder, Resource resource, ResMicroCourse microCourse) {
        C26119y.m106942q(this.f76877a, microCourse.getCover(), holder.f76903c, C25727R.drawable.ic_resource_default);
        holder.f76904d.setText(microCourse.getTitle());
        holder.f76904d.setVisibility(0);
        try {
            if (microCourse.getInsertTime() > 0) {
                holder.f76908h.setVisibility(0);
                holder.f76908h.setText(C22785o0.m91435b(microCourse.getInsertTime()));
            } else {
                holder.f76908h.setVisibility(8);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        holder.f76908h.setVisibility(0);
    }

    /* renamed from: z */
    public final void m82671z(C20948j holder, Resource resource, NoteBook notebook) {
        m82650r(holder.f76903c, C8207R.drawable.ic_resource_note_folder);
        holder.f76904d.setText(notebook.getName());
        holder.f76904d.setVisibility(0);
        if (notebook.getOpenedState() == 1 || notebook.getOpenedState() == 2) {
            holder.f76908h.setText("部分共享");
        } else if (notebook.getOpenedState() == 3) {
            holder.f76908h.setText("公开");
        } else {
            holder.f76908h.setText("私有");
        }
        holder.f76908h.setVisibility(0);
    }

    public ResourceBatchEditorAdapter(Context context, List<Resource> resourceList) {
        this.f76877a = context;
        this.f76878b = resourceList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (C26117w.m106852d(m82662p(position).getCataid(), "100000017")) {
            return 1;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (getItemViewType(position) == 1) {
            m82669x((C20946h) holder, m82662p(position));
        } else {
            m82659I((C20948j) holder, m82662p(position));
        }
    }

    /* renamed from: s */
    public final void m82664s(C20948j holder, final Resource resource, AppInfo app) {
        C26119y.m106942q(this.f76877a, ImageUrlBuilder.m98169l(app.getLogoUrl()).m98180k(120).m98171b(), holder.f76903c, m82649o(app));
        if (!C26117w.m106867s(app.getName())) {
            holder.f76904d.setText(app.getName());
            holder.f76904d.setVisibility(0);
        }
        if (C26117w.m106852d(app.getCataId(), "100000001")) {
            String author = app.getAuthor();
            if (!C26117w.m106867s(author)) {
                holder.f76908h.setText(author);
                holder.f76908h.setVisibility(0);
            }
            if (app.getOtherConfigs() != null && C26117w.m106852d(app.getOtherConfigs().m31654a(), AccountManager.m97946E().m97969F().getPuid())) {
                holder.f76906f.setVisibility(0);
                return;
            }
            return;
        }
        if (C26117w.m106852d(app.getCataId(), "100000006")) {
            String unit = app.getUnit();
            if (!C26117w.m106867s(unit)) {
                holder.f76908h.setText(unit);
                holder.f76908h.setVisibility(0);
            }
        }
    }

    /* renamed from: t */
    public final void m82665t(C20948j holder, Resource resource, RssChannelInfo channel) {
        holder.f76904d.setText(channel.getChannel());
        holder.f76904d.setVisibility(0);
        String logoUrl = channel.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = channel.getImgUrl();
        }
        String strM98171b = ImageUrlBuilder.m98169l(logoUrl).m98180k(120).m98171b();
        if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            holder.f76904d.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f76908h.setText(channel.getVideoOwner());
            holder.f76908h.setVisibility(0);
            C26119y.m106942q(this.f76877a, strM98171b, holder.f76903c, C25727R.drawable.ic_resource_default);
            return;
        }
        if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            holder.f76904d.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f76908h.setText("共" + channel.getEpisode() + "集");
            holder.f76908h.setVisibility(0);
            C26119y.m106942q(this.f76877a, strM98171b, holder.f76903c, C8207R.drawable.iv_audio_nomal);
            return;
        }
        C26119y.m106942q(this.f76877a, strM98171b, holder.f76903c, C25727R.drawable.ic_resource_default);
    }
}
