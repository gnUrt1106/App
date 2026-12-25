package com.xuannguyen.cmtoppo.download;

import com.xuannguyen.cmtoppo.UiText;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RomDownload {
    public volatile RomStagingPipeline activePipeline;

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Rejected extends Exception {
        public UiText text;

        public Rejected(UiText uiText) {
            super(uiText.toString());
            this.text = uiText;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Retryable extends IOException {
        public final Long retryAfterMs;
        public final UiText text;

        public Retryable(UiText uiText, Long l) {
            super(uiText.toString());
            this.text = uiText;
            this.retryAfterMs = l;
        }
    }
}
