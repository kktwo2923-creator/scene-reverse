package a;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class ld0 extends fc0 {
    public final TextView e;
    public final gd0 f;
    public boolean g;

    public ld0(TextView textView) {
        super(16, (Object) null);
        this.e = textView;
        this.g = true;
        this.f = new gd0(textView);
    }

    @Override // a.fc0
    public final InputFilter[] g(InputFilter[] inputFilterArr) {
        if (!this.g) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof gd0) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            gd0 gd0Var = this.f;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = gd0Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == gd0Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // a.fc0
    public final void t(boolean z) {
        if (z) {
            z();
        }
    }

    @Override // a.fc0
    public final void w(boolean z) {
        this.g = z;
        z();
        TextView textView = this.e;
        textView.setFilters(g(textView.getFilters()));
    }

    public final void z() {
        TextView textView = this.e;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (this.g) {
            if (!(transformationMethod instanceof pd0) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new pd0(transformationMethod);
            }
        } else if (transformationMethod instanceof pd0) {
            transformationMethod = ((pd0) transformationMethod).f460a;
        }
        textView.setTransformationMethod(transformationMethod);
    }
}
