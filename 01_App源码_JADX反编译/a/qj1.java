package a;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.omarea.vtools.R;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class qj1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f491a;
    public int b;
    public boolean c;
    public as0 d;
    public wr0 e;
    public wr0 f;
    public final Context g;
    public List h;
    public int i;
    public final LinkedHashSet j;
    public PopupWindow k;
    public pj1 l;
    public long m;

    public qj1(View view) {
        xk1.A(view, "anchor");
        this.f491a = view;
        Context context = view.getContext();
        xk1.z(context, "anchor.context");
        this.g = context;
        this.h = ud0.c;
        this.i = -1;
        this.j = new LinkedHashSet();
        view.addOnAttachStateChangeListener(new mu(3, this));
    }

    public final int a(int i) {
        return (int) ((i * this.f491a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void b(List list) {
        xk1.A(list, "items");
        mj1 mj1Var = (mj1) ww.z2(this.h, this.i);
        String str = mj1Var != null ? mj1Var.c : null;
        this.h = list;
        int i = -1;
        if (str != null) {
            Iterator it = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (xk1.g(((mj1) it.next()).c, str)) {
                    i = i2;
                    break;
                }
                i2++;
            }
        }
        this.i = i;
        HashSet hashSet = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str2 = ((mj1) it2.next()).c;
            if (str2 != null) {
                hashSet.add(str2);
            }
        }
        this.j.retainAll(hashSet);
    }

    public final void c() {
        int a2;
        if (!this.f491a.isEnabled() || this.h.isEmpty()) {
            return;
        }
        ListView listView = new ListView(this.g);
        listView.setDivider(null);
        listView.setBackgroundResource(R.drawable.select_popup_bg);
        listView.setClipToOutline(true);
        pj1 pj1Var = new pj1(this);
        this.l = pj1Var;
        listView.setAdapter((ListAdapter) pj1Var);
        listView.setOnItemClickListener(new nj1(0, this));
        if (!this.c) {
            int i = this.i;
            if (i < 0) {
                i = 0;
            }
            listView.setSelection(i);
        }
        int i2 = this.b;
        if (i2 <= 0 && (i2 = this.f491a.getWidth()) < (a2 = a(150))) {
            i2 = a2;
        }
        listView.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(a(320), Integer.MIN_VALUE));
        int measuredHeight = listView.getMeasuredHeight();
        int[] iArr = new int[2];
        this.f491a.getLocationOnScreen(iArr);
        int height = (this.f491a.getResources().getDisplayMetrics().heightPixels - iArr[1]) - this.f491a.getHeight();
        int i3 = iArr[1];
        boolean z = height < measuredHeight && i3 > height;
        if (z) {
            height = i3;
        }
        int a3 = height - a(8);
        int a4 = a(48);
        if (a3 < a4) {
            a3 = a4;
        }
        if (measuredHeight > a3) {
            measuredHeight = a3;
        }
        int a5 = z ? -(a(4) + this.f491a.getHeight() + measuredHeight) : a(4);
        PopupWindow popupWindow = new PopupWindow((View) listView, i2, measuredHeight, false);
        popupWindow.setElevation(a(8));
        Context context = this.g;
        Object obj = gz.f201a;
        popupWindow.setBackgroundDrawable(ez.b(context, R.drawable.select_popup_bg));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: a.oj1
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                qj1 qj1Var = qj1.this;
                xk1.A(qj1Var, "this$0");
                qj1Var.m = SystemClock.uptimeMillis();
                qj1Var.k = null;
                qj1Var.l = null;
                wr0 wr0Var = qj1Var.f;
                if (wr0Var != null) {
                    wr0Var.i(Boolean.FALSE);
                }
            }
        });
        this.k = popupWindow;
        wr0 wr0Var = this.f;
        if (wr0Var != null) {
            wr0Var.i(Boolean.TRUE);
        }
        popupWindow.showAsDropDown(this.f491a, 0, a5);
    }
}
