package com.chaoxing.aicore.persistent.message.model;

import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import java.util.List;
import java.util.UUID;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAssistMessage extends AbstractC40454m {

    /* renamed from: I */
    public AType f17081I;

    /* renamed from: J */
    public List<AiRelationQuestion> f17082J;

    /* renamed from: K */
    public AiAnswerWaitMessage.WaitMode f17083K;

    /* renamed from: L */
    public int f17084L;

    /* renamed from: M */
    public MessageImageInfo f17085M;

    /* renamed from: N */
    public String f17086N;

    /* renamed from: O */
    public String f17087O;

    /* renamed from: P */
    public String f17088P;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AType {
        wake_up,
        rel_question,
        wait,
        image_info,
        summery
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return false;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: M */
    public boolean mo19405M() {
        return false;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        return null;
    }

    /* renamed from: A0 */
    public static AiAssistMessage m19411A0(String msgId) {
        AiAssistMessage aiAssistMessage = new AiAssistMessage();
        aiAssistMessage.m164458Y(msgId);
        aiAssistMessage.m19425K0(AType.wait);
        return aiAssistMessage;
    }

    /* renamed from: B0 */
    public static AiAssistMessage m19412B0() {
        AiAssistMessage aiAssistMessage = new AiAssistMessage();
        aiAssistMessage.m164458Y(UUID.randomUUID().toString());
        aiAssistMessage.m19425K0(AType.wake_up);
        return aiAssistMessage;
    }

    /* renamed from: w0 */
    public static AiAssistMessage m19413w0(String msgId, MessageImageInfo imageInfo) {
        AiAssistMessage aiAssistMessage = new AiAssistMessage();
        aiAssistMessage.m164458Y(msgId);
        aiAssistMessage.m19425K0(AType.image_info);
        aiAssistMessage.m19428N0(imageInfo);
        return aiAssistMessage;
    }

    /* renamed from: x0 */
    public static AiAssistMessage m19414x0(String msgId, List<AiRelationQuestion> dataList) {
        AiAssistMessage aiAssistMessage = new AiAssistMessage();
        aiAssistMessage.m164458Y(msgId);
        aiAssistMessage.m19425K0(AType.rel_question);
        aiAssistMessage.m19429O0(dataList);
        return aiAssistMessage;
    }

    /* renamed from: y0 */
    public static AiAssistMessage m19415y0(String msgId, boolean showLoading) {
        AiAssistMessage aiAssistMessage = new AiAssistMessage();
        aiAssistMessage.m164458Y(msgId);
        aiAssistMessage.m19425K0(AType.rel_question);
        aiAssistMessage.m164469e0(showLoading);
        return aiAssistMessage;
    }

    /* renamed from: z0 */
    public static AiAssistMessage m19416z0(String msgId, String uri, String summery, String from) {
        AiAssistMessage aiAssistMessage = new AiAssistMessage();
        aiAssistMessage.m164458Y(msgId);
        aiAssistMessage.m19425K0(AType.summery);
        aiAssistMessage.m19426L0(summery);
        aiAssistMessage.m19430P0(uri);
        aiAssistMessage.m19427M0(from);
        return aiAssistMessage;
    }

    /* renamed from: C0 */
    public AType m19417C0() {
        return this.f17081I;
    }

    /* renamed from: D0 */
    public String m19418D0() {
        return this.f17086N;
    }

    /* renamed from: E0 */
    public String m19419E0() {
        return this.f17087O;
    }

    /* renamed from: F0 */
    public MessageImageInfo m19420F0() {
        return this.f17085M;
    }

    /* renamed from: G0 */
    public List<AiRelationQuestion> m19421G0() {
        return this.f17082J;
    }

    /* renamed from: H0 */
    public String m19422H0() {
        return this.f17088P;
    }

    /* renamed from: I0 */
    public AiAnswerWaitMessage.WaitMode m19423I0() {
        return this.f17083K;
    }

    /* renamed from: J0 */
    public int m19424J0() {
        return this.f17084L;
    }

    /* renamed from: K0 */
    public void m19425K0(AType aType) {
        this.f17081I = aType;
    }

    /* renamed from: L0 */
    public void m19426L0(String content) {
        this.f17086N = content;
    }

    /* renamed from: M0 */
    public void m19427M0(String from) {
        this.f17087O = from;
    }

    /* renamed from: N0 */
    public void m19428N0(MessageImageInfo imageInfo) {
        this.f17085M = imageInfo;
    }

    /* renamed from: O0 */
    public void m19429O0(List<AiRelationQuestion> relQuestions) {
        this.f17082J = relQuestions;
    }

    /* renamed from: P0 */
    public void m19430P0(String uri) {
        this.f17088P = uri;
    }

    /* renamed from: Q0 */
    public void m19431Q0(AiAnswerWaitMessage.WaitMode waitMode) {
        this.f17083K = waitMode;
    }

    /* renamed from: R0 */
    public void m19432R0(int waitStep) {
        this.f17084L = waitStep;
    }
}
