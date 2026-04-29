package com.chaoxing.mobile.clouddisk;

import ae.C0133a;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.util.TimeFormatter;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResLive;
import com.chaoxing.mobile.resource.ResMicroCourse;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResNotice;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResVideo;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.YunPan;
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
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudBatchEditAdapter extends RecyclerView.Adapter {

    /* renamed from: g */
    public static final int f34874g = 1;

    /* renamed from: h */
    public static final int f34875h = 2;

    /* renamed from: a */
    public Context f34876a;

    /* renamed from: c */
    public LayoutInflater f34878c;

    /* renamed from: d */
    public InterfaceC10277f f34879d;

    /* renamed from: b */
    public List<CloudDiskFile1> f34877b = new ArrayList();

    /* renamed from: e */
    public boolean f34880e = false;

    /* renamed from: f */
    public boolean f34881f = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter$a */
    public class C10272a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f34890a;

        public C10272a(final CloudDiskFile1 val$item) {
            this.f34890a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (CloudBatchEditAdapter.this.f34879d != null) {
                CloudBatchEditAdapter.this.f34879d.mo39256c(isChecked, this.f34890a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter$b */
    public class ViewOnTouchListenerC10273b implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ C10278g f34892a;

        public ViewOnTouchListenerC10273b(final C10278g val$holder) {
            this.f34892a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0 && CloudBatchEditAdapter.this.f34879d != null) {
                CloudBatchEditAdapter.this.f34879d.mo39255b(this.f34892a);
                return true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter$c */
    public class C10274c implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f34894a;

        public C10274c(final CloudDiskFile1 val$diskFile) {
            this.f34894a = val$diskFile;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (CloudBatchEditAdapter.this.f34879d != null) {
                CloudBatchEditAdapter.this.f34879d.mo39256c(isChecked, this.f34894a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter$d */
    public class ViewOnTouchListenerC10275d implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ ViewHolder f34896a;

        public ViewOnTouchListenerC10275d(final ViewHolder val$holder) {
            this.f34896a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0 && CloudBatchEditAdapter.this.f34879d != null) {
                CloudBatchEditAdapter.this.f34879d.mo39255b(this.f34896a);
                return true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter$e */
    public class ViewOnTouchListenerC10276e implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ ViewHolder f34898a;

        public ViewOnTouchListenerC10276e(final ViewHolder val$holder) {
            this.f34898a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0 && CloudBatchEditAdapter.this.f34879d != null) {
                CloudBatchEditAdapter.this.f34879d.mo39255b(this.f34898a);
                return true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter$f */
    public interface InterfaceC10277f {
        /* renamed from: a */
        boolean mo39254a(CloudDiskFile1 cloudDiskFile);

        /* renamed from: b */
        void mo39255b(RecyclerView.ViewHolder holder);

        /* renamed from: c */
        void mo39256c(boolean selected, CloudDiskFile1 cloudDiskFile);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == 2 ? new C10278g(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_cloud_resource, parent, false)) : new ViewHolder(this.f34878c.inflate(C8207R.layout.cloud_batch_list_item, parent, false));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f34882a;

        /* renamed from: b */
        public RoundedImageView f34883b;

        /* renamed from: c */
        public ImageView f34884c;

        /* renamed from: d */
        public TextView f34885d;

        /* renamed from: e */
        public TextView f34886e;

        /* renamed from: f */
        public TextView f34887f;

        /* renamed from: g */
        public ImageView f34888g;

        /* renamed from: h */
        public TextView f34889h;

        public ViewHolder(View convertView) {
            super(convertView);
            this.f34882a = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f34883b = (RoundedImageView) convertView.findViewById(C8207R.id.icon_file);
            this.f34884c = (ImageView) convertView.findViewById(C8207R.id.icon_folder);
            this.f34885d = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f34886e = (TextView) convertView.findViewById(C8207R.id.tv_size);
            this.f34888g = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            this.f34889h = (TextView) convertView.findViewById(C8207R.id.tv_tag_top_sign);
            this.f34887f = (TextView) convertView.findViewById(C8207R.id.tv_duration);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter$g */
    public static class C10278g extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f34900a;

        /* renamed from: b */
        public RoundedImageView f34901b;

        /* renamed from: c */
        public TextView f34902c;

        /* renamed from: d */
        public View f34903d;

        /* renamed from: e */
        public TextView f34904e;

        /* renamed from: f */
        public TextView f34905f;

        /* renamed from: g */
        public TextView f34906g;

        /* renamed from: h */
        public View f34907h;

        /* renamed from: i */
        public View f34908i;

        /* renamed from: j */
        public TextView f34909j;

        /* renamed from: k */
        public TextView f34910k;

        /* renamed from: l */
        public CheckBox f34911l;

        /* renamed from: m */
        public ImageView f34912m;

        public C10278g(View itemView) {
            super(itemView);
            this.f34900a = itemView;
            this.f34901b = (RoundedImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f34902c = (TextView) this.f34900a.findViewById(C8207R.id.tv_title);
            this.f34903d = this.f34900a.findViewById(C8207R.id.tags);
            this.f34904e = (TextView) this.f34900a.findViewById(C8207R.id.tv_tag_self);
            this.f34905f = (TextView) this.f34900a.findViewById(C8207R.id.tv_tag_top_sign);
            this.f34906g = (TextView) this.f34900a.findViewById(C8207R.id.tv_content);
            this.f34907h = this.f34900a.findViewById(C8207R.id.rl_content);
            this.f34908i = this.f34900a.findViewById(C8207R.id.side_content);
            this.f34909j = (TextView) this.f34900a.findViewById(C8207R.id.tv_related);
            this.f34910k = (TextView) this.f34900a.findViewById(C8207R.id.tv_folder);
            this.f34911l = (CheckBox) this.f34900a.findViewById(C8207R.id.cb_selector);
            this.f34912m = (ImageView) this.f34900a.findViewById(C8207R.id.iv_sort);
        }
    }

    /* renamed from: A */
    public final void m39227A(C10278g holder, Resource resource, ResMicroCourse microCourse) {
        C26119y.m106942q(this.f34876a, microCourse.getCover(), holder.f34901b, C25727R.drawable.ic_resource_default);
        try {
            if (microCourse.getInsertTime() > 0) {
                holder.f34906g.setText(C22785o0.m91435b(microCourse.getInsertTime()));
                holder.f34907h.setVisibility(0);
            } else {
                holder.f34907h.setVisibility(8);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        holder.f34907h.setVisibility(0);
    }

    /* renamed from: B */
    public final void m39228B(C10278g holder, Resource resource, NoteBook notebook) {
        m39244q(holder.f34901b, C8207R.drawable.ic_resource_note_folder);
        if (notebook.getOpenedState() == 1 || notebook.getOpenedState() == 2) {
            holder.f34906g.setText("部分共享");
        } else if (notebook.getOpenedState() == 3) {
            holder.f34906g.setText("公开");
        } else {
            holder.f34906g.setText("私有");
        }
        holder.f34907h.setVisibility(0);
    }

    /* renamed from: C */
    public final void m39229C(C10278g holder, Resource resource, ResNotice resNotice) {
        C26119y.m106942q(this.f34876a, resNotice.getLogo(), holder.f34901b, C25727R.drawable.ic_resource_default);
        if (C33960f.m137127c(resNotice.getTitle()) && resNotice.getSourceType() != 0) {
            resNotice.getSourceType();
        }
        holder.f34906g.setText(resNotice.getCreaterName());
        holder.f34907h.setVisibility(0);
    }

    /* renamed from: D */
    public void m39230D(InterfaceC10277f onItemSelectedListener) {
        this.f34879d = onItemSelectedListener;
    }

    /* renamed from: E */
    public final void m39231E(C10278g holder, Resource resource, Region region) {
        C26119y.m106942q(this.f34876a, ImageUrlBuilder.m98169l(region.getAppLogo()).m98180k(120).m98171b(), holder.f34901b, C25727R.drawable.ic_resource_default);
        if (C26117w.m106852d(region.getCreatorId(), AccountManager.m97946E().m97969F().getPuid())) {
            holder.f34904e.setVisibility(0);
        }
    }

    /* renamed from: F */
    public final void m39232F(C10278g holder, Resource resource, ResLive resLive) {
        m39244q(holder.f34901b, C8207R.drawable.ic_resource_live);
        C26117w.m106867s(resLive.getTitle());
        String subTitle = resLive.getSubTitle();
        if (C26117w.m106867s(subTitle)) {
            holder.f34907h.setVisibility(8);
        } else {
            holder.f34906g.setText(subTitle);
            holder.f34907h.setVisibility(0);
        }
    }

    /* renamed from: G */
    public final void m39233G(C10278g holder, Resource resource, ResNote resNote) {
        m39244q(holder.f34901b, C8207R.drawable.ic_resource_note_40dp);
        holder.f34906g.setText(resNote.getCreaterName());
        holder.f34907h.setVisibility(0);
    }

    /* renamed from: H */
    public final void m39234H(C10278g holder, Resource resource, ResTopic resTopic) {
        m39244q(holder.f34901b, C25727R.drawable.ic_resource_topic_40dp);
        holder.f34906g.setText(resTopic.getCreaterName());
        holder.f34907h.setVisibility(0);
    }

    /* renamed from: I */
    public final void m39235I(C10278g holder, Resource resource, ResVideo video) {
        holder.f34906g.setText(video.getCreator());
        holder.f34907h.setVisibility(0);
        C26119y.m106942q(this.f34876a, ImageUrlBuilder.m98169l(video.getImgUrl()).m98180k(120).m98171b(), holder.f34901b, C25727R.drawable.ic_resource_default);
    }

    /* renamed from: L */
    public void m39238L(boolean select) {
        this.f34881f = select;
    }

    /* renamed from: M */
    public void m39239M(boolean sort) {
        this.f34880e = sort;
    }

    /* renamed from: O */
    public final void m39241O(C10278g holder, Resource resource, YunPan yunPan) {
        int iM39444F = C10355f0.m39444F(this.f34876a, yunPan);
        String thumbnail = yunPan.getThumbnail();
        String strM39434A = "";
        if ((C10355f0.m39467Z(yunPan) || C10355f0.m39515x0(yunPan)) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        C26119y.m106942q(this.f34876a, strM39434A, holder.f34901b, iM39444F);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f34877b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return C10355f0.m39491l0(this.f34877b.get(position)) ? 2 : 1;
    }

    /* renamed from: o */
    public final int m39242o(AppInfo app) {
        return C26117w.m106852d(app.getAppId(), "tushu") ? C8207R.drawable.home_icon_bookshelf : C26117w.m106852d(app.getAppId(), this.f34876a.getString(C8207R.string.site_id_res_book_mark)) ? C8207R.drawable.ic_resource_bookmark : C26117w.m106852d(app.getAppId(), this.f34876a.getString(C8207R.string.site_id_res_course)) ? C8207R.drawable.ic_resource_course : C26117w.m106852d(app.getAppId(), this.f34876a.getString(C8207R.string.site_id_res_cloud)) ? C8207R.drawable.ic_resource_cloud : C26117w.m106852d(app.getAppId(), this.f34876a.getString(C8207R.string.site_id_res_down)) ? C8207R.drawable.img_downloadcenter : (C26117w.m106852d(app.getCataId(), "0") || C26117w.m106852d(app.getCataId(), "100000009") || C26117w.m106852d(app.getCataId(), "100000003")) ? C8207R.drawable.home_icon_default : C25727R.drawable.ic_resource_default;
    }

    /* renamed from: p */
    public CloudDiskFile1 m39243p(int position) {
        return this.f34877b.get(position);
    }

    /* renamed from: q */
    public final void m39244q(ImageView ivIcon, int iconID) {
        ComponentCallbacks2C5403c.m17354E(this.f34876a).mo17512p(Integer.valueOf(iconID)).m17547m1(ivIcon);
    }

    /* renamed from: t */
    public final void m39247t(C10278g holder, Resource resource, Clazz clazz) {
        String str = clazz.course.teacherfactor;
        if (C26117w.m106867s(str)) {
            holder.f34907h.setVisibility(8);
        } else {
            holder.f34906g.setText(str);
            holder.f34907h.setVisibility(0);
        }
        C26119y.m106942q(this.f34876a, ImageUrlBuilder.m98169l(clazz.course.imageurl).m98180k(120).m98171b(), holder.f34901b, C25727R.drawable.ic_resource_default);
    }

    /* renamed from: u */
    public final void m39248u(ViewHolder holder, CloudDiskFile1 diskFile) {
        holder.f34884c.setVisibility(0);
        holder.f34883b.setVisibility(8);
        if (C26117w.m106852d(CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_SHARED_RWFOLDER.name(), diskFile.getRestype())) {
            holder.f34884c.setImageResource(C25727R.drawable.ic_cloud_share_folder);
        } else {
            holder.f34884c.setImageResource(C25727R.drawable.ic_folder_private);
        }
        holder.f34886e.setVisibility(8);
        m39253z(holder, diskFile);
    }

    /* renamed from: v */
    public final void m39249v(ViewHolder holder, CloudDiskFile1 diskFile) throws NumberFormatException {
        double d11;
        holder.f34884c.setVisibility(8);
        holder.f34886e.setVisibility(8);
        try {
            try {
                d11 = Double.parseDouble(diskFile.getSize());
            } catch (Exception e11) {
                e11.printStackTrace();
                d11 = 0.0d;
            }
            String strM91434a = C26117w.m106852d(diskFile.getFiletype(), CloudDiskFile1.RES_TYPE.SPEED_CLASS.name()) ? C22785o0.m91434a(Long.parseLong(diskFile.getUploadDate())) : C10849w.m41364a(d11);
            if (C26117w.m106865q(strM91434a)) {
                holder.f34886e.setVisibility(8);
            } else {
                holder.f34886e.setText(strM91434a);
                holder.f34886e.setVisibility(0);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        int iM39442E = C10355f0.m39442E(this.f34876a, diskFile);
        String thumbnail = diskFile.getThumbnail();
        String strM39434A = "";
        if ((C10355f0.m39466Y(diskFile) || C10355f0.m39513w0(diskFile)) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        C26119y.m106944r(this.f34876a, strM39434A, holder.f34883b, iM39442E, iM39442E);
        holder.f34883b.setVisibility(0);
        if (!this.f34880e) {
            holder.f34888g.setVisibility(8);
        } else {
            holder.f34888g.setVisibility(0);
            holder.f34888g.setOnTouchListener(new ViewOnTouchListenerC10276e(holder));
        }
    }

    /* renamed from: w */
    public final void m39250w(final ViewHolder holder, final CloudDiskFile1 diskFile) throws NumberFormatException {
        holder.f34885d.setText(diskFile.getName());
        if (this.f34881f) {
            holder.f34882a.setOnCheckedChangeListener(null);
            InterfaceC10277f interfaceC10277f = this.f34879d;
            holder.f34882a.setChecked(interfaceC10277f == null ? false : interfaceC10277f.mo39254a(diskFile));
            holder.f34882a.setEnabled(true);
            holder.f34882a.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            holder.f34882a.setOnCheckedChangeListener(new C10274c(diskFile));
            holder.f34882a.setVisibility(0);
        } else {
            holder.f34882a.setVisibility(8);
        }
        if (diskFile.getTopsort() == 0) {
            holder.f34889h.setVisibility(8);
        } else {
            holder.f34889h.setVisibility(0);
        }
        if (diskFile.isIsfile()) {
            m39249v(holder, diskFile);
        } else {
            m39248u(holder, diskFile);
        }
        if (this.f34880e) {
            holder.f34888g.setVisibility(0);
            holder.f34888g.setOnTouchListener(new ViewOnTouchListenerC10275d(holder));
        } else {
            holder.f34888g.setVisibility(8);
        }
        if (C33960f.m137137m(diskFile.getExpireDate()) && C33960f.m137137m(diskFile.getDeleteDate())) {
            try {
                String strM39516y = C10355f0.m39516y(Long.parseLong(diskFile.getDeleteDate()), Long.parseLong(diskFile.getExpireDate()));
                if (!C33960f.m137137m(strM39516y)) {
                    holder.f34887f.setVisibility(8);
                    return;
                }
                holder.f34887f.setVisibility(0);
                if (holder.f34886e.getVisibility() == 0) {
                    holder.f34887f.setText("|  剩余" + strM39516y);
                    return;
                }
                holder.f34887f.setText("剩余" + strM39516y);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: x */
    public final void m39251x(C10278g holder, Resource resource, Course course) {
        holder.f34906g.setText(course.teacherfactor);
        holder.f34907h.setVisibility(0);
        if (C26117w.m106852d(course.createrid, AccountManager.m97946E().m97969F().getPuid())) {
            holder.f34904e.setVisibility(0);
        }
        C26119y.m106942q(this.f34876a, ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b(), holder.f34901b, C25727R.drawable.ic_resource_default);
    }

    /* renamed from: y */
    public void m39252y(List<CloudDiskFile1> allCloudList) {
        if (allCloudList != null) {
            this.f34877b = allCloudList;
        }
        notifyDataSetChanged();
    }

    /* renamed from: z */
    public final void m39253z(ViewHolder holder, CloudDiskFile1 item) {
        holder.f34887f.setVisibility(8);
        if ((C10355f0.m39513w0(item) || C10355f0.m39455N(item)) && item.getDuration() > 0) {
            holder.f34887f.setText(TimeFormatter.m31327f(item.getDuration() * 1000, TimeFormatter.Format.TT, 2));
            holder.f34887f.setVisibility(0);
        }
    }

    public CloudBatchEditAdapter(Context context) {
        this.f34876a = context;
        this.f34878c = LayoutInflater.from(context);
    }

    /* renamed from: J */
    public final void m39236J(C10278g holder, Resource resource, ResWeb resWeb) {
        String resContent;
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
                } else if (!C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000006")) {
                    resContent = "";
                } else {
                    if (!C26117w.m106865q(sourceConfig.getAuthor())) {
                        str = "" + sourceConfig.getAuthor() + C3734b.f7400h;
                    }
                    if (!C26117w.m106865q(sourceConfig.getMagname())) {
                        str = str + sourceConfig.getMagname() + ",";
                    }
                    if (!C26117w.m106865q(sourceConfig.getYear())) {
                        str = str + sourceConfig.getYear();
                    }
                    if (!C26117w.m106865q(sourceConfig.getIssue())) {
                        resContent = str + "(" + sourceConfig.getIssue() + ")";
                    } else {
                        resContent = str;
                    }
                    if (!C26117w.m106865q(sourceConfig.getPage())) {
                        if (!C26117w.m106865q(resContent)) {
                            resContent = resContent + Constants.COLON_SEPARATOR;
                        }
                        resContent = resContent + sourceConfig.getPage() + C3734b.f7400h;
                    }
                }
            }
        } else {
            resContent = null;
        }
        if (C33960f.m137127c(resContent)) {
            resContent = resWeb.getResContent();
        }
        if (!C26117w.m106865q(resContent)) {
            holder.f34906g.setText(resContent);
            holder.f34907h.setVisibility(0);
        } else {
            holder.f34907h.setVisibility(8);
        }
        C26119y.m106942q(this.f34876a, ImageUrlBuilder.m98169l(resWeb.getResLogo()).m98180k(120).m98171b(), holder.f34901b, C8207R.drawable.ic_resource_web_link);
    }

    /* renamed from: K */
    public final void m39237K(C10278g holder, CloudDiskFile1 item) throws NumberFormatException {
        boolean zMo39254a;
        if (C26117w.m106867s(item.getExtinfo())) {
            return;
        }
        Resource resource = (Resource) C0133a.m637b(item.getExtinfo(), Resource.class);
        holder.f34902c.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        holder.f34902c.setText(item.getName());
        holder.f34902c.setVisibility(0);
        holder.f34904e.setVisibility(8);
        holder.f34909j.setVisibility(8);
        if (resource.getTopsign() == 1) {
            holder.f34905f.setVisibility(0);
        } else {
            holder.f34905f.setVisibility(8);
        }
        holder.f34907h.setVisibility(8);
        Object contents = resource.getContents();
        if (contents instanceof AppInfo) {
            m39245r(holder, resource, (AppInfo) contents);
        } else if (contents instanceof RssChannelInfo) {
            m39246s(holder, resource, (RssChannelInfo) contents);
        } else if (contents instanceof Clazz) {
            m39247t(holder, resource, (Clazz) contents);
        } else if (contents instanceof Course) {
            m39251x(holder, resource, (Course) contents);
        } else if (contents instanceof FolderInfo) {
            m39240N(holder, resource, (FolderInfo) contents);
        } else if (contents instanceof ResVideo) {
            m39235I(holder, resource, (ResVideo) contents);
        } else if (contents instanceof ResWeb) {
            m39236J(holder, resource, (ResWeb) contents);
        } else if (contents instanceof Region) {
            m39231E(holder, resource, (Region) contents);
        } else if (contents instanceof YunPan) {
            m39241O(holder, resource, (YunPan) contents);
        } else if (contents instanceof ResTopic) {
            m39234H(holder, resource, (ResTopic) contents);
        } else if (contents instanceof ResNote) {
            m39233G(holder, resource, (ResNote) contents);
        } else if (contents instanceof NoteBook) {
            m39228B(holder, resource, (NoteBook) contents);
        } else if (contents instanceof ResMicroCourse) {
            m39227A(holder, resource, (ResMicroCourse) contents);
        } else if (contents instanceof ResNotice) {
            m39229C(holder, resource, (ResNotice) contents);
        } else if (contents instanceof ResLive) {
            m39232F(holder, resource, (ResLive) contents);
        } else {
            m39244q(holder.f34901b, C25727R.drawable.ic_resource_default);
            holder.f34902c.setText("该版本暂不支持查看");
            holder.f34902c.setVisibility(0);
        }
        if (this.f34881f) {
            holder.f34911l.setVisibility(0);
            holder.f34911l.setOnCheckedChangeListener(null);
            InterfaceC10277f interfaceC10277f = this.f34879d;
            if (interfaceC10277f == null) {
                zMo39254a = false;
            } else {
                zMo39254a = interfaceC10277f.mo39254a(item);
            }
            holder.f34911l.setChecked(zMo39254a);
            holder.f34911l.setEnabled(true);
            holder.f34911l.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            holder.f34911l.setOnCheckedChangeListener(new C10272a(item));
        } else {
            holder.f34911l.setVisibility(8);
        }
        if (this.f34880e) {
            holder.f34912m.setVisibility(0);
            holder.f34912m.setOnTouchListener(new ViewOnTouchListenerC10273b(holder));
        } else {
            holder.f34912m.setVisibility(8);
        }
        try {
            String strM39516y = C10355f0.m39516y(Long.parseLong(item.getDeleteDate()), Long.parseLong(item.getExpireDate()));
            if (C33960f.m137137m(strM39516y)) {
                holder.f34906g.setVisibility(0);
                if (C33960f.m137137m(holder.f34906g.getText())) {
                    StringBuilder sb2 = new StringBuilder(holder.f34906g.getText());
                    sb2.append("|  剩余" + strM39516y);
                    holder.f34906g.setText(sb2);
                    return;
                }
                holder.f34906g.setText("剩余" + strM39516y);
                return;
            }
            holder.f34906g.setVisibility(8);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m39240N(C10278g holder, Resource resource, FolderInfo folder) {
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            C26119y.m106942q(this.f34876a, ImageUrlBuilder.m98169l(folder.getLogopath()).m98180k(120).m98171b(), holder.f34901b, C25727R.drawable.ic_resource_default);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws NumberFormatException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        CloudDiskFile1 cloudDiskFile1M39243p = m39243p(position);
        if (holder instanceof C10278g) {
            m39237K((C10278g) holder, m39243p(position));
        } else if (holder instanceof ViewHolder) {
            m39250w((ViewHolder) holder, cloudDiskFile1M39243p);
        }
    }

    /* renamed from: r */
    public final void m39245r(C10278g holder, final Resource resource, AppInfo app) {
        C26119y.m106942q(this.f34876a, ImageUrlBuilder.m98169l(app.getLogoUrl()).m98180k(120).m98171b(), holder.f34901b, m39242o(app));
        if (C26117w.m106852d(app.getCataId(), "100000001")) {
            String author = app.getAuthor();
            if (!C26117w.m106867s(author)) {
                holder.f34906g.setText(author);
                holder.f34907h.setVisibility(0);
            } else {
                holder.f34907h.setVisibility(8);
            }
            if (app.getOtherConfigs() != null && C26117w.m106852d(app.getOtherConfigs().m31654a(), AccountManager.m97946E().m97969F().getPuid())) {
                holder.f34904e.setVisibility(0);
                return;
            }
            return;
        }
        if (C26117w.m106852d(app.getCataId(), "100000006")) {
            String unit = app.getUnit();
            if (!C26117w.m106867s(unit)) {
                holder.f34906g.setText(unit);
                holder.f34907h.setVisibility(0);
            } else {
                holder.f34907h.setVisibility(8);
            }
        }
    }

    /* renamed from: s */
    public final void m39246s(C10278g holder, Resource resource, RssChannelInfo channel) {
        String logoUrl = channel.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = channel.getImgUrl();
        }
        String strM98171b = ImageUrlBuilder.m98169l(logoUrl).m98180k(120).m98171b();
        if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            holder.f34902c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f34906g.setText(channel.getVideoOwner());
            holder.f34907h.setVisibility(0);
            C26119y.m106942q(this.f34876a, strM98171b, holder.f34901b, C25727R.drawable.ic_resource_default);
            return;
        }
        if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            holder.f34902c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f34906g.setText("共" + channel.getEpisode() + "集");
            holder.f34907h.setVisibility(0);
            C26119y.m106942q(this.f34876a, strM98171b, holder.f34901b, C8207R.drawable.iv_audio_nomal);
            return;
        }
        C26119y.m106942q(this.f34876a, strM98171b, holder.f34901b, C25727R.drawable.ic_resource_default);
    }
}
