package com.chaoxing.mobile.contentcenter.p222ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.contentcenter.audio.p220ui.AudioSearchResultActivity;
import com.chaoxing.mobile.contentcenter.newspaper.p221ui.NPCommonListFragmentActivity;
import com.chaoxing.mobile.contentcenter.newspaper.p221ui.NPExpandableListFragmentActivity;
import com.coremedia.iso.boxes.TrackReferenceTypeBox;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.OpdsLibraryInfo;
import com.fanzhou.bookstore.p292ui.SearchOpdsResultActivity;
import com.fanzhou.scholarship.p293ui.AbstractSearchChannelActivity;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import p1000uv.C40578f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ContentSearchActivity extends AbstractSearchChannelActivity {
    @Override // com.fanzhou.scholarship.p293ui.AbstractSearchChannelActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(ContentSearchActivity.class, this, savedInstanceState, 26);
    }

    /* renamed from: e5 */
    public final void m44070e5(String encodeKeyword) {
        Intent intent = new Intent(this, (Class<?>) AudioSearchResultActivity.class);
        intent.putExtra("keyWord", encodeKeyword);
        m105795b5(intent, C8510b0.f27905X0);
    }

    /* renamed from: g5 */
    public final void m44072g5(String encodeKeyword, String searchPath) {
        Intent intent = new Intent(this, (Class<?>) NPCommonListFragmentActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("keyWord", encodeKeyword);
        bundle.putBoolean("isSearch", true);
        intent.putExtra(NPExpandableListFragmentActivity.f39116g, bundle);
        m105795b5(intent, searchPath);
    }

    @Override // com.fanzhou.scholarship.p293ui.AbstractSearchChannelActivity
    /* renamed from: T4 */
    public String mo44068T4() {
        String stringExtra = getIntent().getStringExtra(TrackReferenceTypeBox.TYPE1);
        if (stringExtra != null) {
            return stringExtra;
        }
        int i11 = C25727R.string.please_input_book_keyword;
        int i12 = this.f99048g;
        if (i12 == 8) {
            i11 = C8207R.string.please_input_rss_newspaper_name;
        } else if (i12 == 9) {
            i11 = C8207R.string.please_input_audio_keywords;
        } else if (i12 == 7) {
            i11 = C25727R.string.opds_search_hint;
        }
        return getString(i11);
    }

    @Override // com.fanzhou.scholarship.p293ui.AbstractSearchChannelActivity, com.fanzhou.scholarship.p293ui.InterfaceC26015f
    /* renamed from: d */
    public void mo44069d(String keyWord) throws UnsupportedEncodingException {
        String strEncode;
        super.mo44069d(keyWord);
        if (getIntent().getBooleanExtra("isSearchOut", false)) {
            m105794a5(true);
            return;
        }
        try {
            strEncode = URLEncoder.encode(keyWord, "utf-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            strEncode = null;
        }
        int i11 = this.f99048g;
        if (i11 == 8) {
            m44072g5(strEncode, C8510b0.f27907Z);
        } else if (i11 == 7) {
            m44071f5(strEncode);
        } else if (i11 == 9) {
            m44070e5(strEncode);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f5 */
    public final void m44071f5(String keyWord) {
        OpdsLibraryInfo opdsLibraryInfo = (OpdsLibraryInfo) getIntent().getParcelableExtra("lib");
        String searchUrl = opdsLibraryInfo.getSearchUrl();
        if (C40578f.m165114b(opdsLibraryInfo) > 0) {
            Intent intent = new Intent(this, (Class<?>) SearchOpdsResultActivity.class);
            intent.putExtra("channel", this.f99048g);
            intent.putExtra("lib", opdsLibraryInfo);
            intent.putExtra("keyWord", keyWord);
            m105795b5(intent, searchUrl);
            return;
        }
        String str = String.format(searchUrl, keyWord);
        Intent intent2 = new Intent();
        intent2.putExtra("searchPath", str);
        setResult(-1, intent2);
        finish();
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
