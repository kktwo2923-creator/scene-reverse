package a;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class ur implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        int i = message.what;
        int i2 = 1;
        int i3 = 0;
        if (i == 0) {
            as asVar = (as) message.obj;
            zr zrVar = asVar.i;
            if (zrVar.getParent() == null) {
                ViewGroup.LayoutParams layoutParams = zrVar.getLayoutParams();
                if (layoutParams instanceof sz) {
                    sz szVar = (sz) layoutParams;
                    BaseTransientBottomBar$Behavior baseTransientBottomBar$Behavior = new BaseTransientBottomBar$Behavior();
                    of ofVar = baseTransientBottomBar$Behavior.j;
                    ofVar.getClass();
                    ofVar.c = asVar.t;
                    baseTransientBottomBar$Behavior.b = new wr(asVar);
                    szVar.b(baseTransientBottomBar$Behavior);
                    szVar.g = 80;
                }
                zrVar.m = true;
                asVar.g.addView(zrVar);
                zrVar.m = false;
                asVar.e();
                zrVar.setVisibility(4);
            }
            WeakHashMap weakHashMap = qt1.f501a;
            if (bt1.c(zrVar)) {
                asVar.d();
            } else {
                asVar.r = true;
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        as asVar2 = (as) message.obj;
        int i4 = message.arg1;
        AccessibilityManager accessibilityManager = asVar2.s;
        if (accessibilityManager == null || ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) != null && enabledAccessibilityServiceList.isEmpty())) {
            zr zrVar2 = asVar2.i;
            if (zrVar2.getVisibility() == 0) {
                if (zrVar2.getAnimationMode() == 1) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    ofFloat.setInterpolator(asVar2.d);
                    ofFloat.addUpdateListener(new qr(asVar2, 0));
                    ofFloat.setDuration(asVar2.b);
                    ofFloat.addListener(new pr(asVar2, i4, i3));
                    ofFloat.start();
                } else {
                    ValueAnimator valueAnimator = new ValueAnimator();
                    int height = zrVar2.getHeight();
                    ViewGroup.LayoutParams layoutParams2 = zrVar2.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        height += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                    }
                    valueAnimator.setIntValues(0, height);
                    valueAnimator.setInterpolator(asVar2.e);
                    valueAnimator.setDuration(asVar2.c);
                    valueAnimator.addListener(new pr(asVar2, i4, i2));
                    valueAnimator.addUpdateListener(new tr(asVar2));
                    valueAnimator.start();
                }
                return true;
            }
        }
        asVar2.b();
        return true;
    }
}
