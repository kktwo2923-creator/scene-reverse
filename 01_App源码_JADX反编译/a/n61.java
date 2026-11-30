package a;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes.dex */
public abstract class n61 {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.recyclerview.widget.a f404a;
    public int b = Integer.MIN_VALUE;
    public final Rect c = new Rect();

    public n61(androidx.recyclerview.widget.a aVar) {
        this.f404a = aVar;
    }

    public static m61 a(androidx.recyclerview.widget.a aVar) {
        return new m61(aVar, 0);
    }

    public static m61 b(androidx.recyclerview.widget.a aVar, int i) {
        if (i == 0) {
            return a(aVar);
        }
        if (i == 1) {
            return c(aVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static m61 c(androidx.recyclerview.widget.a aVar) {
        return new m61(aVar, 1);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public final int k() {
        if (Integer.MIN_VALUE == this.b) {
            return 0;
        }
        return j() - this.b;
    }

    public abstract int l(View view);

    public abstract int m(View view);

    public abstract void n(int i);
}
