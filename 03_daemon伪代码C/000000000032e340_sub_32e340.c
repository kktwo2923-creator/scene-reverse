// sub_32e340 at 0x32e340, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32e340()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32e4b8:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_32e418:
    x1 = x0 + 0x20;
    x1 += (x6 << 5);
    stack_50 = x1;
    x1 += 0xb70;
    x0 = x1 + (x6 << 3);
    sub_30b8d0(x0);
    x1 = stack_50;
    x2 = *(void*)(x1);
    x2 += 1;
    *(void*)(x1) = x2;
    x2 = *(void*)(x1 + 16);
    x3 = stack_98;
    x2 = x3 + x2;
    sub_30bda0(stack_58, x1, x2);
    x1 = &sub_32e4e0;
    stack_60 = x1;
    x1 = stack_90;
    x2 = stack_48;
    stack_68[0] = x1; stack_68[1] = x2;
    x1 = sp + 0x60;
    sub_3699f0(x0, x1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_80 = x30;
    stack_8 = x29;
    x4 = *(void*)(x0 + 0x2e0);
    if (x4 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = *(void*)(x0 + 0x2f0);
        x5 = *(uint64_t*)0x6e7104;
        x5 += 2;
        __asm("sxtw x5, w5");
        if (x5 > x3 /* unsigned */) {
label_32e4b0:
            sub_36bea0();
            goto label_32e4b8;
        } else {
            stack_88 = x0;
            stack_90 = x1;
            stack_98 = x2;
            sub_368cd0(3, x4, x5);
            x4 += 0x60c;
            w4 = *(uint64_t*)0x6e660c;
            x5 = stack_88;
            x6 = *(void*)(x5 + 0x2f0);
            __asm("ubfx x4, x4, #0x1, #0x1f");
            x7 = x4 + 2;
            x8 = 0xaaaaaaab;
            x7 *= x8;
            __asm("lsr x7, x7, #0x21");
            x7 += (x7 << 1);
            x4 -= x7;
            if (x0 > x6 /* unsigned */) {
label_32e4ac:
                sub_36bea0();
                goto label_32e4b0;
            } else {
                x7 = x4 + 2;
                x0 = sub_32dd30(1, stack_98, *(void*)(x5 + 0x2e0), x0, x6, 1, x6, w7);
                x0 = sub_32dc50(x0);
                x27 = *(void*)(x0);
                w6 = stack_44;
                if (x6 >= 3 /* unsigned */) {
                    sub_36bea0();
                    goto label_32e4ac;
                } else {
                    goto label_32e418;
                }
            }
        }
    }
}

