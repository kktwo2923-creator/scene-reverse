package a;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class zv0 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a, reason: collision with root package name */
    public boolean f780a = true;
    public final /* synthetic */ aw0 b;

    public zv0(aw0 aw0Var) {
        this.b = aw0Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        aw0 aw0Var;
        View l;
        vc1 M;
        if (!this.f780a || (l = (aw0Var = this.b).l(motionEvent)) == null || (M = aw0Var.q.M(l)) == null) {
            return;
        }
        yv0 yv0Var = aw0Var.m;
        RecyclerView recyclerView = aw0Var.q;
        yv0Var.d(recyclerView, M);
        WeakHashMap weakHashMap = qt1.f501a;
        if ((yv0.b(995391, zs1.d(recyclerView)) & 16711680) != 0) {
            int pointerId = motionEvent.getPointerId(0);
            int i = aw0Var.l;
            if (pointerId == i) {
                int findPointerIndex = motionEvent.findPointerIndex(i);
                float x = motionEvent.getX(findPointerIndex);
                float y = motionEvent.getY(findPointerIndex);
                aw0Var.d = x;
                aw0Var.e = y;
                aw0Var.i = 0.0f;
                aw0Var.h = 0.0f;
                uk1 uk1Var = (uk1) aw0Var.m;
                tk1 tk1Var = uk1Var.e;
                if (tk1Var != null ? tk1Var.a() : uk1Var.f) {
                    aw0Var.q(M, 2);
                }
            }
        }
    }
}
