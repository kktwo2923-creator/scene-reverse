// sub_32ecf0 at 0x32ecf0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32ecf0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32eda8:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_32ed80:
    *(void*)(x1 + (x0 << 3)) = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x1 = *(uint64_t*)0x6e6104;
    if (w1 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 = 1;
        *(void*)(x0 + 0x30) = w1;
        x1 = *(void*)(x0 + 8)[0]; x2 = *(void*)(x0 + 8)[1];
        if (x2 == 0) {
label_32eda0:
            sub_36bea0();
            goto label_32eda8;
        } else {
            stack_68 = x0;
            x2 = -1;
            *(void*)(x1) = x2;
            stack_18 = xzr;
            x1 = sp + 0x60;
            x2 = &sub_32edc0;
            stack_20 = x2;
            x2 = stack_0;
            stack_28[0] = x2; stack_28[1] = x1;
            x1 = sp + 0x18;
            stack_38[0] = x28; stack_38[1] = x1;
            x1 = 4;
            stack_48[0] = x1; stack_48[1] = x0;
            x0 = sp + 0x20;
            sub_3699f0(x0);
            x0 = stack_18;
            x1 = stack_68;
            x1 = *(void*)(x1 + 8)[0]; x2 = *(void*)(x1 + 8)[1];
            if (x0 >= x2) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                if (/* AboveEq */ flags) {
                    sub_36bea0();
                    goto label_32eda0;
                } else {
                    goto label_32ed80;
                }
            }
        }
    }
}

