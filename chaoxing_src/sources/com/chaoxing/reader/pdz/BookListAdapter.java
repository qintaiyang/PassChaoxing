package com.chaoxing.reader.pdz;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.pdz.widget.PageScaleImageView;
import com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import p1095xq.AbstractC41454a;
import p1131yq.C41755b;
import p929rq.C39597e;
import p929rq.C39601i;
import p949sq.C40086e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookListAdapter extends RecyclerView.Adapter<BookPageViewHolder> {

    /* renamed from: g */
    public static final String f89059g = "BookListAdapter";

    /* renamed from: h */
    public static final String f89060h = "refresh_page_scale";

    /* renamed from: i */
    public static final String f89061i = "refresh_note";

    /* renamed from: j */
    public static final String f89062j = "delete_notes";

    /* renamed from: k */
    public static final String f89063k = "cancel_note_edit";

    /* renamed from: a */
    public Context f89064a;

    /* renamed from: b */
    public List<C40086e<C39597e>> f89065b;

    /* renamed from: c */
    public InterfaceC23799a f89066c;

    /* renamed from: d */
    public int f89067d = 1;

    /* renamed from: e */
    public boolean f89068e = false;

    /* renamed from: f */
    public C41755b f89069f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.BookListAdapter$a */
    public class RunnableC23773a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C39597e val$data;
        final /* synthetic */ BookPageViewHolder val$holder;
        final /* synthetic */ float val$mScale;
        final /* synthetic */ int val$position;
        final /* synthetic */ C40086e val$resource;

        public RunnableC23773a(final BookPageViewHolder val$holder, final C39597e val$data, final int val$position, final float val$mScale, final C40086e val$resource) {
            this.val$holder = val$holder;
            this.val$data = val$data;
            this.val$position = val$position;
            this.val$mScale = val$mScale;
            this.val$resource = val$resource;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<AbstractC41454a> list;
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$holder.f89073b.m96744b(this.val$data, this.val$position);
            this.val$holder.f89076e.setVisibility(8);
            this.val$holder.f89075d.setNoteScale(this.val$mScale);
            BookPageViewHolder bookPageViewHolder = this.val$holder;
            bookPageViewHolder.f89074c.m96573f(bookPageViewHolder.f89073b.getWidth(), this.val$holder.f89073b.getHeight());
            PageScaleImageView pageScaleImageView = this.val$holder.f89073b;
            PointF pointFM96747e = pageScaleImageView.m96747e(pageScaleImageView.getCenter());
            if (pointFM96747e != null) {
                this.val$holder.f89075d.mo96565i(((r1.f89073b.getWidth() * 1.0f) / 2.0f) - (pointFM96747e.x * this.val$mScale), ((this.val$holder.f89073b.getHeight() * 1.0f) / 2.0f) - (pointFM96747e.y * this.val$mScale));
            }
            if (this.val$data.m160679l()) {
                BookListAdapter.this.f89066c.mo96421i(this.val$resource, this.val$position);
            }
            if (this.val$data.m160672e() == 2 && !this.val$data.m160677j() && (list = this.val$data.f143715g) != null) {
                this.val$holder.f89075d.mo96560d(this.val$position, list);
                this.val$data.m160685r(true);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.BookListAdapter$b */
    public class C23774b implements BookSubsamplingScaleImageView.OnHandleErrorListener {

        /* renamed from: a */
        public BookPageViewHolder f89070a;

        public C23774b(BookPageViewHolder holder) {
            this.f89070a = holder;
        }

        @Override // com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.OnHandleErrorListener
        public void onBitmapError() {
            int adapterPosition = this.f89070a.getAdapterPosition();
            if (adapterPosition < 0) {
                return;
            }
            C40086e<C39597e> c40086e = (C40086e) BookListAdapter.this.f89065b.get(adapterPosition);
            C39597e c39597eM162962h = c40086e.m162962h();
            c39597eM162962h.m160685r(false);
            float fM160757c = C39601i.m160753b().m160757c();
            if (!c40086e.m162962h().m160678k()) {
                this.f89070a.f89076e.setVisibility(0);
                this.f89070a.f89073b.m96743a(fM160757c, adapterPosition);
                this.f89070a.f89075d.setNoteScale(fM160757c);
                BookPageViewHolder bookPageViewHolder = this.f89070a;
                bookPageViewHolder.f89074c.m96573f(bookPageViewHolder.f89073b.getWidth(), this.f89070a.f89073b.getHeight());
                BookListAdapter.this.f89066c.mo96422j(c40086e, adapterPosition);
                return;
            }
            this.f89070a.f89073b.m96744b(c39597eM162962h, adapterPosition);
            this.f89070a.f89076e.setVisibility(8);
            this.f89070a.f89075d.setNoteScale(fM160757c);
            BookPageViewHolder bookPageViewHolder2 = this.f89070a;
            bookPageViewHolder2.f89074c.m96573f(bookPageViewHolder2.f89073b.getWidth(), this.f89070a.f89073b.getHeight());
            PageScaleImageView pageScaleImageView = this.f89070a.f89073b;
            PointF pointFM96747e = pageScaleImageView.m96747e(pageScaleImageView.getCenter());
            if (pointFM96747e != null) {
                this.f89070a.f89075d.mo96565i(((r3.f89073b.getWidth() * 1.0f) / 2.0f) - (pointFM96747e.x * fM160757c), ((this.f89070a.f89073b.getHeight() * 1.0f) / 2.0f) - (pointFM96747e.y * fM160757c));
            }
            if (c39597eM162962h.m160672e() != 2 || c39597eM162962h.f143715g == null || c39597eM162962h.m160677j()) {
                return;
            }
            this.f89070a.f89075d.mo96560d(adapterPosition, c39597eM162962h.f143715g);
            c39597eM162962h.m160685r(true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull final RecyclerView.ViewHolder holder, @SuppressLint({"RecyclerView"}) int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m96323p((BookPageViewHolder) holder, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f89065b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position, @NonNull List payloads) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m96324q((BookPageViewHolder) holder, position, payloads);
    }

    /* renamed from: p */
    public void m96323p(@NonNull final BookPageViewHolder holder, @SuppressLint({"RecyclerView"}) int position) {
        StringBuilder sb2;
        String str;
        C40086e<C39597e> c40086e = this.f89065b.get(position);
        C39597e c39597eM162962h = c40086e.m162962h();
        holder.m96336m(this.f89066c);
        holder.f89073b.setRotateOrientation(this.f89067d);
        holder.f89073b.setOnHandleErrorListener(new C23774b(holder));
        holder.f89074c.setRotateOrientation(this.f89067d);
        holder.f89075d.setConfig(this.f89069f);
        holder.f89075d.setImgInitSize(c39597eM162962h.m160671d());
        float fM160757c = C39601i.m160753b().m160757c();
        int iM162964j = c40086e.m162964j();
        Object tag = holder.f89075d.getTag();
        if (this.f89067d == 1) {
            sb2 = new StringBuilder();
            str = "P";
        } else {
            sb2 = new StringBuilder();
            str = "L";
        }
        sb2.append(str);
        sb2.append(position);
        String string = sb2.toString();
        if (tag == null || !string.equals((String) tag) || iM162964j != 2) {
            holder.f89075d.reset();
        }
        holder.f89075d.setTag(string);
        holder.f89076e.setVisibility(0);
        holder.f89073b.m96743a(fM160757c, position);
        if (iM162964j == 0) {
            holder.f89075d.setNoteScale(fM160757c);
            holder.f89074c.m96573f(holder.f89073b.getWidth(), holder.f89073b.getHeight());
            this.f89066c.mo96422j(c40086e, position);
            this.f89066c.mo96421i(c40086e, position);
            return;
        }
        if (iM162964j == 1) {
            holder.f89075d.setNoteScale(fM160757c);
            holder.f89074c.m96573f(holder.f89073b.getWidth(), holder.f89073b.getHeight());
            return;
        }
        if (iM162964j != 2) {
            Log.d(f89059g, "onBitmapError1:" + c40086e.m162962h().m160673f());
            holder.f89076e.setVisibility(8);
            holder.f89075d.setNoteScale(fM160757c);
            holder.f89074c.m96573f(holder.f89073b.getWidth(), holder.f89073b.getHeight());
            return;
        }
        if (c39597eM162962h.m160678k()) {
            Bitmap bitmapM160669b = c39597eM162962h.m160669b();
            if (!this.f89068e) {
                C39601i.m160753b().m160766n(bitmapM160669b.getHeight());
                C39601i.m160753b().m160767o(bitmapM160669b.getWidth());
                this.f89068e = true;
            }
            holder.f89073b.post(new RunnableC23773a(holder, c39597eM162962h, position, fM160757c, c40086e));
            return;
        }
        holder.f89075d.reset();
        holder.f89075d.setNoteScale(fM160757c);
        holder.f89074c.m96573f(holder.f89073b.getWidth(), holder.f89073b.getHeight());
        this.f89066c.mo96422j(c40086e, position);
        if (c40086e.m162962h().m160679l()) {
            this.f89066c.mo96421i(c40086e, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public BookPageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new BookPageViewHolder(LayoutInflater.from(this.f89064a).inflate(C23502R.layout.lib_reader_pdz_item_book_page, parent, false));
    }

    /* renamed from: t */
    public void m96327t(InterfaceC23799a bookListListener) {
        this.f89066c = bookListListener;
    }

    /* renamed from: u */
    public void m96328u(C41755b noteConfig) {
        this.f89069f = noteConfig;
    }

    /* renamed from: v */
    public void m96329v(int orientation) {
        this.f89067d = orientation;
    }

    public BookListAdapter(Context mContext, List<C40086e<C39597e>> mPageList) {
        this.f89064a = mContext;
        this.f89065b = mPageList;
    }

    /* renamed from: q */
    public void m96324q(@NonNull BookPageViewHolder holder, int position, @NonNull List<Object> payloads) {
        if (payloads.isEmpty()) {
            C6335d.m22919d().mo22905d(f89059g, "onBindViewHolder:" + position);
            m96323p(holder, position);
            return;
        }
        C6335d.m22919d().mo22905d(f89059g, "onBindViewHolder_payloads:" + position);
        Object obj = payloads.get(0);
        if (obj instanceof String) {
            String str = (String) obj;
            if (f89060h.equals(str)) {
                C39597e c39597eM162962h = this.f89065b.get(position).m162962h();
                holder.f89073b.m96744b(c39597eM162962h, position);
                PageScaleImageView pageScaleImageView = holder.f89073b;
                PointF pointFM96747e = pageScaleImageView.m96747e(pageScaleImageView.getCenter());
                float fM160757c = C39601i.m160753b().m160757c();
                if (pointFM96747e != null) {
                    holder.f89075d.mo96565i(((holder.f89073b.getWidth() * 1.0f) / 2.0f) - (pointFM96747e.x * fM160757c), ((holder.f89073b.getHeight() * 1.0f) / 2.0f) - (pointFM96747e.y * fM160757c));
                }
                if (c39597eM162962h.m160672e() == 2 && c39597eM162962h.f143715g != null && !c39597eM162962h.m160677j()) {
                    holder.f89075d.mo96560d(position, c39597eM162962h.f143715g);
                    c39597eM162962h.m160685r(true);
                    return;
                }
                return;
            }
            if (f89061i.equals(str)) {
                C39597e c39597eM162962h2 = this.f89065b.get(position).m162962h();
                if (c39597eM162962h2.m160678k() && c39597eM162962h2.m160672e() == 2 && c39597eM162962h2.f143715g != null && !c39597eM162962h2.m160677j()) {
                    holder.f89075d.mo96560d(position, c39597eM162962h2.f143715g);
                    c39597eM162962h2.m160685r(true);
                    return;
                }
                return;
            }
            if (f89062j.equals(str)) {
                holder.f89075d.reset();
            } else if (f89063k.equals(str)) {
                holder.f89075d.mo96562f();
                holder.f89074c.m96570c();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(@NonNull BookPageViewHolder holder) {
        int adapterPosition = holder.getAdapterPosition();
        if (adapterPosition >= 0) {
            this.f89066c.mo96418f(this.f89065b.get(adapterPosition), adapterPosition);
        }
        super.onViewRecycled(holder);
    }
}
