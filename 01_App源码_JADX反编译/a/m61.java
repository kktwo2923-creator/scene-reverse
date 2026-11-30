package a;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class m61 extends n61 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m61(androidx.recyclerview.widget.a aVar, int i) {
        super(aVar);
        this.d = i;
    }

    @Override // a.n61
    public final int d(View view) {
        int i = this.d;
        androidx.recyclerview.widget.a aVar = this.f404a;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fc1 fc1Var = (fc1) view.getLayoutParams();
                aVar.getClass();
                return androidx.recyclerview.widget.a.M(view) + ((ViewGroup.MarginLayoutParams) fc1Var).rightMargin;
            default:
                fc1 fc1Var2 = (fc1) view.getLayoutParams();
                aVar.getClass();
                return androidx.recyclerview.widget.a.J(view) + ((ViewGroup.MarginLayoutParams) fc1Var2).bottomMargin;
        }
    }

    @Override // a.n61
    public final int e(View view) {
        int i = this.d;
        androidx.recyclerview.widget.a aVar = this.f404a;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fc1 fc1Var = (fc1) view.getLayoutParams();
                aVar.getClass();
                Rect rect = ((fc1) view.getLayoutParams()).d;
                return view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) fc1Var).leftMargin + ((ViewGroup.MarginLayoutParams) fc1Var).rightMargin;
            default:
                fc1 fc1Var2 = (fc1) view.getLayoutParams();
                aVar.getClass();
                Rect rect2 = ((fc1) view.getLayoutParams()).d;
                return view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) fc1Var2).topMargin + ((ViewGroup.MarginLayoutParams) fc1Var2).bottomMargin;
        }
    }

    @Override // a.n61
    public final int f(View view) {
        int i = this.d;
        androidx.recyclerview.widget.a aVar = this.f404a;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fc1 fc1Var = (fc1) view.getLayoutParams();
                aVar.getClass();
                return androidx.recyclerview.widget.a.L(view) - ((ViewGroup.MarginLayoutParams) fc1Var).leftMargin;
            default:
                fc1 fc1Var2 = (fc1) view.getLayoutParams();
                aVar.getClass();
                return androidx.recyclerview.widget.a.N(view) - ((ViewGroup.MarginLayoutParams) fc1Var2).topMargin;
        }
    }

    @Override // a.n61
    public final int g() {
        int i = this.d;
        androidx.recyclerview.widget.a aVar = this.f404a;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return aVar.p;
            default:
                return aVar.q;
        }
    }

    @Override // a.n61
    public final int h() {
        int i = this.d;
        androidx.recyclerview.widget.a aVar = this.f404a;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return aVar.p - aVar.getPaddingRight();
            default:
                return aVar.q - aVar.getPaddingBottom();
        }
    }

    @Override // a.n61
    public final int i() {
        int i = this.d;
        androidx.recyclerview.widget.a aVar = this.f404a;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return aVar.getPaddingLeft();
            default:
                return aVar.getPaddingTop();
        }
    }

    @Override // a.n61
    public final int j() {
        int i = this.d;
        androidx.recyclerview.widget.a aVar = this.f404a;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return (aVar.p - aVar.getPaddingLeft()) - aVar.getPaddingRight();
            default:
                return (aVar.q - aVar.getPaddingTop()) - aVar.getPaddingBottom();
        }
    }

    @Override // a.n61
    public final int l(View view) {
        int i = this.d;
        Rect rect = this.c;
        androidx.recyclerview.widget.a aVar = this.f404a;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                aVar.T(view, rect);
                return rect.right;
            default:
                aVar.T(view, rect);
                return rect.bottom;
        }
    }

    @Override // a.n61
    public final int m(View view) {
        int i = this.d;
        Rect rect = this.c;
        androidx.recyclerview.widget.a aVar = this.f404a;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                aVar.T(view, rect);
                return rect.left;
            default:
                aVar.T(view, rect);
                return rect.top;
        }
    }

    @Override // a.n61
    public final void n(int i) {
        int i2 = this.d;
        androidx.recyclerview.widget.a aVar = this.f404a;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                aVar.X(i);
                break;
            default:
                aVar.Y(i);
                break;
        }
    }

    public final int o(View view) {
        int i = this.d;
        androidx.recyclerview.widget.a aVar = this.f404a;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fc1 fc1Var = (fc1) view.getLayoutParams();
                aVar.getClass();
                Rect rect = ((fc1) view.getLayoutParams()).d;
                return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) fc1Var).topMargin + ((ViewGroup.MarginLayoutParams) fc1Var).bottomMargin;
            default:
                fc1 fc1Var2 = (fc1) view.getLayoutParams();
                aVar.getClass();
                Rect rect2 = ((fc1) view.getLayoutParams()).d;
                return view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) fc1Var2).leftMargin + ((ViewGroup.MarginLayoutParams) fc1Var2).rightMargin;
        }
    }
}
