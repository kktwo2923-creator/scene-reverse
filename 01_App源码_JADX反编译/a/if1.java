package a;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes.dex */
public final class if1 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final float f244a;

    public if1(float f) {
        this.f244a = f;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        xk1.A(view, "view");
        xk1.A(outline, "outline");
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f244a);
    }
}
