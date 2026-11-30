package a;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class vn {

    /* renamed from: a, reason: collision with root package name */
    public final ImageView f653a;
    public rp1 b;
    public int c = 0;

    public vn(ImageView imageView) {
        this.f653a = imageView;
    }

    public final void a() {
        rp1 rp1Var;
        ImageView imageView = this.f653a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            mb0.a(drawable);
        }
        if (drawable == null || (rp1Var = this.b) == null) {
            return;
        }
        qn.e(drawable, rp1Var, imageView.getDrawableState());
    }

    public final void b(AttributeSet attributeSet, int i) {
        int x;
        ImageView imageView = this.f653a;
        Context context = imageView.getContext();
        int[] iArr = mb1.f;
        ql G = ql.G(context, attributeSet, iArr, i);
        qt1.n(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) G.e, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (x = G.x(1, -1)) != -1 && (drawable = q30.V(imageView.getContext(), x)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                mb0.a(drawable);
            }
            if (G.C(2)) {
                wu0.c(imageView, G.i(2));
            }
            if (G.C(3)) {
                wu0.d(imageView, mb0.b(G.o(3, -1), null));
            }
            G.K();
        } catch (Throwable th) {
            G.K();
            throw th;
        }
    }

    public final void c(int i) {
        ImageView imageView = this.f653a;
        if (i != 0) {
            Drawable V = q30.V(imageView.getContext(), i);
            if (V != null) {
                mb0.a(V);
            }
            imageView.setImageDrawable(V);
        } else {
            imageView.setImageDrawable(null);
        }
        a();
    }
}
