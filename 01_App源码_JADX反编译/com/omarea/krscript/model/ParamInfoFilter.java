package com.omarea.krscript.model;

import a.xk1;
import android.text.InputFilter;
import android.text.Spanned;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ParamInfoFilter implements InputFilter {
    private final ActionParamInfo paramInfo;

    public ParamInfoFilter(ActionParamInfo actionParamInfo) {
        xk1.A(actionParamInfo, "paramInfo");
        this.paramInfo = actionParamInfo;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        xk1.A(spanned, "dest");
        if (this.paramInfo.getMaxLength() >= 0 && this.paramInfo.getMaxLength() - (spanned.length() - (i4 - i3)) <= 0) {
            return "";
        }
        if (this.paramInfo.getType() == null || xk1.g(this.paramInfo.getType(), "") || charSequence == null) {
            return null;
        }
        if (xk1.g(this.paramInfo.getType(), "int")) {
            if (Pattern.compile("^[0-9]{0,}$").matcher(charSequence.toString()).matches()) {
                return null;
            }
            return "";
        }
        if (!xk1.g(this.paramInfo.getType(), "number") || Pattern.compile("^[\\-.,0-9]{0,}$").matcher(charSequence.toString()).matches()) {
            return null;
        }
        return "";
    }
}
