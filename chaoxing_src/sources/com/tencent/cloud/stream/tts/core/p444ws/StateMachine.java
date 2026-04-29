package com.tencent.cloud.stream.tts.core.p444ws;

import android.util.Log;
import com.tencent.cloud.stream.tts.core.exception.SynthesizerException;
import com.tencent.cloud.stream.tts.core.exception.SynthesizerExceptionType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class StateMachine {
    public static final String TAG = "StateMachine";
    protected State state = State.STATE_INIT;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'STATE_FAIL' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class State {
        private static final /* synthetic */ State[] $VALUES;
        public static final State STATE_CLOSED;
        public static final State STATE_COMPLETE;
        public static final State STATE_FAIL;
        public static final State STATE_INIT;
        public static final State STATE_SEND;
        public static final State STATE_START;
        public static final State STATE_STOP_SENT;
        int value;

        public abstract void checkSend() throws Exception;

        public abstract void checkStart() throws Exception;

        public abstract void checkStop() throws Exception;

        public abstract State closed();

        public abstract State complete();

        public abstract State fail();

        public abstract State init();

        public abstract State send();

        public abstract State start();

        public abstract State stopSend() throws Exception;

        static {
            int i11 = 0;
            State state = new State("STATE_FAIL", i11, -1) { // from class: com.tencent.cloud.stream.tts.core.ws.StateMachine.State.1
                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkSend() throws SynthesizerException {
                    throw new SynthesizerException(SynthesizerExceptionType.INCORRECT_STATE, "can't send,current state is " + this);
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkStart() throws SynthesizerException {
                    throw new SynthesizerException(SynthesizerExceptionType.INCORRECT_STATE, "can't start,current state is " + this);
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkStop() throws SynthesizerException {
                    throw new SynthesizerException(SynthesizerExceptionType.INCORRECT_STATE, "can't stop,current state is " + this);
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State closed() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State complete() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State fail() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State init() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State send() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State start() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State stopSend() {
                    return this;
                }
            };
            STATE_FAIL = state;
            int i12 = 1;
            State state2 = new State("STATE_INIT", i12, i11) { // from class: com.tencent.cloud.stream.tts.core.ws.StateMachine.State.2
                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkSend() throws Exception {
                    throw new SynthesizerException(SynthesizerExceptionType.INCORRECT_STATE, "can't send,current state is " + this);
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkStop() throws Exception {
                    throw new SynthesizerException(SynthesizerExceptionType.INCORRECT_STATE, "can't stop,current state is " + this);
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State start() {
                    return State.STATE_START;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkStart() {
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State closed() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State complete() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State fail() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State init() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State send() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State stopSend() {
                    return this;
                }
            };
            STATE_INIT = state2;
            int i13 = 2;
            State state3 = new State("STATE_START", i13, i12) { // from class: com.tencent.cloud.stream.tts.core.ws.StateMachine.State.3
                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkStart() throws Exception {
                    throw new SynthesizerException(SynthesizerExceptionType.INCORRECT_STATE, "can't start,current state is " + this);
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkStop() throws Exception {
                    throw new SynthesizerException(SynthesizerExceptionType.INCORRECT_STATE, "can't stop,current state is " + this);
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State closed() {
                    return State.STATE_CLOSED;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State complete() {
                    return State.STATE_COMPLETE;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State fail() {
                    return State.STATE_FAIL;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State send() {
                    return State.STATE_SEND;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State stopSend() {
                    return State.STATE_STOP_SENT;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkSend() {
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State init() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State start() {
                    return this;
                }
            };
            STATE_START = state3;
            int i14 = 3;
            State state4 = new State("STATE_SEND", i14, i13) { // from class: com.tencent.cloud.stream.tts.core.ws.StateMachine.State.4
                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkStart() throws Exception {
                    throw new SynthesizerException(SynthesizerExceptionType.INCORRECT_STATE, "can't start,current state is " + this);
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State closed() {
                    return State.STATE_CLOSED;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State complete() {
                    return State.STATE_COMPLETE;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State fail() {
                    return State.STATE_FAIL;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State stopSend() {
                    return State.STATE_STOP_SENT;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkSend() {
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkStop() {
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State init() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State send() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State start() {
                    return this;
                }
            };
            STATE_SEND = state4;
            int i15 = 4;
            State state5 = new State("STATE_STOP_SENT", i15, i14) { // from class: com.tencent.cloud.stream.tts.core.ws.StateMachine.State.5
                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkSend() throws Exception {
                    throw new SynthesizerException(SynthesizerExceptionType.INCORRECT_STATE, "can't send,current state is " + this);
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkStart() throws Exception {
                    throw new SynthesizerException(SynthesizerExceptionType.INCORRECT_STATE, "can't start,current state is " + this);
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State closed() {
                    return State.STATE_CLOSED;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State complete() {
                    return State.STATE_COMPLETE;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State fail() {
                    return State.STATE_FAIL;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State stopSend() {
                    return State.STATE_STOP_SENT;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkStop() {
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State init() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State send() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State start() {
                    return this;
                }
            };
            STATE_STOP_SENT = state5;
            State state6 = new State("STATE_COMPLETE", 5, i15) { // from class: com.tencent.cloud.stream.tts.core.ws.StateMachine.State.6
                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkSend() {
                    Log.w(StateMachine.TAG, "task is completed before sending binary");
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkStop() {
                    Log.w(StateMachine.TAG, "task is completed before sending stop command");
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State closed() {
                    return State.STATE_CLOSED;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State fail() {
                    return State.STATE_FAIL;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkStart() {
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State complete() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State init() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State send() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State start() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State stopSend() {
                    return this;
                }
            };
            STATE_COMPLETE = state6;
            int i16 = 6;
            State state7 = new State("STATE_CLOSED", i16, i16) { // from class: com.tencent.cloud.stream.tts.core.ws.StateMachine.State.7
                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkSend() throws Exception {
                    throw new SynthesizerException(SynthesizerExceptionType.INCORRECT_STATE, "can't send,current state is " + this);
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkStart() throws Exception {
                    throw new SynthesizerException(SynthesizerExceptionType.INCORRECT_STATE, "can't start,current state is " + this);
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public void checkStop() throws Exception {
                    throw new SynthesizerException(SynthesizerExceptionType.INCORRECT_STATE, "can't stop,current state is " + this);
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State closed() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State complete() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State fail() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State init() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State send() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State start() {
                    return this;
                }

                @Override // com.tencent.cloud.stream.tts.core.ws.StateMachine.State
                public State stopSend() {
                    return this;
                }
            };
            STATE_CLOSED = state7;
            $VALUES = new State[]{state, state2, state3, state4, state5, state6, state7};
        }

        private State(String $enum$name, int $enum$ordinal, int value) {
            this.value = value;
        }

        public static State valueOf(String name) {
            return (State) Enum.valueOf(State.class, name);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public State getState() {
        return this.state;
    }
}
