// sub_34da20 at 0x34da20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_34da20()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34db74:
            sub_369b70(w0, x1, x2, x30);
            w0 = stack_8;
            continue;
        }
    }
label_34da8c:
    x2 = 0x800;
    w3 = stack_48;
    __asm("lsl x2, x2, x3");
    *(void*)(x0 + 0x68) = x2;
    x1 = xzr;
label_34db18:
    if (x1 < 0x8000 /* unsigned */) {
label_34daf8:
        x2 = *(void*)(x0 + 0x28);
        x3 = *(void*)(x0 + 0x18);
        x3 += x1;
        x4 = x3;
        *(void*)(x3) = x2;
        *(void*)(x0 + 0x28) = x4;
        x2 = *(void*)(x0 + 0x68);
        x1 = x2 + x1;
        goto label_34db18;
    }
    stack_28 = x0;
    sub_3287a0(stack_30, x0);
    x4 = stack_30;
    x3 = stack_28;
label_34daa4:
    x0 = *(void*)(x3 + 0x28);
    x2 = x0;
    if (x2 == 0) {
        sub_365130("", 0x17);
        goto label_34daf8;
    }
    x2 = *(void*)(x2);
    *(void*)(x3 + 0x28) = x2;
    w5 = *(void*)(x3 + 0x60);
    x5 += 1;
    *(void*)(x3 + 0x60) = w5;
    if (x2 == 0) {
        stack_20 = x0;
        sub_328700(x4, x3);
        x0 = stack_20;
    }
    x29 = stack_8;
    x30 = stack_0;
    return w0;
    stack_40 = x30;
    stack_8 = x29;
    __asm("ubfx x3, x0, #0x0, #0x8");
    if (x3 >= 4 /* unsigned */) {
label_34db6c:
        sub_36bea0();
        goto label_34db74;
    }
    x4 += 0xd40;
    x3 = x4 + (x3 << 7);
    x4 = x3 + 8;
    x3 = *(void*)(x3 + 8);
    if (x3 == 0) {
        stack_48 = w0;
        x0 += 0xd60;
        w0 = sub_327130(x0, 4, 1, x3, x4);
        if (x0 == 0) {
label_34db5c:
            sub_365130("", 13);
            goto label_34db6c;
        } else {
            w2 = *(void*)(x0 + 0x60);
            if (w2 != 0) {
label_34db4c:
                sub_365130("", 14);
                goto label_34db5c;
            } else {
                x2 = *(void*)(x0 + 0x28);
                if (x2 != 0) {
                    sub_365130("", 0x12);
                    goto label_34db4c;
                } else {
                    goto label_34da8c;
                }
            }
        }
    }
    goto label_34daa4;
}

