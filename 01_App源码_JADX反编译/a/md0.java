package a;

import android.text.InputFilter;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class md0 extends fc0 {
    public final ld0 e;

    public md0(TextView textView) {
        super(16, (Object) null);
        this.e = new ld0(textView);
    }

    @Override // a.fc0
    public final InputFilter[] g(InputFilter[] inputFilterArr) {
        return (xc0.j != null) ^ true ? inputFilterArr : this.e.g(inputFilterArr);
    }

    @Override // a.fc0
    public final void t(boolean z) {
        if (!(xc0.j != null)) {
            return;
        }
        this.e.t(z);
    }

    @Override // a.fc0
    public final void w(boolean z) {
        boolean z2 = !(xc0.j != null);
        ld0 ld0Var = this.e;
        if (z2) {
            ld0Var.g = z;
        } else {
            ld0Var.w(z);
        }
    }
}
