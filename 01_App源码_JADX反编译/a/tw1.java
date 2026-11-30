package a;

import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class tw1 extends WindowInsetsAnimation$Callback {

    /* renamed from: a, reason: collision with root package name */
    public final mv0 f600a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public tw1(mv0 mv0Var) {
        super(0);
        this.d = new HashMap();
        this.f600a = mv0Var;
    }

    public final ww1 a(WindowInsetsAnimation windowInsetsAnimation) {
        ww1 ww1Var = (ww1) this.d.get(windowInsetsAnimation);
        if (ww1Var == null) {
            ww1Var = new ww1(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                ww1Var.f694a = new uw1(windowInsetsAnimation);
            }
            this.d.put(windowInsetsAnimation, ww1Var);
        }
        return ww1Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        mv0 mv0Var = this.f600a;
        a(windowInsetsAnimation);
        mv0Var.b.setTranslationY(0.0f);
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        mv0 mv0Var = this.f600a;
        a(windowInsetsAnimation);
        View view = mv0Var.b;
        int[] iArr = mv0Var.e;
        view.getLocationOnScreen(iArr);
        mv0Var.c = iArr[1];
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        float fraction;
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation l = d0.l(list.get(size));
            ww1 a2 = a(l);
            fraction = l.getFraction();
            a2.f694a.d(fraction);
            this.c.add(a2);
        }
        mv0 mv0Var = this.f600a;
        lx1 h = lx1.h(null, windowInsets);
        mv0Var.a(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        Insets lowerBound;
        Insets upperBound;
        mv0 mv0Var = this.f600a;
        a(windowInsetsAnimation);
        lowerBound = bounds.getLowerBound();
        lv0 c = lv0.c(lowerBound);
        upperBound = bounds.getUpperBound();
        lv0 c2 = lv0.c(upperBound);
        View view = mv0Var.b;
        int[] iArr = mv0Var.e;
        view.getLocationOnScreen(iArr);
        int i = mv0Var.c - iArr[1];
        mv0Var.d = i;
        view.setTranslationY(i);
        d0.n();
        return d0.j(c.d(), c2.d());
    }
}
