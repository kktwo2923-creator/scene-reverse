package com.omarea.ui;

import a.bz0;
import a.fz;
import a.gz;
import a.if1;
import a.lr0;
import a.mw;
import a.wr0;
import a.xk1;
import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class TabBarView extends LinearLayout {
    public static final /* synthetic */ int o = 0;
    public wr0 c;
    public wr0 d;
    public lr0 e;
    public lr0 f;
    public int g;
    public int h;
    public int i;
    public final LinearLayout j;
    public final ImageView k;
    public final TextView l;
    public FrameLayout m;
    public final LinearLayout n;

    public TabBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = 10;
        this.i = -1;
        this.n = new LinearLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        TypedValue typedValue = new TypedValue();
        linearLayout.getContext().getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
        linearLayout.setBackgroundResource(typedValue.resourceId);
        linearLayout.setOnClickListener(new mw(16, this));
        linearLayout.setOnLongClickListener(new bz0(1, this));
        this.j = linearLayout;
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(com.omarea.vtools.R.drawable.icon_add);
        imageView.setColorFilter(c(R.attr.textColorSecondary));
        int b = b(10);
        imageView.setPadding(b, b, b, b);
        this.k = imageView;
        TextView textView = new TextView(getContext());
        textView.setText("新标签页");
        textView.setTextSize(14.0f);
        textView.setTextColor(c(R.attr.textColorSecondary));
        this.l = textView;
        LinearLayout linearLayout2 = this.j;
        if (linearLayout2 == null) {
            xk1.C1("addButton");
            throw null;
        }
        ImageView imageView2 = this.k;
        if (imageView2 == null) {
            xk1.C1("addButtonIcon");
            throw null;
        }
        linearLayout2.addView(imageView2, new LinearLayout.LayoutParams(b(40), b(40)));
        LinearLayout linearLayout3 = this.j;
        if (linearLayout3 == null) {
            xk1.C1("addButton");
            throw null;
        }
        TextView textView2 = this.l;
        if (textView2 == null) {
            xk1.C1("addButtonLabel");
            throw null;
        }
        linearLayout3.addView(textView2);
        LinearLayout linearLayout4 = this.j;
        if (linearLayout4 == null) {
            xk1.C1("addButton");
            throw null;
        }
        linearLayout4.setOutlineProvider(new if1(b(20)));
        LinearLayout linearLayout5 = this.j;
        if (linearLayout5 == null) {
            xk1.C1("addButton");
            throw null;
        }
        linearLayout5.setClipToOutline(true);
        a();
    }

    public static TextView e(View view) {
        LinearLayout linearLayout = view instanceof LinearLayout ? (LinearLayout) view : null;
        View childAt = linearLayout != null ? linearLayout.getChildAt(0) : null;
        if (childAt instanceof TextView) {
            return (TextView) childAt;
        }
        return null;
    }

    public final void a() {
        int i = this.h;
        boolean z = i == 0;
        setOrientation(i);
        setGravity(z ? 16 : 1);
        int i2 = this.h;
        LinearLayout linearLayout = this.n;
        linearLayout.setOrientation(i2);
        linearLayout.setGravity(z ? 16 : 1);
        FrameLayout frameLayout = this.m;
        if (frameLayout != null) {
            frameLayout.removeView(linearLayout);
            FrameLayout frameLayout2 = this.m;
            if (frameLayout2 == null) {
                xk1.C1("scrollView");
                throw null;
            }
            removeView(frameLayout2);
            LinearLayout linearLayout2 = this.j;
            if (linearLayout2 == null) {
                xk1.C1("addButton");
                throw null;
            }
            removeView(linearLayout2);
        }
        FrameLayout horizontalScrollView = z ? new HorizontalScrollView(getContext()) : new ScrollView(getContext());
        this.m = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        FrameLayout frameLayout3 = this.m;
        if (frameLayout3 == null) {
            xk1.C1("scrollView");
            throw null;
        }
        frameLayout3.setVerticalScrollBarEnabled(false);
        FrameLayout frameLayout4 = this.m;
        if (frameLayout4 == null) {
            xk1.C1("scrollView");
            throw null;
        }
        frameLayout4.addView(linearLayout, new FrameLayout.LayoutParams(z ? -2 : -1, z ? -1 : -2));
        FrameLayout frameLayout5 = this.m;
        if (frameLayout5 == null) {
            xk1.C1("scrollView");
            throw null;
        }
        addView(frameLayout5, new LinearLayout.LayoutParams(z ? 0 : -1, z ? -1 : 0, 1.0f));
        LinearLayout linearLayout3 = this.j;
        if (linearLayout3 == null) {
            xk1.C1("addButton");
            throw null;
        }
        addView(linearLayout3, new LinearLayout.LayoutParams(z ? b(40) : -1, b(40)));
        TextView textView = this.l;
        if (textView == null) {
            xk1.C1("addButtonLabel");
            throw null;
        }
        textView.setVisibility(z ? 8 : 0);
        int childCount = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            LinearLayout linearLayout4 = childAt instanceof LinearLayout ? (LinearLayout) childAt : null;
            if (linearLayout4 != null) {
                linearLayout4.setLayoutParams(d());
                TextView e = e(linearLayout4);
                if (e != null) {
                    e.setLayoutParams(this.h == 0 ? new LinearLayout.LayoutParams(-2, -2) : new LinearLayout.LayoutParams(0, -2, 1.0f));
                }
            }
        }
    }

    public final int b(int i) {
        return (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final int c(int i) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i, typedValue, true);
        int i2 = typedValue.type;
        if (i2 >= 28 && i2 <= 31) {
            return typedValue.data;
        }
        Context context = getContext();
        int i3 = typedValue.resourceId;
        Object obj = gz.f201a;
        return fz.a(context, i3);
    }

    public final LinearLayout.LayoutParams d() {
        if (!(this.h == 0)) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = b(4);
            return layoutParams;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams2.setMarginEnd(b(4));
        layoutParams2.topMargin = b(5);
        layoutParams2.bottomMargin = b(5);
        return layoutParams2;
    }

    public final void f() {
        boolean z = getTabCount() >= this.g;
        LinearLayout linearLayout = this.j;
        if (linearLayout == null) {
            xk1.C1("addButton");
            throw null;
        }
        linearLayout.setEnabled(!z);
        LinearLayout linearLayout2 = this.j;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(z ? 0.35f : 1.0f);
        } else {
            xk1.C1("addButton");
            throw null;
        }
    }

    public final int getMaxTabs() {
        return this.g;
    }

    public final lr0 getOnTabAddLongClicked() {
        return this.f;
    }

    public final lr0 getOnTabAdded() {
        return this.e;
    }

    public final wr0 getOnTabClosed() {
        return this.d;
    }

    public final wr0 getOnTabSelected() {
        return this.c;
    }

    public final int getSelectedIndex() {
        return this.i;
    }

    public final int getTabCount() {
        return this.n.getChildCount();
    }

    public final int getTabOrientation() {
        return this.h;
    }

    public final void setMaxTabs(int i) {
        this.g = i;
        f();
    }

    public final void setOnTabAddLongClicked(lr0 lr0Var) {
        this.f = lr0Var;
    }

    public final void setOnTabAdded(lr0 lr0Var) {
        this.e = lr0Var;
    }

    public final void setOnTabClosed(wr0 wr0Var) {
        this.d = wr0Var;
    }

    public final void setOnTabSelected(wr0 wr0Var) {
        this.c = wr0Var;
    }

    public final void setTabOrientation(int i) {
        if (this.h == i) {
            return;
        }
        this.h = i;
        a();
    }
}
