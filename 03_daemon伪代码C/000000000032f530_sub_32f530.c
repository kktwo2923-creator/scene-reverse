// sub_32f530 at 0x32f530, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32f530()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x60;
        if (x17 <= x16 /* unsigned */) {
label_32f6b0:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            sub_369b70(x0, x1, x2, x30, x4, x5, x6);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            x6 = stack_38;
            continue;
        }
    }
label_32f558:
    x7 = x6;
    x6 = x5;
    x5 = x7;
label_32f5e0:
    stack_a8 = x5;
    stack_a0 = x6;
    stack_d0 = x4;
    x6 = sp + 0x38;
    *(void*)(x6)[0] = xzr; *(void*)(x6)[1] = xzr;
    *(void*)(x6 + 16)[0] = xzr; *(void*)(x6 + 16)[1] = xzr;
    *(void*)(x6 + 0x20)[0] = xzr; *(void*)(x6 + 0x20)[1] = xzr;
    *(void*)(x6 + 0x30)[0] = xzr; *(void*)(x6 + 0x30)[1] = xzr;
    *(void*)(x6 + 0x40)[0] = xzr; *(void*)(x6 + 0x40)[1] = xzr;
    *(void*)(x6 + 0x50)[0] = xzr; *(void*)(x6 + 0x50)[1] = xzr;
    sub_356850(x6, x0, x1, xzr, x2, 2);
    x0 = sub_3571d0(sp + 0x38, xzr, stack_d0, stack_a0, stack_a8);
    stack_98 = x0;
    x1 = x0;
    x0 += 0x320;
    sub_366de0(x0, x1, x1);
    x6 = stack_98;
    x7 = stack_100;
    *(void*)(x7 + 8)[0] = x6; *(void*)(x7 + 8)[1] = x6;
    x8 = stack_a0;
    __asm("csel x6, x8, x6, gt");
    w8 = *(uint64_t*)0x6e6aa0;
    if (w8 != 0) {
        x0 = sub_36bbd0(x0, x1, x2, *(void*)(x7));
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x3;
    }
    *(void*)(x7) = x0;
    x1 = stack_d0;
    if (x0 != x1) {
        __asm("lsl x2, x6, #0x3");
        sub_36c0b0();
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_e0 = x30;
    stack_8 = x29;
    stack_108 = x4;
    stack_100 = x3;
    if (x4 == 0) {
        x6 = *(uint64_t*)0x6e7104;
        x7 = x6;
        if (x7 > 4 /* unsigned */) {
            stack_e8 = x0;
            stack_f0 = x1;
            stack_f8 = x2;
            x2 = x6;
            x0 += 0x320;
            x0 = sub_366de0(x0, x2);
            x6 = *(uint64_t*)0x6e7104;
            x1 = stack_f0;
            x2 = stack_f8;
            x3 = stack_100;
            x4 = x0;
            x0 = stack_e8;
label_32f5dc:
            x5 = x6;
        } else {
            x6 = sp + 0xb0;
            *(void*)(x6)[0] = xzr; *(void*)(x6)[1] = xzr;
            *(void*)(x6 + 16)[0] = xzr; *(void*)(x6 + 16)[1] = xzr;
            x6 = *(uint64_t*)0x6e7104;
            if (x6 > 4 /* unsigned */) {
                sub_36bea0();
                goto label_32f6b0;
            } else {
                x4 = sp + 0xb0;
                goto label_32f5dc;
            }
        }
    } else {
        goto label_32f558;
    }
    goto label_32f5e0;
}

