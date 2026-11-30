package a;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final /* synthetic */ class at implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ at(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        Activity activity;
        sn snVar;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                bt btVar = (bt) this.d;
                xk1.A(btVar, "this$0");
                btVar.b();
                return true;
            default:
                tb1 tb1Var = (tb1) this.d;
                ExecutorService executorService = tb1.q;
                xk1.A(tb1Var, "this$0");
                if (!tb1Var.e && tb1Var.f580a.getWidth() > 0 && tb1Var.f580a.getHeight() > 0 && tb1Var.f580a.isAttachedToWindow()) {
                    Context context = tb1Var.f580a.getContext();
                    while (true) {
                        if (!(context instanceof ContextWrapper)) {
                            activity = null;
                        } else if (context instanceof Activity) {
                            activity = (Activity) context;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    }
                    if (activity != null && !activity.isInPictureInPictureMode() && !activity.isInMultiWindowMode()) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (uptimeMillis - tb1Var.g >= 33 && !tb1Var.k) {
                            tb1Var.g = uptimeMillis;
                            int width = (int) (tb1Var.f580a.getWidth() * tb1Var.c);
                            if (width < 1) {
                                width = 1;
                            }
                            int height = (int) (tb1Var.f580a.getHeight() * tb1Var.c);
                            if (height < 1) {
                                height = 1;
                            }
                            synchronized (tb1Var.i) {
                                try {
                                    snVar = tb1Var.j;
                                    if (snVar != null && ((Bitmap) snVar.d).getWidth() == width && ((Bitmap) snVar.d).getHeight() == height) {
                                        tb1Var.j = null;
                                    } else {
                                        if (snVar != null) {
                                            snVar.E();
                                        }
                                        tb1Var.j = null;
                                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                        Bitmap createBitmap = Bitmap.createBitmap(width, height, config);
                                        xk1.z(createBitmap, "createBitmap(w, h, Bitmap.Config.ARGB_8888)");
                                        Bitmap createBitmap2 = Bitmap.createBitmap(width, height, config);
                                        xk1.z(createBitmap2, "createBitmap(w, h, Bitmap.Config.ARGB_8888)");
                                        snVar = new sn(createBitmap, createBitmap2);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            ArrayList M0 = xk1.M0(tb1Var.f580a);
                            try {
                                try {
                                    tb1Var.e = true;
                                    ViewParent parent = tb1Var.f580a.getParent();
                                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                                    if (viewGroup != null) {
                                        Rect rect = new Rect();
                                        tb1Var.f580a.getGlobalVisibleRect(rect);
                                        Rect rect2 = new Rect();
                                        int childCount = viewGroup.getChildCount();
                                        for (int indexOfChild = viewGroup.indexOfChild(tb1Var.f580a) + 1; indexOfChild < childCount; indexOfChild++) {
                                            View childAt = viewGroup.getChildAt(indexOfChild);
                                            if (childAt.getVisibility() == 0 && childAt.getGlobalVisibleRect(rect2) && Rect.intersects(rect, rect2)) {
                                                M0.add(childAt);
                                            }
                                        }
                                    }
                                    Iterator it = M0.iterator();
                                    while (it.hasNext()) {
                                        ((View) it.next()).setVisibility(4);
                                    }
                                    int i = 2;
                                    tb1Var.f580a.getLocationInWindow(new int[2]);
                                    Canvas canvas = new Canvas((Bitmap) snVar.d);
                                    canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                                    float f = tb1Var.c;
                                    canvas.scale(f, f);
                                    canvas.translate(-r7[0], -r7[1]);
                                    canvas.clipRect(0.0f, 0.0f, tb1Var.f580a.getWidth(), tb1Var.f580a.getHeight());
                                    tb1Var.f580a.getRootView().draw(canvas);
                                    Iterator it2 = M0.iterator();
                                    while (it2.hasNext()) {
                                        ((View) it2.next()).setVisibility(0);
                                    }
                                    tb1Var.e = false;
                                    tb1Var.k = true;
                                    tb1.q.submit(new b50(snVar, tb1Var, tb1Var.l, i));
                                } catch (Exception unused) {
                                    synchronized (tb1Var.i) {
                                        snVar.E();
                                        tb1Var.j = null;
                                        Iterator it3 = M0.iterator();
                                        while (it3.hasNext()) {
                                            ((View) it3.next()).setVisibility(0);
                                        }
                                        tb1Var.e = false;
                                    }
                                }
                            } catch (Throwable th2) {
                                Iterator it4 = M0.iterator();
                                while (it4.hasNext()) {
                                    ((View) it4.next()).setVisibility(0);
                                }
                                tb1Var.e = false;
                                throw th2;
                            }
                        }
                    }
                }
                return true;
        }
    }
}
