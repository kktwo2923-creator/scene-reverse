// sub_352000 at 0x352000, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_352000()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_352068:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            x1 = stack_10;
            continue;
        }
    }
label_35202c:
    x0 = x2 + x1;
    x0 = sub_3513d0(x0);
    x1 = x0;
    x0 = stack_10;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    if (w1 == 0) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = *(void*)(x0 + 8)[0]; x3 = *(void*)(x0 + 8)[1];
        __asm("sxtw x1, w1");
        if (x1 >= x3 /* unsigned */) {
            sub_36bea0();
            goto label_352068;
        } else {
            goto label_35202c;
        }
    }
}

