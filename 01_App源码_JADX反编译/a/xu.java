package a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class xu extends rq1 {
    public static final tu A;
    public static final tu B;
    public static final tu C;
    public static final tu D;
    public static final tu E;
    public static final String[] z = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    static {
        new su(0);
        A = new tu(PointF.class, "topLeft", 0);
        B = new tu(PointF.class, "bottomRight", 1);
        C = new tu(PointF.class, "bottomRight", 2);
        D = new tu(PointF.class, "topLeft", 3);
        E = new tu(PointF.class, "position", 4);
    }

    public static void H(yq1 yq1Var) {
        View view = yq1Var.b;
        WeakHashMap weakHashMap = qt1.f501a;
        if (!bt1.c(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap hashMap = yq1Var.f748a;
        hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        hashMap.put("android:changeBounds:parent", yq1Var.b.getParent());
    }

    @Override // a.rq1
    public final void d(yq1 yq1Var) {
        H(yq1Var);
    }

    @Override // a.rq1
    public final void g(yq1 yq1Var) {
        H(yq1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a.rq1
    public final Animator k(ViewGroup viewGroup, yq1 yq1Var, yq1 yq1Var2) {
        int i;
        xu xuVar;
        ObjectAnimator ofObject;
        if (yq1Var == null || yq1Var2 == null) {
            return null;
        }
        HashMap hashMap = yq1Var.f748a;
        HashMap hashMap2 = yq1Var2.f748a;
        ViewGroup viewGroup2 = (ViewGroup) hashMap.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) hashMap2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        Rect rect = (Rect) hashMap.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) hashMap2.get("android:changeBounds:bounds");
        int i2 = rect.left;
        int i3 = rect2.left;
        int i4 = rect.top;
        int i5 = rect2.top;
        int i6 = rect.right;
        int i7 = rect2.right;
        int i8 = rect.bottom;
        int i9 = rect2.bottom;
        int i10 = i6 - i2;
        int i11 = i8 - i4;
        int i12 = i7 - i3;
        int i13 = i9 - i5;
        Rect rect3 = (Rect) hashMap.get("android:changeBounds:clip");
        Rect rect4 = (Rect) hashMap2.get("android:changeBounds:clip");
        if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
            i = 0;
        } else {
            i = (i2 == i3 && i4 == i5) ? 0 : 1;
            if (i6 != i7 || i8 != i9) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        int i14 = i;
        if (i14 <= 0) {
            return null;
        }
        View view = yq1Var2.b;
        gv1.a(view, i2, i4, i6, i8);
        if (i14 != 2) {
            xuVar = this;
            if (i2 == i3 && i4 == i5) {
                xuVar.v.getClass();
                ofObject = ObjectAnimator.ofObject(view, C, (TypeConverter) null, fc0.h(i6, i8, i7, i9));
            } else {
                xuVar.v.getClass();
                ofObject = ObjectAnimator.ofObject(view, D, (TypeConverter) null, fc0.h(i2, i4, i3, i5));
            }
        } else if (i10 == i12 && i11 == i13) {
            xuVar = this;
            xuVar.v.getClass();
            ofObject = ObjectAnimator.ofObject(view, E, (TypeConverter) null, fc0.h(i2, i4, i3, i5));
        } else {
            xuVar = this;
            wu wuVar = new wu();
            wuVar.e = view;
            xuVar.v.getClass();
            ObjectAnimator ofObject2 = ObjectAnimator.ofObject(wuVar, A, (TypeConverter) null, fc0.h(i2, i4, i3, i5));
            xuVar.v.getClass();
            ObjectAnimator ofObject3 = ObjectAnimator.ofObject(wuVar, B, (TypeConverter) null, fc0.h(i6, i8, i7, i9));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofObject2, ofObject3);
            animatorSet.addListener(new uu(wuVar));
            ofObject = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            bu1.a(viewGroup4, true);
            xuVar.a(new vu(viewGroup4));
        }
        return ofObject;
    }

    @Override // a.rq1
    public final String[] p() {
        return z;
    }
}
