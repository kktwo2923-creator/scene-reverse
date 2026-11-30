package a;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class mc0 extends nv1 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mc0(int i) {
        super(1);
        this.d = i;
    }

    @Override // a.nv1
    public final void Z(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        float cos;
        float f2;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                RectF f3 = nv1.f(tabLayout, view);
                RectF f4 = nv1.f(tabLayout, view2);
                if (f3.left < f4.left) {
                    double d = (f * 3.141592653589793d) / 2.0d;
                    f2 = (float) (1.0d - Math.cos(d));
                    cos = (float) Math.sin(d);
                } else {
                    double d2 = (f * 3.141592653589793d) / 2.0d;
                    float sin = (float) Math.sin(d2);
                    cos = (float) (1.0d - Math.cos(d2));
                    f2 = sin;
                }
                drawable.setBounds(hm.c(f2, (int) f3.left, (int) f4.left), drawable.getBounds().top, hm.c(cos, (int) f3.right, (int) f4.right), drawable.getBounds().bottom);
                break;
            default:
                if (f >= 0.5f) {
                    view = view2;
                }
                RectF f5 = nv1.f(tabLayout, view);
                float b = f < 0.5f ? hm.b(1.0f, 0.0f, 0.0f, 0.5f, f) : hm.b(0.0f, 1.0f, 0.5f, 1.0f, f);
                drawable.setBounds((int) f5.left, drawable.getBounds().top, (int) f5.right, drawable.getBounds().bottom);
                drawable.setAlpha((int) (b * 255.0f));
                break;
        }
    }
}
