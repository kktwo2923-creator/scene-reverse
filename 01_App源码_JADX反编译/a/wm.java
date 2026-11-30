package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class wm {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f681a;
    public ColorStateList b = null;
    public PorterDuff.Mode c = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f;
    public final TextView g;

    public /* synthetic */ wm(TextView textView, int i) {
        this.f681a = i;
        this.g = textView;
    }

    public final void a() {
        TextView textView = this.g;
        Drawable a2 = wx.a((CompoundButton) textView);
        if (a2 != null) {
            if (this.d || this.e) {
                Drawable mutate = a2.mutate();
                if (this.d) {
                    ib0.h(mutate, this.b);
                }
                if (this.e) {
                    ib0.i(mutate, this.c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(((CompoundButton) textView).getDrawableState());
                }
                ((CompoundButton) textView).setButtonDrawable(mutate);
            }
        }
    }

    public final void b() {
        TextView textView = this.g;
        Drawable checkMarkDrawable = ((CheckedTextView) textView).getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.d || this.e) {
                Drawable mutate = checkMarkDrawable.mutate();
                if (this.d) {
                    ib0.h(mutate, this.b);
                }
                if (this.e) {
                    ib0.i(mutate, this.c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(((CheckedTextView) textView).getDrawableState());
                }
                ((CheckedTextView) textView).setCheckMarkDrawable(mutate);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0073 A[Catch: all -> 0x004e, TryCatch #3 {all -> 0x004e, blocks: (B:5:0x0030, B:7:0x0036, B:10:0x003c, B:11:0x006d, B:13:0x0073, B:14:0x007d, B:16:0x0083, B:23:0x0050, B:25:0x0056, B:27:0x005c), top: B:4:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0083 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #3 {all -> 0x004e, blocks: (B:5:0x0030, B:7:0x0036, B:10:0x003c, B:11:0x006d, B:13:0x0073, B:14:0x007d, B:16:0x0083, B:23:0x0050, B:25:0x0056, B:27:0x005c), top: B:4:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f8 A[Catch: all -> 0x00d3, TryCatch #1 {all -> 0x00d3, blocks: (B:33:0x00b5, B:35:0x00bb, B:38:0x00c1, B:39:0x00f2, B:41:0x00f8, B:42:0x0102, B:44:0x0108, B:50:0x00d5, B:52:0x00db, B:54:0x00e1), top: B:32:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0108 A[Catch: all -> 0x00d3, TRY_LEAVE, TryCatch #1 {all -> 0x00d3, blocks: (B:33:0x00b5, B:35:0x00bb, B:38:0x00c1, B:39:0x00f2, B:41:0x00f8, B:42:0x0102, B:44:0x0108, B:50:0x00d5, B:52:0x00db, B:54:0x00e1), top: B:32:0x00b5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(AttributeSet attributeSet, int i) {
        ql G;
        int x;
        int x2;
        int x3;
        int x4;
        int i2 = this.f681a;
        TextView textView = this.g;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                CheckedTextView checkedTextView = (CheckedTextView) textView;
                Context context = checkedTextView.getContext();
                int[] iArr = mb1.l;
                G = ql.G(context, attributeSet, iArr, i);
                qt1.n(checkedTextView, checkedTextView.getContext(), iArr, attributeSet, (TypedArray) G.e, i);
                try {
                    if (G.C(1) && (x2 = G.x(1, 0)) != 0) {
                        try {
                            ((CheckedTextView) textView).setCheckMarkDrawable(q30.V(((CheckedTextView) textView).getContext(), x2));
                        } catch (Resources.NotFoundException unused) {
                        }
                        if (G.C(2)) {
                            ((CheckedTextView) textView).setCheckMarkTintList(G.i(2));
                        }
                        if (G.C(3)) {
                            ((CheckedTextView) textView).setCheckMarkTintMode(mb0.b(G.o(3, -1), null));
                        }
                        return;
                    }
                    if (G.C(0) && (x = G.x(0, 0)) != 0) {
                        ((CheckedTextView) textView).setCheckMarkDrawable(q30.V(((CheckedTextView) textView).getContext(), x));
                    }
                    if (G.C(2)) {
                    }
                    if (G.C(3)) {
                    }
                    return;
                } finally {
                }
            default:
                CompoundButton compoundButton = (CompoundButton) textView;
                Context context2 = compoundButton.getContext();
                int[] iArr2 = mb1.m;
                G = ql.G(context2, attributeSet, iArr2, i);
                qt1.n(compoundButton, compoundButton.getContext(), iArr2, attributeSet, (TypedArray) G.e, i);
                try {
                    if (G.C(1) && (x4 = G.x(1, 0)) != 0) {
                        try {
                            ((CompoundButton) textView).setButtonDrawable(q30.V(((CompoundButton) textView).getContext(), x4));
                        } catch (Resources.NotFoundException unused2) {
                        }
                        if (G.C(2)) {
                            vx.c((CompoundButton) textView, G.i(2));
                        }
                        if (G.C(3)) {
                            vx.d((CompoundButton) textView, mb0.b(G.o(3, -1), null));
                        }
                        return;
                    }
                    if (G.C(0) && (x3 = G.x(0, 0)) != 0) {
                        ((CompoundButton) textView).setButtonDrawable(q30.V(((CompoundButton) textView).getContext(), x3));
                    }
                    if (G.C(2)) {
                    }
                    if (G.C(3)) {
                    }
                    return;
                } finally {
                }
        }
    }
}
