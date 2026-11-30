package a;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes.dex */
public final class t extends ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    public final int f568a;
    public final i0 b;
    public final int c;

    public t(int i, i0 i0Var, int i2) {
        this.f568a = i;
        this.b = i0Var;
        this.c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f568a);
        this.b.f230a.performAction(this.c, bundle);
    }
}
