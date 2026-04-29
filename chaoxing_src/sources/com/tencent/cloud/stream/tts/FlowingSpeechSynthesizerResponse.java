package com.tencent.cloud.stream.tts;

import com.rongkecloud.chat.p437db.table.ChatRequests;
import p1101xw.InterfaceC41491c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FlowingSpeechSynthesizerResponse {

    @InterfaceC41491c("code")
    private Integer code;

    @InterfaceC41491c("final")
    private Integer end;

    @InterfaceC41491c("message")
    private String message;

    @InterfaceC41491c("message_id")
    private String messageId;

    @InterfaceC41491c("ready")
    private Integer ready;

    @InterfaceC41491c(ChatRequests.REQUEST_ID)
    private String requestId;

    @InterfaceC41491c("result")
    private SpeechSynthesizerResult result;

    @InterfaceC41491c("session_id")
    private String sessionId;

    public Integer getCode() {
        return this.code;
    }

    public Integer getEnd() {
        return this.end;
    }

    public String getMessage() {
        return this.message;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public Integer getReady() {
        return this.ready;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public SpeechSynthesizerResult getResult() {
        return this.result;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public void setEnd(Integer end) {
        this.end = end;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public void setReady(Integer ready) {
        this.ready = ready;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public void setResult(SpeechSynthesizerResult result) {
        this.result = result;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
}
