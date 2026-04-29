package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.widget.RoundProgressView;
import com.chaoxing.mobile.widget.roundedimageview.RoundedImageView;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.TimeZone;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelectedImageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AlbumItem> f53614a;

    /* renamed from: b */
    public LayoutInflater f53615b;

    /* renamed from: c */
    public InterfaceC15328h f53616c;

    /* renamed from: d */
    public Context f53617d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class AddImageViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f53618a;

        /* renamed from: b */
        public final ImageView f53619b;

        public AddImageViewHolder(View itemView) {
            super(itemView);
            this.f53618a = itemView;
            this.f53619b = (ImageView) itemView.findViewById(C8207R.id.ivAdd);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class GalleryViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f53621a;

        public GalleryViewHolder(View itemView) {
            super(itemView);
            this.f53621a = itemView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ImageViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public AlbumItem f53623a;

        /* renamed from: b */
        public final View f53624b;

        /* renamed from: c */
        public final RoundedImageView f53625c;

        /* renamed from: d */
        public final Button f53626d;

        /* renamed from: e */
        public final View f53627e;

        /* renamed from: f */
        public final TextView f53628f;

        /* renamed from: g */
        public final ImageView f53629g;

        /* renamed from: h */
        public final RoundProgressView f53630h;

        /* renamed from: i */
        public final View f53631i;

        public ImageViewHolder(View itemView) {
            super(itemView);
            this.f53624b = itemView;
            this.f53625c = (RoundedImageView) itemView.findViewById(C8207R.id.ivImage);
            this.f53626d = (Button) itemView.findViewById(C8207R.id.btnDelete);
            this.f53627e = itemView.findViewById(C8207R.id.rl_video);
            this.f53628f = (TextView) itemView.findViewById(C8207R.id.tv_length);
            this.f53629g = (ImageView) itemView.findViewById(C8207R.id.iv_error);
            this.f53630h = (RoundProgressView) itemView.findViewById(C8207R.id.progressView);
            this.f53631i = itemView.findViewById(C8207R.id.viewCover);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TakePhotoViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f53633a;

        public TakePhotoViewHolder(View itemView) {
            super(itemView);
            this.f53633a = itemView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class VoiceInputViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f53635a;

        public VoiceInputViewHolder(View itemView) {
            super(itemView);
            this.f53635a = itemView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class VoiceViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f53637a;

        public VoiceViewHolder(View itemView) {
            super(itemView);
            this.f53637a = itemView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.SelectedImageAdapter$a */
    public class ViewOnClickListenerC15321a implements View.OnClickListener {
        public ViewOnClickListenerC15321a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelectedImageAdapter.this.f53616c.mo55416e();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.SelectedImageAdapter$b */
    public class ViewOnClickListenerC15322b implements View.OnClickListener {
        public ViewOnClickListenerC15322b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelectedImageAdapter.this.f53616c.mo55414c();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.SelectedImageAdapter$c */
    public class ViewOnClickListenerC15323c implements View.OnClickListener {
        public ViewOnClickListenerC15323c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelectedImageAdapter.this.f53616c.mo55419h();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.SelectedImageAdapter$d */
    public class ViewOnClickListenerC15324d implements View.OnClickListener {
        public ViewOnClickListenerC15324d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelectedImageAdapter.this.f53616c.mo55412a();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.SelectedImageAdapter$e */
    public class ViewOnClickListenerC15325e implements View.OnClickListener {
        public ViewOnClickListenerC15325e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelectedImageAdapter.this.f53616c.mo55413b();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.SelectedImageAdapter$f */
    public class ViewOnClickListenerC15326f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ImageViewHolder f53644a;

        public ViewOnClickListenerC15326f(final ImageViewHolder val$imageViewHolder) {
            this.f53644a = val$imageViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SelectedImageAdapter.this.f53616c != null) {
                SelectedImageAdapter.this.f53616c.mo55418g(this.f53644a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.SelectedImageAdapter$g */
    public final class ViewOnClickListenerC15327g implements View.OnClickListener {

        /* renamed from: a */
        public ImageViewHolder f53646a;

        public ViewOnClickListenerC15327g(ImageViewHolder holder) {
            this.f53646a = holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.ivAdd) {
                SelectedImageAdapter.this.f53616c.mo55414c();
            } else if (id2 == C8207R.id.ivImage) {
                SelectedImageAdapter.this.f53616c.mo55417f(this.f53646a);
            } else if (id2 == C8207R.id.btnDelete) {
                SelectedImageAdapter.this.f53616c.mo55415d(this.f53646a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.SelectedImageAdapter$h */
    public interface InterfaceC15328h {
        /* renamed from: a */
        void mo55412a();

        /* renamed from: b */
        void mo55413b();

        /* renamed from: c */
        void mo55414c();

        /* renamed from: d */
        void mo55415d(ImageViewHolder holder);

        /* renamed from: e */
        void mo55416e();

        /* renamed from: f */
        void mo55417f(ImageViewHolder holder);

        /* renamed from: g */
        void mo55418g(ImageViewHolder holder);

        /* renamed from: h */
        void mo55419h();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<AlbumItem> list = this.f53614a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.f53614a.get(position).getSelectType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType == AlbumItem.SELECT_TYPE.SELECT_TYPE_ADD.ordinal() ? new AddImageViewHolder(this.f53615b.inflate(C8207R.layout.item_reply_add_image, parent, false)) : viewType == AlbumItem.SELECT_TYPE.SELECT_TYPE_GALLERY.ordinal() ? new GalleryViewHolder(this.f53615b.inflate(C8207R.layout.item_reply_gallery, parent, false)) : viewType == AlbumItem.SELECT_TYPE.SELECT_TYPE_TAKE_PHOTO.ordinal() ? new TakePhotoViewHolder(this.f53615b.inflate(C8207R.layout.item_reply_take_photo, parent, false)) : viewType == AlbumItem.SELECT_TYPE.SELECT_TYPE_VOICE_INPUT.ordinal() ? new VoiceInputViewHolder(this.f53615b.inflate(C8207R.layout.item_reply_voice_input, parent, false)) : viewType == AlbumItem.SELECT_TYPE.SELECT_TYPE_VOICE.ordinal() ? new VoiceViewHolder(this.f53615b.inflate(C8207R.layout.item_reply_voice, parent, false)) : new ImageViewHolder(this.f53615b.inflate(C8207R.layout.item_reply_selected_image, parent, false));
    }

    /* renamed from: p */
    public void m59183p(InterfaceC15328h onItemClickListener) {
        this.f53616c = onItemClickListener;
    }

    public SelectedImageAdapter(Context context, List<AlbumItem> topicImages) {
        this.f53617d = context;
        this.f53614a = topicImages;
        this.f53615b = LayoutInflater.from(context);
    }

    /* renamed from: o */
    public final String m59182o(long duration) {
        SimpleDateFormat simpleDateFormat;
        if (duration >= 3600000) {
            simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
        } else {
            simpleDateFormat = new SimpleDateFormat("mm:ss");
        }
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        return simpleDateFormat.format(Long.valueOf(duration));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x014d  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        String mediaUrl;
        UriFile uriFileMo22838a;
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof AddImageViewHolder) {
            ((AddImageViewHolder) holder).f53618a.setOnClickListener(new ViewOnClickListenerC15321a());
            return;
        }
        if (holder instanceof GalleryViewHolder) {
            ((GalleryViewHolder) holder).f53621a.setOnClickListener(new ViewOnClickListenerC15322b());
            return;
        }
        if (holder instanceof TakePhotoViewHolder) {
            ((TakePhotoViewHolder) holder).f53633a.setOnClickListener(new ViewOnClickListenerC15323c());
            return;
        }
        if (holder instanceof VoiceInputViewHolder) {
            ((VoiceInputViewHolder) holder).f53635a.setOnClickListener(new ViewOnClickListenerC15324d());
            return;
        }
        if (holder instanceof VoiceViewHolder) {
            ((VoiceViewHolder) holder).f53637a.setOnClickListener(new ViewOnClickListenerC15325e());
            return;
        }
        if (holder instanceof ImageViewHolder) {
            ImageViewHolder imageViewHolder = (ImageViewHolder) holder;
            imageViewHolder.f53623a = this.f53614a.get(position);
            imageViewHolder.f53629g.setVisibility(8);
            imageViewHolder.f53630h.setVisibility(8);
            imageViewHolder.f53631i.setVisibility(8);
            if (imageViewHolder.f53623a.getMediaType() == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
                imageViewHolder.f53630h.setVisibility(8);
                imageViewHolder.f53627e.setVisibility(0);
                imageViewHolder.f53628f.setText(m59182o(imageViewHolder.f53623a.getDuration() * 1000));
                if (imageViewHolder.f53623a.getUploadStatus() == 2) {
                    imageViewHolder.f53630h.setVisibility(8);
                    imageViewHolder.f53629g.setVisibility(0);
                    imageViewHolder.f53631i.setVisibility(0);
                } else if (imageViewHolder.f53623a.getUploadStatus() == 3) {
                    imageViewHolder.f53630h.setVisibility(8);
                    imageViewHolder.f53629g.setVisibility(8);
                } else {
                    imageViewHolder.f53630h.setVisibility(0);
                    imageViewHolder.f53631i.setVisibility(0);
                    imageViewHolder.f53630h.setProgress(imageViewHolder.f53623a.getProgress());
                    imageViewHolder.f53629g.setVisibility(8);
                }
                String thumbPath = imageViewHolder.f53623a.getThumbPath();
                Context context = this.f53617d;
                RoundedImageView roundedImageView = imageViewHolder.f53625c;
                int i11 = C8207R.drawable.ic_default_image;
                C26119y.m106946s(context, thumbPath, roundedImageView, i11, i11, (int) C6514d.m23592a(context, 80.0f), (int) C6514d.m23592a(this.f53617d, 80.0f));
            } else {
                String mediaPath = imageViewHolder.f53623a.getMediaPath();
                if (!imageViewHolder.f53623a.isFromServer() && C26117w.m106867s(imageViewHolder.f53623a.getMediaUrl())) {
                    if (!C26117w.m106867s(mediaPath)) {
                        File file = new File(mediaPath);
                        if (file.exists()) {
                            mediaUrl = Uri.fromFile(file).toString();
                        } else {
                            Uri uri = Uri.parse(mediaPath);
                            if (uri != null) {
                                mediaUrl = uri.toString();
                            } else {
                                mediaUrl = "";
                            }
                        }
                        if (C26117w.m106867s(imageViewHolder.f53623a.getMediaUrl())) {
                            if (imageViewHolder.f53623a.getUploadStatus() == 2) {
                                imageViewHolder.f53630h.setVisibility(8);
                                imageViewHolder.f53629g.setVisibility(0);
                                imageViewHolder.f53631i.setVisibility(0);
                            } else if (imageViewHolder.f53623a.getUploadStatus() == 3) {
                                imageViewHolder.f53630h.setVisibility(8);
                                imageViewHolder.f53629g.setVisibility(8);
                            } else {
                                imageViewHolder.f53630h.setVisibility(0);
                                imageViewHolder.f53631i.setVisibility(0);
                                imageViewHolder.f53630h.setProgress(imageViewHolder.f53623a.getProgress());
                                imageViewHolder.f53629g.setVisibility(8);
                            }
                        }
                    }
                } else if (!C26117w.m106867s(mediaPath)) {
                    File file2 = new File(mediaPath);
                    if (file2.exists()) {
                        mediaUrl = Uri.fromFile(file2).toString();
                    } else {
                        Uri uri2 = Uri.parse(mediaPath);
                        if (uri2 != null && (uriFileMo22838a = UriFile.factory().mo22838a(this.f53617d, uri2)) != null) {
                            mediaUrl = uriFileMo22838a.getUri().toString();
                        } else {
                            mediaUrl = imageViewHolder.f53623a.getMediaUrl();
                        }
                    }
                } else {
                    mediaUrl = imageViewHolder.f53623a.getMediaUrl();
                }
                String str = mediaUrl;
                imageViewHolder.f53627e.setVisibility(8);
                Context context2 = this.f53617d;
                RoundedImageView roundedImageView2 = imageViewHolder.f53625c;
                int i12 = C8207R.drawable.ic_default_image;
                C26119y.m106946s(context2, str, roundedImageView2, i12, i12, (int) C6514d.m23592a(context2, 80.0f), (int) C6514d.m23592a(this.f53617d, 80.0f));
            }
            imageViewHolder.f53629g.setOnClickListener(new ViewOnClickListenerC15326f(imageViewHolder));
            imageViewHolder.f53625c.setOnClickListener(new ViewOnClickListenerC15327g(imageViewHolder));
            imageViewHolder.f53626d.setOnClickListener(new ViewOnClickListenerC15327g(imageViewHolder));
        }
    }
}
