package com.chaoxing.libhtmleditor.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.record.view.RecordWaveView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RecordBarView extends LinearLayout {

    /* renamed from: g */
    public static final int f26315g = 1000;

    /* renamed from: h */
    public static final int f26316h = 1001;

    /* renamed from: a */
    public TextView f26317a;

    /* renamed from: b */
    public TextView f26318b;

    /* renamed from: c */
    public TextView f26319c;

    /* renamed from: d */
    public TextView f26320d;

    /* renamed from: e */
    public RecordWaveView f26321e;

    /* renamed from: f */
    public TextView f26322f;

    public RecordBarView(Context context) {
        this(context, null);
    }

    public RecordBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m30951a();
    }

    /* renamed from: b */
    public void m30952b() {
        this.f26322f.setVisibility(8);
        this.f26317a.setVisibility(8);
        this.f26318b.setText(this.f26317a.getText());
        this.f26318b.setVisibility(0);
    }

    public void setRecordStatus(int i11) {
        this.f26322f.setVisibility(0);
        this.f26317a.setVisibility(0);
        this.f26318b.setVisibility(8);
        if (i11 == 1000) {
            this.f26322f.setText("停止识别");
            this.f26322f.setTextColor(-50384);
        } else {
            this.f26322f.setText("识别");
            this.f26322f.setTextColor(-16737793);
        }
    }

    /* renamed from: a */
    public final void m30951a() {
        LayoutInflater.from(getContext()).inflate(C7662R.layout.view_record_bar, this);
        setOrientation(0);
        this.f26317a = (TextView) findViewById(C7662R.id.tv_time);
        this.f26318b = (TextView) findViewById(C7662R.id.tv_time2);
        this.f26319c = (TextView) findViewById(C7662R.id.tv_notice);
        this.f26320d = (TextView) findViewById(C7662R.id.tv_end);
        this.f26321e = (RecordWaveView) findViewById(C7662R.id.v_recording);
        this.f26322f = (TextView) findViewById(C7662R.id.tv_recognize);
    }
}
