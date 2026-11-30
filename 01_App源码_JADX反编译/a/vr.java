package a;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class vr implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ as d;

    public /* synthetic */ vr(as asVar, int i) {
        this.c = i;
        this.d = asVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        Rect rect;
        WindowMetrics currentWindowMetrics;
        int i = this.c;
        as asVar = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (asVar.i != null && (context = asVar.h) != null) {
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (Build.VERSION.SDK_INT >= 30) {
                        currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                        rect = currentWindowMetrics.getBounds();
                    } else {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        rect = new Rect();
                        rect.right = point.x;
                        rect.bottom = point.y;
                    }
                    int height = rect.height();
                    int[] iArr = new int[2];
                    zr zrVar = asVar.i;
                    zrVar.getLocationOnScreen(iArr);
                    int height2 = (height - (zrVar.getHeight() + iArr[1])) + ((int) zrVar.getTranslationY());
                    int i2 = asVar.p;
                    if (height2 < i2) {
                        ViewGroup.LayoutParams layoutParams = zrVar.getLayoutParams();
                        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                            Log.w(as.z, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                            break;
                        } else {
                            int i3 = asVar.p;
                            asVar.q = i3;
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.bottomMargin = (i3 - height2) + marginLayoutParams.bottomMargin;
                            zrVar.requestLayout();
                            break;
                        }
                    } else {
                        asVar.q = i2;
                        break;
                    }
                }
                break;
            case 1:
                asVar.b();
                break;
            default:
                zr zrVar2 = asVar.i;
                if (zrVar2 != null) {
                    ViewParent parent = zrVar2.getParent();
                    zr zrVar3 = asVar.i;
                    if (parent != null) {
                        zrVar3.setVisibility(0);
                    }
                    if (zrVar3.getAnimationMode() != 1) {
                        int height3 = zrVar3.getHeight();
                        ViewGroup.LayoutParams layoutParams2 = zrVar3.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            height3 += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        zrVar3.setTranslationY(height3);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setIntValues(height3, 0);
                        valueAnimator.setInterpolator(asVar.e);
                        valueAnimator.setDuration(asVar.c);
                        valueAnimator.addListener(new rr(asVar, 0));
                        valueAnimator.addUpdateListener(new sr(asVar, height3));
                        valueAnimator.start();
                        break;
                    } else {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.setInterpolator(asVar.d);
                        ofFloat.addUpdateListener(new qr(asVar, 0));
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                        ofFloat2.setInterpolator(asVar.f);
                        ofFloat2.addUpdateListener(new qr(asVar, 1));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ofFloat, ofFloat2);
                        animatorSet.setDuration(asVar.f29a);
                        animatorSet.addListener(new rr(asVar, 1));
                        animatorSet.start();
                        break;
                    }
                }
                break;
        }
    }
}
