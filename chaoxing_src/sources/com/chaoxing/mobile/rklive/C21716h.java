package com.chaoxing.mobile.rklive;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p925rl.C39583a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.rklive.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21716h extends RecyclerView.Adapter<b> {

    /* renamed from: a */
    public Context f80162a;

    /* renamed from: b */
    public List<RkChapterEntity> f80163b;

    /* renamed from: c */
    public final DecimalFormat f80164c = new DecimalFormat("#0.0");

    /* renamed from: d */
    public boolean f80165d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.h$a */
    public class a implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ RkChapterEntity f80166a;

        /* renamed from: b */
        public final /* synthetic */ b f80167b;

        public a(final RkChapterEntity val$item, final b val$holder) {
            this.f80166a = val$item;
            this.f80167b = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) throws Resources.NotFoundException {
            int i11;
            int action = event.getAction();
            if (action == 0) {
                C21716h.this.f80165d = true;
            } else if (action != 1) {
                if (action == 3) {
                    C21716h.this.f80165d = false;
                }
            } else {
                RkChapterEntity rkChapterEntity = this.f80166a;
                if (rkChapterEntity.isStartDownload() == 1) {
                    i11 = 0;
                } else {
                    i11 = 1;
                }
                rkChapterEntity.setStartDownload(i11);
                if (this.f80166a.isStartDownload() == 1) {
                    C21716h.this.m86017t(this.f80167b, C8207R.drawable.rk_downloading);
                } else {
                    C21716h.this.m86017t(this.f80167b, C8207R.drawable.rk_download);
                }
                if (this.f80166a.isStartDownload() == 1) {
                    C21716h.this.m86018u(this.f80166a);
                } else {
                    EventBus.getDefault().post(new C39583a(this.f80166a.getTag()));
                }
                C21716h.this.f80165d = false;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.h$b */
    public static class b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f80169a;

        /* renamed from: b */
        public TextView f80170b;

        /* renamed from: c */
        public TextView f80171c;

        /* renamed from: d */
        public TextView f80172d;

        /* renamed from: e */
        public SeekBar f80173e;

        /* renamed from: f */
        public TextView f80174f;

        public b(View itemView) {
            super(itemView);
            this.f80169a = (TextView) itemView.findViewById(C8207R.id.course_type);
            this.f80170b = (TextView) itemView.findViewById(C8207R.id.course_name);
            this.f80171c = (TextView) itemView.findViewById(C8207R.id.chapter_name);
            this.f80172d = (TextView) itemView.findViewById(C8207R.id.has_download_space);
            this.f80173e = (SeekBar) itemView.findViewById(C8207R.id.download_progress);
            this.f80174f = (TextView) itemView.findViewById(C8207R.id.download_btn);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RkChapterEntity> list = this.f80163b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: q */
    public boolean m86014q() {
        return this.f80165d;
    }

    /* renamed from: r */
    public void m86015r(@NonNull b holder, int position) throws Resources.NotFoundException {
        RkChapterEntity rkChapterEntity = this.f80163b.get(position);
        try {
            holder.f80169a.setText(new JSONObject(rkChapterEntity.getClassify()).getString("cname"));
        } catch (JSONException e11) {
            C6335d.m22919d().mo22908e(C21707e.f80136a, (String) null, e11);
        }
        holder.f80170b.setText(rkChapterEntity.getCourseName());
        holder.f80171c.setText(rkChapterEntity.getChapterName());
        String str = this.f80164c.format((rkChapterEntity.getCurrentSize() / 1024.0d) / 1024.0d) + "M";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str + "/" + (this.f80164c.format((rkChapterEntity.getTotalSize() / 1024.0d) / 1024.0d) + "M"));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f80162a.getResources().getColor(C8207R.color.color_cc_publisher)), 0, str.length(), 34);
        holder.f80172d.setText(spannableStringBuilder);
        holder.f80173e.setMax((int) rkChapterEntity.getTotalSize());
        holder.f80173e.setProgress((int) rkChapterEntity.getCurrentSize());
        if (rkChapterEntity.isStartDownload() == 1) {
            m86017t(holder, C8207R.drawable.rk_downloading);
        } else {
            m86017t(holder, C8207R.drawable.rk_download);
        }
        holder.f80174f.setEnabled(rkChapterEntity.isEnable());
        holder.f80174f.setOnTouchListener(new a(rkChapterEntity, holder));
    }

    /* renamed from: t */
    public final void m86017t(b holder, int resId) throws Resources.NotFoundException {
        Drawable drawable = this.f80162a.getResources().getDrawable(resId);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        holder.f80174f.setCompoundDrawables(drawable, null, null, null);
    }

    public C21716h(Context context, List<RkChapterEntity> datas) {
        this.f80162a = context;
        this.f80163b = datas;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m86015r((b) holder, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_rk_download_manager, (ViewGroup) null));
    }

    /* renamed from: u */
    public final void m86018u(RkChapterEntity entity) {
        if (TextUtils.isEmpty(entity.getDownloadUrl())) {
            C6518a.m23605j(this.f80162a, C8207R.string.cc_no_download_url).m23623s();
            return;
        }
        Intent intent = new Intent(this.f80162a, (Class<?>) RkDownloadService.class);
        intent.putExtra("time_stamp", entity.getTimeStamp());
        intent.putExtra(RkDownloadService.f79853g, C21710f.m85989l(this.f80162a).m85995m("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and id=" + entity.getCourseId()).get(0));
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(1);
        arrayList.add(entity);
        intent.putParcelableArrayListExtra(RkDownloadService.f79854h, arrayList);
        HashMap map = new HashMap(1);
        map.put(entity.getTag(), entity.getDownloadUrl());
        intent.putExtra(RkDownloadService.f79855i, map);
        intent.putExtra(RkDownloadService.f79857k, entity.getShare());
        HashMap map2 = new HashMap(1);
        map2.put(entity.getTag(), entity.getSubRoomId());
        intent.putExtra(RkDownloadService.f79856j, map2);
        this.f80162a.startService(intent);
    }
}
