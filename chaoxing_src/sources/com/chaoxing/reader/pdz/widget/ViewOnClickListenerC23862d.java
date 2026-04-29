package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.reader.C23502R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p929rq.C39599g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.reader.pdz.widget.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ViewOnClickListenerC23862d extends AbstractC23859a implements SeekBar.OnSeekBarChangeListener, View.OnClickListener {

    /* renamed from: b */
    public SeekBar f89479b;

    /* renamed from: c */
    public Button f89480c;

    /* renamed from: d */
    public C39599g f89481d;

    /* renamed from: e */
    public a f89482e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.d$a */
    public interface a {
        /* renamed from: a */
        boolean mo96425a(int progress, boolean gotoPage);

        /* renamed from: b */
        void mo96426b();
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
        return C23502R.layout.lib_reader_pdz_popup_read_progress;
    }

    @Override // com.chaoxing.reader.pdz.widget.AbstractC23859a
    /* renamed from: c */
    public void mo96756c() {
        this.f89480c.setOnClickListener(this);
        this.f89479b.setOnSeekBarChangeListener(this);
    }

    @Override // com.chaoxing.reader.pdz.widget.AbstractC23859a
    /* renamed from: d */
    public void mo96757d(View root) {
        this.f89479b = (SeekBar) root.findViewById(C23502R.id.sb_setting_read_progress);
        this.f89480c = (Button) root.findViewById(C23502R.id.btn_goto_page);
    }

    /* renamed from: e */
    public void m96767e(C39599g bookStorage) {
        this.f89481d = bookStorage;
        this.f89479b.setMax(bookStorage.m160733o() - bookStorage.m160737s());
        int iM160673f = this.f89481d.m160726h().m160673f();
        if (this.f89481d.m160726h().m160674g() != 6) {
            iM160673f = 1;
        }
        this.f89479b.setProgress(iM160673f);
        this.f89480c.setText(String.format("%d/%d", Integer.valueOf(iM160673f), Integer.valueOf(bookStorage.m160733o())));
    }

    /* renamed from: f */
    public void m96768f(a onReadProgressActionListener) {
        this.f89482e = onReadProgressActionListener;
    }

    /* renamed from: g */
    public void m96769g() {
        Context context = this.f89469a;
        if (context instanceof AppCompatActivity) {
            super.showAtLocation(((AppCompatActivity) context).getWindow().getDecorView(), 80, 0, 0);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        if (fromUser) {
            this.f89480c.setText(String.format("%d/%d", Integer.valueOf(progress + this.f89481d.m160737s()), Integer.valueOf(this.f89481d.m160733o())));
            a aVar = this.f89482e;
            if (aVar != null) {
                aVar.mo96425a(seekBar.getProgress(), false);
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        a aVar = this.f89482e;
        if (aVar == null || aVar.mo96425a(seekBar.getProgress(), true)) {
            return;
        }
        m96767e(this.f89481d);
    }

    public ViewOnClickListenerC23862d(Context context) {
        super(context);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        a aVar;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C23502R.id.btn_goto_page && (aVar = this.f89482e) != null) {
            aVar.mo96426b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }
}
