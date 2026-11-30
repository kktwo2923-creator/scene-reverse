// sub_355630 at 0x355630, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_355630()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    stack_60 = x1;
    w2 = *(void*)(x0 + 11);
    if (((w2 >> 0) & 1) != 0) {
        x2 = *(void*)(x28 + 0x188);
        x3 = *(void*)(x1 + 0x60);
        if (x3 != x2) {
            sub_334430("ternal error: missing cancel errorvariable %s must be a 32 bits integer, got %ssection %q: reference to %q in section %s...", 0x2b);
            x0 = stack_58;
            x1 = stack_60;
        }
    }
    x2 = x0 + 8;
    w3 = *(void*)(x2);
    if (((w3 >> 0) & 1) != 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        sub_30b8d0(x0, x1, x2);
        sub_36c7b0();
        x1 = stack_8;
        x0 = stack_58;
        w2 = *(void*)(x0 + 11);
        if (((w2 >> 0) & 1) != 0) {
            x2 = *(void*)(x28 + 0x188);
            x1 = *(void*)(x2 + 0x50);
        }
        w2 = *(void*)(x0 + 9);
        if (((w2 >> 0) & 1) != 0) {
label_3556d8:
            x1 = stack_20;
            sub_30bda0(x0, x1, w2);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x3 = *(void*)(x0 + 0x18);
            if (x3 == 0) {
                goto label_3556d8;
            } else {
                if (x1 >= x3) {
                    x2 = &sub_355750;
                    stack_28[0] = x2; stack_28[1] = x0;
                    x0 = stack_60;
                    stack_38[0] = x1; stack_38[1] = x0;
                    x0 = sp + 0x28;
                    sub_3699f0(x0);
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    goto label_3556d8;
                }
            }
        }
    }
}

