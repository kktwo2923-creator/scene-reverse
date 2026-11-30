package a;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class gd0 implements InputFilter {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f179a;
    public fd0 b;

    public gd0(TextView textView) {
        this.f179a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        TextView textView = this.f179a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int b = xc0.a().b();
        if (b != 0) {
            if (b == 1) {
                if ((i4 == 0 && i3 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i != 0 || i2 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i, i2);
                }
                return xc0.a().f(0, charSequence.length(), charSequence);
            }
            if (b != 3) {
                return charSequence;
            }
        }
        xc0 a2 = xc0.a();
        if (this.b == null) {
            this.b = new fd0(textView, this);
        }
        a2.g(this.b);
        return charSequence;
    }
}
