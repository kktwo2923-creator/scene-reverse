// sub_32bad0 at 0x32bad0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32bad0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32bb50:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369af0(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_32bb0c:
    *(void*)(x2)[0] = x0; *(void*)(x2)[1] = x5;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x26 + 8);
    x3 = *(void*)(x2);
    if (x0 < x3 /* unsigned */) {
label_32bb14:
        x4 = x0 + x1;
        x4 -= 1;
        if (x3 <= x4 /* unsigned */) {
            x2 = *(void*)(x2 + 8);
            if (x0 <= x2 /* unsigned */) {
                sub_365130("", 0x18);
                goto label_32bb50;
            }
        }
    } else {
        x4 = *(void*)(x2 + 8);
        x5 = x0 + x1;
        x5 -= 1;
        if (x4 < x5 /* unsigned */) {
            goto label_32bb14;
        } else {
            goto label_32bb0c;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

