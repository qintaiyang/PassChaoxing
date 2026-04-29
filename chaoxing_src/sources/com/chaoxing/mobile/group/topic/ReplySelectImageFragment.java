package com.chaoxing.mobile.group.topic;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.internal.AlbumOptions;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.chat.manager.C8780s3;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.AlbumGalleryActivity;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.group.p230ui.SelectedImageAdapter;
import com.chaoxing.mobile.util.C22765e0;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import ne.C37913i;
import ne.InterfaceC37924t;
import p1063wv.C41240a;
import p1086xh.C41407b;
import p602gc.C33333c;
import p602gc.InterfaceC33332b;
import p881qd.C39277c;
import p881qd.C39278d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReplySelectImageFragment extends BaseFragment implements InterfaceC37924t {

    /* renamed from: A */
    public static final int f49462A = 61441;

    /* renamed from: B */
    public static final int f49463B = 61442;

    /* renamed from: C */
    public static final int f49464C = 61443;

    /* renamed from: D */
    public static Executor f49465D = C10881c.m41488h(40);

    /* renamed from: E */
    public static final String f49466E = "from";

    /* renamed from: F */
    public static final String f49467F = "from_group";

    /* renamed from: z */
    public static final String f49468z = "ReplySelectImageFragment";

    /* renamed from: f */
    public ArrayList<AlbumItem> f49470f;

    /* renamed from: g */
    public RecyclerView f49471g;

    /* renamed from: h */
    public TextView f49472h;

    /* renamed from: i */
    public TextView f49473i;

    /* renamed from: j */
    public Context f49474j;

    /* renamed from: m */
    public SelectedImageAdapter f49477m;

    /* renamed from: n */
    public int f49478n;

    /* renamed from: q */
    public View f49481q;

    /* renamed from: v */
    public boolean f49486v;

    /* renamed from: w */
    public int f49487w;

    /* renamed from: y */
    public InterfaceC14333m f49489y;

    /* renamed from: e */
    public Handler f49469e = new Handler();

    /* renamed from: k */
    public ArrayList<AlbumItem> f49475k = new ArrayList<>();

    /* renamed from: l */
    public ArrayList<AlbumItem> f49476l = new ArrayList<>();

    /* renamed from: o */
    public int f49479o = 20;

    /* renamed from: p */
    public int f49480p = 9;

    /* renamed from: r */
    public AlbumItem f49482r = new AlbumItem(AlbumItem.SELECT_TYPE.SELECT_TYPE_ADD.ordinal());

    /* renamed from: s */
    public AlbumItem f49483s = new AlbumItem(AlbumItem.SELECT_TYPE.SELECT_TYPE_GALLERY.ordinal());

    /* renamed from: t */
    public AlbumItem f49484t = new AlbumItem(AlbumItem.SELECT_TYPE.SELECT_TYPE_TAKE_PHOTO.ordinal());

    /* renamed from: u */
    public AlbumItem f49485u = new AlbumItem(AlbumItem.SELECT_TYPE.SELECT_TYPE_VOICE_INPUT.ordinal());

    /* renamed from: x */
    public C41407b.h f49488x = new C14330j();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$a */
    public class C14321a implements Observer<List<AlbumItem>> {
        public C14321a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<AlbumItem> albumItems) {
            if (albumItems == null || albumItems.isEmpty()) {
                ReplySelectImageFragment.this.m55394L9();
            } else {
                ReplySelectImageFragment.this.m55392J9(false, albumItems);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$b */
    public class C14322b implements Observer<List<AlbumItem>> {
        public C14322b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<AlbumItem> albumItems) {
            Iterator<AlbumItem> it = albumItems.iterator();
            while (it.hasNext()) {
                ReplySelectImageFragment.this.m55390H9(it.next());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$c */
    public class C14323c implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f49492a;

        public C14323c(final MutableLiveData val$liveData) {
            this.f49492a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            this.f49492a.postValue(uriFile);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$d */
    public class C14324d implements SelectedImageAdapter.InterfaceC15328h {
        public C14324d() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: a */
        public void mo55412a() {
            if (ReplySelectImageFragment.this.f49489y != null) {
                ReplySelectImageFragment.this.f49489y.mo55260a();
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: b */
        public void mo55413b() {
            if (ReplySelectImageFragment.this.f49489y != null) {
                ReplySelectImageFragment.this.f49489y.mo55261b();
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: c */
        public void mo55414c() {
            ReplySelectImageFragment replySelectImageFragment = ReplySelectImageFragment.this;
            FragmentActivity activity = replySelectImageFragment.getActivity();
            ReplySelectImageFragment replySelectImageFragment2 = ReplySelectImageFragment.this;
            replySelectImageFragment.m55400Z9(activity, replySelectImageFragment2, replySelectImageFragment2.f49478n, ReplySelectImageFragment.this.f49487w);
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: d */
        public void mo55415d(SelectedImageAdapter.ImageViewHolder holder) {
            ReplySelectImageFragment.this.m55365Q9(holder.getAdapterPosition());
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: e */
        public void mo55416e() {
            ReplySelectImageFragment.this.m55406fa();
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: f */
        public void mo55417f(SelectedImageAdapter.ImageViewHolder holder) {
            AlbumItem albumItem = holder.f53623a;
            if (albumItem == null || albumItem.getMediaType() != AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal()) {
                ReplySelectImageFragment.this.m55401aa(holder.f53623a);
            } else {
                ReplySelectImageFragment.this.m55402ba(holder.f53623a);
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: g */
        public void mo55418g(SelectedImageAdapter.ImageViewHolder holder) {
            AlbumItem albumItem = holder.f53623a;
            if (albumItem != null && albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
                ReplySelectImageFragment.this.m55389G9(holder.f53623a);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(holder.f53623a);
            ReplySelectImageFragment.this.m55361E9(arrayList);
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: h */
        public void mo55419h() {
            ReplySelectImageFragment replySelectImageFragment = ReplySelectImageFragment.this;
            replySelectImageFragment.m55407ga(replySelectImageFragment.getActivity(), ReplySelectImageFragment.this, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$e */
    public class C14325e implements InterfaceC33332b {

        /* renamed from: a */
        public final /* synthetic */ int f49495a;

        public C14325e(final int val$ablbumCanSelectCount) {
            this.f49495a = val$ablbumCanSelectCount;
        }

        @Override // p602gc.InterfaceC33332b
        /* renamed from: a */
        public boolean mo55420a(Activity activity, AlbumOptions albumOptions, C33333c selectedInfo) {
            if (selectedInfo.m135114b() >= this.f49495a) {
                C6518a.m23606k(activity, "一次最多选择20张图片/视频").m23623s();
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$f */
    public class ViewOnClickListenerC14326f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f49497a;

        public ViewOnClickListenerC14326f(final PopupWindow val$pw) {
            this.f49497a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f49497a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$g */
    public class ViewOnClickListenerC14327g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f49499a;

        public ViewOnClickListenerC14327g(final PopupWindow val$pw) {
            this.f49499a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f49499a.dismiss();
            ReplySelectImageFragment replySelectImageFragment = ReplySelectImageFragment.this;
            replySelectImageFragment.m55407ga(replySelectImageFragment.getActivity(), ReplySelectImageFragment.this, false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$h */
    public class ViewOnClickListenerC14328h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f49501a;

        public ViewOnClickListenerC14328h(final PopupWindow val$pw) {
            this.f49501a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f49501a.dismiss();
            ReplySelectImageFragment replySelectImageFragment = ReplySelectImageFragment.this;
            FragmentActivity activity = replySelectImageFragment.getActivity();
            ReplySelectImageFragment replySelectImageFragment2 = ReplySelectImageFragment.this;
            replySelectImageFragment.m55400Z9(activity, replySelectImageFragment2, replySelectImageFragment2.f49478n, ReplySelectImageFragment.this.f49487w);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$i */
    public class ViewOnClickListenerC14329i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f49503a;

        public ViewOnClickListenerC14329i(final PopupWindow val$pw) {
            this.f49503a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f49503a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$j */
    public class C14330j implements C41407b.h {
        public C14330j() {
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: a */
        public void mo42912a(AlbumItem albumItem, String url) {
            if (albumItem == null || ReplySelectImageFragment.this.f49475k == null || ReplySelectImageFragment.this.f49475k.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < ReplySelectImageFragment.this.f49475k.size(); i11++) {
                if (C26117w.m106852d(albumItem.getMediaPath(), ((AlbumItem) ReplySelectImageFragment.this.f49475k.get(i11)).getMediaPath())) {
                    albumItem.setUploadStatus(3);
                    albumItem.setMediaUrl(url);
                    if (ReplySelectImageFragment.this.f49477m != null) {
                        ReplySelectImageFragment.this.f49477m.notifyItemChanged(i11);
                    }
                }
            }
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: b */
        public void mo42913b(AlbumItem albumItem) {
            if (albumItem == null || ReplySelectImageFragment.this.f49475k == null || ReplySelectImageFragment.this.f49475k.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < ReplySelectImageFragment.this.f49475k.size(); i11++) {
                if (C26117w.m106852d(albumItem.getMediaPath(), ((AlbumItem) ReplySelectImageFragment.this.f49475k.get(i11)).getMediaPath())) {
                    albumItem.setUploadStatus(0);
                    albumItem.setProgress(0);
                    if (ReplySelectImageFragment.this.f49477m != null) {
                        ReplySelectImageFragment.this.f49477m.notifyItemChanged(i11);
                    }
                }
            }
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: c */
        public void mo42914c(AlbumItem albumItem) {
            if (albumItem == null) {
                return;
            }
            ReplySelectImageFragment.this.f49475k.remove(albumItem);
            ReplySelectImageFragment.this.f49476l.remove(albumItem);
            if (ReplySelectImageFragment.this.f49476l.contains(ReplySelectImageFragment.this.f49482r)) {
                ReplySelectImageFragment.this.f49476l.remove(ReplySelectImageFragment.this.f49482r);
            }
            if (ReplySelectImageFragment.this.f49475k.size() < ReplySelectImageFragment.this.f49479o) {
                ReplySelectImageFragment.this.f49476l.add(ReplySelectImageFragment.this.f49482r);
            }
            if (ReplySelectImageFragment.this.m55408ha()) {
                return;
            }
            ReplySelectImageFragment replySelectImageFragment = ReplySelectImageFragment.this;
            replySelectImageFragment.m55404da(replySelectImageFragment.f49477m);
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: d */
        public void mo42915d(AlbumItem albumItem) {
            if (ReplySelectImageFragment.this.f49475k == null || ReplySelectImageFragment.this.f49475k.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < ReplySelectImageFragment.this.f49475k.size(); i11++) {
                if (C26117w.m106852d(albumItem.getMediaPath(), ((AlbumItem) ReplySelectImageFragment.this.f49475k.get(i11)).getMediaPath())) {
                    albumItem.setUploadStatus(2);
                    if (ReplySelectImageFragment.this.f49477m != null) {
                        ReplySelectImageFragment.this.f49477m.notifyItemChanged(i11);
                    }
                }
            }
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: e */
        public void mo42916e(AlbumItem albumItem, long bytes, long total) {
            if (albumItem == null || ReplySelectImageFragment.this.f49475k == null || ReplySelectImageFragment.this.f49475k.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < ReplySelectImageFragment.this.f49475k.size(); i11++) {
                if (C26117w.m106852d(albumItem.getMediaPath(), ((AlbumItem) ReplySelectImageFragment.this.f49475k.get(i11)).getMediaPath())) {
                    int i12 = (int) (((bytes * 1.0d) / total) * 100.0d);
                    if (i12 == albumItem.getProgress()) {
                        return;
                    }
                    albumItem.setProgress(i12);
                    albumItem.setUploadStatus(1);
                    if (ReplySelectImageFragment.this.f49477m != null) {
                        ReplySelectImageFragment.this.f49477m.notifyItemChanged(i11);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$k */
    public class C14331k implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ String f49506a;

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f49507b;

        /* renamed from: c */
        public final /* synthetic */ AlbumItem f49508c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$k$a */
        public class a implements InterfaceC40499d<UploadAttachment> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(UploadAttachment uploadAttachment) {
                if (uploadAttachment == null || uploadAttachment.getAttachment() == null || uploadAttachment.getAttachment().getAtt_video() == null) {
                    return;
                }
                AttVideo att_video = uploadAttachment.getAttachment().getAtt_video();
                C14331k.this.f49508c.setFileTitle(att_video.getFileTitle());
                C14331k.this.f49508c.setDuration(att_video.getVideoLength());
                C14331k.this.f49508c.setWidth(att_video.getVideoWidth());
                C14331k.this.f49508c.setHeight(att_video.getVideoHeight());
                C14331k.this.f49508c.setSuffix(att_video.getType());
                C14331k.this.f49508c.setThumbPath(att_video.getCoverUrl());
                C14331k.this.f49508c.setSize(att_video.getFileLength());
                C14331k c14331k = C14331k.this;
                c14331k.f49508c.setId(c14331k.f49506a);
                C14331k.this.f49508c.setUploadStatus(0);
                Application applicationM30979m = C8104e.m30969l().m30979m();
                if (C26119y.m106919e0(applicationM30979m)) {
                    return;
                }
                C14331k c14331k2 = C14331k.this;
                if (ReplySelectImageFragment.this.m55399W9(c14331k2.f49508c)) {
                    if (ReplySelectImageFragment.this.f49477m != null) {
                        ReplySelectImageFragment.this.f49477m.notifyDataSetChanged();
                    }
                    C8780s3.m34062s(applicationM30979m).m34069l(uploadAttachment);
                    return;
                }
                if (ReplySelectImageFragment.this.f49476l.contains(ReplySelectImageFragment.this.f49483s)) {
                    ReplySelectImageFragment.this.f49476l.remove(ReplySelectImageFragment.this.f49483s);
                }
                if (ReplySelectImageFragment.this.f49476l.contains(ReplySelectImageFragment.this.f49484t)) {
                    ReplySelectImageFragment.this.f49476l.remove(ReplySelectImageFragment.this.f49484t);
                }
                if (ReplySelectImageFragment.this.f49476l.contains(ReplySelectImageFragment.this.f49485u)) {
                    ReplySelectImageFragment.this.f49476l.remove(ReplySelectImageFragment.this.f49485u);
                }
                if (ReplySelectImageFragment.this.f49476l.contains(ReplySelectImageFragment.this.f49482r)) {
                    ReplySelectImageFragment.this.f49476l.remove(ReplySelectImageFragment.this.f49482r);
                }
                ReplySelectImageFragment.this.f49475k.add(C14331k.this.f49508c);
                ReplySelectImageFragment.this.f49476l.add(C14331k.this.f49508c);
                C8780s3.m34062s(applicationM30979m).m34069l(uploadAttachment);
                if (ReplySelectImageFragment.this.f49475k.size() < ReplySelectImageFragment.this.f49479o) {
                    ReplySelectImageFragment.this.f49476l.add(ReplySelectImageFragment.this.f49482r);
                }
                if (ReplySelectImageFragment.this.m55408ha()) {
                    return;
                }
                ReplySelectImageFragment replySelectImageFragment = ReplySelectImageFragment.this;
                replySelectImageFragment.m55404da(replySelectImageFragment.f49477m);
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable tr2) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$k$b */
        public class b implements InterfaceC40498c<UploadAttachment> {

            /* renamed from: a */
            public final /* synthetic */ UriFile f49511a;

            public b(final UriFile val$uriFile) {
                this.f49511a = val$uriFile;
            }

            /* renamed from: a */
            public UploadAttachment m55423a() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                UploadAttachment uploadAttachmentM159848c = C39277c.m159848c(C8104e.m30969l().m30979m(), this.f49511a, C14331k.this.f49506a, C10883e.f36864k0);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return uploadAttachmentM159848c;
            }

            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ UploadAttachment doInBackground() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                UploadAttachment uploadAttachmentM55423a = m55423a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return uploadAttachmentM55423a;
            }
        }

        public C14331k(final String val$uuid, final FragmentActivity val$finalActivity, final AlbumItem val$albumItem) {
            this.f49506a = val$uuid;
            this.f49507b = val$finalActivity;
            this.f49508c = val$albumItem;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            if (uriFile == null) {
                return;
            }
            C40496a.m164886b().mo31222a(new b(uriFile)).mo31204a(this.f49507b, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$l */
    public class C14332l implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ String f49513a;

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f49514b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$l$a */
        public class a implements InterfaceC40499d<UploadAttachment> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(UploadAttachment uploadAttachment) {
                if (uploadAttachment == null || uploadAttachment.getAttachment() == null || uploadAttachment.getAttachment().getAtt_video() == null) {
                    return;
                }
                AttVideo att_video = uploadAttachment.getAttachment().getAtt_video();
                AlbumItem albumItem = new AlbumItem();
                albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal());
                albumItem.setMediaPath(att_video.getFile_path());
                albumItem.setFileTitle(att_video.getFileTitle());
                albumItem.setDuration(att_video.getVideoLength());
                albumItem.setWidth(att_video.getVideoWidth());
                albumItem.setHeight(att_video.getVideoHeight());
                albumItem.setSuffix(att_video.getType());
                albumItem.setThumbPath(att_video.getCoverUrl());
                albumItem.setSize(att_video.getFileLength());
                albumItem.setId(C14332l.this.f49513a);
                albumItem.setUploadStatus(0);
                albumItem.setProgress(0);
                Application applicationM30979m = C8104e.m30969l().m30979m();
                if (C26119y.m106919e0(applicationM30979m)) {
                    return;
                }
                if (ReplySelectImageFragment.this.f49476l.contains(ReplySelectImageFragment.this.f49483s)) {
                    ReplySelectImageFragment.this.f49476l.remove(ReplySelectImageFragment.this.f49483s);
                }
                if (ReplySelectImageFragment.this.f49476l.contains(ReplySelectImageFragment.this.f49484t)) {
                    ReplySelectImageFragment.this.f49476l.remove(ReplySelectImageFragment.this.f49484t);
                }
                if (ReplySelectImageFragment.this.f49476l.contains(ReplySelectImageFragment.this.f49485u)) {
                    ReplySelectImageFragment.this.f49476l.remove(ReplySelectImageFragment.this.f49485u);
                }
                if (ReplySelectImageFragment.this.f49476l.contains(ReplySelectImageFragment.this.f49482r)) {
                    ReplySelectImageFragment.this.f49476l.remove(ReplySelectImageFragment.this.f49482r);
                }
                ReplySelectImageFragment.this.f49475k.add(albumItem);
                ReplySelectImageFragment.this.f49476l.add(albumItem);
                C8780s3.m34062s(applicationM30979m).m34069l(uploadAttachment);
                if (ReplySelectImageFragment.this.f49475k.size() < ReplySelectImageFragment.this.f49479o) {
                    ReplySelectImageFragment.this.f49476l.add(ReplySelectImageFragment.this.f49482r);
                }
                if (ReplySelectImageFragment.this.m55408ha()) {
                    return;
                }
                ReplySelectImageFragment replySelectImageFragment = ReplySelectImageFragment.this;
                replySelectImageFragment.m55404da(replySelectImageFragment.f49477m);
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable tr2) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$l$b */
        public class b implements InterfaceC40498c<UploadAttachment> {

            /* renamed from: a */
            public final /* synthetic */ UriFile f49517a;

            public b(final UriFile val$uriFile) {
                this.f49517a = val$uriFile;
            }

            /* renamed from: a */
            public UploadAttachment m55426a() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                UploadAttachment uploadAttachmentM159848c = C39277c.m159848c(C8104e.m30969l().m30979m(), this.f49517a, C14332l.this.f49513a, C10883e.f36864k0);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return uploadAttachmentM159848c;
            }

            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ UploadAttachment doInBackground() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                UploadAttachment uploadAttachmentM55426a = m55426a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return uploadAttachmentM55426a;
            }
        }

        public C14332l(final String val$uuid, final FragmentActivity val$finalActivity) {
            this.f49513a = val$uuid;
            this.f49514b = val$finalActivity;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            if (uriFile == null) {
                return;
            }
            C40496a.m164886b().mo31222a(new b(uriFile)).mo31204a(this.f49514b, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.ReplySelectImageFragment$m */
    public interface InterfaceC14333m {
        /* renamed from: a */
        void mo55260a();

        /* renamed from: b */
        void mo55261b();

        /* renamed from: c */
        void mo55262c(Uri videoUri);

        /* renamed from: d */
        boolean mo55263d();

        /* renamed from: e */
        void mo55264e(int count);

        /* renamed from: f */
        Activity mo55265f();
    }

    /* renamed from: Y9 */
    private void m55370Y9(List<Uri> imageUris) {
        m55364O9(imageUris, false).observe((LifecycleOwner) this.f49474j, new C14322b());
    }

    /* renamed from: F9 */
    private void m55362F9(Uri uri) {
        FragmentActivity fragmentActivity;
        if (uri == null) {
            return;
        }
        String string = UUID.randomUUID().toString();
        InterfaceC14333m interfaceC14333m = this.f49489y;
        if (interfaceC14333m != null) {
            Activity activityMo55265f = interfaceC14333m.mo55265f();
            if (!(activityMo55265f instanceof FragmentActivity)) {
                return;
            } else {
                fragmentActivity = (FragmentActivity) activityMo55265f;
            }
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            return;
        }
        m55396P9(uri, fragmentActivity).observe(fragmentActivity, new C14332l(string, fragmentActivity));
    }

    /* renamed from: N9 */
    private Attachment m55363N9(AlbumItem albumItem) {
        if (albumItem == null) {
            return null;
        }
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(29);
        AttVideo attVideo = new AttVideo();
        attVideo.setFileLength(albumItem.getSize());
        attVideo.setType(albumItem.getSuffix());
        attVideo.setCoverUrl(albumItem.getThumbPath());
        attVideo.setCreateTime(System.currentTimeMillis());
        attVideo.setVideoHeight(albumItem.getHeight());
        attVideo.setVideoWidth(albumItem.getWidth());
        attVideo.setResid(albumItem.getOtherTag());
        attVideo.setFileTitle(albumItem.getFileTitle());
        if (C26117w.m106867s(albumItem.getMediaPath())) {
            attVideo.setObjectId2(albumItem.getId());
        } else {
            attVideo.setObjectId2("");
            attVideo.setFile_path(albumItem.getMediaPath());
        }
        attachment.setAtt_video(attVideo);
        return attachment;
    }

    /* renamed from: O9 */
    private LiveData<List<AlbumItem>> m55364O9(List<Uri> uriList, final boolean isUploadOriginal) {
        if (this.f49474j == null) {
            this.f49474j = C8104e.m30969l().m30979m();
        }
        if (uriList != null && !uriList.isEmpty()) {
            return Transformations.map(UriFile.factory().mo22841d().mo22829b(this.f49474j, uriList), new InterfaceC39210l() { // from class: com.chaoxing.mobile.group.topic.e
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return ReplySelectImageFragment.m55372j9(isUploadOriginal, (List) obj);
                }
            });
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.postValue(new ArrayList());
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m55365Q9(int position) {
        if (position < 0 || position >= this.f49475k.size() || position == -1) {
            return;
        }
        this.f49475k.remove(position);
        this.f49476l.remove(position);
        if (!this.f49476l.contains(this.f49482r)) {
            this.f49476l.add(this.f49482r);
        }
        if (m55408ha()) {
            return;
        }
        this.f49477m.notifyDataSetChanged();
    }

    /* renamed from: T9 */
    private void m55366T9() {
        this.f49472h.setVisibility(0);
        this.f49473i.setVisibility(0);
        ArrayList<AlbumItem> arrayList = this.f49470f;
        if (arrayList != null && !arrayList.isEmpty()) {
            m55391I9(this.f49470f);
            this.f49470f.clear();
        }
        this.f49476l.clear();
        if (this.f49475k.isEmpty()) {
            this.f49476l.add(this.f49483s);
            this.f49476l.add(this.f49484t);
            if (!this.f49486v) {
                this.f49476l.add(this.f49485u);
                this.f49472h.setVisibility(4);
                this.f49473i.setVisibility(4);
            }
        } else {
            this.f49476l.addAll(this.f49475k);
            if (this.f49475k.size() < this.f49479o) {
                this.f49476l.add(this.f49482r);
            }
        }
        this.f49471g.setLayoutManager(new LinearLayoutManager(this.f49474j, 0, false));
        SelectedImageAdapter selectedImageAdapter = new SelectedImageAdapter(this.f49474j, this.f49476l);
        this.f49477m = selectedImageAdapter;
        this.f49471g.setAdapter(selectedImageAdapter);
        m55404da(this.f49477m);
    }

    /* renamed from: U9 */
    private void m55367U9() {
        this.f49477m.m59183p(new C14324d());
        C8780s3.m34062s(this.f49474j).m34071n(this);
    }

    /* renamed from: X9 */
    public static ReplySelectImageFragment m55369X9(Bundle data) {
        ReplySelectImageFragment replySelectImageFragment = new ReplySelectImageFragment();
        replySelectImageFragment.setArguments(data);
        return replySelectImageFragment;
    }

    private void initView(View view) {
        this.f49471g = (RecyclerView) view.findViewById(C8207R.id.rvSelectedImage);
        this.f49472h = (TextView) view.findViewById(C8207R.id.tvSelectedCount);
        this.f49473i = (TextView) view.findViewById(C8207R.id.tvSelectTip);
        this.f49471g.getItemAnimator().setAddDuration(0L);
        this.f49471g.getItemAnimator().setChangeDuration(0L);
        this.f49471g.getItemAnimator().setMoveDuration(0L);
        this.f49471g.getItemAnimator().setRemoveDuration(0L);
        ((SimpleItemAnimator) this.f49471g.getItemAnimator()).setSupportsChangeAnimations(false);
    }

    /* renamed from: j9 */
    public static /* synthetic */ List m55372j9(boolean z11, List list) {
        AlbumItem albumItem;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UriFile uriFile = (UriFile) it.next();
            if (C39278d.m159851a(uriFile)) {
                albumItem = new AlbumItem();
                albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                albumItem.setUploadOriginal(z11);
                albumItem.setMediaPath(uriFile.getUri().toString());
            } else if (C39278d.m159852b(uriFile)) {
                albumItem = new AlbumItem();
                albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal());
                albumItem.setUploadOriginal(z11);
                albumItem.setMediaPath(uriFile.getUri().toString());
            } else {
                albumItem = null;
            }
            if (albumItem != null) {
                arrayList.add(albumItem);
            }
        }
        return arrayList;
    }

    /* renamed from: G9 */
    public final void m55389G9(AlbumItem item) {
        FragmentActivity fragmentActivity;
        if (item == null || C26117w.m106867s(item.getMediaPath())) {
            return;
        }
        AlbumItem albumItem = (AlbumItem) C22765e0.m91329a(item);
        File file = new File(albumItem.getMediaPath());
        Uri uriFromFile = !file.exists() ? Uri.parse(albumItem.getMediaPath()) : Uri.fromFile(file);
        String id2 = !C26117w.m106867s(albumItem.getId()) ? albumItem.getId() : UUID.randomUUID().toString();
        InterfaceC14333m interfaceC14333m = this.f49489y;
        if (interfaceC14333m != null) {
            Activity activityMo55265f = interfaceC14333m.mo55265f();
            if (!(activityMo55265f instanceof FragmentActivity)) {
                C6335d.m22919d().mo22911w(f49468z, "add2VideoUploadUtils activity instanceof failed,return");
                return;
            }
            fragmentActivity = (FragmentActivity) activityMo55265f;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            C6335d.m22919d().mo22911w(f49468z, "add2VideoUploadUtils activity is null");
        } else {
            m55396P9(uriFromFile, fragmentActivity).observe(fragmentActivity, new C14331k(id2, fragmentActivity, albumItem));
        }
    }

    /* renamed from: I9 */
    public void m55391I9(List<AlbumItem> imgs) {
        this.f49475k.clear();
        this.f49476l.clear();
        this.f49476l.addAll(this.f49475k);
        ArrayList arrayList = new ArrayList();
        if (imgs != null && !imgs.isEmpty()) {
            for (AlbumItem albumItem : imgs) {
                if (albumItem.getMediaType() != AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
                    if (this.f49476l.contains(this.f49482r)) {
                        this.f49476l.remove(this.f49482r);
                    }
                    if (!C26117w.m106867s(albumItem.getMediaPath())) {
                        this.f49475k.add(albumItem);
                        this.f49476l.add(albumItem);
                        if (C26117w.m106867s(albumItem.getMediaUrl())) {
                            arrayList.add(albumItem);
                        }
                    } else if (!C26117w.m106867s(albumItem.getMediaUrl())) {
                        this.f49475k.add(albumItem);
                        this.f49476l.add(albumItem);
                    }
                } else if (C26117w.m106867s(albumItem.getMediaPath())) {
                    if (this.f49476l.contains(this.f49482r)) {
                        this.f49476l.remove(this.f49482r);
                    }
                    albumItem.setUploadStatus(3);
                    this.f49475k.add(albumItem);
                    this.f49476l.add(albumItem);
                } else {
                    m55389G9(albumItem);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            m55361E9(arrayList);
        }
        if (this.f49476l.contains(this.f49482r)) {
            this.f49476l.remove(this.f49482r);
        }
        if (this.f49475k.size() < this.f49479o) {
            this.f49476l.add(this.f49482r);
        }
    }

    /* renamed from: J9 */
    public void m55392J9(boolean flag, List<AlbumItem> imgs) {
        if (flag) {
            this.f49475k.clear();
        }
        this.f49476l.clear();
        this.f49476l.addAll(this.f49475k);
        ArrayList arrayList = new ArrayList();
        if (imgs != null && !imgs.isEmpty()) {
            for (AlbumItem albumItem : imgs) {
                if (albumItem.getMediaType() != AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
                    if (this.f49476l.contains(this.f49482r)) {
                        this.f49476l.remove(this.f49482r);
                    }
                    if (!C26117w.m106867s(albumItem.getMediaPath())) {
                        this.f49475k.add(albumItem);
                        this.f49476l.add(albumItem);
                        if (C26117w.m106867s(albumItem.getMediaUrl())) {
                            arrayList.add(albumItem);
                        }
                    } else if (!C26117w.m106867s(albumItem.getMediaUrl())) {
                        this.f49475k.add(albumItem);
                        this.f49476l.add(albumItem);
                    }
                } else if (C26117w.m106867s(albumItem.getMediaPath())) {
                    if (this.f49476l.contains(this.f49482r)) {
                        this.f49476l.remove(this.f49482r);
                    }
                    albumItem.setUploadStatus(3);
                    this.f49475k.add(albumItem);
                    this.f49476l.add(albumItem);
                } else {
                    m55389G9(albumItem);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            m55361E9(arrayList);
        }
        if (this.f49476l.contains(this.f49482r)) {
            this.f49476l.remove(this.f49482r);
        }
        if (this.f49475k.size() < this.f49479o) {
            this.f49476l.add(this.f49482r);
        }
        if (m55408ha()) {
            return;
        }
        m55404da(this.f49477m);
    }

    /* renamed from: K9 */
    public void m55393K9() {
        this.f49475k.clear();
        this.f49476l.clear();
        if (m55408ha()) {
            return;
        }
        this.f49477m.notifyDataSetChanged();
    }

    /* renamed from: L9 */
    public void m55394L9() {
        ArrayList<AlbumItem> arrayList = this.f49475k;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.f49475k.size() - 1; size >= 0; size--) {
                if (this.f49475k.get(size).getMediaType() == AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal()) {
                    this.f49475k.remove(size);
                    this.f49476l.remove(size);
                }
            }
        }
        if (m55408ha()) {
            return;
        }
        this.f49477m.notifyDataSetChanged();
    }

    /* renamed from: M9 */
    public final void m55395M9() {
        ArrayList<AlbumItem> arrayList = this.f49475k;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<AlbumItem> it = this.f49475k.iterator();
        while (it.hasNext()) {
            AlbumItem next = it.next();
            PreviewConfig config = next.getConfig();
            if (config == null) {
                config = new PreviewConfig();
            }
            config.setEdit(1);
            config.setShowOpt(1);
            config.setReplace(1);
            next.setConfig(config);
        }
    }

    /* renamed from: P9 */
    public final LiveData<UriFile> m55396P9(Uri videoUri, FragmentActivity activity) {
        if (this.f49474j == null) {
            this.f49474j = C8104e.m30969l().m30979m();
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (videoUri == null) {
            mutableLiveData.postValue(null);
            return mutableLiveData;
        }
        UriFile.factory().mo22841d().mo22828a(this.f49474j, videoUri).observe(activity, new C14323c(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: R9 */
    public int m55397R9() {
        return this.f49475k.size();
    }

    /* renamed from: S9 */
    public ArrayList<AlbumItem> m55398S9() {
        return this.f49475k;
    }

    /* renamed from: W9 */
    public final boolean m55399W9(AlbumItem albumItem) {
        ArrayList<AlbumItem> arrayList = this.f49475k;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<AlbumItem> it = this.f49475k.iterator();
            while (it.hasNext()) {
                AlbumItem next = it.next();
                if (C26117w.m106852d(albumItem.getId(), next.getId())) {
                    next.setUploadStatus(0);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: ba */
    public final void m55402ba(AlbumItem albumItem) {
        Intent intent = new Intent();
        intent.setClass(this.f49474j, AlbumGalleryActivity.class);
        ArrayList arrayList = new ArrayList();
        m55395M9();
        int i11 = 0;
        if (this.f49475k != null) {
            int i12 = 0;
            int i13 = 0;
            while (i11 < this.f49475k.size()) {
                AlbumItem albumItem2 = this.f49475k.get(i11);
                if (albumItem2.getMediaType() == AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal()) {
                    arrayList.add(albumItem2);
                    if (albumItem2.equals(albumItem)) {
                        i12 = i11 - i13;
                    }
                } else {
                    i13++;
                }
                i11++;
            }
            i11 = i12;
        }
        intent.putExtra(C41240a.f149751n, arrayList);
        intent.putExtra("position", i11);
        startActivityForResult(intent, f49464C);
    }

    /* renamed from: da */
    public final void m55404da(SelectedImageAdapter adapter) {
        if (adapter == null) {
            return;
        }
        adapter.notifyDataSetChanged();
        int itemCount = adapter.getItemCount() - 1;
        this.f49471g.scrollToPosition(itemCount);
        ((LinearLayoutManager) this.f49471g.getLayoutManager()).scrollToPositionWithOffset(itemCount, 0);
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: e0 */
    public void mo29573e0(UploadAttachment attachment) {
        ArrayList<AlbumItem> arrayList;
        if (attachment == null || attachment.getAttachment() == null || attachment.getAttachment().getAtt_video() == null || (arrayList = this.f49475k) == null || arrayList.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f49475k.size(); i11++) {
            AlbumItem albumItem = this.f49475k.get(i11);
            if (C26117w.m106852d(albumItem.getId(), attachment.getId())) {
                albumItem.setUploadStatus(2);
                this.f49477m.notifyDataSetChanged();
                return;
            }
        }
    }

    /* renamed from: ea */
    public void m55405ea(InterfaceC14333m onSelectImageListener) {
        this.f49489y = onSelectImageListener;
    }

    /* renamed from: fa */
    public final void m55406fa() {
        View viewInflate = LayoutInflater.from(this.f49474j).inflate(C8207R.layout.pw_group_avatar_options, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(C8207R.color.transparent)));
        popupWindow.setOutsideTouchable(false);
        popupWindow.setAnimationStyle(C25727R.style.popup_window);
        viewInflate.findViewById(C8207R.id.viewContainer).setOnClickListener(new ViewOnClickListenerC14326f(popupWindow));
        popupWindow.showAtLocation(this.f49481q, 17, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
        ((TextView) viewInflate.findViewById(C8207R.id.btnTakePhoto)).setOnClickListener(new ViewOnClickListenerC14327g(popupWindow));
        ((TextView) viewInflate.findViewById(C8207R.id.btnSelectImage)).setOnClickListener(new ViewOnClickListenerC14328h(popupWindow));
        ((LinearLayout) viewInflate.findViewById(C8207R.id.llPreview)).setVisibility(8);
        ((TextView) viewInflate.findViewById(C8207R.id.btnCancel)).setOnClickListener(new ViewOnClickListenerC14329i(popupWindow));
    }

    /* renamed from: ga */
    public void m55407ga(Activity context, Fragment fragment, boolean isRecoding) {
        if (context == null || fragment == null || !fragment.isAdded()) {
            return;
        }
        int iM55397R9 = m55397R9();
        int i11 = this.f49479o;
        if (iM55397R9 >= i11) {
            if (this.f49486v) {
                C6518a.m23606k(this.f49474j, "一次最多选择20张图片/视频").m23623s();
                return;
            } else {
                C6518a.m23606k(this.f49474j, "一次最多选择20张图片").m23623s();
                return;
            }
        }
        int iM55397R92 = i11 - m55397R9();
        int iM55397R93 = this.f49480p;
        if (iM55397R92 < iM55397R93) {
            iM55397R93 = this.f49479o - m55397R9();
        }
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(iM55397R93);
        c13697b.m52642q(true);
        c13697b.m52641p(260);
        InterfaceC14333m interfaceC14333m = this.f49489y;
        if (!(interfaceC14333m != null ? interfaceC14333m.mo55263d() : false)) {
            c13697b.m52641p(257);
        } else if (VoiceCallManager.m32820i0()) {
            c13697b.m52641p(257);
            c13697b.m52640o("正在语音通话，请稍后再试");
        } else if (isRecoding) {
            c13697b.m52641p(257);
            c13697b.m52640o("正在录音，请稍后再试");
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(JCameraConfig.TAG_CONFIG, c13697b.m52626a());
        Intent intent = new Intent(context, (Class<?>) JCameraActivity.class);
        intent.putExtras(bundle);
        fragment.startActivityForResult(intent, f49463B);
    }

    /* renamed from: ha */
    public final boolean m55408ha() {
        InterfaceC14333m interfaceC14333m = this.f49489y;
        if (interfaceC14333m != null) {
            interfaceC14333m.mo55264e(m55397R9());
        }
        if (!isAdded()) {
            return true;
        }
        m55403ca();
        if (m55397R9() == 0) {
            this.f49476l.clear();
            this.f49476l.add(this.f49483s);
            this.f49476l.add(this.f49484t);
            if (!this.f49486v) {
                this.f49476l.add(this.f49485u);
                this.f49473i.setVisibility(4);
                this.f49472h.setVisibility(4);
            }
        }
        this.f49473i.setVisibility(0);
        this.f49472h.setVisibility(0);
        return false;
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: l0 */
    public void mo29602l0(UploadAttachment attachment, int upload, int total) {
        ArrayList<AlbumItem> arrayList;
        if (attachment == null || attachment.getAttachment() == null || attachment.getAttachment().getAtt_video() == null || (arrayList = this.f49475k) == null || arrayList.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f49475k.size(); i11++) {
            AlbumItem albumItem = this.f49475k.get(i11);
            if (C26117w.m106852d(albumItem.getId(), attachment.getId())) {
                int i12 = (int) (((upload * 1.0d) / total) * 100.0d);
                if (i12 == albumItem.getProgress()) {
                    return;
                }
                albumItem.setProgress(i12);
                albumItem.setUploadStatus(1);
                SelectedImageAdapter selectedImageAdapter = this.f49477m;
                if (selectedImageAdapter != null) {
                    selectedImageAdapter.notifyItemChanged(i11);
                    return;
                }
                return;
            }
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: n1 */
    public void mo29611n1(UploadAttachment attachment) {
        ArrayList<AlbumItem> arrayList;
        if (attachment == null || attachment.getAttachment() == null || attachment.getAttachment().getAtt_video() == null || (arrayList = this.f49475k) == null || arrayList.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f49475k.size(); i11++) {
            AlbumItem albumItem = this.f49475k.get(i11);
            if (C26117w.m106852d(albumItem.getId(), attachment.getId())) {
                AttVideo att_video = attachment.getAttachment().getAtt_video();
                albumItem.setId(att_video.getObjectId2());
                albumItem.setSuffix(att_video.getType());
                albumItem.setOtherTag(att_video.getResid());
                albumItem.setThumbPath(att_video.getCoverUrl());
                albumItem.setSize(att_video.getFileLength());
                albumItem.setDuration(att_video.getVideoLength());
                albumItem.setWidth(att_video.getVideoWidth());
                albumItem.setHeight(att_video.getVideoHeight());
                albumItem.setMediaPath(null);
                albumItem.setUploadStatus(3);
                albumItem.setProgress(100);
                SelectedImageAdapter selectedImageAdapter = this.f49477m;
                if (selectedImageAdapter != null) {
                    selectedImageAdapter.notifyItemChanged(i11);
                    return;
                }
                return;
            }
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: t1 */
    public void mo29639t1(UploadAttachment attachment) {
        ArrayList<AlbumItem> arrayList;
        if (attachment == null || attachment.getAttachment() == null || attachment.getAttachment().getAtt_video() == null || (arrayList = this.f49475k) == null || arrayList.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f49475k.size(); i11++) {
            if (C26117w.m106852d(this.f49475k.get(i11).getId(), attachment.getId())) {
                this.f49475k.remove(i11);
                this.f49476l.remove(i11);
                this.f49477m.notifyDataSetChanged();
                return;
            }
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: v1 */
    public void mo29650v1(UploadAttachment attachment) {
        ArrayList<AlbumItem> arrayList;
        if (attachment == null || attachment.getAttachment() == null || attachment.getAttachment().getAtt_video() == null || (arrayList = this.f49475k) == null || arrayList.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f49475k.size(); i11++) {
            AlbumItem albumItem = this.f49475k.get(i11);
            if (C26117w.m106852d(albumItem.getId(), attachment.getId())) {
                albumItem.setUploadStatus(0);
                albumItem.setProgress(0);
                SelectedImageAdapter selectedImageAdapter = this.f49477m;
                if (selectedImageAdapter != null) {
                    selectedImageAdapter.notifyItemChanged(i11);
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public void m55361E9(List<AlbumItem> unUpload_imgs) {
        C41407b.m167696l().m167706s(unUpload_imgs, this.f49488x);
    }

    /* renamed from: V9 */
    private boolean m55368V9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f49470f = arguments.getParcelableArrayList("historyImages");
        this.f49478n = arguments.getInt("canChooseOriginalImg");
        boolean z11 = arguments.getBoolean("isFromMain", false);
        this.f49486v = z11;
        this.f49487w = 0;
        if (z11) {
            this.f49487w = 2;
        }
        String string = arguments.getString("from");
        if (C26117w.m106867s(string)) {
            this.f49479o = 9;
        } else if (string.equals(f49467F)) {
            this.f49479o = 20;
        }
        if (this.f49470f == null) {
            this.f49470f = new ArrayList<>();
            return true;
        }
        return true;
    }

    /* renamed from: ia */
    private void m55371ia(Uri videoUri) {
        m55362F9(videoUri);
    }

    /* renamed from: H9 */
    public void m55390H9(AlbumItem imageItem) {
        SelectedImageAdapter selectedImageAdapter;
        if (m55397R9() >= this.f49479o) {
            if (this.f49486v) {
                C6518a.m23606k(this.f49474j, "一次最多选择20张图片/视频").m23623s();
                return;
            } else {
                C6518a.m23606k(this.f49474j, "一次最多选择20张图片").m23623s();
                return;
            }
        }
        this.f49475k.add(imageItem);
        this.f49476l.clear();
        this.f49476l.addAll(this.f49475k);
        if (m55397R9() < this.f49479o) {
            this.f49476l.add(this.f49482r);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(imageItem);
        m55361E9(arrayList);
        if (!m55408ha() && (selectedImageAdapter = this.f49477m) != null) {
            selectedImageAdapter.notifyDataSetChanged();
            m55404da(this.f49477m);
        }
    }

    /* renamed from: Z9 */
    public void m55400Z9(Activity context, Fragment fragment, int canChooseOriginalImg, int type) {
        int i11;
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("from");
            if (!C26117w.m106867s(string) && string.equals(f49467F)) {
                this.f49480p = 20;
            }
        }
        int iM55397R9 = this.f49479o - m55397R9();
        int iM55397R92 = this.f49480p;
        if (iM55397R9 < iM55397R92) {
            iM55397R92 = this.f49479o - m55397R9();
        }
        if (m55397R9() >= this.f49479o) {
            if (this.f49486v) {
                C6518a.m23606k(this.f49474j, "一次最多选择20张图片/视频").m23623s();
                return;
            } else {
                C6518a.m23606k(this.f49474j, "一次最多选择20张图片").m23623s();
                return;
            }
        }
        if (type == 0) {
            i11 = 0;
        } else {
            i11 = 2;
        }
        AlbumSelector.m27593c().m27601d(i11).m27604g(iM55397R92).m27600c(new C14325e(iM55397R92)).m27605h(true).m27602e(iM55397R92).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(fragment, f49462A);
    }

    /* renamed from: aa */
    public final void m55401aa(AlbumItem albumItem) {
        Attachment attachmentM55363N9 = m55363N9(albumItem);
        if (attachmentM55363N9 != null) {
            C37913i.m155997r(this.f49474j, attachmentM55363N9);
        }
    }

    /* renamed from: ca */
    public final void m55403ca() {
        if (!isAdded()) {
            return;
        }
        this.f49472h.setText(m55397R9() + "/" + this.f49479o);
        if (m55397R9() >= this.f49479o) {
            if (this.f49486v) {
                this.f49473i.setText(C8207R.string.topic_body_select_image_can_not_select_image_and_video);
                return;
            } else {
                this.f49473i.setText(C8207R.string.topic_body_select_image_can_not_select_image);
                return;
            }
        }
        if (this.f49486v) {
            this.f49473i.setText(C8207R.string.topic_body_select_image_can_select_image_and_video);
        } else {
            this.f49473i.setText(C8207R.string.topic_body_select_image_can_select_image);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        AlbumResult albumResultM27595e;
        JCameraResult jCameraResult;
        if (requestCode == 61442) {
            if (resultCode == -1 && (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) != null) {
                int optMode = jCameraResult.getOptMode();
                if (optMode == 1) {
                    List<Uri> imageUris = jCameraResult.getImageUris();
                    if (imageUris != null && !imageUris.isEmpty()) {
                        m55370Y9(imageUris);
                        return;
                    }
                    return;
                }
                if (optMode == 2) {
                    m55371ia(jCameraResult.getVideoUri());
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 61441) {
            if (data != null && resultCode == -1 && (albumResultM27595e = AlbumSelector.m27595e(data)) != null && albumResultM27595e.getSelectedList() != null) {
                m55364O9(albumResultM27595e.getSelectedList(), albumResultM27595e.isChooseOriginal()).observe((LifecycleOwner) this.f49474j, new C14321a());
                return;
            }
            return;
        }
        if (requestCode == 61443 && data != null && resultCode == -1) {
            ArrayList arrayList = (ArrayList) data.getSerializableExtra(C41240a.f149751n);
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList<AlbumItem> arrayList2 = this.f49475k;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    for (int size = this.f49475k.size() - 1; size >= 0; size--) {
                        if (this.f49475k.get(size).getMediaType() == AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal()) {
                            this.f49475k.remove(size);
                            this.f49476l.remove(size);
                        }
                    }
                }
                m55392J9(false, arrayList);
                return;
            }
            m55394L9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f49474j = context;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (!m55368V9()) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_reply_select_img, (ViewGroup) null, false);
        this.f49481q = viewInflate;
        initView(viewInflate);
        m55366T9();
        m55367U9();
        m55403ca();
        View view = this.f49481q;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        C8780s3.m34062s(this.f49474j).m34074z(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
