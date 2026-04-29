package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.SeekBar;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.reader.C23502R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.pdz.widget.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23861c extends AbstractC23859a implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: b */
    public SeekBar f89477b;

    /* renamed from: c */
    public a f89478c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.c$a */
    public interface a {
        /* renamed from: a */
        void mo96424a(int value);
    }

    @Override // com.chaoxing.reader.pdz.widget.AbstractC23859a
    /* renamed from: b */
    public void mo96755b() {
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setAnimationStyle(C23502R.style.lib_reader_pdz_popupwindow_bottom_anim);
    }

    @Override // com.chaoxing.reader.pdz.widget.AbstractC23859a
    /* renamed from: a */
    public int mo96754a() {
        return C23502R.layout.lib_reader_pdz_popup_read_light;
    }

    @Override // com.chaoxing.reader.pdz.widget.AbstractC23859a
    /* renamed from: c */
    public void mo96756c() {
        this.f89477b.setOnSeekBarChangeListener(this);
    }

    @Override // com.chaoxing.reader.pdz.widget.AbstractC23859a
    /* renamed from: d */
    public void mo96757d(View root) {
        SeekBar seekBar = (SeekBar) root.findViewById(C23502R.id.sb_setting_light);
        this.f89477b = seekBar;
        seekBar.setMax(255);
        this.f89477b.setProgress(50);
    }

    /* renamed from: e */
    public void m96764e(int progress) {
        this.f89477b.setProgress(Math.min(progress, 255));
    }

    /* renamed from: f */
    public void m96765f(a onLightChangeListener) {
        this.f89478c = onLightChangeListener;
    }

    /* renamed from: g */
    public void m96766g() {
        Context context = this.f89469a;
        if (context instanceof AppCompatActivity) {
            super.showAtLocation(((AppCompatActivity) context).getWindow().getDecorView(), 80, 0, 0);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        a aVar;
        if (!fromUser || (aVar = this.f89478c) == null) {
            return;
        }
        aVar.mo96424a(progress);
    }

    public C23861c(Context context) {
        super(context);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
