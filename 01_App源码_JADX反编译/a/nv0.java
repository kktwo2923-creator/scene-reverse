package a;

import android.text.InputFilter;
import android.text.Spanned;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class nv0 implements InputFilter {

    /* renamed from: a, reason: collision with root package name */
    public final int f421a = 3;

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        xk1.A(spanned, "dest");
        if (charSequence != null && am1.d2(charSequence.toString(), "\"")) {
            return "";
        }
        int i5 = this.f421a;
        if (i5 >= 0 && i5 - (spanned.length() - (i4 - i3)) <= 0) {
            return "";
        }
        if (xk1.g("int", "") || charSequence == null) {
            return null;
        }
        if (xk1.g("int", "int")) {
            if (Pattern.compile("^[0-9]{0,}$").matcher(charSequence.toString()).matches()) {
                return null;
            }
            return "";
        }
        if (!xk1.g("int", "number") || Pattern.compile("^[\\-.,0-9]{0,}$").matcher(charSequence.toString()).matches()) {
            return null;
        }
        return "";
    }
}
