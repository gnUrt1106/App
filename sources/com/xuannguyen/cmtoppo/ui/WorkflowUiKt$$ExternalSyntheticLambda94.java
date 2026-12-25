package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda94 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ MutableState f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda94(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        int i = 0;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) obj;
                str.getClass();
                mutableState.setValue(str);
                return unit;
            case 1:
                Float f = (Float) obj;
                f.getClass();
                return Float.valueOf(((Number) ((Function1) mutableState.getValue()).invoke(f)).floatValue());
            case 2:
                TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue = (TextAnnotatedStringNode.TextSubstitutionValue) obj;
                mutableState.setValue(textSubstitutionValue.isShowingSubstitution ? textSubstitutionValue.substitution : textSubstitutionValue.original);
                return unit;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                List list = (List) obj;
                if (mutableState != null) {
                    mutableState.setValue(list);
                }
                return unit;
            case 4:
                ((Function1) mutableState.getValue()).invoke((Offset) obj);
                return unit;
            case 5:
                mutableState.setValue((LayoutCoordinates) obj);
                return unit;
            case 6:
                mutableState.setValue((LayoutCoordinates) obj);
                return unit;
            case 7:
                mutableState.setValue((LayoutCoordinates) obj);
                return unit;
            case 8:
                mutableState.setValue((Selection) obj);
                return unit;
            case 9:
                mutableState.setValue((LayoutCoordinates) obj);
                return unit;
            case 10:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                mutableState.setValue(bool);
                return unit;
            case 11:
                String str2 = (String) obj;
                str2.getClass();
                StringBuilder sb = new StringBuilder();
                int length = str2.length();
                while (i < length) {
                    char cCharAt = str2.charAt(i);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                    i++;
                }
                mutableState.setValue(StringsKt.take(5, sb.toString()));
                return unit;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                focusStateImpl.getClass();
                mutableState.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                return unit;
            case 13:
                String str3 = (String) obj;
                str3.getClass();
                mutableState.setValue(str3);
                return unit;
            case 14:
                String str4 = (String) obj;
                str4.getClass();
                mutableState.setValue(str4);
                return unit;
            case 15:
                String str5 = (String) obj;
                str5.getClass();
                mutableState.setValue(str5);
                return unit;
            case 16:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                mutableState.setValue(bool2);
                return unit;
            case 17:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                mutableState.setValue(bool3);
                return unit;
            case 18:
                String str6 = (String) obj;
                str6.getClass();
                String strReplace = str6.replace('\n', ' ');
                strReplace.getClass();
                mutableState.setValue(StringsKt.take(240, strReplace));
                return unit;
            case 19:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                mutableState.setValue(bool4);
                return unit;
            case 20:
                FocusStateImpl focusStateImpl2 = (FocusStateImpl) obj;
                focusStateImpl2.getClass();
                mutableState.setValue(Boolean.valueOf(focusStateImpl2.isFocused()));
                return unit;
            case 21:
                FocusStateImpl focusStateImpl3 = (FocusStateImpl) obj;
                focusStateImpl3.getClass();
                mutableState.setValue(Boolean.valueOf(focusStateImpl3.isFocused()));
                return unit;
            case 22:
                Boolean bool5 = (Boolean) obj;
                bool5.getClass();
                mutableState.setValue(bool5);
                return unit;
            case 23:
                String str7 = (String) obj;
                str7.getClass();
                mutableState.setValue(str7);
                return unit;
            case 24:
                String str8 = (String) obj;
                str8.getClass();
                StringBuilder sb2 = new StringBuilder();
                while (i < str8.length()) {
                    char cCharAt2 = str8.charAt(i);
                    if (!Character.isISOControl(cCharAt2)) {
                        sb2.append(cCharAt2);
                    }
                    i++;
                }
                mutableState.setValue(StringsKt.take(128, sb2.toString()));
                return unit;
            case 25:
                String str9 = (String) obj;
                str9.getClass();
                String strReplace2 = str9.replace('\n', ' ');
                strReplace2.getClass();
                mutableState.setValue(StringsKt.take(280, strReplace2));
                return unit;
            case 26:
                Boolean bool6 = (Boolean) obj;
                bool6.booleanValue();
                mutableState.setValue(bool6);
                return unit;
            case 27:
                String str10 = (String) obj;
                str10.getClass();
                mutableState.setValue(StringsKt.take(500, str10));
                return unit;
            default:
                Boolean bool7 = (Boolean) obj;
                bool7.booleanValue();
                mutableState.setValue(bool7);
                return unit;
        }
    }
}
