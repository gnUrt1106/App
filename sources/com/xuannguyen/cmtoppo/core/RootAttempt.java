package com.xuannguyen.cmtoppo.core;

import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.SelectionAdjustment$Companion;
import androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RootAttempt implements MouseSelectionObserver {
    public boolean completed;
    public Object lockFile;
    public Object process;

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* JADX INFO: renamed from: onDrag-3MmeM6k */
    public boolean mo18onDrag3MmeM6k(long j, SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0) {
        LegacyTextFieldState legacyTextFieldState;
        TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.process;
        if (!textFieldSelectionManager.getEnabled() || textFieldSelectionManager.getValue$foundation().annotatedString.text.length() == 0 || (legacyTextFieldState = textFieldSelectionManager.state) == null || legacyTextFieldState.getLayoutResult() == null) {
            return false;
        }
        updateMouseSelection(textFieldSelectionManager.getValue$foundation(), j, false, selectionAdjustment$Companion$$ExternalSyntheticLambda0);
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    public void onDragDone() {
        if (this.completed) {
            ((TextFieldSelectionManager) this.process).m205maybeSuggestSelectionOEnZFl4((TextRange) this.lockFile);
        }
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* JADX INFO: renamed from: onExtend-k-4lQ0M */
    public boolean mo19onExtendk4lQ0M(long j) {
        TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.process;
        LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
        if (legacyTextFieldState == null || legacyTextFieldState.getLayoutResult() == null || !textFieldSelectionManager.getEnabled()) {
            return false;
        }
        textFieldSelectionManager.previousRawDragOffset = -1;
        FocusRequester focusRequester = textFieldSelectionManager.focusRequester;
        if (focusRequester != null) {
            FocusRequester.m279requestFocus3ESFkO8$default(focusRequester);
        }
        updateMouseSelection(textFieldSelectionManager.getValue$foundation(), j, false, SelectionAdjustment$Companion.None);
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* JADX INFO: renamed from: onExtendDrag-k-4lQ0M */
    public boolean mo20onExtendDragk4lQ0M(long j) {
        LegacyTextFieldState legacyTextFieldState;
        TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.process;
        if (!textFieldSelectionManager.getEnabled() || textFieldSelectionManager.getValue$foundation().annotatedString.text.length() == 0 || (legacyTextFieldState = textFieldSelectionManager.state) == null || legacyTextFieldState.getLayoutResult() == null) {
            return false;
        }
        updateMouseSelection(textFieldSelectionManager.getValue$foundation(), j, false, SelectionAdjustment$Companion.None);
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* JADX INFO: renamed from: onStart-9KIMszo */
    public boolean mo21onStart9KIMszo(long j, SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0, int i) {
        LegacyTextFieldState legacyTextFieldState;
        TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.process;
        if (!textFieldSelectionManager.getEnabled() || textFieldSelectionManager.getValue$foundation().annotatedString.text.length() == 0 || (legacyTextFieldState = textFieldSelectionManager.state) == null || legacyTextFieldState.getLayoutResult() == null) {
            return false;
        }
        FocusRequester focusRequester = textFieldSelectionManager.focusRequester;
        if (focusRequester != null) {
            FocusRequester.m279requestFocus3ESFkO8$default(focusRequester);
        }
        textFieldSelectionManager.dragBeginPosition = j;
        textFieldSelectionManager.previousRawDragOffset = -1;
        textFieldSelectionManager.enterSelectionMode$foundation(true);
        long jUpdateMouseSelection = updateMouseSelection(textFieldSelectionManager.getValue$foundation(), textFieldSelectionManager.dragBeginPosition, true, selectionAdjustment$Companion$$ExternalSyntheticLambda0);
        if (i >= 2) {
            this.completed = true;
            this.lockFile = TextRange.m551boximpl(jUpdateMouseSelection);
        }
        return true;
    }

    public long updateMouseSelection(TextFieldValue textFieldValue, long j, boolean z, SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0) {
        TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.process;
        long jM207updateSelection8UEBfa8 = textFieldSelectionManager.m207updateSelection8UEBfa8(textFieldValue, j, z, false, selectionAdjustment$Companion$$ExternalSyntheticLambda0, false);
        if (!TextRange.m552equalsimpl(jM207updateSelection8UEBfa8, (TextRange) this.lockFile)) {
            this.completed = false;
        }
        textFieldSelectionManager.setHandleState(TextRange.m554getCollapsedimpl(jM207updateSelection8UEBfa8) ? HandleState.Cursor : HandleState.Selection);
        return jM207updateSelection8UEBfa8;
    }
}
