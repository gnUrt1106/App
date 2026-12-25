package com.xuannguyen.cmtoppo.core;

import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class VivoRfDoctorSessionRunnerKt {
    public static final Regex VERIFY_NEGATIVE_VI_REGEX = new Regex("(?:^|[^\\p{L}\\p{N}])(?:chưa|chua|không|khong|ko|k|k0|chậm|cham|yếu|yeu|lỗi|loi|rớt|rot|mất|mat|lag|treo|kém|kem|tệ|te|vẫn|van|nhưng|nhung|tụt|tut|hỏng|hong|đơ|do|no|not|bad|fail|issue|slow|weak)(?=$|[^\\p{L}\\p{N}])", RegexOption.IGNORE_CASE);
    public static final Regex VERIFY_AFFIRMATIVE_VI_REGEX = new Regex("^(?:ok+|oke+|okay|okie|ổn|on|ổn rồi|on roi|đã ổn|da on|ổn áp|on ap|được|duoc|đc|dc|dk|tốt|tot|mượt|muot|ngon|xong|rồi|roi|đồng ý|dong y|chốt|chot|cảm ơn|cam on|tks|thanks|thank you|yes|yep|yeah|good|fine|done|👍+)(?:\\s+(?:ạ|a|nhé|nhe|nha|nhá|rồi|roi|shop|ad|bạn|ban|em|anh|chị|chi|bác|bac|nhiều|nhieu|ok+|ổn|on|cảm ơn|cam on|tks|thanks|thank you|👍+))*$");

    public static final boolean isAffirmativeVerifyReplyVi(String str) {
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        Pattern patternCompile = Pattern.compile("[!.,?;:()\"'`~-]+");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(lowerCase).replaceAll(" ");
        strReplaceAll.getClass();
        Pattern patternCompile2 = Pattern.compile("\\s+");
        patternCompile2.getClass();
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll(" ");
        strReplaceAll2.getClass();
        String string = StringsKt.trim(strReplaceAll2).toString();
        if (string.length() == 0 || string.length() > 48 || VERIFY_NEGATIVE_VI_REGEX.containsMatchIn(string)) {
            return false;
        }
        return VERIFY_AFFIRMATIVE_VI_REGEX.matches(string);
    }
}
