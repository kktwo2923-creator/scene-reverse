package a;

import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class pu1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f474a;
    public int b;
    public int c;
    public int d;

    public pu1(View view) {
        this.f474a = view;
    }

    public final void a() {
        int i = this.d;
        View view = this.f474a;
        int top = i - (view.getTop() - this.b);
        WeakHashMap weakHashMap = qt1.f501a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.c));
    }
}
