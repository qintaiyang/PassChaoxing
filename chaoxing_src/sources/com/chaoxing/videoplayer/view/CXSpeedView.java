package com.chaoxing.videoplayer.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.SpeedItem;
import com.chaoxing.videoplayer.view.SpeedAdapter;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CXSpeedView extends RelativeLayout {

    /* renamed from: a */
    public RecyclerView f95380a;

    /* renamed from: b */
    public List<SpeedItem> f95381b;

    /* renamed from: c */
    public SpeedAdapter f95382c;

    /* renamed from: d */
    public InterfaceC25016b f95383d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.CXSpeedView$a */
    public class C25015a implements SpeedAdapter.InterfaceC25037b {
        public C25015a() {
        }

        @Override // com.chaoxing.videoplayer.view.SpeedAdapter.InterfaceC25037b
        /* renamed from: a */
        public void mo102608a(int position, SpeedItem speedItem) {
            if (speedItem == null) {
                return;
            }
            speedItem.getSpeed();
            if (CXSpeedView.this.f95383d != null) {
                CXSpeedView.this.f95383d.mo102535a(speedItem);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.CXSpeedView$b */
    public interface InterfaceC25016b {
        /* renamed from: a */
        void mo102535a(SpeedItem speed);
    }

    public CXSpeedView(Context context) throws Resources.NotFoundException, NumberFormatException {
        super(context);
        this.f95381b = new ArrayList();
        m102607c(context);
    }

    /* renamed from: c */
    public void m102607c(Context context) throws Resources.NotFoundException, NumberFormatException {
        View.inflate(context, C24946R.layout.view_video_speed, this);
        RecyclerView recyclerView = (RecyclerView) findViewById(C24946R.id.rvSpeed);
        this.f95380a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        m102606b();
        SpeedAdapter speedAdapter = new SpeedAdapter(context, this.f95381b);
        this.f95382c = speedAdapter;
        speedAdapter.m102661r(new C25015a());
        this.f95380a.setAdapter(this.f95382c);
    }

    public int getLastSpeedPosition() {
        return this.f95382c.m102660q();
    }

    public void setSelectedPosition(int position) {
        this.f95382c.m102662s(position);
    }

    public void setSpeedList(List<SpeedItem> speedItems) {
        this.f95381b.clear();
        if (speedItems != null && !speedItems.isEmpty()) {
            this.f95381b.addAll(speedItems);
        }
        this.f95382c.notifyDataSetChanged();
    }

    public void setSpeedListener(InterfaceC25016b speedListener) {
        this.f95383d = speedListener;
    }

    /* renamed from: b */
    public final void m102606b() throws Resources.NotFoundException, NumberFormatException {
        String[] stringArray = getResources().getStringArray(C24946R.array.video_speed_float);
        String[] stringArray2 = getResources().getStringArray(C24946R.array.video_speed_string);
        if (stringArray != null && stringArray2 != null && stringArray.length == stringArray2.length) {
            for (int i11 = 0; i11 < stringArray.length; i11++) {
                this.f95381b.add(new SpeedItem(stringArray2[i11], Float.parseFloat(stringArray[i11])));
            }
        }
    }

    public CXSpeedView(Context context, AttributeSet attrs) throws Resources.NotFoundException, NumberFormatException {
        super(context, attrs);
        this.f95381b = new ArrayList();
        m102607c(context);
    }

    public CXSpeedView(Context context, AttributeSet attrs, int defStyleAttr) throws Resources.NotFoundException, NumberFormatException {
        super(context, attrs, defStyleAttr);
        this.f95381b = new ArrayList();
        m102607c(context);
    }
}
