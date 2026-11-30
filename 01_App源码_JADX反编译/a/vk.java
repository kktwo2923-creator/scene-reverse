package a;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class vk implements View.OnTouchListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vk(Object obj, int i, Object obj2) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        wy0 wy0Var;
        int i = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                al alVar = (al) obj2;
                wk wkVar = (wk) obj;
                xk1.A(alVar, "this$0");
                xk1.A(wkVar, "this$1");
                yc1 yc1Var = alVar.C;
                if (yc1Var != null) {
                    View view2 = wkVar.f642a;
                    xk1.z(view2, "itemView");
                    xk1.z(motionEvent, "event");
                    if (((Boolean) yc1Var.c.b()).booleanValue()) {
                        int actionMasked = motionEvent.getActionMasked();
                        nx nxVar = yc1Var.n;
                        RecyclerView recyclerView = yc1Var.f740a;
                        if (actionMasked != 0) {
                            if (actionMasked != 1) {
                                if (actionMasked != 2) {
                                    if (actionMasked != 3) {
                                    }
                                } else if (yc1Var.h) {
                                    yc1Var.l = motionEvent.getRawY();
                                    yc1Var.m = motionEvent.getRawX();
                                    yc1Var.a(yc1Var.b());
                                }
                            }
                            if (yc1Var.h) {
                                yc1Var.h = false;
                                yc1Var.j = -1;
                                recyclerView.removeCallbacks(nxVar);
                                recyclerView.requestDisallowInterceptTouchEvent(false);
                            }
                        } else {
                            CompoundButton compoundButton = (CompoundButton) view2.findViewById(yc1Var.b);
                            if (compoundButton != null && compoundButton.getVisibility() == 0 && motionEvent.getX() >= compoundButton.getLeft() - yc1Var.e) {
                                recyclerView.getClass();
                                vc1 N = RecyclerView.N(view2);
                                int c = N != null ? N.c() : -1;
                                if (c != -1) {
                                    yc1Var.h = true;
                                    yc1Var.i = !compoundButton.isChecked();
                                    yc1Var.j = -1;
                                    recyclerView.getLocationOnScreen(yc1Var.k);
                                    yc1Var.l = motionEvent.getRawY();
                                    yc1Var.m = motionEvent.getRawX();
                                    recyclerView.setScrollState(0);
                                    uc1 uc1Var = recyclerView.g0;
                                    uc1Var.i.removeCallbacks(uc1Var);
                                    uc1Var.e.abortAnimation();
                                    androidx.recyclerview.widget.a aVar = recyclerView.p;
                                    if (aVar != null && (wy0Var = aVar.g) != null) {
                                        wy0Var.h();
                                    }
                                    recyclerView.requestDisallowInterceptTouchEvent(true);
                                    yc1Var.a(c);
                                    recyclerView.postOnAnimation(nxVar);
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 1:
                sj0 sj0Var = (sj0) obj;
                WindowManager windowManager = sj0.n;
                xk1.A(sj0Var, "this$0");
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                Rect rect = new Rect();
                ((View) obj2).getGlobalVisibleRect(rect);
                if (!rect.contains(x, y)) {
                    sj0Var.a();
                    break;
                }
                break;
            default:
                uj0 uj0Var = (uj0) obj;
                WindowManager windowManager2 = uj0.e;
                xk1.A(uj0Var, "this$0");
                int x2 = (int) motionEvent.getX();
                int y2 = (int) motionEvent.getY();
                Rect rect2 = new Rect();
                ((View) obj2).getGlobalVisibleRect(rect2);
                if (!rect2.contains(x2, y2)) {
                    uj0Var.a();
                    break;
                }
                break;
        }
        return false;
    }
}
