// sub_2fc160 at 0x2fc160, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fc160()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2fc3b4:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_2fc26c:
    w2 = *(uint64_t*)0x6e6aa0;
    if (w2 != 0) {
        x0 = sub_36bbd0(x0, x1, *(void*)(x3 + 16));
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
    }
    *(void*)(x3 + 16) = x0;
    *(void*)(x3 + 0x18) = x1;
    x0 = x3;
    x1 = stack_50;
    x2 = stack_58;
    x3 = stack_60;
label_2fc29c:
    x1 = *(void*)(x1 + 8);
    *(void*)(x2 + 8) = x1;
    w1 = *(void*)(x0 + 0x20);
    w4 = *(void*)(x2 + 6);
    x1 -= x4;
    x4 = 1;
    __asm("lsl x5, x4, x1");
    __asm("ubfx x1, x1, #0x0, #0x8");
    __asm("csel x1, x5, xzr, lo");
    x5 = xzr;
    while (true) {
        if (x5 >= x1) {
            break;
        } else {
            x6 = *(void*)(x2 + 8);
            x6 = x5 + x6;
            x7 = *(void*)(x0 + 16);
            w8 = *(uint64_t*)0x6e6aa0;
            if (w8 != 0) {
                x8 = *(void*)(x7 + (x6 << 3));
                sub_36bbd0();
                *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x8;
            }
            *(void*)(x7 + (x6 << 3)) = x2;
            x5 += 1;
            continue;
        }
        break;
    }
    w1 = *(void*)(x0 + 0x20);
    w5 = *(void*)(x2 + 6);
    x1 -= x5;
    __asm("lsl x5, x4, x1");
    __asm("ubfx x1, x1, #0x0, #0x8");
    x2 = *(void*)(x2 + 8);
    __asm("csel x1, x5, xzr, lo");
    x1 = x2 + x1;
    *(void*)(x3 + 8) = x1;
    w1 = *(void*)(x0 + 0x20);
    w2 = *(void*)(x3 + 6);
    x1 -= x2;
    __asm("lsl x2, x4, x1");
    __asm("ubfx x1, x1, #0x0, #0x8");
    __asm("csel x1, x2, xzr, lo");
    x2 = xzr;
    while (true) {
        if (x2 >= x1) {
            break;
        } else {
            x4 = *(void*)(x3 + 8);
            x4 = x2 + x4;
            x5 = *(void*)(x0 + 16);
            w6 = *(uint64_t*)0x6e6aa0;
            if (w6 != 0) {
                sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x5 + (x4 << 3)));
                *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x6;
            }
            *(void*)(x5 + (x4 << 3)) = x3;
            x2 += 1;
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    w4 = *(void*)(x1 + 6);
    w5 = *(void*)(x0 + 0x20);
    if (w4 == w5) {
        stack_48 = x0;
        stack_50 = x1;
        stack_58 = x2;
        stack_60 = x3;
        x3 = *(void*)(x0 + 0x18);
        stack_30 = x3;
        x2 = x3 + x3;
        stack_28 = x2;
        x0 += 0xd00;
        sub_366de0(x0, x2);
        x3 = stack_48;
        x4 = *(void*)(x3 + 0x18);
        x5 = stack_30;
        x1 = xzr;
        while (true) {
            if (x1 >= x4) {
                goto label_2fc24c;
            } else {
                x2 = x1 + x1;
                x6 = *(void*)(x3 + 16);
                x6 = *(void*)(x6 + (x1 << 3));
                if (x2 >= (x5 << 1) /* unsigned */) {
                    goto label_2fc3a8;
                } else {
                    x7 = x0 + (x1 << 4);
                    w8 = *(uint64_t*)0x6e6aa0;
                    if (w8 != 0) {
                        x8 = *(void*)(x7);
                        sub_36bbd0();
                        *(void*)(x25)[0] = x6; *(void*)(x25)[1] = x8;
                    }
                    *(void*)(x7) = x6;
                    x7 = x2 + 1;
                    if (x7 >= (x5 << 1) /* unsigned */) {
                        goto label_2fc3a0;
                    } else {
                        w8 = *(uint64_t*)0x6e6aa0;
                        if (w8 != 0) {
                            x8 = *(void*)(x0 + (x7 << 3));
                            sub_36bbd0();
                            *(void*)(x25)[0] = x6; *(void*)(x25)[1] = x8;
                        }
                        *(void*)(x0 + (x7 << 3)) = x6;
                        x7 = *(void*)(x6 + 8);
                        if (x1 == x7) {
                            *(void*)(x6 + 8) = x2;
                        }
                        x1 += 1;
                        continue;
                    }
                    break;
                }
                break;
            }
            break;
        }
    }
    goto label_2fc29c;
label_2fc24c:
    w1 = *(void*)(x3 + 0x20);
    x1 += 1;
    *(void*)(x3 + 0x20) = w1;
    w1 = *(void*)(x3 + 0x21);
    x1 -= 1;
    *(void*)(x3 + 0x21) = w1;
    x1 = stack_28;
    if (x1 == 0) {
        sub_36bea0();
label_2fc3a0:
        sub_36bea0(stack_28);
label_2fc3a8:
        sub_36bea0(stack_28);
        goto label_2fc3b4;
    } else {
        goto label_2fc26c;
    }
    goto label_2fc29c;
}

