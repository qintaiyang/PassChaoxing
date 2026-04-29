package org.jsoup.parser;

import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;
import kotlin.text.C36700v0;
import org.jsoup.parser.Token;
import p563f2.C32947a;
import p584ft.C33144d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
enum TokeniserState {
    Data { // from class: org.jsoup.parser.TokeniserState.1
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cCurrent = characterReader.current();
            if (cCurrent != 0) {
                if (cCurrent != '&') {
                    if (cCurrent != '<') {
                        if (cCurrent != 65535) {
                            tokeniser.emit(characterReader.consumeData());
                            return;
                        } else {
                            tokeniser.emit(new Token.EOF());
                            return;
                        }
                    }
                    tokeniser.advanceTransition(TokeniserState.TagOpen);
                    return;
                }
                tokeniser.advanceTransition(TokeniserState.CharacterReferenceInData);
                return;
            }
            tokeniser.error(this);
            tokeniser.emit(characterReader.consume());
        }
    },
    CharacterReferenceInData { // from class: org.jsoup.parser.TokeniserState.2
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.readCharRef(tokeniser, TokeniserState.Data);
        }
    },
    Rcdata { // from class: org.jsoup.parser.TokeniserState.3
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cCurrent = characterReader.current();
            if (cCurrent != 0) {
                if (cCurrent != '&') {
                    if (cCurrent != '<') {
                        if (cCurrent != 65535) {
                            tokeniser.emit(characterReader.consumeData());
                            return;
                        } else {
                            tokeniser.emit(new Token.EOF());
                            return;
                        }
                    }
                    tokeniser.advanceTransition(TokeniserState.RcdataLessthanSign);
                    return;
                }
                tokeniser.advanceTransition(TokeniserState.CharacterReferenceInRcdata);
                return;
            }
            tokeniser.error(this);
            characterReader.advance();
            tokeniser.emit((char) 65533);
        }
    },
    CharacterReferenceInRcdata { // from class: org.jsoup.parser.TokeniserState.4
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.readCharRef(tokeniser, TokeniserState.Rcdata);
        }
    },
    Rawtext { // from class: org.jsoup.parser.TokeniserState.5
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            TokeniserState.readRawData(tokeniser, characterReader, this, TokeniserState.RawtextLessthanSign);
        }
    },
    ScriptData { // from class: org.jsoup.parser.TokeniserState.6
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            TokeniserState.readRawData(tokeniser, characterReader, this, TokeniserState.ScriptDataLessthanSign);
        }
    },
    PLAINTEXT { // from class: org.jsoup.parser.TokeniserState.7
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cCurrent = characterReader.current();
            if (cCurrent != 0) {
                if (cCurrent != 65535) {
                    tokeniser.emit(characterReader.consumeTo((char) 0));
                    return;
                } else {
                    tokeniser.emit(new Token.EOF());
                    return;
                }
            }
            tokeniser.error(this);
            characterReader.advance();
            tokeniser.emit((char) 65533);
        }
    },
    TagOpen { // from class: org.jsoup.parser.TokeniserState.8
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cCurrent = characterReader.current();
            if (cCurrent != '!') {
                if (cCurrent != '/') {
                    if (cCurrent != '?') {
                        if (characterReader.matchesAsciiAlpha()) {
                            tokeniser.createTagPending(true);
                            tokeniser.transition(TokeniserState.TagName);
                            return;
                        } else {
                            tokeniser.error(this);
                            tokeniser.emit(C36700v0.f136561e);
                            tokeniser.transition(TokeniserState.Data);
                            return;
                        }
                    }
                    tokeniser.createBogusCommentPending();
                    tokeniser.transition(TokeniserState.BogusComment);
                    return;
                }
                tokeniser.advanceTransition(TokeniserState.EndTagOpen);
                return;
            }
            tokeniser.advanceTransition(TokeniserState.MarkupDeclarationOpen);
        }
    },
    EndTagOpen { // from class: org.jsoup.parser.TokeniserState.9
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.isEmpty()) {
                tokeniser.eofError(this);
                tokeniser.emit("</");
                tokeniser.transition(TokeniserState.Data);
            } else if (characterReader.matchesAsciiAlpha()) {
                tokeniser.createTagPending(false);
                tokeniser.transition(TokeniserState.TagName);
            } else if (characterReader.matches(C36700v0.f136562f)) {
                tokeniser.error(this);
                tokeniser.advanceTransition(TokeniserState.Data);
            } else {
                tokeniser.error(this);
                tokeniser.createBogusCommentPending();
                tokeniser.commentPending.append('/');
                tokeniser.transition(TokeniserState.BogusComment);
            }
        }
    },
    TagName { // from class: org.jsoup.parser.TokeniserState.10
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            tokeniser.tagPending.appendTagName(characterReader.consumeTagName());
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != ' ') {
                    if (cConsume != '/') {
                        if (cConsume != '<') {
                            if (cConsume != '>') {
                                if (cConsume != 65535) {
                                    if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r') {
                                        tokeniser.tagPending.appendTagName(cConsume);
                                        return;
                                    }
                                } else {
                                    tokeniser.eofError(this);
                                    tokeniser.transition(TokeniserState.Data);
                                    return;
                                }
                            }
                        } else {
                            characterReader.unconsume();
                            tokeniser.error(this);
                        }
                        tokeniser.emitTagPending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                    tokeniser.transition(TokeniserState.SelfClosingStartTag);
                    return;
                }
                tokeniser.transition(TokeniserState.BeforeAttributeName);
                return;
            }
            tokeniser.tagPending.appendTagName(TokeniserState.replacementStr);
        }
    },
    RcdataLessthanSign { // from class: org.jsoup.parser.TokeniserState.11
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matches('/')) {
                tokeniser.createTempBuffer();
                tokeniser.advanceTransition(TokeniserState.RCDATAEndTagOpen);
            } else if (!characterReader.readFully() || !characterReader.matchesAsciiAlpha() || tokeniser.appropriateEndTagName() == null || characterReader.containsIgnoreCase(tokeniser.appropriateEndTagSeq())) {
                tokeniser.emit("<");
                tokeniser.transition(TokeniserState.Rcdata);
            } else {
                tokeniser.tagPending = tokeniser.createTagPending(false).name(tokeniser.appropriateEndTagName());
                tokeniser.emitTagPending();
                tokeniser.transition(TokeniserState.TagOpen);
            }
        }
    },
    RCDATAEndTagOpen { // from class: org.jsoup.parser.TokeniserState.12
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matchesAsciiAlpha()) {
                tokeniser.createTagPending(false);
                tokeniser.tagPending.appendTagName(characterReader.current());
                tokeniser.dataBuffer.append(characterReader.current());
                tokeniser.advanceTransition(TokeniserState.RCDATAEndTagName);
                return;
            }
            tokeniser.emit("</");
            tokeniser.transition(TokeniserState.Rcdata);
        }
    },
    RCDATAEndTagName { // from class: org.jsoup.parser.TokeniserState.13
        private void anythingElse(Tokeniser tokeniser, CharacterReader characterReader) {
            tokeniser.emit("</");
            tokeniser.emit(tokeniser.dataBuffer);
            characterReader.unconsume();
            tokeniser.transition(TokeniserState.Rcdata);
        }

        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            if (characterReader.matchesAsciiAlpha()) {
                String strConsumeLetterSequence = characterReader.consumeLetterSequence();
                tokeniser.tagPending.appendTagName(strConsumeLetterSequence);
                tokeniser.dataBuffer.append(strConsumeLetterSequence);
                return;
            }
            char cConsume = characterReader.consume();
            if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r' && cConsume != ' ') {
                if (cConsume != '/') {
                    if (cConsume != '>') {
                        anythingElse(tokeniser, characterReader);
                        return;
                    } else if (tokeniser.isAppropriateEndTagToken()) {
                        tokeniser.emitTagPending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    } else {
                        anythingElse(tokeniser, characterReader);
                        return;
                    }
                }
                if (tokeniser.isAppropriateEndTagToken()) {
                    tokeniser.transition(TokeniserState.SelfClosingStartTag);
                    return;
                } else {
                    anythingElse(tokeniser, characterReader);
                    return;
                }
            }
            if (tokeniser.isAppropriateEndTagToken()) {
                tokeniser.transition(TokeniserState.BeforeAttributeName);
            } else {
                anythingElse(tokeniser, characterReader);
            }
        }
    },
    RawtextLessthanSign { // from class: org.jsoup.parser.TokeniserState.14
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matches('/')) {
                tokeniser.createTempBuffer();
                tokeniser.advanceTransition(TokeniserState.RawtextEndTagOpen);
            } else {
                tokeniser.emit(C36700v0.f136561e);
                tokeniser.transition(TokeniserState.Rawtext);
            }
        }
    },
    RawtextEndTagOpen { // from class: org.jsoup.parser.TokeniserState.15
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.readEndTag(tokeniser, characterReader, TokeniserState.RawtextEndTagName, TokeniserState.Rawtext);
        }
    },
    RawtextEndTagName { // from class: org.jsoup.parser.TokeniserState.16
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            TokeniserState.handleDataEndTag(tokeniser, characterReader, TokeniserState.Rawtext);
        }
    },
    ScriptDataLessthanSign { // from class: org.jsoup.parser.TokeniserState.17
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != '!') {
                if (cConsume != '/') {
                    if (cConsume != 65535) {
                        tokeniser.emit("<");
                        characterReader.unconsume();
                        tokeniser.transition(TokeniserState.ScriptData);
                        return;
                    } else {
                        tokeniser.emit("<");
                        tokeniser.eofError(this);
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                }
                tokeniser.createTempBuffer();
                tokeniser.transition(TokeniserState.ScriptDataEndTagOpen);
                return;
            }
            tokeniser.emit("<!");
            tokeniser.transition(TokeniserState.ScriptDataEscapeStart);
        }
    },
    ScriptDataEndTagOpen { // from class: org.jsoup.parser.TokeniserState.18
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.readEndTag(tokeniser, characterReader, TokeniserState.ScriptDataEndTagName, TokeniserState.ScriptData);
        }
    },
    ScriptDataEndTagName { // from class: org.jsoup.parser.TokeniserState.19
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            TokeniserState.handleDataEndTag(tokeniser, characterReader, TokeniserState.ScriptData);
        }
    },
    ScriptDataEscapeStart { // from class: org.jsoup.parser.TokeniserState.20
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (!characterReader.matches('-')) {
                tokeniser.transition(TokeniserState.ScriptData);
            } else {
                tokeniser.emit('-');
                tokeniser.advanceTransition(TokeniserState.ScriptDataEscapeStartDash);
            }
        }
    },
    ScriptDataEscapeStartDash { // from class: org.jsoup.parser.TokeniserState.21
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (!characterReader.matches('-')) {
                tokeniser.transition(TokeniserState.ScriptData);
            } else {
                tokeniser.emit('-');
                tokeniser.advanceTransition(TokeniserState.ScriptDataEscapedDashDash);
            }
        }
    },
    ScriptDataEscaped { // from class: org.jsoup.parser.TokeniserState.22
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            if (characterReader.isEmpty()) {
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
                return;
            }
            char cCurrent = characterReader.current();
            if (cCurrent != 0) {
                if (cCurrent != '-') {
                    if (cCurrent != '<') {
                        tokeniser.emit(characterReader.consumeToAny('-', C36700v0.f136561e, 0));
                        return;
                    } else {
                        tokeniser.advanceTransition(TokeniserState.ScriptDataEscapedLessthanSign);
                        return;
                    }
                }
                tokeniser.emit('-');
                tokeniser.advanceTransition(TokeniserState.ScriptDataEscapedDash);
                return;
            }
            tokeniser.error(this);
            characterReader.advance();
            tokeniser.emit((char) 65533);
        }
    },
    ScriptDataEscapedDash { // from class: org.jsoup.parser.TokeniserState.23
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            if (characterReader.isEmpty()) {
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
                return;
            }
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != '-') {
                    if (cConsume != '<') {
                        tokeniser.emit(cConsume);
                        tokeniser.transition(TokeniserState.ScriptDataEscaped);
                        return;
                    } else {
                        tokeniser.transition(TokeniserState.ScriptDataEscapedLessthanSign);
                        return;
                    }
                }
                tokeniser.emit(cConsume);
                tokeniser.transition(TokeniserState.ScriptDataEscapedDashDash);
                return;
            }
            tokeniser.error(this);
            tokeniser.emit((char) 65533);
            tokeniser.transition(TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataEscapedDashDash { // from class: org.jsoup.parser.TokeniserState.24
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            if (characterReader.isEmpty()) {
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
                return;
            }
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != '-') {
                    if (cConsume != '<') {
                        if (cConsume != '>') {
                            tokeniser.emit(cConsume);
                            tokeniser.transition(TokeniserState.ScriptDataEscaped);
                            return;
                        } else {
                            tokeniser.emit(cConsume);
                            tokeniser.transition(TokeniserState.ScriptData);
                            return;
                        }
                    }
                    tokeniser.transition(TokeniserState.ScriptDataEscapedLessthanSign);
                    return;
                }
                tokeniser.emit(cConsume);
                return;
            }
            tokeniser.error(this);
            tokeniser.emit((char) 65533);
            tokeniser.transition(TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataEscapedLessthanSign { // from class: org.jsoup.parser.TokeniserState.25
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matchesAsciiAlpha()) {
                tokeniser.createTempBuffer();
                tokeniser.dataBuffer.append(characterReader.current());
                tokeniser.emit("<");
                tokeniser.emit(characterReader.current());
                tokeniser.advanceTransition(TokeniserState.ScriptDataDoubleEscapeStart);
                return;
            }
            if (characterReader.matches('/')) {
                tokeniser.createTempBuffer();
                tokeniser.advanceTransition(TokeniserState.ScriptDataEscapedEndTagOpen);
            } else {
                tokeniser.emit(C36700v0.f136561e);
                tokeniser.transition(TokeniserState.ScriptDataEscaped);
            }
        }
    },
    ScriptDataEscapedEndTagOpen { // from class: org.jsoup.parser.TokeniserState.26
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matchesAsciiAlpha()) {
                tokeniser.createTagPending(false);
                tokeniser.tagPending.appendTagName(characterReader.current());
                tokeniser.dataBuffer.append(characterReader.current());
                tokeniser.advanceTransition(TokeniserState.ScriptDataEscapedEndTagName);
                return;
            }
            tokeniser.emit("</");
            tokeniser.transition(TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataEscapedEndTagName { // from class: org.jsoup.parser.TokeniserState.27
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            TokeniserState.handleDataEndTag(tokeniser, characterReader, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscapeStart { // from class: org.jsoup.parser.TokeniserState.28
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            TokeniserState.handleDataDoubleEscapeTag(tokeniser, characterReader, TokeniserState.ScriptDataDoubleEscaped, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscaped { // from class: org.jsoup.parser.TokeniserState.29
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cCurrent = characterReader.current();
            if (cCurrent != 0) {
                if (cCurrent != '-') {
                    if (cCurrent != '<') {
                        if (cCurrent != 65535) {
                            tokeniser.emit(characterReader.consumeToAny('-', C36700v0.f136561e, 0));
                            return;
                        } else {
                            tokeniser.eofError(this);
                            tokeniser.transition(TokeniserState.Data);
                            return;
                        }
                    }
                    tokeniser.emit(cCurrent);
                    tokeniser.advanceTransition(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
                    return;
                }
                tokeniser.emit(cCurrent);
                tokeniser.advanceTransition(TokeniserState.ScriptDataDoubleEscapedDash);
                return;
            }
            tokeniser.error(this);
            characterReader.advance();
            tokeniser.emit((char) 65533);
        }
    },
    ScriptDataDoubleEscapedDash { // from class: org.jsoup.parser.TokeniserState.30
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != '-') {
                    if (cConsume != '<') {
                        if (cConsume != 65535) {
                            tokeniser.emit(cConsume);
                            tokeniser.transition(TokeniserState.ScriptDataDoubleEscaped);
                            return;
                        } else {
                            tokeniser.eofError(this);
                            tokeniser.transition(TokeniserState.Data);
                            return;
                        }
                    }
                    tokeniser.emit(cConsume);
                    tokeniser.transition(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
                    return;
                }
                tokeniser.emit(cConsume);
                tokeniser.transition(TokeniserState.ScriptDataDoubleEscapedDashDash);
                return;
            }
            tokeniser.error(this);
            tokeniser.emit((char) 65533);
            tokeniser.transition(TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    ScriptDataDoubleEscapedDashDash { // from class: org.jsoup.parser.TokeniserState.31
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != '-') {
                    if (cConsume != '<') {
                        if (cConsume != '>') {
                            if (cConsume != 65535) {
                                tokeniser.emit(cConsume);
                                tokeniser.transition(TokeniserState.ScriptDataDoubleEscaped);
                                return;
                            } else {
                                tokeniser.eofError(this);
                                tokeniser.transition(TokeniserState.Data);
                                return;
                            }
                        }
                        tokeniser.emit(cConsume);
                        tokeniser.transition(TokeniserState.ScriptData);
                        return;
                    }
                    tokeniser.emit(cConsume);
                    tokeniser.transition(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
                    return;
                }
                tokeniser.emit(cConsume);
                return;
            }
            tokeniser.error(this);
            tokeniser.emit((char) 65533);
            tokeniser.transition(TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    ScriptDataDoubleEscapedLessthanSign { // from class: org.jsoup.parser.TokeniserState.32
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (!characterReader.matches('/')) {
                tokeniser.transition(TokeniserState.ScriptDataDoubleEscaped);
                return;
            }
            tokeniser.emit('/');
            tokeniser.createTempBuffer();
            tokeniser.advanceTransition(TokeniserState.ScriptDataDoubleEscapeEnd);
        }
    },
    ScriptDataDoubleEscapeEnd { // from class: org.jsoup.parser.TokeniserState.33
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            TokeniserState.handleDataDoubleEscapeTag(tokeniser, characterReader, TokeniserState.ScriptDataEscaped, TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    BeforeAttributeName { // from class: org.jsoup.parser.TokeniserState.34
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != ' ') {
                    if (cConsume != '\"' && cConsume != '\'') {
                        if (cConsume != '/') {
                            if (cConsume != 65535) {
                                if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r') {
                                    switch (cConsume) {
                                        case '<':
                                            characterReader.unconsume();
                                            tokeniser.error(this);
                                            break;
                                        case '=':
                                            break;
                                        case '>':
                                            break;
                                        default:
                                            tokeniser.tagPending.newAttribute();
                                            characterReader.unconsume();
                                            tokeniser.transition(TokeniserState.AttributeName);
                                            return;
                                    }
                                    tokeniser.emitTagPending();
                                    tokeniser.transition(TokeniserState.Data);
                                    return;
                                }
                                return;
                            }
                            tokeniser.eofError(this);
                            tokeniser.transition(TokeniserState.Data);
                            return;
                        }
                        tokeniser.transition(TokeniserState.SelfClosingStartTag);
                        return;
                    }
                    tokeniser.error(this);
                    tokeniser.tagPending.newAttribute();
                    tokeniser.tagPending.appendAttributeName(cConsume);
                    tokeniser.transition(TokeniserState.AttributeName);
                    return;
                }
                return;
            }
            characterReader.unconsume();
            tokeniser.error(this);
            tokeniser.tagPending.newAttribute();
            tokeniser.transition(TokeniserState.AttributeName);
        }
    },
    AttributeName { // from class: org.jsoup.parser.TokeniserState.35
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            tokeniser.tagPending.appendAttributeName(characterReader.consumeToAnySorted(TokeniserState.attributeNameCharsSorted));
            char cConsume = characterReader.consume();
            if (cConsume == '\t' || cConsume == '\n' || cConsume == '\f' || cConsume == '\r' || cConsume == ' ') {
                tokeniser.transition(TokeniserState.AfterAttributeName);
                return;
            }
            if (cConsume != '\"' && cConsume != '\'') {
                if (cConsume == '/') {
                    tokeniser.transition(TokeniserState.SelfClosingStartTag);
                    return;
                }
                if (cConsume == 65535) {
                    tokeniser.eofError(this);
                    tokeniser.transition(TokeniserState.Data);
                    return;
                }
                switch (cConsume) {
                    case '<':
                        break;
                    case '=':
                        tokeniser.transition(TokeniserState.BeforeAttributeValue);
                        break;
                    case '>':
                        tokeniser.emitTagPending();
                        tokeniser.transition(TokeniserState.Data);
                        break;
                    default:
                        tokeniser.tagPending.appendAttributeName(cConsume);
                        break;
                }
                return;
            }
            tokeniser.error(this);
            tokeniser.tagPending.appendAttributeName(cConsume);
        }
    },
    AfterAttributeName { // from class: org.jsoup.parser.TokeniserState.36
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != ' ') {
                    if (cConsume != '\"' && cConsume != '\'') {
                        if (cConsume != '/') {
                            if (cConsume != 65535) {
                                if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r') {
                                    switch (cConsume) {
                                        case '<':
                                            break;
                                        case '=':
                                            tokeniser.transition(TokeniserState.BeforeAttributeValue);
                                            break;
                                        case '>':
                                            tokeniser.emitTagPending();
                                            tokeniser.transition(TokeniserState.Data);
                                            break;
                                        default:
                                            tokeniser.tagPending.newAttribute();
                                            characterReader.unconsume();
                                            tokeniser.transition(TokeniserState.AttributeName);
                                            break;
                                    }
                                    return;
                                }
                                return;
                            }
                            tokeniser.eofError(this);
                            tokeniser.transition(TokeniserState.Data);
                            return;
                        }
                        tokeniser.transition(TokeniserState.SelfClosingStartTag);
                        return;
                    }
                    tokeniser.error(this);
                    tokeniser.tagPending.newAttribute();
                    tokeniser.tagPending.appendAttributeName(cConsume);
                    tokeniser.transition(TokeniserState.AttributeName);
                    return;
                }
                return;
            }
            tokeniser.error(this);
            tokeniser.tagPending.appendAttributeName((char) 65533);
            tokeniser.transition(TokeniserState.AttributeName);
        }
    },
    BeforeAttributeValue { // from class: org.jsoup.parser.TokeniserState.37
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != ' ') {
                    if (cConsume != '\"') {
                        if (cConsume != '`') {
                            if (cConsume != 65535) {
                                if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r') {
                                    if (cConsume != '&') {
                                        if (cConsume != '\'') {
                                            switch (cConsume) {
                                                case '<':
                                                case '=':
                                                    break;
                                                case '>':
                                                    tokeniser.error(this);
                                                    tokeniser.emitTagPending();
                                                    tokeniser.transition(TokeniserState.Data);
                                                    break;
                                                default:
                                                    characterReader.unconsume();
                                                    tokeniser.transition(TokeniserState.AttributeValue_unquoted);
                                                    break;
                                            }
                                            return;
                                        }
                                        tokeniser.transition(TokeniserState.AttributeValue_singleQuoted);
                                        return;
                                    }
                                    characterReader.unconsume();
                                    tokeniser.transition(TokeniserState.AttributeValue_unquoted);
                                    return;
                                }
                                return;
                            }
                            tokeniser.eofError(this);
                            tokeniser.emitTagPending();
                            tokeniser.transition(TokeniserState.Data);
                            return;
                        }
                        tokeniser.error(this);
                        tokeniser.tagPending.appendAttributeValue(cConsume);
                        tokeniser.transition(TokeniserState.AttributeValue_unquoted);
                        return;
                    }
                    tokeniser.transition(TokeniserState.AttributeValue_doubleQuoted);
                    return;
                }
                return;
            }
            tokeniser.error(this);
            tokeniser.tagPending.appendAttributeValue((char) 65533);
            tokeniser.transition(TokeniserState.AttributeValue_unquoted);
        }
    },
    AttributeValue_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.38
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            String strConsumeAttributeQuoted = characterReader.consumeAttributeQuoted(false);
            if (strConsumeAttributeQuoted.length() > 0) {
                tokeniser.tagPending.appendAttributeValue(strConsumeAttributeQuoted);
            } else {
                tokeniser.tagPending.setEmptyAttributeValue();
            }
            char cConsume = characterReader.consume();
            if (cConsume == 0) {
                tokeniser.error(this);
                tokeniser.tagPending.appendAttributeValue((char) 65533);
                return;
            }
            if (cConsume == '\"') {
                tokeniser.transition(TokeniserState.AfterAttributeValue_quoted);
                return;
            }
            if (cConsume != '&') {
                if (cConsume != 65535) {
                    tokeniser.tagPending.appendAttributeValue(cConsume);
                    return;
                } else {
                    tokeniser.eofError(this);
                    tokeniser.transition(TokeniserState.Data);
                    return;
                }
            }
            int[] iArrConsumeCharacterReference = tokeniser.consumeCharacterReference(Character.valueOf(C36700v0.f136558b), true);
            if (iArrConsumeCharacterReference != null) {
                tokeniser.tagPending.appendAttributeValue(iArrConsumeCharacterReference);
            } else {
                tokeniser.tagPending.appendAttributeValue(C36700v0.f136560d);
            }
        }
    },
    AttributeValue_singleQuoted { // from class: org.jsoup.parser.TokeniserState.39
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            String strConsumeAttributeQuoted = characterReader.consumeAttributeQuoted(true);
            if (strConsumeAttributeQuoted.length() > 0) {
                tokeniser.tagPending.appendAttributeValue(strConsumeAttributeQuoted);
            } else {
                tokeniser.tagPending.setEmptyAttributeValue();
            }
            char cConsume = characterReader.consume();
            if (cConsume == 0) {
                tokeniser.error(this);
                tokeniser.tagPending.appendAttributeValue((char) 65533);
                return;
            }
            if (cConsume == 65535) {
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
                return;
            }
            if (cConsume != '&') {
                if (cConsume != '\'') {
                    tokeniser.tagPending.appendAttributeValue(cConsume);
                    return;
                } else {
                    tokeniser.transition(TokeniserState.AfterAttributeValue_quoted);
                    return;
                }
            }
            int[] iArrConsumeCharacterReference = tokeniser.consumeCharacterReference('\'', true);
            if (iArrConsumeCharacterReference != null) {
                tokeniser.tagPending.appendAttributeValue(iArrConsumeCharacterReference);
            } else {
                tokeniser.tagPending.appendAttributeValue(C36700v0.f136560d);
            }
        }
    },
    AttributeValue_unquoted { // from class: org.jsoup.parser.TokeniserState.40
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            String strConsumeToAnySorted = characterReader.consumeToAnySorted(TokeniserState.attributeValueUnquoted);
            if (strConsumeToAnySorted.length() > 0) {
                tokeniser.tagPending.appendAttributeValue(strConsumeToAnySorted);
            }
            char cConsume = characterReader.consume();
            if (cConsume == 0) {
                tokeniser.error(this);
                tokeniser.tagPending.appendAttributeValue((char) 65533);
                return;
            }
            if (cConsume != ' ') {
                if (cConsume != '\"' && cConsume != '`') {
                    if (cConsume == 65535) {
                        tokeniser.eofError(this);
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                    if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r') {
                        if (cConsume == '&') {
                            int[] iArrConsumeCharacterReference = tokeniser.consumeCharacterReference(Character.valueOf(C36700v0.f136562f), true);
                            if (iArrConsumeCharacterReference != null) {
                                tokeniser.tagPending.appendAttributeValue(iArrConsumeCharacterReference);
                                return;
                            } else {
                                tokeniser.tagPending.appendAttributeValue(C36700v0.f136560d);
                                return;
                            }
                        }
                        if (cConsume != '\'') {
                            switch (cConsume) {
                                case '<':
                                case '=':
                                    break;
                                case '>':
                                    tokeniser.emitTagPending();
                                    tokeniser.transition(TokeniserState.Data);
                                    break;
                                default:
                                    tokeniser.tagPending.appendAttributeValue(cConsume);
                                    break;
                            }
                            return;
                        }
                    }
                }
                tokeniser.error(this);
                tokeniser.tagPending.appendAttributeValue(cConsume);
                return;
            }
            tokeniser.transition(TokeniserState.BeforeAttributeName);
        }
    },
    AfterAttributeValue_quoted { // from class: org.jsoup.parser.TokeniserState.41
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r' && cConsume != ' ') {
                if (cConsume != '/') {
                    if (cConsume != '>') {
                        if (cConsume != 65535) {
                            characterReader.unconsume();
                            tokeniser.error(this);
                            tokeniser.transition(TokeniserState.BeforeAttributeName);
                            return;
                        } else {
                            tokeniser.eofError(this);
                            tokeniser.transition(TokeniserState.Data);
                            return;
                        }
                    }
                    tokeniser.emitTagPending();
                    tokeniser.transition(TokeniserState.Data);
                    return;
                }
                tokeniser.transition(TokeniserState.SelfClosingStartTag);
                return;
            }
            tokeniser.transition(TokeniserState.BeforeAttributeName);
        }
    },
    SelfClosingStartTag { // from class: org.jsoup.parser.TokeniserState.42
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != '>') {
                if (cConsume != 65535) {
                    characterReader.unconsume();
                    tokeniser.error(this);
                    tokeniser.transition(TokeniserState.BeforeAttributeName);
                    return;
                } else {
                    tokeniser.eofError(this);
                    tokeniser.transition(TokeniserState.Data);
                    return;
                }
            }
            tokeniser.tagPending.selfClosing = true;
            tokeniser.emitTagPending();
            tokeniser.transition(TokeniserState.Data);
        }
    },
    BogusComment { // from class: org.jsoup.parser.TokeniserState.43
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            tokeniser.commentPending.append(characterReader.consumeTo(C36700v0.f136562f));
            char cCurrent = characterReader.current();
            if (cCurrent == '>' || cCurrent == 65535) {
                characterReader.consume();
                tokeniser.emitCommentPending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    MarkupDeclarationOpen { // from class: org.jsoup.parser.TokeniserState.44
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matchConsume(C33144d.f127409i)) {
                tokeniser.createCommentPending();
                tokeniser.transition(TokeniserState.CommentStart);
            } else {
                if (characterReader.matchConsumeIgnoreCase("DOCTYPE")) {
                    tokeniser.transition(TokeniserState.Doctype);
                    return;
                }
                if (characterReader.matchConsume("[CDATA[")) {
                    tokeniser.createTempBuffer();
                    tokeniser.transition(TokeniserState.CdataSection);
                } else {
                    tokeniser.error(this);
                    tokeniser.createBogusCommentPending();
                    tokeniser.transition(TokeniserState.BogusComment);
                }
            }
        }
    },
    CommentStart { // from class: org.jsoup.parser.TokeniserState.45
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != '-') {
                    if (cConsume != '>') {
                        if (cConsume != 65535) {
                            characterReader.unconsume();
                            tokeniser.transition(TokeniserState.Comment);
                            return;
                        } else {
                            tokeniser.eofError(this);
                            tokeniser.emitCommentPending();
                            tokeniser.transition(TokeniserState.Data);
                            return;
                        }
                    }
                    tokeniser.error(this);
                    tokeniser.emitCommentPending();
                    tokeniser.transition(TokeniserState.Data);
                    return;
                }
                tokeniser.transition(TokeniserState.CommentStartDash);
                return;
            }
            tokeniser.error(this);
            tokeniser.commentPending.append((char) 65533);
            tokeniser.transition(TokeniserState.Comment);
        }
    },
    CommentStartDash { // from class: org.jsoup.parser.TokeniserState.46
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != '-') {
                    if (cConsume != '>') {
                        if (cConsume != 65535) {
                            tokeniser.commentPending.append(cConsume);
                            tokeniser.transition(TokeniserState.Comment);
                            return;
                        } else {
                            tokeniser.eofError(this);
                            tokeniser.emitCommentPending();
                            tokeniser.transition(TokeniserState.Data);
                            return;
                        }
                    }
                    tokeniser.error(this);
                    tokeniser.emitCommentPending();
                    tokeniser.transition(TokeniserState.Data);
                    return;
                }
                tokeniser.transition(TokeniserState.CommentEnd);
                return;
            }
            tokeniser.error(this);
            tokeniser.commentPending.append((char) 65533);
            tokeniser.transition(TokeniserState.Comment);
        }
    },
    Comment { // from class: org.jsoup.parser.TokeniserState.47
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cCurrent = characterReader.current();
            if (cCurrent != 0) {
                if (cCurrent != '-') {
                    if (cCurrent != 65535) {
                        tokeniser.commentPending.append(characterReader.consumeToAny('-', 0));
                        return;
                    }
                    tokeniser.eofError(this);
                    tokeniser.emitCommentPending();
                    tokeniser.transition(TokeniserState.Data);
                    return;
                }
                tokeniser.advanceTransition(TokeniserState.CommentEndDash);
                return;
            }
            tokeniser.error(this);
            characterReader.advance();
            tokeniser.commentPending.append((char) 65533);
        }
    },
    CommentEndDash { // from class: org.jsoup.parser.TokeniserState.48
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != '-') {
                    if (cConsume != 65535) {
                        tokeniser.commentPending.append('-').append(cConsume);
                        tokeniser.transition(TokeniserState.Comment);
                        return;
                    } else {
                        tokeniser.eofError(this);
                        tokeniser.emitCommentPending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                }
                tokeniser.transition(TokeniserState.CommentEnd);
                return;
            }
            tokeniser.error(this);
            tokeniser.commentPending.append('-').append((char) 65533);
            tokeniser.transition(TokeniserState.Comment);
        }
    },
    CommentEnd { // from class: org.jsoup.parser.TokeniserState.49
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != '!') {
                    if (cConsume != '-') {
                        if (cConsume != '>') {
                            if (cConsume != 65535) {
                                tokeniser.commentPending.append(C33144d.f127409i).append(cConsume);
                                tokeniser.transition(TokeniserState.Comment);
                                return;
                            } else {
                                tokeniser.eofError(this);
                                tokeniser.emitCommentPending();
                                tokeniser.transition(TokeniserState.Data);
                                return;
                            }
                        }
                        tokeniser.emitCommentPending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                    tokeniser.commentPending.append('-');
                    return;
                }
                tokeniser.transition(TokeniserState.CommentEndBang);
                return;
            }
            tokeniser.error(this);
            tokeniser.commentPending.append(C33144d.f127409i).append((char) 65533);
            tokeniser.transition(TokeniserState.Comment);
        }
    },
    CommentEndBang { // from class: org.jsoup.parser.TokeniserState.50
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != '-') {
                    if (cConsume != '>') {
                        if (cConsume != 65535) {
                            tokeniser.commentPending.append("--!").append(cConsume);
                            tokeniser.transition(TokeniserState.Comment);
                            return;
                        } else {
                            tokeniser.eofError(this);
                            tokeniser.emitCommentPending();
                            tokeniser.transition(TokeniserState.Data);
                            return;
                        }
                    }
                    tokeniser.emitCommentPending();
                    tokeniser.transition(TokeniserState.Data);
                    return;
                }
                tokeniser.commentPending.append("--!");
                tokeniser.transition(TokeniserState.CommentEndDash);
                return;
            }
            tokeniser.error(this);
            tokeniser.commentPending.append("--!").append((char) 65533);
            tokeniser.transition(TokeniserState.Comment);
        }
    },
    Doctype { // from class: org.jsoup.parser.TokeniserState.51
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r' && cConsume != ' ') {
                if (cConsume != '>') {
                    if (cConsume != 65535) {
                        tokeniser.error(this);
                        tokeniser.transition(TokeniserState.BeforeDoctypeName);
                        return;
                    }
                    tokeniser.eofError(this);
                }
                tokeniser.error(this);
                tokeniser.createDoctypePending();
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
                return;
            }
            tokeniser.transition(TokeniserState.BeforeDoctypeName);
        }
    },
    BeforeDoctypeName { // from class: org.jsoup.parser.TokeniserState.52
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            if (characterReader.matchesAsciiAlpha()) {
                tokeniser.createDoctypePending();
                tokeniser.transition(TokeniserState.DoctypeName);
                return;
            }
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != ' ') {
                    if (cConsume != 65535) {
                        if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r') {
                            tokeniser.createDoctypePending();
                            tokeniser.doctypePending.name.append(cConsume);
                            tokeniser.transition(TokeniserState.DoctypeName);
                            return;
                        }
                        return;
                    }
                    tokeniser.eofError(this);
                    tokeniser.createDoctypePending();
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.emitDoctypePending();
                    tokeniser.transition(TokeniserState.Data);
                    return;
                }
                return;
            }
            tokeniser.error(this);
            tokeniser.createDoctypePending();
            tokeniser.doctypePending.name.append((char) 65533);
            tokeniser.transition(TokeniserState.DoctypeName);
        }
    },
    DoctypeName { // from class: org.jsoup.parser.TokeniserState.53
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            if (characterReader.matchesLetter()) {
                tokeniser.doctypePending.name.append(characterReader.consumeLetterSequence());
                return;
            }
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != ' ') {
                    if (cConsume != '>') {
                        if (cConsume != 65535) {
                            if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r') {
                                tokeniser.doctypePending.name.append(cConsume);
                                return;
                            }
                        } else {
                            tokeniser.eofError(this);
                            tokeniser.doctypePending.forceQuirks = true;
                            tokeniser.emitDoctypePending();
                            tokeniser.transition(TokeniserState.Data);
                            return;
                        }
                    } else {
                        tokeniser.emitDoctypePending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                }
                tokeniser.transition(TokeniserState.AfterDoctypeName);
                return;
            }
            tokeniser.error(this);
            tokeniser.doctypePending.name.append((char) 65533);
        }
    },
    AfterDoctypeName { // from class: org.jsoup.parser.TokeniserState.54
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.isEmpty()) {
                tokeniser.eofError(this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
                return;
            }
            if (characterReader.matchesAny('\t', '\n', '\r', '\f', C34207e.f129636e)) {
                characterReader.advance();
                return;
            }
            if (characterReader.matches(C36700v0.f136562f)) {
                tokeniser.emitDoctypePending();
                tokeniser.advanceTransition(TokeniserState.Data);
                return;
            }
            if (characterReader.matchConsumeIgnoreCase("PUBLIC")) {
                tokeniser.doctypePending.pubSysKey = "PUBLIC";
                tokeniser.transition(TokeniserState.AfterDoctypePublicKeyword);
            } else if (characterReader.matchConsumeIgnoreCase("SYSTEM")) {
                tokeniser.doctypePending.pubSysKey = "SYSTEM";
                tokeniser.transition(TokeniserState.AfterDoctypeSystemKeyword);
            } else {
                tokeniser.error(this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.advanceTransition(TokeniserState.BogusDoctype);
            }
        }
    },
    AfterDoctypePublicKeyword { // from class: org.jsoup.parser.TokeniserState.55
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r' && cConsume != ' ') {
                if (cConsume != '\"') {
                    if (cConsume != '\'') {
                        if (cConsume != '>') {
                            if (cConsume != 65535) {
                                tokeniser.error(this);
                                tokeniser.doctypePending.forceQuirks = true;
                                tokeniser.transition(TokeniserState.BogusDoctype);
                                return;
                            } else {
                                tokeniser.eofError(this);
                                tokeniser.doctypePending.forceQuirks = true;
                                tokeniser.emitDoctypePending();
                                tokeniser.transition(TokeniserState.Data);
                                return;
                            }
                        }
                        tokeniser.error(this);
                        tokeniser.doctypePending.forceQuirks = true;
                        tokeniser.emitDoctypePending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                    tokeniser.error(this);
                    tokeniser.transition(TokeniserState.DoctypePublicIdentifier_singleQuoted);
                    return;
                }
                tokeniser.error(this);
                tokeniser.transition(TokeniserState.DoctypePublicIdentifier_doubleQuoted);
                return;
            }
            tokeniser.transition(TokeniserState.BeforeDoctypePublicIdentifier);
        }
    },
    BeforeDoctypePublicIdentifier { // from class: org.jsoup.parser.TokeniserState.56
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r' && cConsume != ' ') {
                if (cConsume != '\"') {
                    if (cConsume != '\'') {
                        if (cConsume != '>') {
                            if (cConsume != 65535) {
                                tokeniser.error(this);
                                tokeniser.doctypePending.forceQuirks = true;
                                tokeniser.transition(TokeniserState.BogusDoctype);
                                return;
                            } else {
                                tokeniser.eofError(this);
                                tokeniser.doctypePending.forceQuirks = true;
                                tokeniser.emitDoctypePending();
                                tokeniser.transition(TokeniserState.Data);
                                return;
                            }
                        }
                        tokeniser.error(this);
                        tokeniser.doctypePending.forceQuirks = true;
                        tokeniser.emitDoctypePending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                    tokeniser.transition(TokeniserState.DoctypePublicIdentifier_singleQuoted);
                    return;
                }
                tokeniser.transition(TokeniserState.DoctypePublicIdentifier_doubleQuoted);
            }
        }
    },
    DoctypePublicIdentifier_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.57
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != '\"') {
                    if (cConsume != '>') {
                        if (cConsume != 65535) {
                            tokeniser.doctypePending.publicIdentifier.append(cConsume);
                            return;
                        }
                        tokeniser.eofError(this);
                        tokeniser.doctypePending.forceQuirks = true;
                        tokeniser.emitDoctypePending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                    tokeniser.error(this);
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.emitDoctypePending();
                    tokeniser.transition(TokeniserState.Data);
                    return;
                }
                tokeniser.transition(TokeniserState.AfterDoctypePublicIdentifier);
                return;
            }
            tokeniser.error(this);
            tokeniser.doctypePending.publicIdentifier.append((char) 65533);
        }
    },
    DoctypePublicIdentifier_singleQuoted { // from class: org.jsoup.parser.TokeniserState.58
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != '\'') {
                    if (cConsume != '>') {
                        if (cConsume != 65535) {
                            tokeniser.doctypePending.publicIdentifier.append(cConsume);
                            return;
                        }
                        tokeniser.eofError(this);
                        tokeniser.doctypePending.forceQuirks = true;
                        tokeniser.emitDoctypePending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                    tokeniser.error(this);
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.emitDoctypePending();
                    tokeniser.transition(TokeniserState.Data);
                    return;
                }
                tokeniser.transition(TokeniserState.AfterDoctypePublicIdentifier);
                return;
            }
            tokeniser.error(this);
            tokeniser.doctypePending.publicIdentifier.append((char) 65533);
        }
    },
    AfterDoctypePublicIdentifier { // from class: org.jsoup.parser.TokeniserState.59
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r' && cConsume != ' ') {
                if (cConsume != '\"') {
                    if (cConsume != '\'') {
                        if (cConsume != '>') {
                            if (cConsume != 65535) {
                                tokeniser.error(this);
                                tokeniser.doctypePending.forceQuirks = true;
                                tokeniser.transition(TokeniserState.BogusDoctype);
                                return;
                            } else {
                                tokeniser.eofError(this);
                                tokeniser.doctypePending.forceQuirks = true;
                                tokeniser.emitDoctypePending();
                                tokeniser.transition(TokeniserState.Data);
                                return;
                            }
                        }
                        tokeniser.emitDoctypePending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                    tokeniser.error(this);
                    tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                tokeniser.error(this);
                tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            tokeniser.transition(TokeniserState.BetweenDoctypePublicAndSystemIdentifiers);
        }
    },
    BetweenDoctypePublicAndSystemIdentifiers { // from class: org.jsoup.parser.TokeniserState.60
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r' && cConsume != ' ') {
                if (cConsume != '\"') {
                    if (cConsume != '\'') {
                        if (cConsume != '>') {
                            if (cConsume != 65535) {
                                tokeniser.error(this);
                                tokeniser.doctypePending.forceQuirks = true;
                                tokeniser.transition(TokeniserState.BogusDoctype);
                                return;
                            } else {
                                tokeniser.eofError(this);
                                tokeniser.doctypePending.forceQuirks = true;
                                tokeniser.emitDoctypePending();
                                tokeniser.transition(TokeniserState.Data);
                                return;
                            }
                        }
                        tokeniser.emitDoctypePending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                    tokeniser.error(this);
                    tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                tokeniser.error(this);
                tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
            }
        }
    },
    AfterDoctypeSystemKeyword { // from class: org.jsoup.parser.TokeniserState.61
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r' && cConsume != ' ') {
                if (cConsume != '\"') {
                    if (cConsume != '\'') {
                        if (cConsume != '>') {
                            if (cConsume != 65535) {
                                tokeniser.error(this);
                                tokeniser.doctypePending.forceQuirks = true;
                                tokeniser.emitDoctypePending();
                                return;
                            } else {
                                tokeniser.eofError(this);
                                tokeniser.doctypePending.forceQuirks = true;
                                tokeniser.emitDoctypePending();
                                tokeniser.transition(TokeniserState.Data);
                                return;
                            }
                        }
                        tokeniser.error(this);
                        tokeniser.doctypePending.forceQuirks = true;
                        tokeniser.emitDoctypePending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                    tokeniser.error(this);
                    tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                tokeniser.error(this);
                tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            tokeniser.transition(TokeniserState.BeforeDoctypeSystemIdentifier);
        }
    },
    BeforeDoctypeSystemIdentifier { // from class: org.jsoup.parser.TokeniserState.62
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r' && cConsume != ' ') {
                if (cConsume != '\"') {
                    if (cConsume != '\'') {
                        if (cConsume != '>') {
                            if (cConsume != 65535) {
                                tokeniser.error(this);
                                tokeniser.doctypePending.forceQuirks = true;
                                tokeniser.transition(TokeniserState.BogusDoctype);
                                return;
                            } else {
                                tokeniser.eofError(this);
                                tokeniser.doctypePending.forceQuirks = true;
                                tokeniser.emitDoctypePending();
                                tokeniser.transition(TokeniserState.Data);
                                return;
                            }
                        }
                        tokeniser.error(this);
                        tokeniser.doctypePending.forceQuirks = true;
                        tokeniser.emitDoctypePending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                    tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
            }
        }
    },
    DoctypeSystemIdentifier_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.63
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != '\"') {
                    if (cConsume != '>') {
                        if (cConsume != 65535) {
                            tokeniser.doctypePending.systemIdentifier.append(cConsume);
                            return;
                        }
                        tokeniser.eofError(this);
                        tokeniser.doctypePending.forceQuirks = true;
                        tokeniser.emitDoctypePending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                    tokeniser.error(this);
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.emitDoctypePending();
                    tokeniser.transition(TokeniserState.Data);
                    return;
                }
                tokeniser.transition(TokeniserState.AfterDoctypeSystemIdentifier);
                return;
            }
            tokeniser.error(this);
            tokeniser.doctypePending.systemIdentifier.append((char) 65533);
        }
    },
    DoctypeSystemIdentifier_singleQuoted { // from class: org.jsoup.parser.TokeniserState.64
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != 0) {
                if (cConsume != '\'') {
                    if (cConsume != '>') {
                        if (cConsume != 65535) {
                            tokeniser.doctypePending.systemIdentifier.append(cConsume);
                            return;
                        }
                        tokeniser.eofError(this);
                        tokeniser.doctypePending.forceQuirks = true;
                        tokeniser.emitDoctypePending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                    tokeniser.error(this);
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.emitDoctypePending();
                    tokeniser.transition(TokeniserState.Data);
                    return;
                }
                tokeniser.transition(TokeniserState.AfterDoctypeSystemIdentifier);
                return;
            }
            tokeniser.error(this);
            tokeniser.doctypePending.systemIdentifier.append((char) 65533);
        }
    },
    AfterDoctypeSystemIdentifier { // from class: org.jsoup.parser.TokeniserState.65
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r' && cConsume != ' ') {
                if (cConsume != '>') {
                    if (cConsume != 65535) {
                        tokeniser.error(this);
                        tokeniser.transition(TokeniserState.BogusDoctype);
                        return;
                    } else {
                        tokeniser.eofError(this);
                        tokeniser.doctypePending.forceQuirks = true;
                        tokeniser.emitDoctypePending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                }
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    BogusDoctype { // from class: org.jsoup.parser.TokeniserState.66
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            char cConsume = characterReader.consume();
            if (cConsume != '>') {
                if (cConsume != 65535) {
                    return;
                }
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
                return;
            }
            tokeniser.emitDoctypePending();
            tokeniser.transition(TokeniserState.Data);
        }
    },
    CdataSection { // from class: org.jsoup.parser.TokeniserState.67
        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) throws IOException {
            tokeniser.dataBuffer.append(characterReader.consumeTo("]]>"));
            if (characterReader.matchConsume("]]>") || characterReader.isEmpty()) {
                tokeniser.emit(new Token.CData(tokeniser.dataBuffer.toString()));
                tokeniser.transition(TokeniserState.Data);
            }
        }
    };

    private static final char eof = 65535;
    static final char nullChar = 0;
    private static final char replacementChar = 65533;
    static final char[] attributeNameCharsSorted = {'\t', '\n', '\f', '\r', C34207e.f129636e, C36700v0.f136558b, '\'', '/', C36700v0.f136561e, C32947a.f126952h, C36700v0.f136562f};
    static final char[] attributeValueUnquoted = {0, '\t', '\n', '\f', '\r', C34207e.f129636e, C36700v0.f136558b, C36700v0.f136560d, '\'', C36700v0.f136561e, C32947a.f126952h, C36700v0.f136562f, '`'};
    private static final String replacementStr = String.valueOf((char) 65533);

    /* JADX INFO: Access modifiers changed from: private */
    public static void readCharRef(Tokeniser tokeniser, TokeniserState tokeniserState) {
        int[] iArrConsumeCharacterReference = tokeniser.consumeCharacterReference(null, false);
        if (iArrConsumeCharacterReference == null) {
            tokeniser.emit(C36700v0.f136560d);
        } else {
            tokeniser.emit(iArrConsumeCharacterReference);
        }
        tokeniser.transition(tokeniserState);
    }

    public abstract void read(Tokeniser tokeniser, CharacterReader characterReader);

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleDataDoubleEscapeTag(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) throws IOException {
        if (characterReader.matchesLetter()) {
            String strConsumeLetterSequence = characterReader.consumeLetterSequence();
            tokeniser.dataBuffer.append(strConsumeLetterSequence);
            tokeniser.emit(strConsumeLetterSequence);
            return;
        }
        char cConsume = characterReader.consume();
        if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r' && cConsume != ' ' && cConsume != '/' && cConsume != '>') {
            characterReader.unconsume();
            tokeniser.transition(tokeniserState2);
        } else {
            if (tokeniser.dataBuffer.toString().equals("script")) {
                tokeniser.transition(tokeniserState);
            } else {
                tokeniser.transition(tokeniserState2);
            }
            tokeniser.emit(cConsume);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleDataEndTag(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState) throws IOException {
        if (characterReader.matchesLetter()) {
            String strConsumeLetterSequence = characterReader.consumeLetterSequence();
            tokeniser.tagPending.appendTagName(strConsumeLetterSequence);
            tokeniser.dataBuffer.append(strConsumeLetterSequence);
            return;
        }
        if (tokeniser.isAppropriateEndTagToken() && !characterReader.isEmpty()) {
            char cConsume = characterReader.consume();
            if (cConsume != '\t' && cConsume != '\n' && cConsume != '\f' && cConsume != '\r' && cConsume != ' ') {
                if (cConsume != '/') {
                    if (cConsume != '>') {
                        tokeniser.dataBuffer.append(cConsume);
                    } else {
                        tokeniser.emitTagPending();
                        tokeniser.transition(Data);
                        return;
                    }
                } else {
                    tokeniser.transition(SelfClosingStartTag);
                    return;
                }
            } else {
                tokeniser.transition(BeforeAttributeName);
                return;
            }
        }
        tokeniser.emit("</");
        tokeniser.emit(tokeniser.dataBuffer);
        tokeniser.transition(tokeniserState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readEndTag(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (characterReader.matchesAsciiAlpha()) {
            tokeniser.createTagPending(false);
            tokeniser.transition(tokeniserState);
        } else {
            tokeniser.emit("</");
            tokeniser.transition(tokeniserState2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readRawData(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) throws IOException {
        char cCurrent = characterReader.current();
        if (cCurrent != 0) {
            if (cCurrent != '<') {
                if (cCurrent != 65535) {
                    tokeniser.emit(characterReader.consumeRawData());
                    return;
                } else {
                    tokeniser.emit(new Token.EOF());
                    return;
                }
            }
            tokeniser.advanceTransition(tokeniserState2);
            return;
        }
        tokeniser.error(tokeniserState);
        characterReader.advance();
        tokeniser.emit((char) 65533);
    }
}
