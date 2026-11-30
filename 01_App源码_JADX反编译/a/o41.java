package a;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class o41 {

    /* renamed from: a, reason: collision with root package name */
    public final sk1 f432a = new sk1();
    public final sk1 b = new sk1();

    public static o41 a(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return b(context, resourceId);
    }

    public static o41 b(Context context, int i) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (loadAnimator instanceof AnimatorSet) {
                return c(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return c(arrayList);
        } catch (Exception e) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i), e);
            return null;
        }
    }

    public static o41 c(ArrayList arrayList) {
        o41 o41Var = new o41();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Animator animator = (Animator) arrayList.get(i);
            if (!(animator instanceof ObjectAnimator)) {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            o41Var.b.put(objectAnimator.getPropertyName(), objectAnimator.getValues());
            String propertyName = objectAnimator.getPropertyName();
            long startDelay = objectAnimator.getStartDelay();
            long duration = objectAnimator.getDuration();
            TimeInterpolator interpolator = objectAnimator.getInterpolator();
            if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
                interpolator = hm.b;
            } else if (interpolator instanceof AccelerateInterpolator) {
                interpolator = hm.c;
            } else if (interpolator instanceof DecelerateInterpolator) {
                interpolator = hm.d;
            }
            p41 p41Var = new p41();
            p41Var.d = 0;
            p41Var.e = 1;
            p41Var.f453a = startDelay;
            p41Var.b = duration;
            p41Var.c = interpolator;
            p41Var.d = objectAnimator.getRepeatCount();
            p41Var.e = objectAnimator.getRepeatMode();
            o41Var.f432a.put(propertyName, p41Var);
        }
        return o41Var;
    }

    public final p41 d(String str) {
        sk1 sk1Var = this.f432a;
        if (sk1Var.getOrDefault(str, null) != null) {
            return (p41) sk1Var.getOrDefault(str, null);
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o41) {
            return this.f432a.equals(((o41) obj).f432a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f432a.hashCode();
    }

    public final String toString() {
        return "\n" + o41.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f432a + "}\n";
    }
}
