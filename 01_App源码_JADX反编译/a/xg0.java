package a;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class xg0 {
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public float j;
    public float k;
    public int l;
    public int m;
    public int o;
    public int p;
    public boolean q;
    public boolean r;

    /* renamed from: a, reason: collision with root package name */
    public int f711a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MIN_VALUE;
    public int d = Integer.MIN_VALUE;
    public final ArrayList n = new ArrayList();

    public final int a() {
        return this.h - this.i;
    }

    public final void b(View view, int i, int i2, int i3, int i4) {
        wg0 wg0Var = (wg0) view.getLayoutParams();
        this.f711a = Math.min(this.f711a, (view.getLeft() - wg0Var.m()) - i);
        this.b = Math.min(this.b, (view.getTop() - wg0Var.q()) - i2);
        this.c = Math.max(this.c, wg0Var.a() + view.getRight() + i3);
        this.d = Math.max(this.d, wg0Var.k() + view.getBottom() + i4);
    }
}
