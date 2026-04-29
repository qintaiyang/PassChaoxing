package com.fanzhou.scholarship.p293ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26112r;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SearchChannelActivity extends AbstractSearchChannelActivity {
    @Override // com.fanzhou.scholarship.p293ui.AbstractSearchChannelActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        JniLib.m107279cV(SearchChannelActivity.class, this, bundle, Integer.valueOf(InterfaceC32369r.f125186a1));
    }

    @Override // com.fanzhou.scholarship.p293ui.AbstractSearchChannelActivity
    /* renamed from: T4 */
    public String mo44068T4() {
        int i11 = this.f99048g;
        return getString(i11 == AbstractSearchChannelActivity.f99028j ? C25727R.string.please_input_chapter_keyword : i11 == AbstractSearchChannelActivity.f99027i ? C25727R.string.please_input_book_keyword : i11 == AbstractSearchChannelActivity.f99029k ? C25727R.string.please_input_journal_keyword : i11 == AbstractSearchChannelActivity.f99031m ? C25727R.string.please_input_video_keyword : i11 == AbstractSearchChannelActivity.f99032n ? C25727R.string.please_input_thesis_keyword : 0);
    }

    @Override // com.fanzhou.scholarship.p293ui.AbstractSearchChannelActivity, com.fanzhou.scholarship.p293ui.InterfaceC26015f
    /* renamed from: d */
    public void mo44069d(String keyWord) {
        super.mo44069d(keyWord);
        int i11 = this.f99048g;
        if (i11 == AbstractSearchChannelActivity.f99028j) {
            m105796c5(new Intent(this, (Class<?>) SearchChapterActivity.class), keyWord, this.f99048g);
            C26112r.m106782s0(this);
            return;
        }
        if (i11 == AbstractSearchChannelActivity.f99027i) {
            m105796c5(new Intent(this, (Class<?>) SearchBookActivity.class), keyWord, this.f99048g);
            C26112r.m106780r0(this);
            return;
        }
        if (i11 == AbstractSearchChannelActivity.f99029k) {
            Intent intent = new Intent(this, (Class<?>) SearchJournalActivity.class);
            intent.putExtra("type", 0);
            m105796c5(intent, keyWord, this.f99048g);
            C26112r.m106786u0(this);
            return;
        }
        if (i11 == AbstractSearchChannelActivity.f99032n) {
            m105796c5(new Intent(this, (Class<?>) SearchThesisActivity.class), keyWord, this.f99048g);
            C26112r.m106784t0(this);
        } else if (i11 == AbstractSearchChannelActivity.f99031m) {
            m105796c5(new Intent(this, (Class<?>) SearchVideoActivity.class), keyWord, this.f99048g);
            C26112r.m106792x0(this);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.fanzhou.scholarship.p293ui.AbstractSearchChannelActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
