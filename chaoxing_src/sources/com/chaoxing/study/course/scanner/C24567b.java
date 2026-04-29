package com.chaoxing.study.course.scanner;

import androidx.annotation.NonNull;
import com.chaoxing.study.course.scanner.activity.ActivityQuestion;
import ps.C39131a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.course.scanner.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24567b {

    /* renamed from: a */
    public final OptionScan f93534a;

    /* renamed from: a */
    public InterfaceC24565a m100476a() {
        Question questionM100435d = this.f93534a.m100435d();
        if (questionM100435d instanceof ActivityQuestion) {
            return new C39131a((ActivityQuestion) questionM100435d);
        }
        return null;
    }

    public C24567b(@NonNull OptionScan optionScan) {
        this.f93534a = optionScan;
    }
}
