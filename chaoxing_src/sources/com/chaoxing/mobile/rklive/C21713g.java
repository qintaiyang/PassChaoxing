package com.chaoxing.mobile.rklive;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.liulishuo.okdownload.StatusUtil;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.rklive.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21713g extends RecyclerView.Adapter<d> {

    /* renamed from: a */
    public List<RkChapterEntity> f80144a;

    /* renamed from: b */
    public c f80145b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.g$a */
    public class a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ RkChapterEntity f80146a;

        public a(final RkChapterEntity val$item) {
            this.f80146a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            this.f80146a.setSelected(isChecked);
            if (C21713g.this.f80145b != null) {
                C21713g.this.f80145b.mo85956E3();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.g$b */
    public class b implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ d f80148a;

        /* renamed from: b */
        public final /* synthetic */ RkChapterEntity f80149b;

        public b(final d val$holder, final RkChapterEntity val$item) {
            this.f80148a = val$holder;
            this.f80149b = val$item;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (this.f80148a.f80156f.getVisibility() != 0 || CommonUtils.isFastClick(C23470c.f86893b)) {
                return false;
            }
            List<RkChapterEntity> listM85985m = C21704d.m85979l(this.f80148a.f80151a.getContext()).m85985m("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and " + C21760v1.f80264f + "=" + this.f80149b.getCourseId() + " and id=" + this.f80149b.getId() + " and " + C21760v1.f80272n + "=2 and " + C21760v1.f80284z + "=1");
            if (listM85985m != null && listM85985m.size() > 0) {
                RkChapterEntity rkChapterEntity = listM85985m.get(0);
                Rk46LocalParams rk46LocalParams = new Rk46LocalParams();
                rk46LocalParams.setCourseId(rkChapterEntity.getCourseId() + "");
                rk46LocalParams.setChapterId(rkChapterEntity.getId() + "");
                rk46LocalParams.setFilePath(rkChapterEntity.getFilePath());
                rk46LocalParams.setCourseName(rkChapterEntity.getCourseName());
                rk46LocalParams.setSubRoomId(rkChapterEntity.getSubRoomId());
                C21727k1.m86035k(this.f80148a.f80151a.getContext(), rk46LocalParams);
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.g$c */
    public interface c {
        /* renamed from: E3 */
        void mo85956E3();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.g$d */
    public static class d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f80151a;

        /* renamed from: b */
        public TextView f80152b;

        /* renamed from: c */
        public TextView f80153c;

        /* renamed from: d */
        public TextView f80154d;

        /* renamed from: e */
        public CheckBox f80155e;

        /* renamed from: f */
        public TextView f80156f;

        /* renamed from: g */
        public TextView f80157g;

        /* renamed from: h */
        public TextView f80158h;

        public d(View itemView) {
            super(itemView);
            this.f80151a = itemView;
            this.f80152b = (TextView) itemView.findViewById(C8207R.id.chapter_index);
            this.f80153c = (TextView) itemView.findViewById(C8207R.id.chapter_title);
            this.f80154d = (TextView) itemView.findViewById(C8207R.id.teacher_name);
            this.f80155e = (CheckBox) itemView.findViewById(C8207R.id.select);
            this.f80156f = (TextView) itemView.findViewById(C8207R.id.has_downloaded);
            this.f80157g = (TextView) itemView.findViewById(C8207R.id.is_downloading);
            this.f80158h = (TextView) itemView.findViewById(C8207R.id.is_download_pending);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RkChapterEntity> list = this.f80144a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m86000o(@NonNull d holder, int position) {
        RkChapterEntity rkChapterEntity = this.f80144a.get(position);
        holder.f80152b.setText(String.valueOf(rkChapterEntity.getChapterIndex()));
        holder.f80153c.setText(rkChapterEntity.getChapterName());
        try {
            holder.f80154d.setText(new JSONObject(rkChapterEntity.getTeacher()).getString("teacherName"));
        } catch (JSONException e11) {
            C6335d.m22919d().mo22908e(C21707e.f80136a, (String) null, e11);
        }
        holder.f80155e.setOnCheckedChangeListener(null);
        holder.f80155e.setChecked(rkChapterEntity.isSelected());
        holder.f80155e.setOnCheckedChangeListener(new a(rkChapterEntity));
        if (rkChapterEntity.getDownloadStatus() == StatusUtil.Status.PENDING.ordinal()) {
            holder.f80155e.setVisibility(8);
            holder.f80156f.setVisibility(8);
            holder.f80157g.setVisibility(8);
            holder.f80158h.setVisibility(0);
            holder.f80152b.setBackgroundResource(C8207R.drawable.bg_cc_chapter);
        } else {
            int downloadStatus = rkChapterEntity.getDownloadStatus();
            StatusUtil.Status status = StatusUtil.Status.COMPLETED;
            if (downloadStatus == status.ordinal() && rkChapterEntity.getUnzipStatus() == 1) {
                holder.f80155e.setVisibility(8);
                holder.f80156f.setVisibility(0);
                holder.f80157g.setVisibility(8);
                holder.f80158h.setVisibility(8);
                holder.f80152b.setBackgroundResource(C8207R.drawable.bg_cc_chapter2);
            } else if (rkChapterEntity.getDownloadStatus() == StatusUtil.Status.RUNNING.ordinal() || rkChapterEntity.getDownloadStatus() == StatusUtil.Status.IDLE.ordinal() || rkChapterEntity.getDownloadStatus() == status.ordinal()) {
                holder.f80155e.setVisibility(8);
                holder.f80156f.setVisibility(8);
                holder.f80157g.setVisibility(0);
                holder.f80158h.setVisibility(8);
                holder.f80152b.setBackgroundResource(C8207R.drawable.bg_cc_chapter);
            } else {
                holder.f80155e.setVisibility(0);
                holder.f80156f.setVisibility(8);
                holder.f80157g.setVisibility(8);
                holder.f80158h.setVisibility(8);
                holder.f80152b.setBackgroundResource(C8207R.drawable.bg_cc_chapter);
            }
        }
        holder.f80151a.setOnTouchListener(new b(holder, rkChapterEntity));
    }

    /* renamed from: q */
    public void m86002q(c onDownloadAdapterListener) {
        this.f80145b = onDownloadAdapterListener;
    }

    public C21713g(List<RkChapterEntity> datas) {
        this.f80144a = datas;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m86000o((d) holder, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public d onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new d(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_rk_select_download, (ViewGroup) null));
    }
}
