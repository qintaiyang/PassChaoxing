package com.chaoxing.mobile.main.home.p233ui;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.main.home.p233ui.C16986e;
import com.fanzhou.C25727R;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.home.ui.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16985d extends C16986e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.d$a */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int action = event.getAction();
            C16986e.f fVar = (C16986e.f) v11.getTag();
            if (action == 0) {
                fVar.f60473b.setImageDrawable(new ColorDrawable(Integer.MIN_VALUE));
                return false;
            }
            if (action == 1 || action == 3) {
                fVar.f60473b.setImageResource(R.color.transparent);
                return false;
            }
            return false;
        }
    }

    public C16985d(Context context, List<IResourceInfo> channelList) {
        super(context, channelList, C8207R.layout.subject_item);
    }

    public C16985d(Context context, List<IResourceInfo> channelList, int layoutId) {
        super(context, channelList, layoutId);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e
    /* renamed from: h */
    public void mo65843h(C16986e.f viewHolder) {
        viewHolder.f60474c.setText("");
        viewHolder.f60474c.setBackgroundResource(R.color.transparent);
        viewHolder.f60473b.setBackgroundResource(R.color.transparent);
        viewHolder.f60472a.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        viewHolder.f60472a.setImageResource(C25727R.drawable.bookshelf_add);
        viewHolder.f60472a.setBackgroundResource(C25727R.drawable.bookshelf_add_bg_xml);
        viewHolder.f60477f.setVisibility(8);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e
    /* renamed from: j */
    public void mo65851j(C16986e.f viewHolder, Bitmap bmp) {
        viewHolder.f60472a.setScaleType(ImageView.ScaleType.FIT_XY);
        viewHolder.f60472a.setImageResource(C25727R.drawable.default_cover_bg);
        if (this.f60460d) {
            viewHolder.f60477f.setVisibility(0);
        } else {
            viewHolder.f60477f.setVisibility(8);
        }
        if (bmp != null) {
            viewHolder.f60472a.setImageBitmap(bmp);
        } else {
            viewHolder.f60472a.setImageResource(C8207R.drawable.home_icon_default);
        }
        viewHolder.f60473b.setBackgroundResource(R.color.transparent);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e
    /* renamed from: o */
    public void mo65846o(View convertView) {
        convertView.setOnTouchListener(new a());
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e
    /* renamed from: e */
    public void mo65842e(View convertView, C16986e.f viewHolder) {
        super.mo65842e(convertView, viewHolder);
    }
}
