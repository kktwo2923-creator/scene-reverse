package a;

import android.view.View;
import android.view.ViewGroup;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class au1 implements Iterator, bx0 {
    public final /* synthetic */ int c;
    public int d;
    public final Object e;

    public /* synthetic */ au1(int i, Object obj) {
        this.c = i;
        this.e = obj;
    }

    public au1(Iterator it) {
        this.c = 2;
        xk1.A(it, "iterator");
        this.e = it;
    }

    public au1(Object[] objArr) {
        this.c = 3;
        xk1.A(objArr, "array");
        this.e = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.c;
        Object obj = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return this.d < ((ViewGroup) obj).getChildCount();
            case 1:
                return this.d < ((j) obj).a();
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return ((Iterator) obj).hasNext();
            default:
                return this.d < ((Object[]) obj).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.c;
        Object obj = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                int i2 = this.d;
                this.d = i2 + 1;
                View childAt = ((ViewGroup) obj).getChildAt(i2);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
            case 1:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i3 = this.d;
                this.d = i3 + 1;
                return ((j) obj).get(i3);
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                int i4 = this.d;
                this.d = i4 + 1;
                if (i4 >= 0) {
                    return new av0(i4, ((Iterator) obj).next());
                }
                xk1.A1();
                throw null;
            default:
                try {
                    int i5 = this.d;
                    this.d = i5 + 1;
                    return ((Object[]) obj)[i5];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.d--;
                    throw new NoSuchElementException(e.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ViewGroup viewGroup = (ViewGroup) this.e;
                int i = this.d - 1;
                this.d = i;
                viewGroup.removeViewAt(i);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
