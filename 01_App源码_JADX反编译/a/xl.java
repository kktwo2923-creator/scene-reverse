package a;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.omarea.vtools.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class xl extends ux implements DialogInterface, tm {
    public nn e;
    public final on f;
    public final vl g;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v1, types: [a.on] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xl(Context context, int i) {
        super(context, h(context, r3));
        int l = l(context, i);
        this.f = new mx0() { // from class: a.on
            @Override // a.mx0
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return xl.this.r(keyEvent);
            }
        };
        an g = g();
        ((nn) g).V = h(context, l);
        g.d();
        this.g = new vl(getContext(), this, getWindow());
    }

    public static int h(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public static int l(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // android.app.Dialog
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        nn nnVar = (nn) g();
        nnVar.z();
        ((ViewGroup) nnVar.C.findViewById(android.R.id.content)).addView(view, layoutParams);
        nnVar.o.a(nnVar.n.getCallback());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void dismiss() {
        super.dismiss();
        g().e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return q30.L(this.f, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final View findViewById(int i) {
        nn nnVar = (nn) g();
        nnVar.z();
        return nnVar.n.findViewById(i);
    }

    public final an g() {
        if (this.e == null) {
            wp wpVar = an.c;
            this.e = new nn(getContext(), getWindow(), this, this);
        }
        return this.e;
    }

    @Override // android.app.Dialog
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final void invalidateOptionsMenu() {
        g().b();
    }

    public final void j(Bundle bundle) {
        g().a();
        super.onCreate(bundle);
        g().d();
    }

    @Override // a.ux, android.app.Dialog
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void onStop() {
        super.onStop();
        nn nnVar = (nn) g();
        nnVar.D();
        f1 f1Var = nnVar.q;
        if (f1Var != null) {
            f1Var.o(false);
        }
    }

    @Override // android.app.Dialog
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void setContentView(int i) {
        g().j(i);
    }

    @Override // android.app.Dialog
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void setContentView(View view) {
        g().k(view);
    }

    @Override // android.app.Dialog
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        g().l(view, layoutParams);
    }

    @Override // a.ux, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i;
        ListAdapter listAdapter;
        View findViewById;
        j(bundle);
        vl vlVar = this.g;
        vlVar.b.setContentView(vlVar.r);
        Window window = vlVar.c;
        View findViewById2 = window.findViewById(R.id.parentPanel);
        View findViewById3 = findViewById2.findViewById(R.id.topPanel);
        View findViewById4 = findViewById2.findViewById(R.id.contentPanel);
        View findViewById5 = findViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(R.id.customPanel);
        window.setFlags(131072, 131072);
        viewGroup.setVisibility(8);
        View findViewById6 = viewGroup.findViewById(R.id.topPanel);
        View findViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup b = vl.b(findViewById6, findViewById3);
        ViewGroup b2 = vl.b(findViewById7, findViewById4);
        ViewGroup b3 = vl.b(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        vlVar.i = nestedScrollView;
        nestedScrollView.setFocusable(false);
        vlVar.i.setNestedScrollingEnabled(false);
        TextView textView = (TextView) b2.findViewById(android.R.id.message);
        vlVar.n = textView;
        if (textView != null) {
            textView.setVisibility(8);
            vlVar.i.removeView(vlVar.n);
            if (vlVar.e != null) {
                ViewGroup viewGroup2 = (ViewGroup) vlVar.i.getParent();
                int indexOfChild = viewGroup2.indexOfChild(vlVar.i);
                viewGroup2.removeViewAt(indexOfChild);
                viewGroup2.addView(vlVar.e, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                b2.setVisibility(8);
            }
        }
        Button button = (Button) b3.findViewById(android.R.id.button1);
        vlVar.f = button;
        pl plVar = vlVar.x;
        button.setOnClickListener(plVar);
        if (TextUtils.isEmpty(null)) {
            vlVar.f.setVisibility(8);
            i = 0;
        } else {
            vlVar.f.setText((CharSequence) null);
            vlVar.f.setVisibility(0);
            i = 1;
        }
        Button button2 = (Button) b3.findViewById(android.R.id.button2);
        vlVar.g = button2;
        button2.setOnClickListener(plVar);
        if (TextUtils.isEmpty(null)) {
            vlVar.g.setVisibility(8);
        } else {
            vlVar.g.setText((CharSequence) null);
            vlVar.g.setVisibility(0);
            i |= 2;
        }
        Button button3 = (Button) b3.findViewById(android.R.id.button3);
        vlVar.h = button3;
        button3.setOnClickListener(plVar);
        if (TextUtils.isEmpty(null)) {
            vlVar.h.setVisibility(8);
        } else {
            vlVar.h.setText((CharSequence) null);
            vlVar.h.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        vlVar.f650a.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button4 = vlVar.f;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (i == 2) {
                Button button5 = vlVar.g;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i == 4) {
                Button button6 = vlVar.h;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i == 0) {
            b3.setVisibility(8);
        }
        if (vlVar.o != null) {
            b.addView(vlVar.o, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            vlVar.l = (ImageView) window.findViewById(android.R.id.icon);
            if ((!TextUtils.isEmpty(vlVar.d)) && vlVar.v) {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                vlVar.m = textView2;
                textView2.setText(vlVar.d);
                int i2 = vlVar.j;
                if (i2 != 0) {
                    vlVar.l.setImageResource(i2);
                } else {
                    Drawable drawable = vlVar.k;
                    if (drawable != null) {
                        vlVar.l.setImageDrawable(drawable);
                    } else {
                        vlVar.m.setPadding(vlVar.l.getPaddingLeft(), vlVar.l.getPaddingTop(), vlVar.l.getPaddingRight(), vlVar.l.getPaddingBottom());
                        vlVar.l.setVisibility(8);
                    }
                }
            } else {
                window.findViewById(R.id.title_template).setVisibility(8);
                vlVar.l.setVisibility(8);
                b.setVisibility(8);
            }
        }
        boolean z = viewGroup.getVisibility() != 8;
        int i3 = (b == null || b.getVisibility() == 8) ? 0 : 1;
        boolean z2 = b3.getVisibility() != 8;
        if (!z2 && (findViewById = b2.findViewById(R.id.textSpacerNoButtons)) != null) {
            findViewById.setVisibility(0);
        }
        if (i3 != 0) {
            NestedScrollView nestedScrollView2 = vlVar.i;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View findViewById9 = vlVar.e != null ? b.findViewById(R.id.titleDividerNoCustom) : null;
            if (findViewById9 != null) {
                findViewById9.setVisibility(0);
            }
        } else {
            View findViewById10 = b2.findViewById(R.id.textSpacerNoTitle);
            if (findViewById10 != null) {
                findViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = vlVar.e;
        if (alertController$RecycleListView instanceof AlertController$RecycleListView) {
            alertController$RecycleListView.getClass();
            if (!z2 || i3 == 0) {
                alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i3 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.c, alertController$RecycleListView.getPaddingRight(), z2 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.d);
            }
        }
        if (!z) {
            View view = vlVar.e;
            if (view == null) {
                view = vlVar.i;
            }
            if (view != null) {
                int i4 = i3 | (z2 ? 2 : 0);
                View findViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View findViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = qt1.f501a;
                ft1.d(view, i4, 3);
                if (findViewById11 != null) {
                    b2.removeView(findViewById11);
                }
                if (findViewById12 != null) {
                    b2.removeView(findViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = vlVar.e;
        if (alertController$RecycleListView2 == null || (listAdapter = vlVar.p) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i5 = vlVar.q;
        if (i5 > -1) {
            alertController$RecycleListView2.setItemChecked(i5, true);
            alertController$RecycleListView2.setSelection(i5);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.g.i;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.g.i;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // a.tm
    public final /* bridge */ /* synthetic */ void onSupportActionModeFinished(q2 q2Var) {
    }

    @Override // a.tm
    public final /* bridge */ /* synthetic */ void onSupportActionModeStarted(q2 q2Var) {
    }

    @Override // a.tm
    public final /* bridge */ /* synthetic */ q2 onWindowStartingSupportActionMode(p2 p2Var) {
        return null;
    }

    @Override // android.app.Dialog
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void setTitle(int i) {
        super.setTitle(i);
        g().n(getContext().getString(i));
    }

    public final void q(CharSequence charSequence) {
        super.setTitle(charSequence);
        g().n(charSequence);
    }

    public final boolean r(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        q(charSequence);
        vl vlVar = this.g;
        vlVar.d = charSequence;
        TextView textView = vlVar.m;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
