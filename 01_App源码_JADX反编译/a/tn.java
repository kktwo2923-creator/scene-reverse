package a;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class tn {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f591a;
    public final ux0 b;

    public tn(TextView textView) {
        this.f591a = textView;
        this.b = new ux0(textView);
    }

    public final void a(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = this.f591a.getContext().obtainStyledAttributes(attributeSet, mb1.i, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            c(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(boolean z) {
        ((fc0) this.b.d).t(z);
    }

    public final void c(boolean z) {
        ((fc0) this.b.d).w(z);
    }
}
